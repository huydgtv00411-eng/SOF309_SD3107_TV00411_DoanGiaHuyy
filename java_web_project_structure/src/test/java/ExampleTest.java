public class ExampleTest {

    // Test minh họa đơn giản
    public void testCongHaiSo() {
        int a = 2;
        int b = 3;
        int ketQuaMongMuon = 5;

        if (a + b != ketQuaMongMuon) {
            throw new AssertionError("Phep cong khong dung");
        }
    }

    public static void main(String[] args) {
        ExampleTest test = new ExampleTest();
        test.testCongHaiSo();
        System.out.println("Test passed!");
    }
}
