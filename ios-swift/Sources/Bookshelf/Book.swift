import Foundation

public struct Book: Identifiable, Hashable {
    public let id: UUID
    public var title: String
    public var author: String
    public var pages: Int
    public var isFinished: Bool

    public init(title: String, author: String, pages: Int, isFinished: Bool = false) {
        self.id = UUID()
        self.title = title
        self.author = author
        self.pages = pages
        self.isFinished = isFinished
    }
}
