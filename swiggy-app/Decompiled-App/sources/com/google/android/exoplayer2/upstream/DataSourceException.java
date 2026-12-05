package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class DataSourceException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19484a;

    public DataSourceException(int i2) {
        this.f19484a = i2;
    }

    public DataSourceException(int i2, Exception exc) {
        super(exc);
        this.f19484a = i2;
    }

    public DataSourceException(String str, int i2) {
        super(str);
        this.f19484a = i2;
    }

    public DataSourceException(String str, Exception exc, int i2) {
        super(str, exc);
        this.f19484a = i2;
    }
}
