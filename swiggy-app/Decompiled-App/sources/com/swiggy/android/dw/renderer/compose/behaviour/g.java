package com.swiggy.android.dw.renderer.compose.behaviour;

import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.c0;
import com.facebook.internal.x;
import com.swiggy.android.dw.renderer.compose.m;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25490a = 1;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f25491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25493e;

    public /* synthetic */ g(float f2, boolean z, y2 y2Var, y2 y2Var2) {
        this.b = f2;
        this.f25491c = z;
        this.f25492d = y2Var;
        this.f25493e = y2Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f25490a;
        Object obj2 = this.f25493e;
        Object obj3 = this.f25492d;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                ((Function1) obj3).invoke(new m((List) obj2, u.a(c0Var.e0(0L), (((long) Float.floatToRawIntBits((int) (c0Var.g() & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (c0Var.g() >> 32))) << 32)), x.O(c0Var).G(c0Var, true), this.f25491c, this.b));
                break;
            default:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.F((1.0f - ((Number) ((y2) obj3).getValue()).floatValue()) * (-this.b));
                float fFloatValue = 1.0f - ((Number) ((y2) obj2).getValue()).floatValue();
                w0Var.b(this.f25491c ? fFloatValue : 0.0f);
                float f2 = (fFloatValue * 0.75f) + 0.25f;
                w0Var.o(f2);
                w0Var.t(f2);
                w0Var.D(com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(Function1 function1, List list, boolean z, float f2) {
        this.f25492d = function1;
        this.f25493e = list;
        this.f25491c = z;
        this.b = f2;
    }
}
