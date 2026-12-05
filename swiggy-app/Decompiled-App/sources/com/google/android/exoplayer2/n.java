package com.google.android.exoplayer2;

import android.content.Context;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements com.google.common.base.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18057a;
    public final /* synthetic */ Context b;

    public /* synthetic */ n(Context context, int i2) {
        this.f18057a = i2;
        this.b = context;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        com.google.android.exoplayer2.upstream.q qVar;
        int i2 = this.f18057a;
        Context context = this.b;
        switch (i2) {
            case 0:
                return new k(context);
            case 1:
                return new com.google.android.exoplayer2.source.q(context, new com.google.android.exoplayer2.extractor.h());
            case 2:
                in.swiggy.android.commonsui.ui.fragment.e eVar = new in.swiggy.android.commonsui.ui.fragment.e(28);
                com.google.android.exoplayer2.trackselection.g gVar = com.google.android.exoplayer2.trackselection.g.O;
                return new com.google.android.exoplayer2.trackselection.n(new com.google.android.exoplayer2.trackselection.g(new com.google.android.exoplayer2.trackselection.h(context)), eVar);
            case 3:
                ImmutableList immutableList = com.google.android.exoplayer2.upstream.q.n;
                synchronized (com.google.android.exoplayer2.upstream.q.class) {
                    try {
                        if (com.google.android.exoplayer2.upstream.q.t == null) {
                            com.google.android.exoplayer2.upstream.q.t = new com.google.android.exoplayer2.upstream.p(context).a();
                        }
                        qVar = com.google.android.exoplayer2.upstream.q.t;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return qVar;
            default:
                return new com.google.android.exoplayer2.source.q(context, new com.google.android.exoplayer2.extractor.h());
        }
    }
}
