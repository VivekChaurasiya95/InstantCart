package in.swiggy.android.dorestaurantdetail.ui;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.databinding.ObservableInt;
import in.swiggy.dls.common_component_kit.model.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47237a;
    public final /* synthetic */ DineoutRestaurantDetailFragment b;

    public /* synthetic */ a(DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment, int i2) {
        this.f47237a = i2;
        this.b = dineoutRestaurantDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ObservableInt observableInt;
        ObservableInt observableInt2;
        int i2 = this.f47237a;
        DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj).getClass();
                int i3 = DineoutRestaurantDetailFragment.C0;
                in.swiggy.android.dorestaurantdetail.viewmodels.c cVar = (in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment.u1();
                cVar.a4(cVar.z);
                cVar.f46727m.f(false);
                cVar.f4(cVar.c2);
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                int i4 = DineoutRestaurantDetailFragment.C0;
                in.swiggy.android.doeventdetail.usecases.a aVar = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment.u1()).A;
                if (aVar != null && (observableInt2 = aVar.f47059e) != null) {
                    observableInt2.f(iIntValue);
                }
                in.swiggy.android.doeventdetail.usecases.a aVar2 = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment.u1()).A;
                if (aVar2 != null && (observableInt = aVar2.f47059e) != null) {
                    observableInt.b();
                }
                break;
            default:
                String str = (String) obj;
                int i5 = DineoutRestaurantDetailFragment.C0;
                if (str != null && str.length() != 0) {
                    new j(dineoutRestaurantDetailFragment.getView(), new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str);
                }
                break;
        }
        return Unit.f87273a;
    }
}
