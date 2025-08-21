package studyCallBack.callBackInterface;

public class ProgrammerI {

    public void code() {
        System.out.println("I'm coding all the time.");
        new GithubI().push(new ProgrammerReport());
    }

    public class ProgrammerReport implements ReportInterface {

        @Override
        public void reportToday() {
            System.out.println("I'm done");
        }
    }
}
