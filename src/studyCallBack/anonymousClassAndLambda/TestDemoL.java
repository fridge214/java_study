package studyCallBack.anonymousClassAndLambda;

import studyCallBack.callBackInterface.ProgrammerI;
import studyCallBack.callBackInterface.StudentI;

public class TestDemoL {

    public static void main(String[] args) {
        // 也可以使用匿名类方法，也可以使用Lambda函数，但是Lambda函数必须要求为接口，这里不再演示
        AbstractProgrammerAL p = new AbstractProgrammerAL() {
            @Override
            public void reportToday() {
                System.out.println("I'm done.");
            }
        };

        p.code();
    }
}
