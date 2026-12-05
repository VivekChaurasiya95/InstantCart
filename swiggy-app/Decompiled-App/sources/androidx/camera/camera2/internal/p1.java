package androidx.camera.camera2.internal;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 implements androidx.camera.core.impl.utils.futures.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1161a;
    public final Object b;

    public p1(androidx.camera.core.impl.utils.executor.k kVar) {
        this.f1161a = 3;
        this.b = new AtomicInteger(0);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        m2 m2Var;
        switch (this.f1161a) {
            case 0:
                synchronized (((r1) this.b).f1194a) {
                    try {
                        ((r1) this.b).f1196d.q();
                        int iOrdinal = ((r1) this.b).f1201i.ordinal();
                        if ((iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 6) && !(th instanceof CancellationException)) {
                            in.swiggy.android.instamart_widgets.di.b.i0("CaptureSession", "Opening session with fail " + ((r1) this.b).f1201i, th);
                            ((r1) this.b).d();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                m2 m2Var2 = (m2) this.b;
                synchronized (m2Var2.f1135a) {
                    try {
                        List list = m2Var2.f1144k;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((androidx.camera.core.impl.h0) it.next()).b();
                            }
                            m2Var2.f1144k = null;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                m2Var2.u.r();
                f2 f2Var = m2Var2.b;
                Iterator it2 = f2Var.S().iterator();
                while (it2.hasNext() && (m2Var = (m2) it2.next()) != m2Var2) {
                    synchronized (m2Var.f1135a) {
                        try {
                            List list2 = m2Var.f1144k;
                            if (list2 != null) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    ((androidx.camera.core.impl.h0) it3.next()).b();
                                }
                                m2Var.f1144k = null;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    m2Var.u.r();
                }
                synchronized (f2Var.b) {
                    ((LinkedHashSet) f2Var.f1070e).remove(m2Var2);
                    break;
                }
                return;
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.f1161a) {
            case 0:
                break;
            default:
                break;
        }
    }

    public /* synthetic */ p1(Object obj, int i2) {
        this.f1161a = i2;
        this.b = obj;
    }

    public p1() {
        this.f1161a = 1;
        this.b = new Object();
    }
}
