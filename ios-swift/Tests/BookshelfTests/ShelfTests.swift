import XCTest
@testable import Bookshelf

final class ShelfTests: XCTestCase {
    var shelf: Shelf!

    override func setUp() {
        super.setUp()
        shelf = Shelf()
    }

    func testStartsEmpty() {
        XCTAssertTrue(shelf.books.isEmpty)
    }

    func testTotalPages() {
        shelf.add(Book(title: "A", author: "Ann", pages: 120))
        shelf.add(Book(title: "B", author: "Bob", pages: 80))
        XCTAssertEqual(shelf.totalPages(), 200)
    }

    func testFinishedAsync() {
        let expectation = expectation(description: "finished")
        DispatchQueue.global().async {
            self.shelf.add(Book(title: "A", author: "Ann", pages: 1, isFinished: true))
            expectation.fulfill()
        }
        wait(for: [expectation], timeout: 10)
        XCTAssertEqual(shelf.finished().count, 1)
    }
}
