package com.swiggy.android.dw.renderer.view.utils;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25824a;
    public final g b;

    public d(com.swiggy.android.dw.renderer.view.h hVar, g gVar) {
        hVar.getClass();
        this.f25824a = hVar;
        this.b = gVar;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        charSequence.getClass();
        fontMetricsInt.getClass();
        if (fontMetricsInt.descent - fontMetricsInt.ascent <= 0) {
            return;
        }
        g gVar = this.b;
        Float f2 = gVar.f25828a;
        com.swiggy.android.dw.renderer.view.h hVar = this.f25824a;
        if (f2 != null) {
            fontMetricsInt.ascent += (int) (hVar.c() * f2.floatValue());
        }
        Float f3 = gVar.b;
        if (f3 != null) {
            fontMetricsInt.descent += (int) (hVar.c() * f3.floatValue());
        }
    }
}
