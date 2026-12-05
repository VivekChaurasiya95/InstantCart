package in.swiggy.android.imPdp.databinding;

import androidx.databinding.ObservableInt;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52742a;
    public in.swiggy.android.imPdp.viewmodels.u b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String itemId;
        switch (this.f52742a) {
            case 0:
                this.b.D3.f(false);
                break;
            default:
                in.swiggy.android.imPdp.viewmodels.u uVar = this.b;
                ObservableInt observableInt = uVar.a4;
                in.swiggy.android.analytics.interfaces.a aVarK = uVar.k();
                HashMap map = new HashMap();
                ArrayList arrayList = uVar.Y1;
                if (arrayList != null) {
                    x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                }
                map.put("bl", "IM");
                Variation variationP4 = uVar.p4();
                if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
                    itemId = "";
                }
                map.put("itemId", itemId);
                in.swiggy.android.analytics.gtm.c cVarV = aVarK.v(9999, "store-item-view-instamart", "click-view-similar", "-", map);
                if (cVarV != null) {
                    uVar.k().d(cVarV);
                }
                observableInt.f(uVar.Z3);
                observableInt.b();
                break;
        }
        return null;
    }
}
