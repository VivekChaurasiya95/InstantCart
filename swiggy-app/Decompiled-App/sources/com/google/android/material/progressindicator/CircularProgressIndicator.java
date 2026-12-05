package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes4.dex */
public final class CircularProgressIndicator extends d {
    public static final int n = com.google.android.material.k.Widget_MaterialComponents_CircularProgressIndicator;

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Context context2 = getContext();
        h hVar = this.f22208a;
        e eVar = new e(hVar);
        g gVar = new g(hVar);
        n nVar = new n(context2, hVar);
        nVar.f22258l = eVar;
        eVar.b = nVar;
        nVar.f22259m = gVar;
        gVar.f22226a = nVar;
        setIndeterminateDrawable(nVar);
        setProgressDrawable(new j(getContext(), hVar, new e(hVar)));
    }

    public int getIndicatorDirection() {
        return this.f22208a.f22243i;
    }

    public int getIndicatorInset() {
        return this.f22208a.f22242h;
    }

    public int getIndicatorSize() {
        return this.f22208a.f22241g;
    }

    public void setIndicatorDirection(int i2) {
        this.f22208a.f22243i = i2;
        invalidate();
    }

    public void setIndicatorInset(int i2) {
        h hVar = this.f22208a;
        if (hVar.f22242h != i2) {
            hVar.f22242h = i2;
            invalidate();
        }
    }

    public void setIndicatorSize(int i2) {
        int iMax = Math.max(i2, getTrackThickness() * 2);
        h hVar = this.f22208a;
        if (hVar.f22241g != iMax) {
            hVar.f22241g = iMax;
            hVar.getClass();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.d
    public void setTrackThickness(int i2) {
        super.setTrackThickness(i2);
        this.f22208a.getClass();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }
}
