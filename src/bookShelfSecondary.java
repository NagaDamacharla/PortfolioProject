public abstract class bookShelfSecondary implements bookShelfI {

    /*
     * Public members ---------------------------------------------------------
     */

    /*
     * Common methods (from Object) -------------------------------------------
     */

    @Override
    public String toString() {
        String bookList = "Books in the list: \n";
        for (int i = 0; i < this.length; i++) {
            bookList.append(this[i].key() + "\n");
        }

        return bookList;

    }

    @Override
    public boolean equals(Object obj) {
        boolean contained = false;
        if (obj.toString().length() == this.toString().length()) {
            contained = true;
            for (int i = 0; i < obj.toString().length(); i++) {
                if (obj.toString().charAt(i) != this.toString().charAt(i)) {
                    contained = false;
                }

            }
        }
        return contained;

    }

    @Override
    public int hashCode() {
        return this.toString().hashCode();

    }

}
