package in.swiggy.android.widget.stacked.widget.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f78547a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.g f78548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f78549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f78550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f78551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f78552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.d f78553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f78554i;

    public t(ArrayList arrayList, boolean z, androidx.compose.ui.unit.g gVar, int i2, y2 y2Var, float f2, float f3, in.swiggy.android.widget.stacked.widget.compose.kit.d dVar, in.swiggy.android.widget.compose.factory.a aVar) {
        this.f78547a = arrayList;
        this.b = z;
        this.f78548c = gVar;
        this.f78549d = i2;
        this.f78550e = y2Var;
        this.f78551f = f2;
        this.f78552g = f3;
        this.f78553h = dVar;
        this.f78554i = aVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        in.swiggy.android.widget.compose.kit.s sVar;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            List list = (List) this.f78547a.get(iIntValue);
            i0Var.j0(-1671320579);
            if (this.b) {
                Float f2 = (Float) ((Map) this.f78550e.getValue()).get(Integer.valueOf(iIntValue));
                sVar = new in.swiggy.android.widget.compose.kit.s(f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.3f, true);
            } else {
                sVar = in.swiggy.android.widget.compose.kit.s.f69955d;
            }
            androidx.compose.runtime.j.b(new w1[]{in.swiggy.android.widget.compose.kit.t.f69965a.a(sVar), in.swiggy.android.widget.compose.kit.l.f69923a.a(Boolean.valueOf(this.f78548c != null && this.f78549d == 1))}, androidx.compose.runtime.internal.g.d(-1687551508, new in.swiggy.android.dls.compose.imagecard.f(list, this.f78551f, this.f78552g, this.f78553h, this.f78554i, this.f78548c), i0Var), i0Var, 56);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
