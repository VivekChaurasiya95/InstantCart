package com.google.android.exoplayer2.audio;

import android.view.View;
import androidx.camera.camera2.internal.f2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.s1;
import com.phonepe.intent.sdk.bridges.PermissionsHandler;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17010a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17013e;

    public /* synthetic */ l(View view, long j2, long j3, int i2) {
        this.f17010a = 2;
        this.f17013e = view;
        this.f17011c = j2;
        this.f17012d = j3;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17010a;
        Object obj = this.f17013e;
        switch (i2) {
            case 0:
                com.google.android.exoplayer2.b0 b0Var = (com.google.android.exoplayer2.b0) ((in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj).f69783c;
                int i3 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar = b0Var.f17084a.r;
                final com.google.android.exoplayer2.analytics.a aVarG = vVar.g();
                final int i4 = 0;
                final int i5 = this.b;
                final long j2 = this.f17011c;
                final long j3 = this.f17012d;
                vVar.i(aVarG, PermissionsHandler.JS_PERMISSIONS, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.g
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj2) {
                        switch (i4) {
                            case 0:
                                ((c) obj2).onAudioUnderrun(aVarG, i5, j2, j3);
                                break;
                            default:
                                ((c) obj2).onBandwidthEstimate(aVarG, i5, j2, j3);
                                break;
                        }
                    }
                });
                break;
            case 1:
                com.google.android.exoplayer2.analytics.v vVar2 = ((com.google.android.exoplayer2.upstream.c) obj).b;
                f2 f2Var = vVar2.f16920d;
                final com.google.android.exoplayer2.analytics.a aVarE = vVar2.e(((ImmutableList) f2Var.b).isEmpty() ? null : (com.google.android.exoplayer2.source.h0) s1.d((ImmutableList) f2Var.b));
                final int i6 = 1;
                final int i7 = this.b;
                final long j4 = this.f17011c;
                final long j5 = this.f17012d;
                vVar2.i(aVarE, 1006, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.g
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj2) {
                        switch (i6) {
                            case 0:
                                ((c) obj2).onAudioUnderrun(aVarE, i7, j4, j5);
                                break;
                            default:
                                ((c) obj2).onBandwidthEstimate(aVarE, i7, j4, j5);
                                break;
                        }
                    }
                });
                break;
            default:
                int i8 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
                in.swiggy.android.mxn.bindingadapters.w.D((View) obj, this.f17011c, this.f17012d, this.b + 1);
                break;
        }
    }

    public /* synthetic */ l(Object obj, int i2, long j2, long j3, int i3) {
        this.f17010a = i3;
        this.f17013e = obj;
        this.b = i2;
        this.f17011c = j2;
        this.f17012d = j3;
    }
}
