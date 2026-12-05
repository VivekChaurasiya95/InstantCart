package com.google.android.exoplayer2;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ParserException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16842a;
    public final int b;

    public ParserException(String str, Throwable th, boolean z, int i2) {
        super(str, th);
        this.f16842a = z;
        this.b = i2;
    }

    public static ParserException a(String str, Exception exc) {
        return new ParserException(str, exc, true, 1);
    }

    public static ParserException b(String str, Exception exc) {
        return new ParserException(str, exc, true, 4);
    }

    public static ParserException c(String str) {
        return new ParserException(str, null, false, 1);
    }
}
