package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52945a;
    public final /* synthetic */ w b;

    public /* synthetic */ v(w wVar, int i2) {
        this.f52945a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f52945a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                return new PdpContentItems(wVar, wVar.u3);
            case 1:
                HashMap map = new HashMap(((in.swiggy.android.feature.search.j0) wVar.o4().get()).b());
                map.put(w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imPdp.n.im_pdp_content_header_v2));
                return map;
            case 2:
                androidx.databinding.q qVar = (androidx.databinding.q) wVar.c5.getF87262a();
                String value = wVar.e4().getValue("im_pdp_ard_changes");
                if (value == null) {
                    value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return new in.swiggy.android.listingkit.f(qVar, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, wVar.Y4, com.facebook.appevents.j.O(value, false), 62);
            case 3:
                return new in.swiggy.android.mxn.grid.helpers.f((androidx.databinding.q) wVar.c5.getF87262a(), null, null, null, 30);
            case 4:
                return wVar.Y1;
            default:
                Variation variationP4 = wVar.p4();
                String itemId = variationP4 != null ? variationP4.getItemId() : null;
                return itemId == null ? "" : itemId;
        }
    }
}
