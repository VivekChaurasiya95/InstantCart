package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f19753a = new t();

    public final v a(Looper looper, Handler.Callback callback) {
        return new v(new Handler(looper, callback));
    }
}
