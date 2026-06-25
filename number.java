void main() {
    IO.println ("Enter number of box");
    int box= Integer.parseInt(IO.readln());
    IO.println("Enter number of pencils");
    int pencils = Integer.parseInt(IO.readln());
    int total = box*pencils;
    IO.print(" you have" + total + "pieces" + " . "  );
}