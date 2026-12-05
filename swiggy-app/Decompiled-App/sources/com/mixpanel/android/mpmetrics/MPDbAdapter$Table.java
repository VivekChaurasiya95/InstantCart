package com.mixpanel.android.mpmetrics;

/* JADX INFO: loaded from: classes4.dex */
public enum MPDbAdapter$Table {
    EVENTS("events"),
    PEOPLE("people"),
    ANONYMOUS_PEOPLE("anonymous_people"),
    GROUPS("groups");

    private final String mTableName;

    MPDbAdapter$Table(String str) {
        this.mTableName = str;
    }

    public String getName() {
        return this.mTableName;
    }
}
