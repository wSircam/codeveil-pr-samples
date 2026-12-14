import Foundation
import RegexBuilder

struct IsbnParser {
    private let pattern = Regex {
        "ISBN"
        Optionally("-13")
        ":"
        ZeroOrMore(.whitespace)
        Capture {
            Repeat(.digit, count: 3)
            "-"
            OneOrMore(.digit)
            "-"
            OneOrMore(.digit)
            "-"
            OneOrMore(.digit)
            "-"
            One(.digit)
        }
    }

    func firstIsbn(in text: String) -> String? {
        guard let match = text.firstMatch(of: pattern) else { return nil }
        return String(match.1)
    }

    func allIsbns(in text: String) -> [String] {
        text.matches(of: pattern).map { String($0.1) }
    }
}
