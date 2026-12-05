package com.swiggy.android.dw.renderer.compose;

import androidx.compose.runtime.q2;
import androidx.compose.runtime.y2;
import in.swiggy.android.compose.screen.host.d8;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25495a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f25497d;

    public /* synthetic */ d(float f2, q2 q2Var, y2 y2Var) {
        this.f25495a = 2;
        this.f25497d = f2;
        this.b = q2Var;
        this.f25496c = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f25495a;
        Object obj = this.f25496c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.geometry.c cVar = androidx.compose.ui.geometry.c.f6992e;
                ((Function1) obj2).invoke(new m((List) obj, cVar, cVar, false, this.f25497d));
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.geometry.c cVar2 = androidx.compose.ui.geometry.c.f6992e;
                ((Function1) obj2).invoke(new m((List) obj, cVar2, cVar2, false, this.f25497d));
                return Unit.f87273a;
            default:
                q2 q2Var = (q2) obj2;
                y2 y2Var = (y2) obj;
                float f2 = this.f25497d;
                float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fC = r.c(q2Var.i() / f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                } else if (((d8) y2Var.getValue()).b) {
                    fC = 1.0f;
                }
                return Float.valueOf(fC);
        }
    }

    public /* synthetic */ d(Function1 function1, List list, float f2, int i2) {
        this.f25495a = i2;
        this.b = function1;
        this.f25496c = list;
        this.f25497d = f2;
    }
}
