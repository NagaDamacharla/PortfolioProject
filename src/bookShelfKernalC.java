import java.util.Map;

public class bookShelfKernalC implements bookShelfKernalI {

    enum progress {
        inProgress, Completed, Unread, Rereading;

    }

    public Map.Pair<String, progress>[] entries;

    public void createNewRep() {
        this.entries = (Map.Pair<String, progress>[]) new Map.Pair[10];
    }

    /**
     * Adds a book to the bookshelf.
     *
     * @param title
     *            the title of the book
     * @param status
     *            the reading status of the book
     * @updates this
     * @requires title is not already in this
     * @ensures title is in this and its status is status
     */
    void addBook(String title, Progress status);

    /**
     * Donates a book by removing it from the bookshelf.
     *
     * @param title
     *            the title of the book
     * @updates this
     * @requires title is in this
     * @ensures title is not in this
     */
    @Override
    void donate(String title);

    /**
     * Checks whether a book is in the bookshelf.
     *
     * @param title
     *            the title of the book
     * @return true if the book is in the bookshelf, false otherwise
     * @ensures contains = (title is in this)
     */
    @Override
    boolean contains(String title);

    /**
     * Reports the number of additional books that can fit on the bookshelf.
     *
     * @return int reflectong the remaining capacity
     * @ensures moreRoom = capacity - number of books
     */
    @Override
    int moreRoom();

}
