package JavaConcepPrograms;

public class ConstructorOverloadingRectangle {
    int length;
    int width;
    String color;
    public ConstructorOverloadingRectangle(int l,int w)
    {
        this.length=l;
        this.width=w;
    }
    public ConstructorOverloadingRectangle(int l,int w,String c)
    {
        this.length=l;
        this.width=w;
        this.color=c;
    }
    public void display()
    {
        System.out.println(length*width);
        if(color!=null)
        {
            System.out.println(color);
        }
    }
    public static void main(String[] args) {
    ConstructorOverloadingRectangle c1=new ConstructorOverloadingRectangle(15,78);
    ConstructorOverloadingRectangle c2=new ConstructorOverloadingRectangle(12,45,"red");
    c1.display();
    c2.display();
    }
}
