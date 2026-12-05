package com.google.android.play.core.appupdate.internal;

import android.os.Process;
import defpackage.w;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f22638a;

    static {
        new HashSet(Arrays.asList("app_update", "review"));
        new HashSet(Arrays.asList("native", "unity"));
        f22638a = new HashMap();
        w.l("UID: [", "]  PID: [", Process.myUid(), Process.myPid(), "] ").concat("PlayCoreVersion");
    }

    public static synchronized Map a() {
        HashMap map;
        try {
            map = f22638a;
            if (!map.containsKey("app_update")) {
                HashMap map2 = new HashMap();
                map2.put("java", 11004);
                map.put("app_update", map2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) map.get("app_update");
    }
}
