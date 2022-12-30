package lab05

import (
	"archive/tar"
	"bytes"
	"compress/gzip"
	"fmt"
	"io"
	"log"
	"net/http"
	"os"
	"os/exec"

	_ "embed"

	"github.com/GoogleCloudPlatform/functions-framework-go/functions"

	"github.com/gomodule/redigo/redis"
	rg "github.com/redislabs/redisgraph-go"
)

//go:embed tmp/rss-graph.tar.gz
var rssGraph []byte

func init() {
	if os.Getenv("FUNCTION_TARGET") != "OdRedis" {
		return
	}

	os.RemoveAll("redis-stack-server-6.2.6-v0")

	err := ExtractTarGz(bytes.NewReader(rssGraph))
	if err != nil {
		log.Fatalln("could not extract rss graph:", err)
	}

	c := exec.Command("redis-stack-server-6.2.6-v0/bin/redis-stack-server")
	err = c.Start()
	if err != nil {
		log.Fatalln("could not start rss graph:", err)
	}

	functions.HTTP("OdRedis", OdRedis)
}

func OdRedis(w http.ResponseWriter, r *http.Request) {
	conn, _ := redis.Dial("tcp", "127.0.0.1:6379")
	defer conn.Close()

	graph := rg.GraphNew("cis", conn)

	query := "MATCH p = (a:stop{name:'Winterthur, Oberseen'}),(g:stop{name:'Winterthur, Eishalle'}) WITH shortestPath((a)-[*]->(g)) as p RETURN p"
	result, err := graph.Query(query)
	if err != nil {
		fmt.Println(err)
		os.Exit(1)
	}

	for result.Next() {
		r := result.Record()
		p, ok := r.GetByIndex(0).(rg.Path)
		fmt.Println("")
		fmt.Printf("%s %v\n", p, ok)
		for _, n := range p.GetNodes() {
			fmt.Println(n.Properties["name"])
		}
	}
}

func ExtractTarGz(gzipStream io.Reader) error {
	uncompressedStream, err := gzip.NewReader(gzipStream)
	if err != nil {
		return err
	}
	defer uncompressedStream.Close()

	tarReader := tar.NewReader(uncompressedStream)
	var header *tar.Header
	for header, err = tarReader.Next(); err == nil; header, err = tarReader.Next() {
		switch header.Typeflag {
		case tar.TypeDir:
			if err := os.Mkdir(header.Name, header.FileInfo().Mode()); err != nil {
				return fmt.Errorf("ExtractTarGz: Mkdir() failed: %w", err)
			}
		case tar.TypeReg:
			outFile, err := os.OpenFile(header.Name, os.O_RDWR|os.O_CREATE|os.O_TRUNC, header.FileInfo().Mode())
			if err != nil {
				return fmt.Errorf("ExtractTarGz: Create() failed: %w", err)
			}

			if _, err := io.Copy(outFile, tarReader); err != nil {
				// outFile.Close error omitted as Copy error is more interesting at this point
				outFile.Close()
				return fmt.Errorf("ExtractTarGz: Copy() failed: %w", err)
			}
			if err := outFile.Close(); err != nil {
				return fmt.Errorf("ExtractTarGz: Close() failed: %w", err)
			}
		default:
			return fmt.Errorf("ExtractTarGz: uknown type: %b in %s", header.Typeflag, header.Name)
		}
	}
	if err != io.EOF {
		return fmt.Errorf("ExtractTarGz: Next() failed: %w", err)
	}
	return nil
}
