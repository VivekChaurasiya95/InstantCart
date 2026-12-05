package in.swiggy.android.commons.utils.imageutil;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f31980a = new ConcurrentHashMap();

    public static ConcurrentHashMap a() {
        return f31980a;
    }

    public static void b(String str) {
        ConcurrentHashMap concurrentHashMap = f31980a;
        if (concurrentHashMap.contains(str)) {
            concurrentHashMap.remove(str);
        }
    }
}
