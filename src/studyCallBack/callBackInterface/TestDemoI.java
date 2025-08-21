package studyCallBack.callBackInterface;

public class TestDemoI {

    public static void main(String[] args) {
        // 使用接口的方式代替使用类，使得GithubI作为回调类的扩展性更高
        // 注意，此时的回调函数仍然是同步的
        ProgrammerI p = new ProgrammerI();
        StudentI s = new StudentI();

        p.code();
        s.exercise();
    }
}
