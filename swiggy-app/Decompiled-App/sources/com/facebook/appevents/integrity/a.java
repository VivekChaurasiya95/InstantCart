package com.facebook.appevents.integrity;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16118a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashSet f16119c = new HashSet();

    public static final void a(Bundle bundle) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(a.class)) {
            return;
        }
        try {
            if (b && bundle != null) {
                Iterator it = f16119c.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, a.class);
        }
    }
}
