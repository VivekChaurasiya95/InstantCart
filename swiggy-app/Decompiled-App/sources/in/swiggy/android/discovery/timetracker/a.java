package in.swiggy.android.discovery.timetracker;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f42622a = new HashMap();
    public final HashMap b = new HashMap();

    public final void a(String str) {
        str.getClass();
        this.b.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void b(String str) {
        str.getClass();
        HashMap map = this.b;
        Long l2 = (Long) map.get(str);
        if (l2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l2.longValue();
            str.getClass();
            HashMap map2 = this.f42622a;
            Object obj = map2.get(str);
            if (obj == null) {
                obj = 0L;
            }
            map2.put(str, Long.valueOf(((Number) obj).longValue() + jCurrentTimeMillis));
        }
        map.remove(str);
    }
}
