package in.swiggy.android.widget_item_dinersone_restaurant.view;

import android.widget.LinearLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.util.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79345a;
    public final /* synthetic */ DineoutRestaurantListingItemV2 b;

    public /* synthetic */ a(DineoutRestaurantListingItemV2 dineoutRestaurantListingItemV2, int i2) {
        this.f79345a = i2;
        this.b = dineoutRestaurantListingItemV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a> list;
        int i2 = this.f79345a;
        DineoutRestaurantListingItemV2 dineoutRestaurantListingItemV2 = this.b;
        switch (i2) {
            case 0:
                LinearLayout linearLayout = dineoutRestaurantListingItemV2.f79342f.N;
                linearLayout.getClass();
                if (linearLayout.getChildCount() == 0) {
                    return null;
                }
                in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVar = dineoutRestaurantListingItemV2.f79338a;
                int i3 = -1;
                if (aVar != null && (list = aVar.y) != null) {
                    int i4 = 0;
                    for (in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar2 : list) {
                        if ((aVar2 != null ? aVar2.f80891h : null) != null) {
                            i3 = i4;
                        } else {
                            i4++;
                        }
                    }
                }
                if (i3 < 0 || i3 >= linearLayout.getChildCount()) {
                    return null;
                }
                return linearLayout.getChildAt(i3);
            case 1:
                int i5 = DineoutRestaurantListingItemV2.f79337i;
                return Integer.valueOf(dineoutRestaurantListingItemV2.getResources().getDimensionPixelSize(e.dls_ck_offer_icon_height));
            case 2:
                DLSLottieAnimationView dLSLottieAnimationView = dineoutRestaurantListingItemV2.f79342f.R;
                dLSLottieAnimationView.getClass();
                return new b(dLSLottieAnimationView);
            default:
                dineoutRestaurantListingItemV2.f79342f.f10142e.performClick();
                return Unit.f87273a;
        }
    }
}
