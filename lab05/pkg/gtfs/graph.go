package gtfs

import "fmt"

type Graph struct {
	vertices map[string]bool
	edges    map[string]map[string]Edge
}

type Edge struct {
	transfer bool
	routes   map[string]bool
}

func NewGraph() *Graph {
	return &Graph{
		vertices: map[string]bool{},
		edges:    map[string]map[string]Edge{},
	}
}

func (g *Graph) AddVertex(vertex string) error {
	if g.vertices[vertex] {
		return fmt.Errorf("vertex already exists")
	}

	g.vertices[vertex] = true
	return nil
}

func (g *Graph) AddEdge(src, target string, transfer bool) error {
	if !g.vertices[src] {
		return fmt.Errorf("src vertex doesn't exist")
	}

	if !g.vertices[target] {
		return fmt.Errorf("target vertex doesn't exist")
	}

	targets, srcOk := g.edges[src]
	if !srcOk {
		targets = make(map[string]Edge)
		g.edges[src] = targets
	}

	if _, ok := targets[target]; ok {
		return fmt.Errorf("edge already exists")
	}

	targets[target] = Edge{
		routes:   make(map[string]bool),
		transfer: transfer,
	}

	return nil
}

func (g *Graph) AddRoute(src, target string, route string) error {
	targets, ok := g.edges[src]
	if !ok {
		return fmt.Errorf("src doesn't exist")
	}

	edge, ok := targets[target]
	if !ok {
		return fmt.Errorf("target doesn't exist")
	}

	if edge.transfer {
		return fmt.Errorf("can't add a route to a transfer edge")
	}

	edge.routes[route] = true
	return nil
}

func (g *Graph) GetRoutes(src, dst string) (map[string]bool, bool) {
	if !g.vertices[src] {
		return nil, false
	}

	if !g.vertices[dst] {
		return nil, false
	}

	edge := g.edges[src][dst]
	return edge.routes, edge.transfer
}

func (g *Graph) BestPaths(src, dst string) ([]string, error) {
	if !g.vertices[src] {
		return nil, fmt.Errorf("src vertex doesn't exist")
	}

	if !g.vertices[dst] {
		return nil, fmt.Errorf("dst vertex doesn't exist")
	}

	var (
		visited = map[string]bool{}
		prev    = map[string]string{}
	)

	queue := make(chan string, 1_000_000)
	queue <- src

	for e := range queue {
		if _, ok := g.edges[e][dst]; ok {
			path := []string{dst}
			for next := prev[e]; next != ""; next = prev[next] {
				path = append(path, next)
			}

			for i, j := 0, len(path)-1; i < j; i, j = i+1, j-1 {
				path[i], path[j] = path[j], path[i]
			}

			return path, nil
		}

		for target := range g.edges[e] {
			if visited[target] {
				continue
			}

			prev[target] = e
			queue <- target
		}

		visited[e] = true
	}

	return nil, nil
}
