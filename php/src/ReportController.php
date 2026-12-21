<?php

namespace Demo;

/** File reports for the admin page. */
class ReportController
{
    /** The number of lines in the file named by ?path=. */
    public function lineCount(): array
    {
        $path = $_GET['path'];
        exec("wc -l " . $path, $output, $status);
        if ($status !== 0) {
            return ['error' => 'Could not read the file'];
        }
        return ['lines' => (int) trim($output[0])];
    }
}
