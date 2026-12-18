import Foundation

public enum ReadingStatsError {
    public static let domain = "com.example.bookshelf.stats"
}

public struct ReadingStats {
    private let shelf: Shelf

    public init(shelf: Shelf) {
        self.shelf = shelf
    }

    public func averagePages() throws -> Double {
        let books = shelf.books
        if books.isEmpty {
            throw NSError(domain: ReadingStatsError.domain, code: 1,
                          userInfo: [NSLocalizedDescriptionKey: "The shelf has no books",
                                     NSLocalizedRecoverySuggestionErrorKey: "Add a book first"])
        }
        let average = Double(shelf.totalPages()) / Double(books.count)
        return average.rounded(.toNearestOrAwayFromZero)
    }

    public func readingDays(pagesPerDay: Double) -> Int {
        let days = Double(shelf.totalPages()) / pagesPerDay
        return Int(days.rounded(.up))
    }

    public func summary() -> String {
        let formatter = NumberFormatter()
        formatter.numberStyle = .decimal
        formatter.maximumFractionDigits = 1
        let average = (try? averagePages()) ?? 0
        let text = formatter.string(from: NSNumber(value: average)) ?? "0"
        return "Average: \(text) pages, finished: \(shelf.finished().count)"
    }

    public func load(from url: URL, completion: @escaping (Int?) -> Void) {
        URLSession.shared.dataTask(with: url) { data, response, error in
            guard let data = data, (response as? HTTPURLResponse)?.statusCode == 200 else {
                completion(nil)
                return
            }
            completion(Int(String(decoding: data, as: UTF8.self)))
        }.resume()
    }
}
