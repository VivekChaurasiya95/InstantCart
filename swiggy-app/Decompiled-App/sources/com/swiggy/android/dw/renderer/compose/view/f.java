package com.swiggy.android.dw.renderer.compose.view;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25610a;
    public final /* synthetic */ androidx.compose.ui.graphics.drawscope.d b;

    public /* synthetic */ f(androidx.compose.ui.graphics.drawscope.d dVar, int i2) {
        this.f25610a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fV0;
        int i2 = this.f25610a;
        androidx.compose.ui.graphics.drawscope.d dVar = this.b;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i2) {
            case 0:
                fV0 = dVar.v0(fFloatValue);
                break;
            default:
                fV0 = dVar.v0(fFloatValue);
                break;
        }
        return Float.valueOf(fV0);
    }
}
