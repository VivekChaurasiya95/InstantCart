package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.google.android.play.core.splitinstall.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22798a;
    public final com.google.android.play.core.splitcompat.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f22799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f22800d;

    public d(Context context, ThreadPoolExecutor threadPoolExecutor, e eVar, com.google.android.play.core.splitcompat.c cVar) {
        this.f22798a = context;
        this.b = cVar;
        this.f22799c = eVar;
        this.f22800d = threadPoolExecutor;
    }
}
