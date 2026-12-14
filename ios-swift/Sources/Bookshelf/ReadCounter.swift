import Synchronization

final class ReadCounter: Sendable {
    private let total = Atomic<Int>(0)
    private let perBook = Mutex<[String: Int]>([:])

    func recordRead(isbn: String) {
        total.add(1, ordering: .relaxed)
        perBook.withLock { counts in
            counts[isbn, default: 0] += 1
        }
    }

    func reads(of isbn: String) -> Int {
        perBook.withLock { $0[isbn] ?? 0 }
    }

    var totalReads: Int {
        total.load(ordering: .relaxed)
    }

    func reset() {
        total.store(0, ordering: .relaxed)
        perBook.withLock { $0 = [:] }
    }
}
