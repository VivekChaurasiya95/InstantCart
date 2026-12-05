package in.swiggy.android.activities;

import androidx.compose.runtime.h1;
import androidx.compose.ui.platform.i1;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29868a = 0;
    public final /* synthetic */ SearchLocationActivityV3 b;

    public /* synthetic */ r0(SearchLocationActivityV3 searchLocationActivityV3) {
        this.b = searchLocationActivityV3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchLocationActivityV3 searchLocationActivityV3;
        int i2 = this.f29868a;
        SearchLocationActivityV3 searchLocationActivityV4 = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = searchLocationActivityV4.v;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = SearchLocationActivityV3.B;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.perfmetrics.i.a("location-search", kotlin.collections.p0.c(), FirebaseAnalytics.Param.CONTENT, null, null, i0Var, 438, 24);
                    h1 h1VarD = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().w, i0Var, 0);
                    h1 h1VarD2 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().y, i0Var, 0);
                    androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var.k(i1.f8067i);
                    h1 h1VarN = in.swiggy.android.nux.loginlimit.h.N(i0Var);
                    h1 h1VarD3 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().B, i0Var, 0);
                    h1 h1VarD4 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().F, i0Var, 0);
                    h1 h1VarD5 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().o, i0Var, 0);
                    h1 h1VarC = androidx.compose.runtime.t.c(searchLocationActivityV4.C0().H, Boolean.FALSE, null, i0Var, 48, 2);
                    h1 h1VarD6 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().I, i0Var, 0);
                    h1 h1VarD7 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().u, i0Var, 0);
                    h1 h1VarD8 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().K, i0Var, 0);
                    h1 h1VarD9 = androidx.compose.runtime.t.d(searchLocationActivityV4.C0().M, i0Var, 0);
                    Boolean bool = (Boolean) h1VarN.getValue();
                    bool.getClass();
                    boolean zG = i0Var.g(h1VarN) | i0Var.i(jVar);
                    Object objU = i0Var.U();
                    if (zG) {
                        searchLocationActivityV3 = searchLocationActivityV4;
                    } else {
                        searchLocationActivityV3 = searchLocationActivityV4;
                        if (objU == androidx.compose.runtime.l.f6605a) {
                        }
                        androidx.compose.runtime.j.g(i0Var, bool, (Function2) objU);
                        List list = (List) h1VarD.getValue();
                        in.swiggy.address.searchLocation.actionHandler.a aVar = (in.swiggy.address.searchLocation.actionHandler.a) lazy.getF87262a();
                        String str = (String) h1VarD2.getValue();
                        boolean zBooleanValue = ((Boolean) h1VarD4.getValue()).booleanValue();
                        in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) h1VarD5.getValue();
                        boolean zBooleanValue2 = ((Boolean) h1VarC.getValue()).booleanValue();
                        SearchLocationV3MetaData searchLocationV3MetaData = searchLocationActivityV3.C0().Q;
                        in.swiggy.address.searchLocation.ui.n.b(list, aVar, str, zBooleanValue, bVar, zBooleanValue2, !(searchLocationV3MetaData == null && searchLocationV3MetaData.getFromNux()), ((Boolean) h1VarD6.getValue()).booleanValue(), (in.swiggy.koordinates.core.e) h1VarD8.getValue(), ((Boolean) h1VarD7.getValue()).booleanValue(), (in.swiggy.address.searchLocation.sources.data.c) h1VarD9.getValue(), i0Var, 64);
                        in.swiggy.android.feature.home.bookinghud.f.e((in.swiggy.address.searchLocation.ui.dialog.c) h1VarD3.getValue(), (in.swiggy.address.searchLocation.actionHandler.a) lazy.getF87262a(), i0Var, 64);
                    }
                    objU = new SearchLocationActivityV3$onCreate$2$1$1$1$1(jVar, h1VarN, null);
                    i0Var.t0(objU);
                    androidx.compose.runtime.j.g(i0Var, bool, (Function2) objU);
                    List list2 = (List) h1VarD.getValue();
                    in.swiggy.address.searchLocation.actionHandler.a aVar2 = (in.swiggy.address.searchLocation.actionHandler.a) lazy.getF87262a();
                    String str2 = (String) h1VarD2.getValue();
                    boolean zBooleanValue3 = ((Boolean) h1VarD4.getValue()).booleanValue();
                    in.swiggy.address.ui.addAddress.b bVar2 = (in.swiggy.address.ui.addAddress.b) h1VarD5.getValue();
                    boolean zBooleanValue4 = ((Boolean) h1VarC.getValue()).booleanValue();
                    SearchLocationV3MetaData searchLocationV3MetaData2 = searchLocationActivityV3.C0().Q;
                    in.swiggy.address.searchLocation.ui.n.b(list2, aVar2, str2, zBooleanValue3, bVar2, zBooleanValue4, !(searchLocationV3MetaData2 == null && searchLocationV3MetaData2.getFromNux()), ((Boolean) h1VarD6.getValue()).booleanValue(), (in.swiggy.koordinates.core.e) h1VarD8.getValue(), ((Boolean) h1VarD7.getValue()).booleanValue(), (in.swiggy.address.searchLocation.sources.data.c) h1VarD9.getValue(), i0Var, 64);
                    in.swiggy.android.feature.home.bookinghud.f.e((in.swiggy.address.searchLocation.ui.dialog.c) h1VarD3.getValue(), (in.swiggy.address.searchLocation.actionHandler.a) lazy.getF87262a(), i0Var, 64);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                int i4 = SearchLocationActivityV3.B;
                searchLocationActivityV4.D0((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r0(SearchLocationActivityV3 searchLocationActivityV3, int i2) {
        this.b = searchLocationActivityV3;
    }
}
