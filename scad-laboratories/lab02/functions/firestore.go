package functions

import (
	"context"
	"log"

	"cloud.google.com/go/firestore"
)

var client *firestore.Client
var ctx context.Context

func init() {
	var err error
	ctx = context.Background()
	client, err = firestore.NewClient(ctx, "scadbuddy")
	if err != nil {
		log.Fatalf("Firestore: %v", err)
	}
}
