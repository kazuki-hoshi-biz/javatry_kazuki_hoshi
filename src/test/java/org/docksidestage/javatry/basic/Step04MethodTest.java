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
package org.docksidestage.javatry.basic;

import org.docksidestage.unit.PlainTestCase;

/**
 * The test of method. <br>
 * Operate exercise as javadoc. If it's question style, write your answer before test execution. <br>
 * (javadocの通りにエクササイズを実施。質問形式の場合はテストを実行する前に考えて答えを書いてみましょう)
 * @author jflute
 * @author your_name_here
 */
public class Step04MethodTest extends PlainTestCase {

    // ===================================================================================
    //                                                                         Method Call
    //                                                                         ===========
    /**
     * What string is sea variable at the method end? <br>
     * (メソッド終了時の変数 sea の中身は？)
     */
    public void test_method_call_basic() {
        String sea = supplySomething();
        log(sea); // your answer? => over
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_method_call_many() {
        String sea = functionSomething("mystic"); // mysmysが入る
        consumeSomething(supplySomething()); // consumeSomethingが何も返さない、supplySomethingにもseaを渡してない、渡したとしてもimmutableだから再代入がない限りseaは変わらないはず
        runnableSomething(); // void, immutable
        log(sea); // your answer? => mysmys
    }

    private String functionSomething(String name) {
        String replaced = name.replace("tic", "mys");
        log("in function: {}", replaced);
        return replaced;
    }

    private String supplySomething() {
        String sea = "over";
        log("in supply: {}", sea);
        return sea;
    }

    private void consumeSomething(String sea) {
        log("in consume: {}", sea.replace("over", "mystic"));
    }

    private void runnableSomething() {
        String sea = "outofshadow";
        log("in runnable: {}", sea);
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_method_object() {
        St4MutableStage mutable/*6丁目6番地*/ = new St4MutableStage();
        int sea = 904;
        boolean land = false;
        // #1on1: mutable変数、newした瞬間はstageNameがnullだけど... (2026/09/11)
        // helloMutable()を呼び出したら、中でstageNameを書き換えられている。
        helloMutable(sea - 4, land, mutable/*6丁目6番地*/); // 900, false, mutable が入る、これmutableの中身いじれるの？？コピーしたオブジェクトの中身を操作してreturnしていないからmutableは影響を受けないと考えた
        // 復習：seaはそのまま904,landもそのまま, mutableはstageNameが変わってmysticになってる
        if (!land) { // sea = 901 でここにはいる
            // 復習：sea = 904
            sea = sea + mutable.getStageName().length(); // nullなはず、文字列扱いだった気がするから4
            // 復習：ながさは6
        }
        log(sea); // your answer? => 905
        // 復習：910
    }
    // done jflute 頭の中ごちゃってきた気がしてます。
    // #1on1: 1行ずつじっくり読み合わせ (2026/09/11)
    // $mutableのstageName変数はfinalが付いてないから書き換えられる？
    // yes, もしstageNameにfinalが付いていたら、setterメソッドがコンパイルエラー。
    // stageNameを書き換えようとしても、書き換えられないというエラーになる。

    // #1on1: 変数とインスタンスの関係性ふたたび (2026/09/11)
    // このくらいごちゃついてくると曖昧になりがちなので、トレーニング。

    // #1on1: 値を渡しているが、値が900だったり、住所だったり (2026/09/11)
    // (なのでインスタンス自体は動いてない)
    private int helloMutable(int sea, Boolean land, St4MutableStage piari/*6丁目6番地*/) {
        sea++;
        land = true;
        piari.setStageName("mystic");
        return sea;
    }

    private static class St4MutableStage {

        private String stageName;

        public String getStageName() {
            return stageName;
        }

        public void setStageName(String stageName) {
            this.stageName = stageName;
        }
    }

    // ===================================================================================
    //                                                                   Instance Variable
    //                                                                   =================
    private int inParkCount;
    private boolean hasAnnualPassport;

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_method_instanceVariable() {
        hasAnnualPassport = true;
        int sea = inParkCount;
        offAnnualPassport(hasAnnualPassport); // 何も起きないような、、グローバル変数だからこのメソッドで書き換えられる？
        for (int i = 0; i < 100; i++) { // 一行上で何も起きなければ hasAnnualPassport = true
            goToPark(); //inParkCoun = 100
        }
        ++sea; // 意味ない
        sea = inParkCount; // 100
        log(sea); // your answer? => 100
    }

    private void offAnnualPassport(boolean hasAnnualPassport) {
        // #1on1: 引数変数(ローカル変数)の値をただ書き換えているだけ (2026/09/11)
        // "何も起きないような" は合っています。
        this.hasAnnualPassport = false;
    }

    private void goToPark() {
        if (hasAnnualPassport) { // ここはずっとtrue
            ++inParkCount;
        }
    }

    // TODO jflute 次回以下をフォロー (2026/09/11)
    // ===================================================================================
    //                                                                           Challenge
    //                                                                           =========
    // write instance variables here
    /**
     * Make private methods as followings, and comment out caller program in test method:
     * <pre>
     * o replaceAwithB(): has one argument as String, returns argument replaced "A" with "B" as String 
     * o replaceCwithB(): has one argument as String, returns argument replaced "C" with "B" as String 
     * o quote(): has two arguments as String, returns first argument quoted by second argument (quotation) 
     * o isAvailableLogging(): no argument, returns private instance variable "availableLogging" initialized as true (also make it separately)  
     * o showSea(): has one argument as String argument, no return, show argument by log()
     * </pre>
     * (privateメソッドを以下のように定義して、テストメソッド内の呼び出しプログラムをコメントアウトしましょう):
     * <pre>
     * o replaceAwithB(): 一つのString引数、引数の "A" を "B" に置き換えたStringを戻す 
     * o replaceCwithB(): 一つのString引数、引数の "C" を "B" に置き換えたStringを戻す 
     * o quote(): 二つのString引数、第一引数を第二引数(引用符)で囲ったものを戻す 
     * o isAvailableLogging(): 引数なし、privateのインスタンス変数 "availableLogging" (初期値:true) を戻す (それも別途作る)  
     * o showSea(): 一つのString引数、戻り値なし、引数をlog()で表示する
     * </pre>
     */
    public void test_method_making() {
        //         use after making these methods
        String replaced = replaceCwithB(replaceAwithB("ABC"));
        String sea = quote(replaced, "'");
        if (isAvailableLogging()) {
            showSea(sea);
        }
    }

    // TODO jflute どこかの1on1で、よもやまでメソッド定義順のお話 (2026/10/01)
    // 追記: TicketBoothのprivateメソッドもGood。
    // #1on1: いいね、privateメソッドの定義位置(順序)が呼び出し順と一致していて直感的で把握しやすい (2026/12/03)
    // 文法的にはバラバラでも全然動く。制約はない。
    // でも何かしらのルールで統一的に配置付けたい、並べたい。
    // $整っていると見やすい、追加するとき似たもので近くに置く
    // そのケースは呼び出し順というよりも、まとまり意識で配置している
    // javatry自身もまとまり意識でメソッドが配置されている
    // 「まとまり意識 + 呼び出し順」のハイブリッド
    // LastaFluteのActionRequestProcessorの例
    //
    // なんにせよ、実業務でも今まで以上にメソッドの配置や定義位置(前後関係)を意識してみてください。
    // 既存の「コード体裁デザイン」を把握して意識して、それに追従してコード修正してみましょう。
    // エディター上の体裁、なんだかんだこれに頼ってぼくらコードを読んでる。
    //
    // 新しいメソッド、一番下に追加されやすい問題。なんで？
    // $特に何も考えずにやっているのか？
    // 1. コード体裁デザインという概念を持っていなければ、どこでもいいやになりがち。
    // 2. お邪魔します感
    // お邪魔します感は理解はできる。
    // ただ、会社で書くプログラムってところで言うと...
    // 責任は均等。既存コードに対する責任も厳密には均等。
    // 既存コード書いた人はもういないかもしれないし。
    // なので遠慮している場合ではない。
    // シェアハウスのキッチン。

    // write methods here
    private String replaceAwithB(String sea) {
        String str = sea.replace("A", "B");
        return str;
    }

    private String replaceCwithB(String sea) {
        String str = sea.replace("C", "B");
        return str;
    }

    // TODO hoshi 第二引数名だけは、第二引数(引用符)というように業務的な意味付けがされているので... by jflute (2026/10/01)
    // 第二引数名はその業務を示す言葉を変数名にしましょう。
    private String quote(String sea, String land) {
        String str = land + sea + land;
        return str;
    }

    private boolean availableLogging = true;

    private boolean isAvailableLogging() {
        return availableLogging;
    }

    private void showSea(String sea) {
        log(sea);
    }
}
