package JavaConcepPrograms;

class Book
{
    String AuthorName;
    String bookName;
    int PageNo;

    public Book(String authorname,String bookname,int PageNo)
    {
        this.AuthorName=authorname;
        this.bookName=bookname;
        this.PageNo=PageNo;
    }
    public String toString()
    {
        return "The "+AuthorName+" is"+","+"Bookname is "+bookName+","+"PageNumber "+PageNo;
    }
}
public class TOSTRING {
    public static void main(String[] args) {
        Book b1 = new Book("Priti", "java", 145);
        Book b2 = new Book("Priya", "SQL", 90);
        System.out.println(b1);
        System.out.println(b2);

    }
}