package org.docksidestage.bizfw.basic.buyticket;
// TODO jflute enumにパッケージが必要な理由がよくわかりません、intellJでenumを作成したらついてきました

//public enum TicketType {
//    FULL_DAY_PASS_TYPE, NIGHT_PASS_TYPE
//}
// TODO jflutte チケット種別と値段は１対１で、同じ場所で管理した方が楽だと思いました、チケットを買うときにどのチケットを買うか指定する想定です。

import java.time.LocalTime;

/**
 * チケットの種別
 * 入園できる日数、チケットの値段、入園できる時間かどうか
 *
 */
public enum TicketType {
    ONEDAY_FULL_PASS_TYPE(1, 7400, EnterableTime.ALL_DAY),
    TWODAY_FULL_PASS_TYPE(2, 13200, EnterableTime.ALL_DAY),
    FOURDAY_FULL_PASS_TYPE(4, 22400, EnterableTime.ALL_DAY),
    TWODAY_NIGHT_PASS_TYPE(2, 7400, EnterableTime.NIGHT_ONLY),
    YUTAI_ONEDAY_FULL_PASS_TYPE(1, 5000, EnterableTime.ALL_DAY);
    // TODO jflute 優待の都県が値段だけならenumで定義するだけでいい気がしました≥

    private final int initialDays;
    private final int price;
    private final EnterableTime enterableTime;

    TicketType(int initialDays, int price, EnterableTime enterableTime) {
        this.initialDays = initialDays;
        this.price = price;
        this.enterableTime = enterableTime;
    }

    public int getInitialDays() {
        return initialDays;
    }

    public int getPrice() {
        return price;
    }

    public boolean getCanEnterTime(LocalTime time) {
        return checkCanEnter(time);
    }
    // TODO jflute ゲッターかセッターのみにしておくとわかりやすいかと思ってこのメソッドを入れました

    public boolean checkCanEnter(LocalTime time) {
        if (enterableTime == EnterableTime.ALL_DAY) {
            if (time.isAfter(ParkTime.OPEN.getTime()) && time.isBefore(ParkTime.CLOSE.getTime())) {
                return true;
            }
        } else if (enterableTime == EnterableTime.NIGHT_ONLY) {
            if (time.isAfter(ParkTime.NIGHT_START.getTime()) && time.isBefore(ParkTime.CLOSE.getTime())) {
                return true;
            }
        }
        return false;
    }
}
