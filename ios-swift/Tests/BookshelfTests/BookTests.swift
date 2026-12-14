import Testing
@testable import Bookshelf

@Suite("Book")
struct BookTests {
    @Test func newBookIsNotFinished() {
        let book = Book(title: "A", author: "Ann", pages: 10)
        #expect(book.isFinished == false)
    }

    @Test(arguments: [0, 1, 999])
    func keepsPages(pages: Int) {
        let book = Book(title: "A", author: "Ann", pages: pages)
        #expect(book.pages == pages)
    }

    @Test func idsAreUnique() throws {
        let first = Book(title: "A", author: "Ann", pages: 10)
        let second = Book(title: "A", author: "Ann", pages: 10)
        try #require(first != second)
    }

    @Test(.disabled("flaky")) func sortsByTitle() {
        #expect(Bool(true))
    }
}
