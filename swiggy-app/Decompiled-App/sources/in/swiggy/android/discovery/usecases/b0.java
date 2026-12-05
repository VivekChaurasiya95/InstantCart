package in.swiggy.android.discovery.usecases;

import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b0 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42770a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.f42770a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f42770a;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                o0 o0Var = (o0) obj4;
                RecyclerView recyclerView = (RecyclerView) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                recyclerView.getClass();
                o0Var.P4(iIntValue);
                if (((Boolean) o0Var.d4.getF87262a()).booleanValue()) {
                    in.swiggy.android.discovery.pageviewmodels.i0.d(o0Var.H4(), recyclerView, iIntValue, iIntValue2, CollectionsKt.d0(o0Var.f42916l) instanceof in.swiggy.android.feature.landing.viewmodel.m);
                }
                break;
            default:
                h1 h1Var = (h1) obj4;
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                str.getClass();
                HashMap mapE = kotlin.collections.p0.e(new Pair("INSTAMART_PRODUCT_ID", str));
                if (str2 != null) {
                }
                if (str3 != null) {
                    mapE.put("INSTAMART_SPIN_ID", str3);
                }
                in.swiggy.android.listingkit.interfaces.k kVar = h1Var.f42833e;
                in.swiggy.android.feature.search.n nVar = h1Var.E;
                kVar.h("OPEN_PDP", null, nVar != null ? nVar.b.w3 : null, mapE);
                break;
        }
        return Unit.f87273a;
    }
}
