package com.facebook.appevents.iap;

import android.os.Bundle;
import com.facebook.appevents.OperationalDataEnum;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f16096a = z.c("fb_currency");
    public static final List b = z.c("_valueToSum");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f16097c = 60000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f16098d = a0.j(new Pair("fb_iap_product_id", z.c("fb_iap_product_id")), new Pair("fb_iap_product_description", z.c("fb_iap_product_description")), new Pair("fb_iap_product_title", z.c("fb_iap_product_title")), new Pair("fb_iap_purchase_token", z.c("fb_iap_purchase_token")));

    public static Pair a(Bundle bundle, Bundle bundle2, com.facebook.appevents.l lVar) {
        if (bundle == null) {
            return new Pair(bundle2, lVar);
        }
        try {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    Map map = com.facebook.appevents.l.b;
                    OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
                    str.getClass();
                    Pair pairI = com.google.android.gms.dynamite.f.I(operationalDataEnum, str, string, bundle2, lVar);
                    Bundle bundle3 = (Bundle) pairI.f87263a;
                    lVar = (com.facebook.appevents.l) pairI.b;
                    bundle2 = bundle3;
                }
            }
        } catch (Exception unused) {
        }
        return new Pair(bundle2, lVar);
    }

    public static Currency b(Bundle bundle) {
        String string;
        com.facebook.internal.o oVarB = com.facebook.internal.q.b(com.facebook.k.b());
        for (String str : ((oVarB != null ? oVarB.s : null) == null || oVarB.s.isEmpty()) ? f16096a : oVarB.s) {
            if (bundle != null) {
                try {
                    string = bundle.getString(str);
                } catch (Exception unused) {
                    continue;
                }
            } else {
                string = null;
            }
            if (string != null && string.length() != 0) {
                return Currency.getInstance(string);
            }
        }
        return null;
    }

    public static List c(boolean z) {
        com.facebook.internal.o oVarB = com.facebook.internal.q.b(com.facebook.k.b());
        if ((oVarB != null ? oVarB.u : null) != null) {
            List<Pair> list = oVarB.u;
            if (!list.isEmpty()) {
                if (!z) {
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                for (Pair pair : list) {
                    Iterator it = ((List) pair.b).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Pair((String) it.next(), z.c(pair.f87263a)));
                    }
                }
                return arrayList;
            }
        }
        return f16098d;
    }

    public static List d(boolean z) {
        com.facebook.internal.o oVarB = com.facebook.internal.q.b(com.facebook.k.b());
        if (oVarB == null) {
            return null;
        }
        List<Pair> list = oVarB.v;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (!z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : list) {
            Iterator it = ((List) pair.b).iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair((String) it.next(), z.c(pair.f87263a)));
            }
        }
        return arrayList;
    }

    public static Double e(Double d2, Bundle bundle) {
        if (d2 != null) {
            return d2;
        }
        com.facebook.internal.o oVarB = com.facebook.internal.q.b(com.facebook.k.b());
        Iterator it = (((oVarB != null ? oVarB.t : null) == null || oVarB.t.isEmpty()) ? b : oVarB.t).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    return Double.valueOf(bundle.getDouble(str));
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }
}
