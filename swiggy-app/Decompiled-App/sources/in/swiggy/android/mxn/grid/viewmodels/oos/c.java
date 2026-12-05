package in.swiggy.android.mxn.grid.viewmodels.oos;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.m;
import in.swiggy.android.mxn.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59665a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f59665a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f59665a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                String str = dVar.f59669e;
                in.swiggy.android.analytics.interfaces.a aVar = dVar.f59673i;
                if (aVar != null) {
                    return new in.swiggy.android.mxn.grid.viewmodels.oos.analytics.a(aVar, str);
                }
                Intrinsics.l("eventLogger");
                throw null;
            case 1:
                return Integer.valueOf(dVar.F0().n(g.dimen_20dp));
            case 2:
                return Integer.valueOf(dVar.F0().n(g.dimen_20dp));
            case 3:
                return dVar.F0().f(com.bumptech.glide.d.Q());
            case 4:
                k kVarF0 = dVar.F0();
                int i3 = m.oos_item_count;
                int i4 = dVar.f59666a;
                return kVarF0.g(new Object[]{Integer.valueOf(i4)}, i3, i4);
            case 5:
                return dVar.F0().d(n.in_category, dVar.b);
            case 6:
                return new c(dVar, 7);
            default:
                ObservableBoolean observableBoolean = dVar.n;
                boolean z = observableBoolean.b;
                in.swiggy.android.listingkit.actions.c cVar = z ? a.f59661a : b.f59664a;
                observableBoolean.f(!z);
                in.swiggy.android.listingkit.handlers.c cVar2 = dVar.f59670f;
                if (cVar2 != null) {
                    cVar2.I2(cVar, dVar);
                }
                in.swiggy.android.mxn.grid.viewmodels.oos.analytics.a aVar2 = (in.swiggy.android.mxn.grid.viewmodels.oos.analytics.a) dVar.f59674j.getF87262a();
                String str2 = dVar.b;
                aVar2.getClass();
                String strConcat = "clicked_on = ".concat(cVar instanceof b ? "view_more" : "view_less");
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f59662a;
                String str3 = aVar2.b;
                if (str2 == null) {
                    str2 = "";
                }
                aVar2.f59662a.d(aVar3.f(9999, str3, "click-ioos-view-more", str2, strConcat));
                return Unit.f87273a;
        }
    }
}
