# polyglot-demo

Small projects for trying Rezliant's code fixes and regression tests, one per language.
Each has one deliberately vulnerable file. Don't run this code anywhere real.

| Folder | Tests | Vulnerable file | Semgrep finding |
|---|---|---|---|
| `java-maven` | JUnit 5 | `InvoiceParser.java` | XML parser allows DTDs (XXE) |
| `kotlin-gradle` | kotlin.test | `TokenVault.kt` | AES in ECB mode (two findings) |
| `scala-sbt` | ScalaTest | `OrderParser.scala` | XML parser allows DTDs (XXE) |
| `go` | go test | `reports/reports.go` | shell command injection |
| `rust` | cargo test | `src/settings.rs` | `unwrap()` in a function returning `Result` |
| `csharp` | xUnit | `FileReports.cs` | shell command injection |
| `php` | PHPUnit | `ReportController.php` | shell command injection |
| `ruby` | RSpec | `lib/reports.rb` | shell command injection |
