package in.swiggy.android.dlsutils.button;

import androidx.compose.foundation.layout.k;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.instamart_widgets.di.b;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45335a;
    public final /* synthetic */ in.swiggy.android.dlsutils.state.a b;

    public /* synthetic */ a(in.swiggy.android.dlsutils.state.a aVar, int i2) {
        this.f45335a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f45335a;
        in.swiggy.android.dlsutils.state.a aVar = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b.i(new y(aVar.f45343e, aVar.f45344f, aVar.f45345g, aVar.f45346h, aVar.f45341c, aVar.f45347i, aVar.f45348j, aVar.f45340a, aVar.b, aVar.f45349k, aVar.f45350l, aVar.f45342d), n.b, null, null, null, null, i0Var, 48, 60);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.g(aVar, (m) obj, j.t(1));
                break;
            case 2:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    y yVarO = in.swiggy.android.notificationkit.processors.b.O(aVar);
                    float f2 = aVar.q;
                    b.i(yVarO, k.o(n.b, f2, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), null, null, null, null, i0Var2, 0, 60);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                o.k(aVar, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(in.swiggy.android.dlsutils.state.a aVar, int i2, int i3) {
        this.f45335a = i3;
        this.b = aVar;
    }
}
