package com.moengage.core.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.ui.node.c1;
import com.moengage.core.config.g1;
import com.moengage.core.config.x0;
import com.moengage.core.internal.model.AttributeType;
import com.moengage.core.internal.model.ComplianceType;
import com.moengage.core.internal.model.t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f23994a;

    public b(t tVar, int i2) {
        switch (i2) {
            case 1:
                tVar.getClass();
                this.f23994a = tVar;
                break;
            case 2:
                tVar.getClass();
                this.f23994a = tVar;
                break;
            case 3:
                tVar.getClass();
                this.f23994a = tVar;
                break;
            case 4:
                tVar.getClass();
                this.f23994a = tVar;
                break;
            default:
                tVar.getClass();
                this.f23994a = tVar;
                break;
        }
    }

    public static boolean c(Object obj) {
        return (obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Boolean);
    }

    public static String d(Uri uri, List list, Set set) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (set.contains(str)) {
                return uri.getQueryParameter(str);
            }
        }
        return null;
    }

    public static String e(Bundle bundle, Set set, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (set.contains(str)) {
                return bundle.getString(str);
            }
        }
        return null;
    }

    public com.moengage.core.internal.model.analytics.c a(Bundle bundle) {
        bundle.getClass();
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet == null) {
            com.moengage.core.internal.model.analytics.c.Companion.getClass();
            return com.moengage.core.internal.model.analytics.b.a();
        }
        String strE = e(bundle, setKeySet, com.moengage.core.internal.analytics.a.f23986a);
        String strE2 = e(bundle, setKeySet, com.moengage.core.internal.analytics.a.f23987c);
        String strE3 = e(bundle, setKeySet, com.moengage.core.internal.analytics.a.b);
        String strE4 = e(bundle, setKeySet, com.moengage.core.internal.analytics.a.f23988d);
        String strE5 = e(bundle, setKeySet, com.moengage.core.internal.analytics.a.f23989e);
        String strE6 = e(bundle, setKeySet, com.moengage.core.internal.analytics.a.f23990f);
        HashMap map = new HashMap();
        for (String str : this.f23994a.b().f24496d.b) {
            String string = bundle.getString(str);
            if (string != null) {
                map.put(str, string);
            }
        }
        return new com.moengage.core.internal.model.analytics.c(strE, strE2, strE3, strE4, (String) null, strE5, strE6, map);
    }

    public com.moengage.core.internal.model.analytics.c b(Uri uri) {
        uri.getClass();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            com.moengage.core.internal.model.analytics.c.Companion.getClass();
            return com.moengage.core.internal.model.analytics.b.a();
        }
        String strD = d(uri, com.moengage.core.internal.analytics.a.f23986a, queryParameterNames);
        String strD2 = d(uri, com.moengage.core.internal.analytics.a.f23987c, queryParameterNames);
        String strD3 = d(uri, com.moengage.core.internal.analytics.a.b, queryParameterNames);
        String strD4 = d(uri, com.moengage.core.internal.analytics.a.f23988d, queryParameterNames);
        String string = uri.toString();
        String strD5 = d(uri, com.moengage.core.internal.analytics.a.f23989e, queryParameterNames);
        String strD6 = d(uri, com.moengage.core.internal.analytics.a.f23990f, queryParameterNames);
        HashMap map = new HashMap();
        for (String str : this.f23994a.b().f24496d.b) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                map.put(str, queryParameter);
            }
        }
        return new com.moengage.core.internal.model.analytics.c(strD, strD2, strD3, strD4, string, strD5, strD6, map);
    }

    public void f(Context context) {
        t tVar = this.f23994a;
        try {
            com.moengage.core.internal.repository.c cVarF = h.f(context, tVar);
            com.moengage.core.internal.model.j jVar = tVar.f24462a;
            c1 c1Var = cVarF.b;
            if (c1Var.M().b) {
                com.moengage.core.internal.ads.b bVar = new com.moengage.core.internal.ads.b(c1Var.P(), ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.getInt("PREF_KEY_MOE_ISLAT", 0));
                com.moengage.core.internal.ads.b bVarA = com.moengage.core.internal.ads.a.a(context);
                if (bVarA == null) {
                    return;
                }
                if (!StringsKt.T(bVarA.g()) && !Intrinsics.e(bVarA.g(), bVar.g())) {
                    com.moengage.core.analytics.a.d(context, "MOE_GAID", bVarA.g(), jVar.f24344a, 16);
                    String strG = bVarA.g();
                    strG.getClass();
                    ((com.moengage.core.internal.model.database.a) cVarF.b.f7781e).f24296a.putString("PREF_KEY_MOE_GAID", strG);
                }
                if (bVarA.h() != bVar.h()) {
                    com.moengage.core.analytics.a.d(context, "MOE_ISLAT", String.valueOf(bVarA.h()), jVar.f24344a, 16);
                    ((com.moengage.core.internal.model.database.a) cVarF.b.f7781e).f24296a.b(bVarA.h(), "PREF_KEY_MOE_ISLAT");
                }
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 28), 4);
        }
    }

    public void g(Context context) {
        String strName = com.moengage.core.internal.utils.d.d(context).name();
        strName.getClass();
        t tVar = this.f23994a;
        tVar.getClass();
        androidx.work.impl.model.j jVar = h.c(tVar).b;
        com.moengage.core.internal.model.d dVar = new com.moengage.core.internal.model.d("deviceType", strName, AttributeType.DEVICE);
        jVar.getClass();
        ((t) jVar.f12629a).c().e(new com.moengage.core.internal.executor.e("TRACK_DEVICE_ATTRIBUTE", false, new com.moengage.core.internal.data.b(jVar, context, dVar, 1)));
    }

    public void h(Context context) {
        com.google.android.play.core.integrity.d dVar = h.f24118a;
        t tVar = this.f23994a;
        com.moengage.core.internal.model.f fVarN = h.f(context, tVar).b.N();
        b bVar = new b(tVar, 0);
        if (fVarN.f24338a) {
            com.moengage.core.internal.logger.g gVarA = tVar.a();
            com.moengage.core.internal.initialisation.d dVar2 = tVar.b;
            com.moengage.core.internal.logger.g.a(gVarA, 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(bVar, 12), 7);
            if (com.moengage.core.internal.location.a.f24171a.getF87262a() != null) {
                defpackage.e.c();
                return;
            }
            boolean z = dVar2.h().f23942a;
            List list = dVar2.h().f23943c;
            list.getClass();
            x0.Companion.getClass();
            dVar2.f24137f.c(new g1(z, false, list, new x0(com.moengage.core.config.t.f23974c, false)), com.moengage.core.internal.initialisation.d.q[3]);
            tVar.c().f(new com.moengage.campaigns.core.internal.ulink.d(1, bVar, context));
        }
        if (com.bumptech.glide.e.K(tVar)) {
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.initialisation.g(this, 29), 7);
        ComplianceType complianceType = ComplianceType.OTHER;
        complianceType.getClass();
        tVar.c().f(new androidx.camera.camera2.internal.compat.g(27, bVar, context, complianceType));
    }
}
