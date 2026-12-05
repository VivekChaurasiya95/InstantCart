package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import com.google.android.exoplayer2.m1;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.properties.v6;
import com.swiggy.android.dw.schema.properties.w6;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.y6;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f25602a;
    public final /* synthetic */ com.google.android.exoplayer2.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f25603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f25604d;

    public a0(o oVar, com.google.android.exoplayer2.r rVar, d0 d0Var, g1 g1Var) {
        this.f25602a = oVar;
        this.b = rVar;
        this.f25603c = d0Var;
        this.f25604d = g1Var;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        o oVar = this.f25602a;
        if (i2 == 2) {
            ((w2) oVar.f25646e).setValue(Boolean.TRUE);
            return;
        }
        com.google.android.exoplayer2.r rVar = this.b;
        if (i2 == 3) {
            h1 h1Var = oVar.f25646e;
            h1 h1Var2 = oVar.f25648g;
            ((w2) h1Var).setValue(Boolean.FALSE);
            oVar.f25645d.j(rVar.getDuration());
            if (((Boolean) ((w2) h1Var2).getValue()).booleanValue()) {
                return;
            }
            ((w2) h1Var2).setValue(Boolean.TRUE);
            kotlinx.coroutines.n.w(this.f25603c, null, null, new VideoView_androidKt$VideoPlayer$8$1$listener$1$onPlaybackStateChanged$1(oVar, null), 3);
            return;
        }
        if (i2 != 4) {
            return;
        }
        y6 y6Var = this.f25604d.f26030g;
        if (y6Var instanceof w6) {
            oVar.a(0L);
            rVar.seekTo(0L);
            rVar.v(true);
            oVar.b(true);
            return;
        }
        if (!(y6Var instanceof v6)) {
            if (!(y6Var instanceof x6)) {
                androidx.work.impl.model.p.j();
                return;
            }
            oVar.b(false);
            oVar.a(0L);
            rVar.seekTo(0L);
            rVar.v(false);
            return;
        }
        h1 h1Var3 = oVar.f25647f;
        h1 h1Var4 = oVar.f25647f;
        ((w2) h1Var4).setValue(Integer.valueOf(((Number) ((w2) h1Var3).getValue()).intValue() + 1));
        if (((Number) ((w2) h1Var4).getValue()).intValue() < ((v6) y6Var).b) {
            oVar.a(0L);
            rVar.seekTo(0L);
            rVar.v(true);
            oVar.b(true);
            return;
        }
        oVar.b(false);
        oVar.a(0L);
        rVar.seekTo(0L);
        rVar.v(false);
    }
}
