package studyCallBack.callBackInterface;

public class StudentI {

    public void exercise() {
        System.out.println("Exercise some code.");
        new GithubI().push(new StudentReport());
    }

    public class StudentReport implements ReportInterface {

        @Override
        public void reportToday() {
            System.out.println("I've exercised.");
        }
    }
}
