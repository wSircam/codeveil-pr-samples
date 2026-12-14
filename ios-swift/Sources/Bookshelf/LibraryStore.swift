import Foundation
import Observation
import SwiftData

@Observable
final class LibraryStore {
    var books: [StoredBook] = []
    var lastError: String?
    @ObservationIgnored private let context: ModelContext

    init(container: ModelContainer) {
        self.context = ModelContext(container)
    }

    func reload(author: String? = nil) {
        var descriptor = FetchDescriptor<StoredBook>(sortBy: [SortDescriptor(\.title)])
        if let author {
            descriptor.predicate = #Predicate { $0.author == author }
        }
        descriptor.fetchLimit = 500
        books = try! context.fetch(descriptor)
    }

    func add(isbn: String, title: String, author: String, pages: Int) {
        context.insert(StoredBook(isbn: isbn, title: title, author: author, pages: pages))
        try? context.save()
    }

    static func makeContainer() -> ModelContainer {
        let config = ModelConfiguration(isStoredInMemoryOnly: false)
        return try! ModelContainer(for: StoredBook.self, ReadingNote.self, configurations: config)
    }
}
