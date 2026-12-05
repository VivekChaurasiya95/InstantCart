package com.newrelic.agent.android.sessionReplay.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebTouchMoveData implements RRWebTouchData {
    public ArrayList<Position> positions;
    public int source;

    public static class Position {
        public int id;
        public long timeOffset;
        public float x;
        public float y;

        public Position(int i2, float f2, float f3, long j2) {
            this.id = i2;
            this.x = f2;
            this.y = f3;
            this.timeOffset = j2;
        }
    }

    public RRWebTouchMoveData(int i2, ArrayList<Position> arrayList) {
        this.source = 1;
        new ArrayList();
        this.source = i2;
        this.positions = arrayList;
    }
}
