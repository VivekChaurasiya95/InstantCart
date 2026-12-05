package androidx.camera.core.impl.utils.futures;

import androidx.appcompat.app.y;
import androidx.appcompat.widget.s0;
import in.swiggy.android.network.interceptors.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements com.google.common.util.concurrent.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1595a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f1597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1598e = v.p(new com.airbnb.lottie.network.d(this, 9));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.concurrent.futures.j f1599f;

    public n(ArrayList arrayList, boolean z, androidx.camera.core.impl.utils.executor.a aVar) {
        this.f1595a = arrayList;
        this.b = new ArrayList(arrayList.size());
        this.f1596c = z;
        this.f1597d = new AtomicInteger(arrayList.size());
        addListener(new y(this, 6), in.swiggy.android.dodineoutwidgets.di.a.m());
        if (this.f1595a.isEmpty()) {
            this.f1599f.b(new ArrayList(this.b));
            return;
        }
        for (int i2 = 0; i2 < this.f1595a.size(); i2++) {
            this.b.add(null);
        }
        ArrayList arrayList2 = this.f1595a;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            com.google.common.util.concurrent.j jVar = (com.google.common.util.concurrent.j) arrayList2.get(i3);
            jVar.addListener(new s0(this, i3, jVar), aVar);
        }
    }

    @Override // com.google.common.util.concurrent.j
    public final void addListener(Runnable runnable, Executor executor) {
        this.f1598e.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ArrayList arrayList = this.f1595a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.google.common.util.concurrent.j) it.next()).cancel(z);
            }
        }
        return this.f1598e.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        ArrayList<com.google.common.util.concurrent.j> arrayList = this.f1595a;
        if (arrayList != null && !isDone()) {
            loop0: for (com.google.common.util.concurrent.j jVar : arrayList) {
                while (!jVar.isDone()) {
                    try {
                        jVar.get();
                    } catch (Error e2) {
                        throw e2;
                    } catch (InterruptedException e3) {
                        throw e3;
                    } catch (Throwable unused) {
                        if (this.f1596c) {
                            return (List) this.f1598e.b.get();
                        }
                    }
                }
            }
        }
        return (List) this.f1598e.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1598e.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1598e.b.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        return (List) this.f1598e.b.get(j2, timeUnit);
    }
}
