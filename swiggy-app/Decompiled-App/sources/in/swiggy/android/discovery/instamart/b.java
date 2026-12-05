package in.swiggy.android.discovery.instamart;

import androidx.work.impl.model.p;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f42007a;
    public final in.swiggy.android.analytics.newrelic.b b;

    public b(in.swiggy.android.analytics.impl.a aVar, in.swiggy.android.analytics.newrelic.b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.f42007a = aVar;
        this.b = bVar;
    }

    public final void a(InstamartL2PageType instamartL2PageType, Map map, Map map2) {
        String str;
        String str2;
        instamartL2PageType.getClass();
        int[] iArr = a.f42006a;
        int i2 = iArr[instamartL2PageType.ordinal()];
        if (i2 == 1) {
            str = "IM Category Viewed";
        } else {
            if (i2 != 2) {
                p.j();
                return;
            }
            str = "IM Collection Viewed";
        }
        int i3 = iArr[instamartL2PageType.ordinal()];
        if (i3 == 1) {
            str2 = "instamart_category_page";
        } else {
            if (i3 != 2) {
                p.j();
                return;
            }
            str2 = "instamart_collection";
        }
        HashMap map3 = new HashMap(map2);
        in.swiggy.android.analytics.impl.a aVar = this.f42007a;
        aVar.j(str2, map3);
        aVar.k(str, new HashMap(map));
    }
}
