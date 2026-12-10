/**
 * Bookshelf component with secondary methods.
 *
 * @mathmodel type Bookshelf is modeled by a map from book titles to their
 *            reading statuses, along with its capacity.
 * @initially <pre>
 *     new Bookshelf()
 *     |this| > 0
 *   </pre>
 */
public interface bookShelf extends kernelInterface {

    /**
     * Changes the reading status of a book.
     *
     * @param title
     *            the title of the book
     * @param status
     *            the new reading status
     * @updates this
     * @requires title is in this
     * @ensures the status of title is now status
     */
    void changeStatus(String title, Progress status);

    /**
     * Expands the capacity of the bookshelf.
     *
     * @param n
     *            the number of additional books
     * @updates this
     * @requires n > |this|
     * @ensures moreRoom = #moreRoom + n
     */
    void expandBookshelf(int n);

    /**
     * Changes the title of a book.
     *
     * @param oldTitle
     *            the current title of the book
     * @param newTitle
     *            the new title of the book
     * @updates this
     * @requires oldTitle is in this && newTitle is not in this
     * @ensures newTitle is in this and oldTitle is not in this
     */
    void changeTitle(String oldTitle, String newTitle);

}
