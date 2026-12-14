import XCTest
@testable import Bookshelf

final class ShelfTests: XCTestCase {
    func testStartsEmpty() {
        XCTAssertTrue(Shelf().books.isEmpty)
    }
}
