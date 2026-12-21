package reports

import (
	"os"
	"path/filepath"
	"testing"
)

func TestLineCountReturnsCorrectNumberOfLines(t *testing.T) {
	// Create a temporary file with known content
	tmpDir := t.TempDir()
	tmpFile := filepath.Join(tmpDir, "test.txt")
	
	content := "line1\nline2\nline3\n"
	err := os.WriteFile(tmpFile, []byte(content), 0644)
	if err != nil {
		t.Fatalf("failed to create test file: %v", err)
	}
	
	got, err := LineCount(tmpFile)
	if err != nil {
		t.Fatalf("LineCount returned error: %v", err)
	}
	
	if got != 3 {
		t.Fatalf("got %v, want 3", got)
	}
}

func TestLineCountWithEmptyFile(t *testing.T) {
	tmpDir := t.TempDir()
	tmpFile := filepath.Join(tmpDir, "empty.txt")
	
	err := os.WriteFile(tmpFile, []byte(""), 0644)
	if err != nil {
		t.Fatalf("failed to create test file: %v", err)
	}
	
	got, err := LineCount(tmpFile)
	if err != nil {
		t.Fatalf("LineCount returned error: %v", err)
	}
	
	if got != 0 {
		t.Fatalf("got %v, want 0", got)
	}
}

func TestLineCountWithSingleLine(t *testing.T) {
	tmpDir := t.TempDir()
	tmpFile := filepath.Join(tmpDir, "single.txt")
	
	content := "single line\n"
	err := os.WriteFile(tmpFile, []byte(content), 0644)
	if err != nil {
		t.Fatalf("failed to create test file: %v", err)
	}
	
	got, err := LineCount(tmpFile)
	if err != nil {
		t.Fatalf("LineCount returned error: %v", err)
	}
	
	if got != 1 {
		t.Fatalf("got %v, want 1", got)
	}
}

func TestLineCountWithNonexistentFile(t *testing.T) {
	tmpDir := t.TempDir()
	nonexistentFile := filepath.Join(tmpDir, "does_not_exist.txt")
	
	_, err := LineCount(nonexistentFile)
	if err == nil {
		t.Fatal("expected error for nonexistent file, got nil")
	}
}
