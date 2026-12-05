package in.swiggy.android.imCart.customisation;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f52159a = new AtomicInteger(0);
    public static final AtomicInteger b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArrayList f52160c = new CopyOnWriteArrayList();

    public static void a() {
        if (f52159a.getAndUpdate(new a(0)) == 1) {
            b.incrementAndGet();
            Iterator it = f52160c.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }

    public static void b() {
        f52159a.incrementAndGet();
    }
}
