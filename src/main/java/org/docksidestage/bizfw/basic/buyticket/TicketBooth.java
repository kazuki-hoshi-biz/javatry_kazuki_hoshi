/*
 * Copyright 2019-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language
 * governing permissions and limitations under the License.
 */
package org.docksidestage.bizfw.basic.buyticket;

import java.util.HashMap;
import java.util.Map;

/**
 * チケット売り場の機能を持つ
 * 好きなチケットの購入と会計
 * 在庫管理
 * @author jflute
 */
public class TicketBooth {

    // ===================================================================================
    //                                                                          Definition
    //                                                                          ==========
    //private static final int MAX_QUANTITY = 10;

    // #1on1: $TicketがticketTypeでこっちはnameで、統一感が、役割なのか？中身なのか？ (2026/10/29)
    // まさしく、役割(種別識別子)を名前にするのか？中身(種別名)を名前にするか？
    // 兼任しちゃってる。種別識別子と種別名を一つの値で表現してしまっている。
    // 種別識別子としてしか使ってないから、極端な話、a, b でも良かったりはする。
    // ただ、メンテナンス的な可読性が悪いから、もうちょいわかる「コード」を付けたい。
    // プログラマーにとってわかりやすいコード e.g. all_day_pass, night_pass
    // done hoshi 識別子になるので、識別子っぽい定数名、そして、中身にしましょう by jflute (2026/10/29)

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    //private int quantity = MAX_QUANTITY;
    private final int INITIAL_QUANTITY = 3;
    private Integer salesProceeds; // null allowed: until first purchase
    private Map<TicketType, Integer> quantity;

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public TicketBooth() {
        this.quantity = createQuantity(INITIAL_QUANTITY);
    }

    // ===================================================================================
    //                                                                          Buy Ticket
    //                                                                          ==========
    // you can rewrite comments for your own language by jflute
    // e.g. Japanese
    // /**
    // * 1Dayパスポートを買う、パークゲスト用のメソッド。
    // * @param handedMoney パークゲストから手渡しされたお金(金額) (NotNull, NotMinus)
    // * @throws TicketSoldOutException ブース内のチケットが売り切れだったら
    // * @throws TicketShortMoneyException 買うのに金額が足りなかったら
    // */
    // done hoshi JavaDoc, 戻り値追加したので、@returnを追加で (日本語でOK) by jflute (2026/10/16)
    /**
     * Buy passport, method for park guest.
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @return チケットを返す
     * @throws TicketSoldOutException When ticket in booth is sold out.
     * @throws TicketShortMoneyException When the specified money is short for purchase.
     */
//    public Ticket buyOneDayPassport(Integer handedMoney) {
//        ////        if (quantity <= 0) {
//        ////            throw new TicketSoldOutException("Sold out");
//        ////        }
//        ////        --quantity;
//        //        if (handedMoney < ONE_DAY_PRICE) {
//        //            throw new TicketShortMoneyException("Short money: " + handedMoney);
//        //        }
//        //        if (quantity <= 0) {
//        //            throw new TicketSoldOutException("Sold out");
//        //        }
//        //        --quantity;
//        //        if (salesProceeds != null) { // second or more purchase
//        ////            salesProceeds = salesProceeds + handedMoney;
//        //            salesProceeds += ONE_DAY_PRICE;
//        //        } else { // first purchase
//        ////            salesProceeds = handedMoney;
//        //            salesProceeds = ONE_DAY_PRICE;
//        //        }
//        // done hoshi 文法的に不要な戻り値は受け取らなくてもいいのでchangeは削除でOK by jflute (2026/10/29)
//        doBuyPassport(handedMoney, ONE_DAY_PRICE, 1, TicketType.FULL_DAY_PASS_TYPE);
//        Ticket ticket = new Ticket(1, TicketType.FULL_DAY_PASS_TYPE, ONE_DAY_PRICE);
//        return ticket;
//    }
    // TODO jflute 購入処理を一つにまとめるためにbuyPassportメソッドを用意しようと思いましたが、diBuyPassportをもっとうまく使えばいらないかも
    // TODO jflute そもそもTicketBoothクラスは好きなチケットの購入と会計、在庫管理が主なメソッドであるべきな気がする

//    public Ticket buyPassport(Integer handedMoney, TicketType ticketType){
//        TicketBuyResult ticketBuyResult = doBuyPassport(handedMoney, ticketType);
//        Ticket ticket = new Ticket(ticketType);
        // TODO jflute Ticketをnewするのか、TicketBuyResultをnewするのか迷いました、チケットの購入処理が今後変わる可能性を考えるとここでチケットを渡せなくなるかも、とか思い、TicketBuyResultを返すことにしました
        // 考えメモ：じゃあ、doByPassportでいいのではないか
//    }

//    public TicketBuyResult buyTwoDayPassport(int handedMoney) {
//        // done hoshi そろそろseaじゃなくてもOKです。業務的な名前を付けましょう by jflute (2026/10/16)
//        // 考えメモ：お釣りが帰ってくるのでchangeにしました
//        // done jflute お釣りが帰ってくることはメソッドの実装（戻り値）を見に行かないといけなかったのですが面倒な気がしました、確認はもっと楽にできるものですか？？
//        // #1on1: 一つは、JavaDocを書いておけば、IDE上でメソッド補完時に閲覧できる。 (2026/10/29)
//        // privateメソッドにJavaDoc書くか？はpublicに比べれば書かないことの方が多い。
//        // 同じクラスで目の前にコードがあるし、呼ぶ人と呼ばれる人が同じ可能性も高いし。
//        // 一方で、このdoBuyはクラスの重要人物、重要ロジックなので書いておいても良いかなと。
//        //
//        // 一方で一方で、TicketBuyResultが戻って来てたらたぶん気にせず呼べる。
//        // 戻り値の型に業務的な意味合いが含まれているから。(intは業務色がない)
//        // 例えば、Changeというクラスを作って表現するという方法もある。
//        TicketBuyResult result = doBuyPassport(handedMoney, TWO_DAY_PRICE, 2, TicketType.NIGHT_PASS_TYPE);
//        return result;
//    }

//    public TicketBuyResult buyFourDayPassport(int handedMoney) {
//        TicketBuyResult result = doBuyPassport(handedMoney, FOUR_DAY_PRICE, 4, TicketType.FULL_DAY_PASS_TYPE);
//        return result;
//    }
//
//    public TicketBuyResult buyNightOnlyTwoDayPassport(int handedMoney) {
//        TicketBuyResult result = doBuyPassport(handedMoney, NIGHT_ONLY_TWO_DAY_PRICE, 2, TicketType.NIGHT_PASS_TYPE);
//        return result;
//    }

    // #1on1: doBuyPassport()という名前Good, ぼくもよく使います (2026/10/01)
    // $命名のやり方とかを調べて...
    // doを付けて実処理感を出して、prefixも区別してpublicのbuyと紛れないように。
    // done hoshi せっかくなので、doBuyにもJavaDocを書いてみましょう by jflute (2026/10/29)
    // =====10/23=====
    // 考えメモ：チケット買ったらお釣りだけでなく結果全体が帰ってきてくるのが自然に感じたので戻り値をintからticketbuyresultにした
    // と思ったけど買うチケットの種類をこのメソッドに渡すのも責務が大きくなりすぎな気がして戻り値intに戻しました
    // #1on1: 今の状態だとdoBuyが役割大きいイメージはその通りだけど、それを軽減する策として... (2026/10/29)
    // doBuyをコントローラー的なメソッドにして、中の処理をもうちょい小分けにするやり方。
    // e.g.
    //  validatePurchable();
    //  reduceQuantity();
    //  calculateSalesProceeds();
    //  calculateChange();
    //  return createBuyResult();
    // こういうメソッドを、ファサードメソッド。ファサード(玄関)メソッド。
    // 銀行の受付の人をイメージ。受付の人の機能的には責務が多い気もするけど、
    // 実際は、受付の人が全部やっているわけじゃなく、コントロールしてるだけ。
    // done hoshi TicketBuyResult まで戻り値で戻してみましょう by jflute (2026/10/29)
    // そして、中の処理をネストのprivateメソッドで部品かしてみましょう。
    // (doBuyはファサードメソッドにする)
    // TODO jflute クリーンアーキテクチャを呼んでいたらファサード出てきて、依存関係の逆転みたいな話が出てきました、ファサードってどんなものでしょうか、
    //
    // #1on1: いいね、チケットの種別で具体値をe.g.で表現されているので直感的に理解しやすい (2026/11/10)
    // $久しぶりに見ると、typeがなんのことやら、ticketTypeにしても具体的に何が入るんだっけ？
    // e.g. で具体値を列挙しているところ。
    // ここでやりたいのは、「チケット種別の概念理解の促進」であって、
    // 「チケット種別の具体値の網羅をしてもらいたい」わけではない。
    // なので e.g. を使うことで、いくつ種別があるのか？他にもあるのか？はぼかしてる。
    // 他にも、「など」を付けたりもあり。
    //
    // #1on1: (NotNull) がありがたい (2026/11/10)
    // 言語によっては、文法でNotNullが表現されているものもあるので、そのときは要らないけど...
    // Javaとかnullが文法上ありえる言語であれば、こういう配慮がとてもありがたい。
    /**
     * パスポート購入の共通処理(ファサード)。
     * 購入可能かチェックし、在庫を一つ減らして、売上にチケット料金を加算する。
     * @param handedMoney パークゲストから手渡しされたお金(金額) (NotMinus)
     * @param ticketType チケットの種別 e.g. ONEDAY_FULL_PASS_TYPE, TWODAY_NIGHT_PASS_TYPE (NotNull)
     * @return お釣りと購入したチケットを持った購入結果 (NotNull)
     * @throws TicketShortMoneyException 手渡しされたお金が料金に足りなかったら
     * @throws TicketSoldOutException ブース内のチケットが売り切れだったら
     */
    public TicketBuyResult doBuyPassport(int handedMoney, TicketType ticketType) {
        validatePurchasable(handedMoney, ticketType);
        reduceQuantity(ticketType);
        calculateSalesProceeds(ticketType.getPrice());
        int change = calculateChange(handedMoney, ticketType.getPrice());
        // TODO jflute TicketBuyResultは購入ができた場合の購入結果だけをまとめるものとしているが適切でしょうか、お釣りの計算を含めるべきか、あるいは購入失敗の結果も含めるべきか
        Ticket ticket = new Ticket(ticketType);
        return createTicketBuyResult(change, ticket);
    }

    /**
     * 受け突った金額とチケットの在庫からチケットの販売が不可能な場合エラーを投げる
     * @param handedMoney 受け取る金額
     * @param ticketType 購入するチケット
     */
    private void validatePurchasable(int handedMoney, TicketType ticketType) {
        if (handedMoney < ticketType.getPrice()) {
            throw new TicketShortMoneyException("Short money: " + handedMoney);
        }
        if (getQuantity(ticketType) <= 0) {
            throw new TicketSoldOutException("Sold out");
        }
    }
    // TODO jflute 責務の分離？みたいな感じで他の情報を持たない方がいいと聞いたので、enumを引数にしていません、リファクタとかはしやすそうと思いましたが、他にどんな意味があるのでしょうか

    private void reduceQuantity(TicketType ticketType) {
        try {
            quantity.compute(ticketType, (k, q) -> q - 1);
        }catch(NullPointerException e){
            e.printStackTrace();
        }
        // TODO jflute nullPointerExeptionの可能性があると言われたので無理やり投げるようにしました、できればnullにならないようにしたいです
    }

    /**
     * インスタンス内の売り上げを合算する
     * @param price 今の売り上げ
     */
    private void calculateSalesProceeds(int price) {
        if (salesProceeds != null) { // second or more purchase
            salesProceeds += price;
        } else { // first purchase
            salesProceeds = price;
        }
    }

    /**
     * @param handedMoney 受け取ったお金
     * @param price チケットの値段
     * @return お釣りの値
     */
    private int calculateChange(int handedMoney, int price) {
        return handedMoney - price;
    }

    /**
     * 購入結果のインスタンスを作る
     * @param change お釣り
     * @param ticket チケット
     * @return ticketBuyResult
     */
    private TicketBuyResult createTicketBuyResult(int change, Ticket ticket) {
//        Ticket ticket = new Ticket(ticketType);
        // TODO jflute ここでticketをnewするのは違う気がしました、小さいメソッドなのに主役級のインスタンスができることに違和感
        TicketBuyResult ticketBuyResult = new TicketBuyResult(change, ticket);
        return ticketBuyResult;
    }

    public static class TicketSoldOutException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public TicketSoldOutException(String msg) {
            super(msg);
        }
    }

    public static class TicketShortMoneyException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public TicketShortMoneyException(String msg) {
            super(msg);
        }
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getQuantity(TicketType ticketType) {
        return quantity.get(ticketType);
    }

    public Integer getSalesProceeds() {
        return salesProceeds;
    }

    /**
     * チケットタイプごとに在庫を用意する
     * @return チケットタイプがキーの在庫マップ
     */
    private Map<TicketType, Integer> createQuantity(int initialQuantity) {
        Map<TicketType, Integer> map = new HashMap<>();
        for(TicketType type : TicketType.values()) {
            map.put(type, initialQuantity);
        }
        return map;
    }

//    public Integer getQuantity(TicketType ticketType) {
//
//    }
}
