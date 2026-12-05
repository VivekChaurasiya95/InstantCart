package androidx.compose.foundation.text;

import androidx.compose.material.m3;
import androidx.compose.material.p3;
import androidx.compose.material.v3;
import in.swiggy.android.composer.common.DottedDividerShape;
import in.swiggy.dls.common_component_kit.model.CreativePositionInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4566a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4568d;

    public /* synthetic */ b(long j2, CreativePositionInfo creativePositionInfo, androidx.compose.ui.q qVar, int i2) {
        this.f4566a = 6;
        this.b = j2;
        this.f4567c = creativePositionInfo;
        this.f4568d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f4566a;
        long j2 = this.b;
        Object obj3 = this.f4568d;
        Object obj4 = this.f4567c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                d.a((androidx.compose.foundation.text.selection.l) obj4, (androidx.compose.ui.q) obj3, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                p3 p3Var = (p3) obj4;
                String str = (String) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = 0;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.material.j0 j0VarC = androidx.compose.material.t.c(j2, i0Var, 5);
                    boolean zI = i0Var.i(p3Var);
                    Object objU = i0Var.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new m3(p3Var, 1);
                        i0Var.t0(objU);
                    }
                    androidx.compose.material.l.i((Function0) objU, null, j0VarC, androidx.compose.runtime.internal.g.d(-929149933, new v3(str, i3), i0Var), i0Var, 805306368, 382);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                androidx.compose.material.pullrefresh.d.a((androidx.compose.material.pullrefresh.g) obj4, this.b, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
            case 3:
                androidx.compose.ui.input.pointer.v vVar = (androidx.compose.ui.input.pointer.v) obj4;
                Function1 function1 = (Function1) obj3;
                androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) obj;
                ((Float) obj2).floatValue();
                qVar.getClass();
                qVar.a();
                if (j2 > 0) {
                    function1.invoke(Long.valueOf((long) (kotlin.ranges.r.c(Float.intBitsToFloat((int) (qVar.f7555c >> 32)) / ((int) (((androidx.compose.ui.input.pointer.i0) vVar).x >> 32)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * j2)));
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.notificationkit.processors.b.b((androidx.compose.ui.q) obj3, this.b, (DottedDividerShape) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.food.pathways.e) obj4).a(this.b, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                androidx.camera.core.impl.utils.p.g(this.b, (CreativePositionInfo) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.M((in.swiggy.android.widget.menu.header.compose.kit.h1) obj4, this.b, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(long j2, Object obj, Object obj2, int i2) {
        this.f4566a = i2;
        this.b = j2;
        this.f4567c = obj;
        this.f4568d = obj2;
    }

    public /* synthetic */ b(androidx.compose.foundation.text.selection.l lVar, androidx.compose.ui.q qVar, long j2, int i2) {
        this.f4566a = 0;
        this.f4567c = lVar;
        this.f4568d = qVar;
        this.b = j2;
    }

    public /* synthetic */ b(androidx.compose.ui.q qVar, long j2, DottedDividerShape dottedDividerShape, int i2) {
        this.f4566a = 4;
        this.f4568d = qVar;
        this.b = j2;
        this.f4567c = dottedDividerShape;
    }

    public /* synthetic */ b(Object obj, long j2, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f4566a = i3;
        this.f4567c = obj;
        this.b = j2;
        this.f4568d = qVar;
    }
}
