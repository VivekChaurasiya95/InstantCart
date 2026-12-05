package in.swiggy.android.swiggylynx.utils;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.json.r f66056a = kotlinx.serialization.json.s.a(new in.swiggy.android.swiggylynx.plugin.cart.h(16));

    public static String a(String str, in.swiggy.android.repositories.cart.interfaces.c cVar, in.swiggy.android.repositories.cart.interfaces.f fVar, String str2) {
        String strC;
        kotlinx.serialization.json.r rVar = f66056a;
        fVar.getClass();
        in.swiggy.android.menupage.utils.cart.k kVar = (in.swiggy.android.menupage.utils.cart.k) fVar;
        if (kVar.a(str2)) {
            cVar = kVar;
        } else if (!cVar.a(str2)) {
            cVar = null;
        }
        if (cVar == null || (strC = cVar.c(str2)) == null) {
            return str;
        }
        try {
            z zVarJ = kotlinx.serialization.json.m.j(rVar.e(str));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : zVarJ.f88705a.entrySet()) {
                String str3 = (String) entry.getKey();
                kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) entry.getValue();
                str3.getClass();
                lVar.getClass();
            }
            kotlinx.serialization.json.l lVarE = rVar.e(strC);
            lVarE.getClass();
            return new z(linkedHashMap).toString();
        } catch (Exception unused) {
            return str;
        }
    }
}
