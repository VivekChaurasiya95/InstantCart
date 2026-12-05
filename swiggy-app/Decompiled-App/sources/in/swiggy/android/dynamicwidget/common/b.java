package in.swiggy.android.dynamicwidget.common;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f47578a;
    public final LinkedHashMap b;

    public b(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        this.f47578a = cVar;
        this.b = new LinkedHashMap();
    }

    public final String a(String str, Map map) {
        BusinessLine businessLine;
        String str2 = map != null ? (String) map.get("business-line") : null;
        if (Intrinsics.e(str2, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
            businessLine = BusinessLine.Instamart;
        } else {
            businessLine = Intrinsics.e(str2, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE)) ? BusinessLine.Dineout : BusinessLine.Food;
        }
        String str3 = str + businessLine.name();
        LinkedHashMap linkedHashMap = this.b;
        String str4 = (String) linkedHashMap.get(str3);
        if (str4 != null) {
            return str4;
        }
        ((in.swiggy.android.commons.utils.contextservice.b) this.f47578a).getClass();
        g gVar = g.f31990a;
        String strK = g.k(businessLine, str);
        linkedHashMap.put(str + businessLine.name(), strK);
        return strK;
    }
}
