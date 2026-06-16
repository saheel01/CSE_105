package Library_System;

class EBook implements Searchable {

    public void search(String keyword) {

        System.out.println(
                "Searching ebook: "
                        + keyword);
    }
}