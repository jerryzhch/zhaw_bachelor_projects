package qcsv

import (
	"encoding/csv"
	"errors"
	"io"
	"log"
	"os"
	"reflect"
)

const tagName = "csv"

var (
	ErrNotAPointer = errors.New("data is not of kind ptr")
	ErrNotASlice   = errors.New("data is not of kind slice")
	ErrNotAString  = errors.New("struct field is not of kind string")
)

func UnmarshalFile(path string, data any) error {
	t := reflect.TypeOf(data)
	arr := reflect.ValueOf(data)

	if t.Kind() != reflect.Ptr {
		return ErrNotAPointer
	}

	arr = arr.Elem()

	log.Println("Kind:", t.Kind())
	log.Println("Elem:", t.Elem())

	if t.Elem().Kind() != reflect.Slice {
		return ErrNotASlice
	}

	tagFieldNameMap := make(map[string]int)
	for i := 0; i < t.Elem().Elem().NumField(); i++ {
		field := t.Elem().Elem().Field(i)

		if field.Type.Kind() != reflect.String {
			return ErrNotAString
		}

		tag := field.Tag.Get(tagName)
		tagFieldNameMap[tag] = i
	}

	f, err := os.Open(path)
	if err != nil {
		return err
	}

	recordFieldIndexMap := make(map[int]int)
	first := true
	r := csv.NewReader(f)
	for {
		record, err := r.Read()
		if err == io.EOF {
			break
		}

		if err != nil {
			return err
		}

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
			elem.Field(recordFieldIndexMap[i]).SetString(v)
		}

		arr.Set(reflect.Append(arr, elem))
	}
	return nil

}
