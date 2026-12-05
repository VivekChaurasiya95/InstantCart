package com.airbnb.lottie.animation.keyframe;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.b f14086a;
    public final com.airbnb.lottie.model.layer.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f14087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f14088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f14089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f14090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f14091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Matrix f14092h;

    public g(com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.layer.b bVar2, androidx.camera.core.imagecapture.k kVar) {
        this.b = bVar;
        this.f14086a = bVar2;
        e eVarC = ((com.airbnb.lottie.model.animatable.a) kVar.f1365c).c();
        this.f14087c = (f) eVarC;
        eVarC.a(this);
        bVar2.h(eVarC);
        h hVarC = ((com.airbnb.lottie.model.animatable.b) kVar.f1366d).c();
        this.f14088d = hVarC;
        hVarC.a(this);
        bVar2.h(hVarC);
        h hVarC2 = ((com.airbnb.lottie.model.animatable.b) kVar.f1367e).c();
        this.f14089e = hVarC2;
        hVarC2.a(this);
        bVar2.h(hVarC2);
        h hVarC3 = ((com.airbnb.lottie.model.animatable.b) kVar.b).c();
        this.f14090f = hVarC3;
        hVarC3.a(this);
        bVar2.h(hVarC3);
        h hVarC4 = ((com.airbnb.lottie.model.animatable.b) kVar.f1368f).c();
        this.f14091g = hVarC4;
        hVarC4.a(this);
        bVar2.h(hVarC4);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.b.a();
    }

    public final com.airbnb.lottie.utils.b b(Matrix matrix, int i2) {
        float fM = this.f14089e.m() * 0.017453292f;
        float fFloatValue = ((Float) this.f14090f.f()).floatValue();
        double d2 = fM;
        float fSin = ((float) Math.sin(d2)) * fFloatValue;
        float fCos = ((float) Math.cos(d2 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.f14091g.f()).floatValue();
        int iIntValue = ((Integer) this.f14087c.f()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.f14088d.f()).floatValue() * i2) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        com.airbnb.lottie.utils.b bVar = new com.airbnb.lottie.utils.b();
        bVar.f14535a = fFloatValue2 * 0.33f;
        bVar.b = fSin;
        bVar.f14536c = fCos;
        bVar.f14537d = iArgb;
        bVar.f14538e = null;
        bVar.c(matrix);
        if (this.f14092h == null) {
            this.f14092h = new Matrix();
        }
        this.f14086a.w.e().invert(this.f14092h);
        bVar.c(this.f14092h);
        return bVar;
    }

    public final void c(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        h hVar = this.f14088d;
        if (jVar == null) {
            hVar.k(null);
        } else {
            hVar.k(new com.airbnb.lottie.g(jVar, 1));
        }
    }
}
