package com.facebook.internal.instrument.anrreport;

import com.facebook.m;
import com.facebook.s;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16285a;
    public final /* synthetic */ List b;

    public /* synthetic */ b(List list, int i2) {
        this.f16285a = i2;
        this.b = list;
    }

    @Override // com.facebook.m
    public final void a(s sVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i2 = this.f16285a;
        List list = this.b;
        switch (i2) {
            case 0:
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
                    try {
                        sVar.getClass();
                        try {
                            if (sVar.f16396c == null && (jSONObject = sVar.f16397d) != null && jSONObject.getBoolean("success")) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    coil3.svg.internal.a.s(((com.facebook.internal.instrument.c) it.next()).f16288a);
                                }
                                break;
                            }
                        } catch (JSONException unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, c.class);
                        return;
                    }
                }
                break;
            default:
                sVar.getClass();
                try {
                    if (sVar.f16396c == null && (jSONObject2 = sVar.f16397d) != null && jSONObject2.getBoolean("success")) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            coil3.svg.internal.a.s(((com.facebook.internal.instrument.c) it2.next()).f16288a);
                        }
                        break;
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
        }
    }
}
