package qcsv

import (
	"bufio"
	"encoding/csv"
	"errors"
	"io"
	"log"
	"os"
	"reflect"
	"strconv"
	"strings"
	"time"
)

const tagName = "csv"

var (
	ErrNotAPointer = errors.New("data is not of kind ptr")
	ErrNotASlice   = errors.New("data is not of kind slice")
	ErrNotAFunc    = errors.New("data is not of kind func")
	ErrNotAString  = errors.New("struct field is not of kind string")
)

func UnmarshalFile(path string, data any) (int, error) {
	t := reflect.TypeOf(data)

	if t.Kind() != reflect.Ptr {
		return 0, ErrNotAPointer
	}

	if t.Elem().Kind() != reflect.Slice {
		return 0, ErrNotASlice
	}

	arr := reflect.ValueOf(data).Elem()

	// get struct tag values (csv column names) and create map with the column name
	// and the index of the field on the struct
	tagFieldNameMap, err := createTagFieldIndex(t.Elem().Elem())
	if err != nil {
		return 0, err
	}

	f, err := os.Open(path)
	if err != nil {
		return 0, err
	}

	br := bufio.NewReader(f)
	rune, _, err := br.ReadRune()
	if err != nil {
		log.Fatal(err)
	}
	if rune != '\uFEFF' {
		br.UnreadRune() // Not a BOM -- put the rune back
	}

	recordFieldIndexMap := make(map[int]int)
	first := true
	count := 0
	r := csv.NewReader(br)
	for {
		record, err := r.Read()
		if err == io.EOF {
			break
		}

		if err != nil {
			return 0, err
		}

		count++

		if first {
			for i, v := range record {
				index, ok := tagFieldNameMap[v]
				if !ok {
					continue
				}
				recordFieldIndexMap[i] = index
			}
			first = false
			continue
		}

		elem := reflect.Indirect(reflect.New(t.Elem().Elem()))
		for i, v := range record {
			switch elem.Field(recordFieldIndexMap[i]).Interface().(type) {
			case bool:
				vv, err := strconv.ParseBool(v)
				if err != nil {
					panic(err)
				}
				elem.Field(recordFieldIndexMap[i]).SetBool(vv)
			case int:
				vv, err := strconv.Atoi(v)
				if err != nil {
					panic(err)
				}
				elem.Field(recordFieldIndexMap[i]).SetInt(int64(vv))
			case string:
				elem.Field(recordFieldIndexMap[i]).SetString(v)
			case time.Duration:
				dur, err := parseTime(v)
				if err != nil {
					panic(err)
				}

				elem.Field(recordFieldIndexMap[i]).Set(reflect.ValueOf(dur))
			case time.Time:
				date, err := time.Parse("20060102", v)
				if err != nil {
					panic(err)
				}

				elem.Field(recordFieldIndexMap[i]).Set(reflect.ValueOf(date))
			}
		}

		arr.Set(reflect.Append(arr, elem))
	}
	return count, nil

}

func parseTime(data string) (time.Duration, error) {
	data = strings.Replace(data, ":", "h", 1)
	data = strings.Replace(data, ":", "m", 1)
	data = data + "s"

	return time.ParseDuration(data)
}

func UnmarshalFileStream[T any](path string, val T, calle func(T) error) (int, error) {
	t := reflect.TypeOf(val)
	v := reflect.ValueOf(val)

	if t.Kind() != reflect.Ptr {
		return 0, ErrNotAPointer
	}

	t = t.Elem()

	// get struct tag values (csv column names) and create map with the column name
	// and the index of the field on the struct
	tagFieldNameMap, err := createTagFieldIndex(t)
	if err != nil {
		return 0, err
	}

	f, err := os.Open(path)
	if err != nil {
		return 0, err
	}

	recordFieldIndexMap := make(map[int]int)
	first := true
	count := 0
	r := csv.NewReader(f)
	for {
		record, err := r.Read()
		if err == io.EOF {
			break
		}

		if err != nil {
			return 0, err
		}

		count++

		if first {
			for i, v := range record {
				index, ok := tagFieldNameMap[v]
				if !ok {
					continue
				}
				recordFieldIndexMap[i] = index
			}
			first = false
			continue
		}

		v = reflect.Indirect(v)
		for i, r := range record {
			v.Field(recordFieldIndexMap[i]).SetString(r)
		}

		err = calle(val)
		if err != nil {
			return count, err
		}
	}
	return count, nil

}

func createTagFieldIndex(t reflect.Type) (map[string]int, error) {
	tagFieldNameMap := make(map[string]int)
	for i := 0; i < t.NumField(); i++ {
		field := t.Field(i)
		tag := field.Tag.Get(tagName)

		if tag == "" {
			continue
		}

		tagFieldNameMap[tag] = i
	}
	return tagFieldNameMap, nil
}
