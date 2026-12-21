require "open3"

# File reports for the admin page.
class Reports
  # The number of lines in the file.
  def line_count(path)
    output, status = Open3.capture2("wc -l #{path}")
    raise "Could not count the lines of #{path}" unless status.success?

    output.split.first.to_i
  end
end
