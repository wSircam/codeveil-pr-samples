import Foundation

public final class Shelf {
    private(set) var books: [Book] = []

    public init() {}

    public func add(_ book: Book) {
        books.append(book)
    }

    public func finished() -> [Book] {
        books.filter(\.isFinished)
    }

    public func totalPages() -> Int {
        books.reduce(0) { $0 + $1.pages }
    }
}
