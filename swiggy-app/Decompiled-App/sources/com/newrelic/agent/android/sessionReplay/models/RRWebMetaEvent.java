package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebMetaEvent implements RRWebEvent {
    public RRWebMetaEventData data;
    public long timestamp;
    public int type = 4;

    public static class RRWebMetaEventData {
        public int height;
        public String href;
        public int width;

        public RRWebMetaEventData(String str, int i2, int i3) {
            this.href = str;
            this.width = i2;
            this.height = i3;
        }
    }

    public RRWebMetaEvent(RRWebMetaEventData rRWebMetaEventData, long j2) {
        this.data = rRWebMetaEventData;
        this.timestamp = j2;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.RRWebEvent
    public long getTimestamp() {
        return this.timestamp;
    }
}
