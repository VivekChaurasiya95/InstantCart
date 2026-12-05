package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.appcompat.widget.h3;
import androidx.compose.ui.platform.v2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53819a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i2) {
        this.f53819a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zA;
        int i2 = this.f53819a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                zA = !((androidx.compose.foundation.lazy.d0) obj).i().f4270k.isEmpty();
                break;
            case 1:
                zA = ((androidx.compose.ui.platform.v1) ((v2) obj)).a();
                break;
            case 2:
                String value = ((IFeatureFlags) ((h3) obj).f711d).getValue("im_pdp_share_image_url");
                if (value == null) {
                    value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                zA = com.facebook.appevents.j.O(value, false);
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList = null;
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new HashMap((Map) it.next()));
                    }
                }
                return arrayList;
        }
        return Boolean.valueOf(zA);
    }
}
