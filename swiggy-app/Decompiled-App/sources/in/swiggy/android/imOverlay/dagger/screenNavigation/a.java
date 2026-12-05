package in.swiggy.android.imOverlay.dagger.screenNavigation;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static void a(IMProductWithAnalytics iMProductWithAnalytics, String str, ArrayList arrayList, HashMap map, FragmentManager fragmentManager) {
        iMProductWithAnalytics.getClass();
        str.getClass();
        fragmentManager.getClass();
        int i2 = MiniOverlayFragment.b2;
        Bundle bundle = new Bundle();
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_PRODUCT", iMProductWithAnalytics);
        bundle.putString("product_id", iMProductWithAnalytics.getItem().getProductId());
        bundle.putString("spinId", str);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentData", arrayList);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentWidgetData", map);
        in.swiggy.android.dodineoutwidgets.di.a.M(g.B(bundle), fragmentManager, "MiniOverlayFragment", false);
    }
}
