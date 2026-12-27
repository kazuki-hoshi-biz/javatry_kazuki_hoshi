package org.docksidestage.bizfw.basic.buyticket;

/**
 * チケットの時間定義
 */
public enum EnterableTime {
    ALL_DAY,
    NIGHT_ONLY;
}
// TODO jflute 条件だけ書けばいいと思いましたが、条件に該当するかを処理するときにどんな条件があるかの情報が必要で、その情報を持つクラスが散らばるとメンテナンス大変そうなのでここで条件を満たすかも処理したいと思いました、が、他のもチケット種別ごとにいろんな条件が出てきたときに、条件に合致するかどうかのメソッドはTicketTypeにまとめたい、のでこのままにします
