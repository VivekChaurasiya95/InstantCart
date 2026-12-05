package in.swiggy.android.dynamicwidget.common;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f47579a;
    public final LinkedHashMap b;

    public d(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        this.f47579a = cVar;
        this.b = new LinkedHashMap();
    }

    public final String a(String str, Integer num, Integer num2, Map map) {
        BusinessLine businessLine;
        str.getClass();
        int iIntValue = num2 != null ? num2.intValue() : 0;
        int iIntValue2 = num != null ? num.intValue() : 0;
        String str2 = map != null ? (String) map.get("business-line") : null;
        if (Intrinsics.e(str2, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
            businessLine = BusinessLine.Instamart;
        } else {
            businessLine = Intrinsics.e(str2, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE)) ? BusinessLine.Dineout : BusinessLine.Food;
        }
        String str3 = str + iIntValue + iIntValue2 + businessLine.name();
        LinkedHashMap linkedHashMap = this.b;
        String str4 = (String) linkedHashMap.get(str3);
        if (str4 != null) {
            return str4;
        }
        String strB = b(str, iIntValue, iIntValue2, businessLine);
        linkedHashMap.put(str + iIntValue + iIntValue2 + businessLine.name(), strB);
        return strB;
    }

    public String b(String str, int i2, int i3, BusinessLine businessLine) {
        str.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f47579a;
        return ((in.swiggy.android.commons.utils.contextservice.b) cVar).z(i2, i3, str, false, false, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).r() : businessLine, null, false, false);
    }
}
