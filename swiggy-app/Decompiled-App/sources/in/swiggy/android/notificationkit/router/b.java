package in.swiggy.android.notificationkit.router;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f60439a = new ConcurrentHashMap();

    public static final a a(String str) {
        if (str == null) {
            return null;
        }
        return (a) f60439a.get(str);
    }
}
