package com.airbnb.lottie.animation.keyframe;

import android.text.TextUtils;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.titleBar.state.TextAlignment;
import in.swiggy.android.dls.titleBar.state.s;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f14077a;
    public final Object b;

    public d(List list) {
        this.f14077a = -1.0f;
        this.b = (com.airbnb.lottie.value.a) list.get(0);
    }

    public static in.swiggy.android.dls.titleBar.state.r a(in.swiggy.android.dls.titleBar.state.r rVar, float f2) {
        if (rVar == null) {
            return null;
        }
        float fC = kotlin.ranges.r.c(kotlin.ranges.r.c(rVar.f45316g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        String str = rVar.f45311a;
        s sVar = rVar.b;
        TextColor textColor = rVar.f45312c;
        int i2 = rVar.f45313d;
        TextUtils.TruncateAt truncateAt = rVar.f45314e;
        boolean z = rVar.f45315f;
        in.swiggy.android.dls.titleBar.state.j jVar = rVar.f45317h;
        TextAlignment textAlignment = rVar.f45318i;
        str.getClass();
        sVar.getClass();
        textColor.getClass();
        truncateAt.getClass();
        textAlignment.getClass();
        return new in.swiggy.android.dls.titleBar.state.r(str, sVar, textColor, i2, truncateAt, z, fC, jVar, textAlignment);
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean b(float f2) {
        if (this.f14077a == f2) {
            return true;
        }
        this.f14077a = f2;
        return false;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public com.airbnb.lottie.value.a d() {
        return (com.airbnb.lottie.value.a) this.b;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean f(float f2) {
        return !((com.airbnb.lottie.value.a) this.b).c();
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public float h() {
        return ((com.airbnb.lottie.value.a) this.b).b();
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean isEmpty() {
        return false;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public float m() {
        return ((com.airbnb.lottie.value.a) this.b).a();
    }

    public d() {
        this.b = new androidx.interpolator.view.animation.b();
    }
}
