package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.core.os.g f11408h = new androidx.core.os.g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.home.e1 f11409a;
    public final f2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.core.os.g f11410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f11411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f11412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f11413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11414g;

    public d(v0 v0Var, b bVar) {
        in.swiggy.android.mvvm.home.e1 e1Var = new in.swiggy.android.mvvm.home.e1(v0Var);
        synchronized (b.f11386a) {
            try {
                if (b.b == null) {
                    b.b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this(e1Var, new f2(b.b, bVar));
    }

    public final void a(Runnable runnable) {
        Iterator it = this.f11411d.iterator();
        while (it.hasNext()) {
            k0 k0Var = ((j0) it.next()).f11486a;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void b(List list, Runnable runnable) {
        int i2 = this.f11414g + 1;
        this.f11414g = i2;
        List list2 = this.f11412e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        in.swiggy.android.mvvm.home.e1 e1Var = this.f11409a;
        if (list == null) {
            int size = list2.size();
            this.f11412e = null;
            this.f11413f = Collections.EMPTY_LIST;
            e1Var.e(0, size);
            a(runnable);
            return;
        }
        if (list2 != null) {
            ((Executor) this.b.f11454a).execute(new androidx.fragment.app.w1(this, list2, list, i2, runnable));
            return;
        }
        this.f11412e = list;
        this.f11413f = Collections.unmodifiableList(list);
        e1Var.d(0, list.size());
        a(runnable);
    }

    public d(in.swiggy.android.mvvm.home.e1 e1Var, f2 f2Var) {
        this.f11411d = new CopyOnWriteArrayList();
        this.f11413f = Collections.EMPTY_LIST;
        this.f11409a = e1Var;
        this.b = f2Var;
        this.f11410c = f11408h;
    }
}
