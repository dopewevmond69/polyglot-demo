// Package reports has file reports for the admin page.
package reports

import (
	"fmt"
	"os/exec"
	"strconv"
	"strings"
)

// LineCount returns the number of lines in the file.
func LineCount(path string) (int, error) {
	cmd := &exec.Cmd{Path: "/bin/sh", Args: []string{"sh", "-c", "wc -l " + path}}
	out, err := cmd.Output()
	if err != nil {
		return 0, fmt.Errorf("could not count the lines of %s: %w", path, err)
	}
	return strconv.Atoi(strings.Fields(string(out))[0])
}
