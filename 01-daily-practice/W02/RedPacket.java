import java.util.Random;

public class RedPacket {
    public static void main(String[] args) {
        /*红包问题
            给你两个整数M和N，M表示红包的总额，N表示红包的个数现在又N个人来抽红包，每个人都是随机的，打印每个人领的红包金额:
            注1:每个人最少1分钱
            注2:每个人领完红包之后，至少预留1*N分钱
            注3:最后一个人是拿剩余的总额
*/
//            1.定义变量表示红包总额
        int money = 5;  // 单位分
//          2.定义变量表示红包的个数
        int n = 5;
//         3.利用循环抽取红包
        Random r = new Random();
        if (money < n) {
            System.out.println("红包金额不足，请充值");
        } else {
            for (int i = 1; i <= n - 1; i++) {
//            利用Random 随机进行抽取   1 2 3 4 当前是几个人抽取
//                                   4 3 2 1 表示最少要预留的钱
//                                   money - (n -i)
//            第一个人抽取红包：20000 -  （5 - 1） =19996 (0~19995)
//            money - (n - i)   目的是为了最少给后面的人预留一分钱
//            + 1 的目的是保证自己最少一分钱
                int MyMoney = r.nextInt(money - (n - i)) + 1;
//         从总额中减去抽取到的钱
                money -= MyMoney;
                System.out.println("第" + i + "人" + "抢到了" + MyMoney + "分");
            }
            //   4，输出最后一个人抢到的钱
            System.out.println("第" + n + "个人，抢到" + money + "分");
        }

    }
}
