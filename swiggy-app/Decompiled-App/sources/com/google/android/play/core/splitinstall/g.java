package com.google.android.play.core.splitinstall;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.play.core.splitinstall.internal.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22782a;
    public final com.google.android.exoplayer2.text.pgs.c b;

    public /* synthetic */ g(com.google.android.exoplayer2.text.pgs.c cVar, int i2) {
        this.f22782a = i2;
        this.b = cVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public final Object mo238zza() {
        int i2 = this.f22782a;
        com.google.android.exoplayer2.text.pgs.c cVar = this.b;
        switch (i2) {
            case 0:
                Context context = ((com.amazon.android.apay.commonlibrary.browsinglib.browsing.c) cVar.b).f14618a;
                return new f(context, context.getPackageName());
            default:
                return new n(((com.amazon.android.apay.commonlibrary.browsinglib.browsing.c) cVar.b).f14618a);
        }
    }
}
