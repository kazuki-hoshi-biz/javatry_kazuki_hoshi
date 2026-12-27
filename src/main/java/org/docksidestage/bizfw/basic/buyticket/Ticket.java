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

import java.time.LocalTime;

// #1on1: $publicにするかprivateにするか迷った。呼ばれてるからpublicにしたけど (2026/10/01)
// ボトムアップで作ったクラスなので、「呼ばれてるからpublicにした」は正しいのでGood。
// done hoshi Ticket.javaに上書きでいいんじゃないかと by jflute (2026/10/01)

/**
 * チケットのエンティティを作るクラス
 * 入園
 * 入園可能かどうか
 */
public class Ticket {
    // DONE hoshi インスタンス変数、immutableにできるならimmutableにしちゃいましょう by jflute (2026/10/01)
    // つまり、finalをつける。(コンストラクターで受け取った固定値はfinalで保持しておきたい)
    // hoshi daysはfinalつけれそう
    // DONE hoshi final private でも private final でも動くんですけど、private final が多いので合わせてみて by jflute (2026/10/16)
    // DONE hoshi dayだとカレンダー的な日(3月20日の20)という感じで、日数感がない。daysにすると良い by jflute (2026/10/16)
    // あと、ここだと、他にも残りの日数(回数)みたいな概念もあるので、daysだけではなく、
    // e.g. maxDays, ticketDays とか何かしらニュアンスがあるともうちょい良い。
    // DONE hoshi countも「残り日数」というニュアンスがあると良い。 by jflute (2026/10/16)
    // 入った回数なのか、残りの回数なのか、勘違いしやすいので、明確に。
    // e.g. remainingDays, enterableDays
    // DONE hoshi isIn, 本来はこれでもいいだろうけど、isが汎用利用されすぎてて、現在感がちょい薄い by jflute (2026/10/16)
    // なので、もうちょい明確に、e.g. isInNow, isInCurrently とか「今の状態」を明示すると良いかも。
    // done jflute 久しぶりに見るとチケットタイプに何が入るか忘れてしまいます、型指定用のファイルみたいなのってこういうときに役立つのかなと思ったのですがどういうときに使うのでしょうか
    // TicketBuyResultを直すときにTicketインスタンスを作る必要があり、コンストラクタなんだっけ？で確認しに来たときに思いました
    //
    // #1on1: JavaDocはJavaDocで役に立つとして、一方で確かにキリがないので、型指定用のファイルのアイディアはGood (2026/11/10)
    // 型指定用のファイルとは？
    // $TypeScriptとかの types.ts
    // 同じようにJavaでも、定義どこだっけ？問題に関しては、
    // 例えば、TicketType.javaとか作って、そこに定義していれば見つけやすくはなる。
    // ただ、ここまではまだ半分。
    //
    // もういっこ、String ticketType だと、なんでも指定できちゃう。
    // 呼び出す側がいくらでも間違いを生むことできる。
    // TicketTypeを専用データ型にすることで、そこに入れられる値を限定することができる。
    // Javaだと、あまり型指定用のファイルって作っていくつもの定義を押し込めるのではなく、
    // それぞれ独立したファイルにして作ることの方が一般的に。
    // ここだと、それこそ TicketType.java を作って...
    // 値を列挙して、指定できる値を限定できる方法で実装する。
    // こういった「区分値」を定義する時は、このやり方を使うと良い。
    // (区分値とは？MEMBER_STATUS_CODEの例)
    // 今回のチケット種別も、(複数の)チケットを区分けする区分値を言える。
    //
    // DONE hoshi ticketTypeをString型ではなく、区分値の表現に合う型にしてみましょう。 by jflute (2026/11/10)
    // つまり、デタラメな値を指定されたときにコンパイルエラーで検知できる状態に。

    // DONE hoshi days と remainingDays が並んでて、daysとは？になっちゃう by jflute (2026/11/10)
    // 変数名の工夫をお願いします。
    // done jflute daysを意味の通るinitialDaysにしました、変えるの大変だった、javaコーディングテクニックとか知りたいです
    // #1on1: IDEでrenameのコマンドが用意されているので、ぜひそれを使ってみてください (2026/12/18)
    // IntelliJだと、shift+shiftで rena... (rename) で検索すると「名前の変更」が出てくる。
    // なので、変数名やメソッド名の変更作業自体は簡単にできる。
    // publicだったら互換性とかを気にしないとだけど、privateなものだったら気軽に直せる。

    ;

    // done jflute enumはどこに書くのがいいんでしょう、TicketBoothでの識別子定義と役割重複を感じます、二重定義感？
    // done jflute 将来どこからでも使う可能性のある型定義な気がする、実際TiketBoothの引数に渡している
    // #1on1: TicketType自体はわりと汎用的な役割のオブジェクトになると思うので... (2026/12/18)
    // 一般的には独立したファイルに書く、というのが多い。
    // コードの量の大小と、業務的な存在感の大小は別の話になるので、
    // 数行のクラスであっても、業務的な存在感の大きいものは独立ファイルにしてOK。
    // というか、現場だとデフォルト独立ファイルで、よほど1クラス内で閉じるとか...
    // 存在感が小さく一時的に使われるだけ活躍スコープの狭いものとかで、
    // インナークラスで表現することはあるかもだけど...
    // それでもインナークラスは避けてる現場の方が多い印象。
    // (やはり見えづらくなっちゃうし、Ticket.TicketTypeって書き方になるのを避けたいというのもある)
    //
    // #1on1: 一方で、TicketBooth側のStringの定義、そのとおり役割重複です。 (2026/12/18)
    // なので、片方は不要。Stringの定義がなくて良いです。enumに置き換えましょう。
    //
    // TODO DONE hoshi なので、TicketType enum を独立ファイルで定義してみましょう by jflute (2026/12/18)
    // TODO DONE hoshi なのでなので、TicketBooth側のStringの定義をenumのTicketTypeに置き換えましょう by jflute (2026/12/18)
    //private final int initialDays;
    public final TicketType ticketType;
    // TODO jflute チケットインスタンスになってから本当非必要な情報はticketTypeではなく、「使用できる条件」のように感じました、enumのTicketType段階でその情報を持ってていいと思いました、エンティティで持たなくていい情報だし、enumではチケットの種類（バケパ）が増えたときにそこを見ればいいとしておけばいいようにしたいと思いました
    private int remainingDays;
    private final int price;

    public Ticket(TicketType ticketType) {
        //this.initialDays = ticketType.getInitialDays();
        // javatry思い出
        //this.isInNow = false;
        this.ticketType = ticketType;
        this.remainingDays = ticketType.getInitialDays();
        this.price = ticketType.getPrice();
    }

    /**
     * 入場処理
     * 入場可能かのチェックをし、入園できたら残り日数を減らす
     * 引数がなければAM10:00の入園とする
     * 引数があればその時間の入園とする
     */
    public void doInPark(){
//        doInPark(LocalTime.now());
        // 考えメモ：本当は現在時刻だけど、テスト用に、指定がなければ朝の時間に入るようにする
        doInPark(LocalTime.of(10, 0));
    }

    public void doInPark(LocalTime entryTime) {
        // DONE hoshi if (remainingDays >= 1) から isInNow = true; までのくだりが... by jflute (2026/10/16)
        // done jflute そのままメソッドにしたらメソッド内でデクリメントしてもdoInParkで扱うインスタンス変数はいじれないことがわかりました、戻り値にデクリメントした値を指定してやりましたが定石みたいなものはありますか？？
        // fullDayとnight で全く同じなので(意味も同じ)、どうにか統一したい。
        // #1on1: remainingDays はインスタンス変数、つまり、メソッド間共有変数なので... (2026/10/29)
        // remainingDays どっちもそのまま使うことができる。
        // done hoshi そう言う風に修正してみましょう。 by jflute (2026/10/29)
        // TODO DONE hoshi FULLじゃなかったらNIGHTって実装になっているけど... by jflute (2026/11/10)
        // ちょっと伝わりづらいし、PASS_TYPEが増えたりしたらちょっと怖い。
        // NIGHTパスで、かつ、現在時間がnightじゃなかったら、OUTっていう実装で、
        // それ以外は普通に大丈夫(decrement)、って実装にするほうが直感的かなと。
        //        if (ticketType == TicketType.FULL_DAY_PASS_TYPE) {
        //            decrementRemainingDays();
        //        } else {
        //            if (time.equals("night")) {
        //                decrementRemainingDays();
        //            } else
        //                throw new RuntimeException("現在の時刻では使用できません。17時以降に再度お越しください");
        //        }
        if(!ticketType.getCanEnterTime(LocalTime.now())) {
            throw new TicketCannotEnterException("現在の時刻では使用できません。17時以降に再度お越しください");
        }
        if(checkRemainingDays())
            decrementRemainingDays();
        // TODO jflute 例外の親クラスを作って、その中でエラー分のだしわけをした方が、doInParkが入場に関する情報を持たず、入場処理としてのメソッドになれると思いした。デメリットはコードが増えること？？
    }
    // TODO jflute このメソッドはチケットの代表的な処理なので一番上にしました

    // #1on1: isAlreadyInとisInNowは概念的に同じものだろうか？ (2026/10/16)
    // isAlreadyInは、既存から存在していて、特に説明もないので...いやあった。
    // true means this ticket is unavailable
    // ということなので、現在入っているかどうか？のisInNowとはちょっとニュアンス違う。
    // DONE hoshi 「すでに入り終わったかどうか(使い切ったかどうか)」のニュアンスで実装 by jflute (2026/10/16)
    // done jflute isAlreadyInを修正したら、フィールド定義で使われていないことがわかりました。isInNowが不要だと思ったので削除してしまおうかと思いましたが本当に不要か心配でした。
    // 消してみるとdoOutParkを使うところで問題起きましたが、doInParkのみで残り日数を管理すればdoOutParkも不要と判断しました。
    // #1on1: doOutPark()があったら現在の状態を管理する必要があるのでisInNowが必要だったけど... (2026/10/29)
    // doOutPark()自体がなくて良いと言うところであれば、isInNowも要らないかと。
    // (isAlreadyInを実現するのに、isInNowは不要でもあるので)
//    public boolean isAlreadyIn() {
//        if (remainingDays == 0) {
//            return true;
//        } else if (remainingDays > 0) {
//            return false;
//        } else { // マイナスの場合
//            // #1on1: 念のための例外を入れておくことは悪くないが... (2026/12/18)
//            // $returnが足りてなくてコンパイルエラーになって入れたというところ。
//            // 確かに、本当に想定外のバグがあったときのデバッグのしやすさのために例外にすることはあるが...
//            // このbooleanの判定のレベルのメソッドであれば、単純にfalseを戻すだけでも悪くはない。
//            // なので、ここは return false; というのも全然アリ。(想定外を気にしていたらキリがないので)
//            // (隕石が降ってくることを常に意識できるか？)
//            // (現場のコードで通じるところがあったのでそこも深堀り)
//            //
//            // 一方で、boolean戻しで統一するなら、trueになる箇所が一箇所だけなので、
//            // e.g. return remainingDays == 0;
//            // ↑これでOKということになる。
//            throw new RuntimeException("使用回数で不備があります");
//        }
//    }

    /**
     * 残り日数がまだあるかチェックする
     * @return boolean
     */
    public boolean checkRemainingDays(){
        return !(remainingDays == 0);
    }


    // done jflute 続きのレビュー予定 (2026/10/29)

    // TODO DONE hoshi 引数のtimeは何を入れるの？が不明確。 by jflute (2026/11/10)
    // せめてJavaDocでtimeはこうですよって指定したいところ。
    // かつ、列挙できるものであれば、TicketTypeと同じように区分値として何かしら工夫ができるはず。
    //
    // TODO DONE hoshi 修行++: 引数のtimeは、現在日時由来の値なので... by jflute (2026/11/10)
    // 利用する側が本来意識しなくても解決(導出)できるもの。
    // なので、doInPark()の中でtimeを導き出して引数はない方が自然かなと。
    // done jflute 時間を取得するメソッドを用意したいと考えました、が、下に続く、、
    // done jflute enumはコンストラクタを定義できると、TicketTypeの実装を調べている時に知りました、うまく使えばTimeSlot(DAYTIME, NIGHTTIME, ClOSEDTIME)の定義ができそう？
    // #1on1: そのとおり、よく調べた。なのでやってみると良い (2026/12/18)
    // TODO hoshi ぜひ、enumをフル活用してみてください (enumはもっと便利) by jflute (2026/12/18)
    // $enumとクラスの違いは？クラスっぽいじゃん
    // TODO jflute 次回1on1にて、enumとクラスの違いというか、enumとは？ (2026/12/18)

    // #1on1: 現場用語のはなしもした。Ajaxは一般用語 (2026/12/18)

    private void decrementRemainingDays() {
        if (remainingDays >= 1)
            remainingDays--;
        else
            throw new RuntimeException("すでに使用されています");
    }

    //    public void doOutPark() {
    //        isInNow = false;
    //    }

    // DONE hoshi シンプルなgetterは、わりとクラスの一番下に定義することが多いので移動を by jflute (2026/10/16)
    // というのは、あまり業務理解で重要なコードじゃない (動作的には大切だけど)
    // (それよりも、doInPark()とか業務的なメソッドが大事なので、それらは上に)
    public int getInitialDays() {
        return ticketType.getInitialDays();
    }

    public int getDisplayPrice() {
        // DONE hoshi 表示料金は、TicketBoothが持ってるのでもらっちゃった方が世話ない by jflute (2026/10/16)
        // もともとわかってたはずなので、またここで戻し判定してるみたいな感じになってる。
        // (同じ値段もちゃんと戻るだろうか？というのが不安になる)
        return price;
    }
}

// 元の
//public class Ticket {
//
//    // ===================================================================================
//    //                                                                           Attribute
//    //                                                                           =========
//    private final int displayPrice; // written on ticket, park guest can watch this
//    private boolean alreadyIn; // true means this ticket is unavailable
//
//    // ===================================================================================
//    //                                                                         Constructor
//    //                                                                         ===========
//    public Ticket(int displayPrice) {
//        this.displayPrice = displayPrice;
//    }
//
//    // ===================================================================================
//    //                                                                             In Park
//    //                                                                             =======
//    public void doInPark() {
//        if (alreadyIn) {
//            throw new IllegalStateException("Already in park by this ticket: displayedPrice=" + displayPrice);
//        }
//        alreadyIn = true;
//    }
//
//    // ===================================================================================
//    //                                                                            Accessor
//    //                                                                            ========
//    public int getDisplayPrice() {
//        return displayPrice;
//    }
//
//    public boolean isAlreadyIn() {
//        return alreadyIn;
//    }
//}
