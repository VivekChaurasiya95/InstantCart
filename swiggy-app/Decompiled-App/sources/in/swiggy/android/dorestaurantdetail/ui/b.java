package in.swiggy.android.dorestaurantdetail.ui;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47238a;
    public final /* synthetic */ DineoutRestaurantDetailFragment b;

    public /* synthetic */ b(DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment, int i2) {
        this.f47238a = i2;
        this.b = dineoutRestaurantDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f47238a;
        DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = DineoutRestaurantDetailFragment.C0;
                return (String) ((in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment.u1()).g1.b;
            case 1:
                int i4 = DineoutRestaurantDetailFragment.C0;
                in.swiggy.android.dorestaurantdetail.viewmodels.c cVar = (in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment.u1();
                cVar.e4().d(cVar.e4().t(cVar.z, FirebaseAnalytics.Event.SHARE, ((d) cVar.i2.getF87262a()).b, cVar.p1));
                return Unit.f87273a;
            default:
                int i5 = DineoutRestaurantDetailFragment.C0;
                p pVar = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment.u1()).S;
                if (pVar != null) {
                    pVar.w();
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionNavigationService");
                throw null;
        }
    }
}
