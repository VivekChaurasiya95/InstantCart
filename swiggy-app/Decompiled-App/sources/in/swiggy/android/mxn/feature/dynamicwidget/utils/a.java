package in.swiggy.android.mxn.feature.dynamicwidget.utils;

import com.swiggy.android.dw.schema.properties.j;
import com.swiggy.android.dw.schema.properties.m;
import com.swiggy.android.dw.schema.properties.p;
import com.swiggy.android.dw.schema.properties.p7;
import com.swiggy.android.dw.schema.properties.t7;
import com.swiggy.android.dw.schema.properties.u7;
import in.juspay.hyper.constants.LogCategory;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58816a;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f58816a = aVar;
    }

    public final in.swiggy.android.analytics.gtm.c a(Map map) {
        Map mapC;
        String str;
        String str2;
        Object obj = map.get("screen_name");
        p pVar = obj instanceof p ? (p) obj : null;
        Object obj2 = map.get("object_name");
        p pVar2 = obj2 instanceof p ? (p) obj2 : null;
        Object obj3 = map.get("object_value");
        p pVar3 = obj3 instanceof p ? (p) obj3 : null;
        Object obj4 = map.get("object_position");
        j jVar = obj4 instanceof j ? (j) obj4 : null;
        Object obj5 = map.get(LogCategory.CONTEXT);
        p pVar4 = obj5 instanceof p ? (p) obj5 : null;
        Object obj6 = map.get("extra_params");
        m mVar = obj6 instanceof m ? (m) obj6 : null;
        String str3 = pVar != null ? pVar.b : null;
        if (str3 != null && !StringsKt.T(str3)) {
            String str4 = pVar2 != null ? pVar2.b : null;
            if (str4 != null && !StringsKt.T(str4)) {
                String str5 = pVar != null ? pVar.b : null;
                String str6 = pVar2 != null ? pVar2.b : null;
                String str7 = (pVar3 == null || (str2 = pVar3.b) == null) ? "" : str2;
                int i2 = jVar != null ? jVar.b : 9999;
                String str8 = (pVar4 == null || (str = pVar4.b) == null) ? "" : str;
                if (mVar == null || (mapC = mVar.b) == null) {
                    mapC = p0.c();
                }
                return this.f58816a.s(str5, str6, str7, i2, str8, mapC);
            }
        }
        return null;
    }

    public final void b(u7 u7Var) {
        boolean z = u7Var instanceof p7;
        in.swiggy.android.analytics.interfaces.a aVar = this.f58816a;
        if (z) {
            in.swiggy.android.analytics.gtm.c cVarA = a(((p7) u7Var).b);
            if (cVarA != null) {
                aVar.d(cVarA);
                return;
            }
            return;
        }
        if (!(u7Var instanceof t7)) {
            androidx.work.impl.model.p.j();
            return;
        }
        in.swiggy.android.analytics.gtm.c cVarA2 = a(((t7) u7Var).b);
        if (cVarA2 != null) {
            aVar.a(cVarA2);
        }
    }
}
