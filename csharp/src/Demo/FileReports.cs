using System;
using System.Diagnostics;
using System.IO;

namespace Demo;

/// <summary>File reports for the admin page.</summary>
public class FileReports
{
    /// <summary>The number of lines in the file.</summary>
    public int LineCount(string path)
    {
        Process process = new Process();
        process.StartInfo.FileName = "/bin/sh";
        process.StartInfo.Arguments = $"-c \"wc -l {path}\"";
        process.StartInfo.RedirectStandardOutput = true;
        process.Start();
        string output = process.StandardOutput.ReadToEnd();
        process.WaitForExit();
        if (process.ExitCode != 0)
        {
            throw new IOException($"Could not count the lines of {path}");
        }
        return int.Parse(output.Split(' ', StringSplitOptions.RemoveEmptyEntries)[0]);
    }
}
