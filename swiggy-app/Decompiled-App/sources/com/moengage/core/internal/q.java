package com.moengage.core.internal;

import com.moengage.core.internal.model.t;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f24490a = new Object();
    public static final Map b = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static t f24491c;

    public static boolean a(t tVar) {
        synchronized (f24490a) {
            try {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.ulink.e(23), 7);
                com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.ulink.e(24), 7);
                com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.ulink.e(tVar, 25), 7);
                Map map = b;
                if (map.size() >= 5) {
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.ulink.e(26), 7);
                    return false;
                }
                t tVar2 = f24491c;
                if (tVar2 != null) {
                }
                f24491c = tVar;
                map.put(tVar.f24462a.f24344a, tVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static t b(String str) {
        str.getClass();
        return (t) b.get(str);
    }
}
