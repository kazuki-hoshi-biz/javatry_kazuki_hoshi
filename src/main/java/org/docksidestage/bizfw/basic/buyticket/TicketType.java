package org.docksidestage.bizfw.basic.buyticket;
// TODO jflute enumにパッケージが必要な理由がよくわかりません、intellJでenumを作成したらついてきました

//public enum TicketType {
//    FULL_DAY_PASS_TYPE, NIGHT_PASS_TYPE
//}
// TODO jflutte チケット種別と値段は１対１で、同じ場所で管理した方が楽だと思いました、チケットを買うときにどのチケットを買うか指定する想定です。

public  enum TicketType {
    ONEDAY_FULL_PASS_TYPE(1, 7400),
    TWODAY_FULL_PASS_TYPE(1, 7400),
    THREEDAY_FULL_PASS_TYPE(1, 7400),
    FOURDAY_FULL_PASS_TYPE(1, 7400),
    ONEDAY_NIGHT_PASS_TYPE(1, 7400),
    TWODAY_NIGHT_PASS_TYPE(1, 7400);

    private final int initialDays;
    private final int price;

    TicketType(int initialDays, int price){
        this.initialDays = initialDays;
        this.price = price;
    }

    public int getInitialDays() {
        return initialDays;
    }

    public int getPrice() {
        return price;
    }
}
