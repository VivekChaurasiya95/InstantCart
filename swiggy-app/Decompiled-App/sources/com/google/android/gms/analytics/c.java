package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f20287a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f20288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f20289d;

    public c(boolean z) {
        this.f20287a = new HashMap();
        this.b = new HashMap();
        this.f20288c = new ArrayList();
        this.f20289d = new ArrayList();
    }

    public final HashMap a() {
        HashMap map = new HashMap(this.f20287a);
        Iterator it = this.f20288c.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                defpackage.e.c();
                return null;
            }
            in.swiggy.android.feature.home.bookinghud.f.j0(1, "&promo");
            throw null;
        }
        Iterator it2 = this.f20289d.iterator();
        if (it2.hasNext()) {
            if (it2.next() != null) {
                defpackage.e.c();
                return null;
            }
            in.swiggy.android.feature.home.bookinghud.f.j0(1, "&pr");
            throw null;
        }
        int i2 = 1;
        for (Map.Entry entry : this.b.entrySet()) {
            List list = (List) entry.getValue();
            String strJ0 = in.swiggy.android.feature.home.bookinghud.f.j0(i2, "&il");
            Iterator it3 = list.iterator();
            if (it3.hasNext()) {
                if (it3.next() != null) {
                    defpackage.e.c();
                    return null;
                }
                strJ0.concat(in.swiggy.android.feature.home.bookinghud.f.j0(1, "pi"));
                throw null;
            }
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                map.put(strJ0.concat("nm"), (String) entry.getKey());
            }
            i2++;
        }
        return map;
    }

    public final void b(String str, String str2) {
        this.f20287a.put(str, str2);
    }

    public c() {
        this(false);
        b("&t", LoggingConstants.THREE_DS_EVENT);
    }
}
