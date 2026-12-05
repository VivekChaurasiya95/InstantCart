package in.swiggy.address.searchLocation.ui;

import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.lazy.grid.y;
import androidx.compose.runtime.i0;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.instamart.discovery.landing.compose.screen.t1;
import in.swiggy.android.widget.compose.kit.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28736a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28739e;

    public /* synthetic */ d(in.swiggy.address.searchLocation.sources.data.j jVar, boolean z, ItemBackground itemBackground, in.swiggy.address.searchLocation.actionHandler.a aVar) {
        this.f28737c = jVar;
        this.b = z;
        this.f28738d = itemBackground;
        this.f28739e = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f28736a;
        Object obj4 = this.f28739e;
        Object obj5 = this.f28738d;
        Object obj6 = this.f28737c;
        switch (i2) {
            case 0:
                in.swiggy.address.searchLocation.sources.data.j jVar = (in.swiggy.address.searchLocation.sources.data.j) obj6;
                ItemBackground itemBackground = (ItemBackground) obj5;
                in.swiggy.address.searchLocation.actionHandler.a aVar = (in.swiggy.address.searchLocation.actionHandler.a) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((v) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    in.swiggy.address.searchLocation.sources.data.h hVar = (in.swiggy.address.searchLocation.sources.data.h) jVar;
                    String str = hVar.f28584d;
                    String str2 = hVar.f28585e;
                    in.swiggy.android.dls.icon.compose.b bVar = hVar.f28586f;
                    boolean z = this.b ? false : hVar.f28589i;
                    float fB = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground);
                    float f2 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground);
                    boolean zI = i0Var.i(aVar) | i0Var.g(jVar);
                    Object objU = i0Var.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new h(aVar, jVar, 6);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.instamart_widgets.di.b.b(str, str2, false, null, bVar, z, fB, f2, (Function0) objU, 3, null, null, null, null, null, i0Var, 805309824, 6, 30720);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                h0 h0Var = (h0) obj6;
                in.swiggy.android.widget.compose.factory.a aVar2 = (in.swiggy.android.widget.compose.factory.a) obj5;
                y yVar = (y) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.grid.j) obj).getClass();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    t1.d(h0Var, aVar2, yVar, this.b, null, i0Var2, 64, 16);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar, y yVar, boolean z) {
        this.f28737c = h0Var;
        this.f28738d = aVar;
        this.f28739e = yVar;
        this.b = z;
    }
}
