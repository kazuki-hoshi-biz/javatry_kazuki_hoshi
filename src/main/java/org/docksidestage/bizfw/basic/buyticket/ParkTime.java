package org.docksidestage.bizfw.basic.buyticket;

import java.time.LocalTime;

/**
 * パーク特有の時間定義
 */
public enum ParkTime {
    OPEN(LocalTime.of(9, 0)),
    NIGHT_START(LocalTime.of(17, 0)),
    CLOSE(LocalTime.of(21, 0));

    private final LocalTime time;

    ParkTime(LocalTime time) {
        this.time = time;
    }

    public LocalTime getTime() {
        return time;
    }
}
// 考えメモ：時間の概念を定義しました
