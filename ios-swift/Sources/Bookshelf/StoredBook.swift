import Foundation
import SwiftData

@Model
final class StoredBook {
    @Attribute(.unique) var isbn: String
    var title: String
    var author: String
    var pages: Int
    var addedAt: Date
    @Relationship(deleteRule: .cascade) var notes: [ReadingNote] = []

    init(isbn: String, title: String, author: String, pages: Int) {
        self.isbn = isbn
        self.title = title
        self.author = author
        self.pages = pages
        self.addedAt = .now
    }
}

@Model
final class ReadingNote {
    var text: String
    var page: Int

    init(text: String, page: Int) {
        self.text = text
        self.page = page
    }
}
