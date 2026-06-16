package Library_System;

class PhysicalBook
        implements Searchable {

    public void search(String keyword) {

        System.out.println(
                "Searching shelf for: " + keyword);
    }
}