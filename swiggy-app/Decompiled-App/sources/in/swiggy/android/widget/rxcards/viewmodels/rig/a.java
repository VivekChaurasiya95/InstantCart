package in.swiggy.android.widget.rxcards.viewmodels.rig;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78045a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f78045a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f78045a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = cVar.F;
                Integer num = (Integer) cVar.z.b;
                if (num != null && num.intValue() == 0) {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).a();
                } else {
                    ((in.swiggy.android.dish.dishviewmodels.t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 1:
                return new in.swiggy.android.dish.dishviewmodels.t(cVar, 7);
            case 2:
                RestaurantEntity restaurantEntity = new RestaurantEntity(cVar.f78047a.getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity.setContextMetadata(cVar.f78058m);
                return restaurantEntity;
            case 3:
                HashMap map = cVar.f78057l;
                return Boolean.valueOf(Intrinsics.e(map != null ? (String) map.get("tab_name") : null, "Dishes"));
            default:
                ((in.swiggy.android.dish.dishviewmodels.t) cVar.F.getF87262a()).b();
                return Unit.f87273a;
        }
    }
}
