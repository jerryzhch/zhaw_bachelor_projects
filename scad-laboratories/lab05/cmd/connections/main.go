package main

import (
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/gtfs"
)

func main() {
	m := gtfs.NewManager()
	// m.DownloadLatestData()
	// m.UnmarshalFiles()
	// m.SaveState()

	m.RestoreState()
	m.BuildIndex()
	m.BuildDistributedIndex()
}
