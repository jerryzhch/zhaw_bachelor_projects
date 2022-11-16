package qcsv

import (
	"log"
	"reflect"
)

func UnmarshalFile(path string, data any) error {
	t := reflect.TypeOf(data)

	log.Println("Type:", t.Name())
	log.Println("Kind:", t.Kind())

}
