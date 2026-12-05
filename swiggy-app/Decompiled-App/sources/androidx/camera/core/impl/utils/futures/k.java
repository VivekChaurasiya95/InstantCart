package androidx.camera.core.impl.utils.futures;

import androidx.appcompat.app.y;
import androidx.camera.core.impl.j0;
import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {
    public static Object a(Future future) {
        in.swiggy.android.feature.logout.a.o(future.isDone(), "Future was expected to be done, " + future);
        return b(future);
    }

    public static Object b(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static m c(Object obj) {
        return obj == null ? m.f1593c : new m(obj, 0);
    }

    public static com.google.common.util.concurrent.j d(com.google.common.util.concurrent.j jVar) {
        jVar.getClass();
        return jVar.isDone() ? jVar : v.p(new g(jVar, 1));
    }

    public static void e(boolean z, com.google.common.util.concurrent.j jVar, androidx.concurrent.futures.j jVar2, androidx.camera.core.impl.utils.executor.a aVar) {
        jVar.getClass();
        jVar2.getClass();
        aVar.getClass();
        jVar.addListener(new j(0, jVar, new j0(jVar2, 1)), aVar);
        if (z) {
            jVar2.a(new y(jVar, 5), in.swiggy.android.dodineoutwidgets.di.a.m());
        }
    }

    public static b f(com.google.common.util.concurrent.j jVar, a aVar, Executor executor) {
        b bVar = new b(aVar, jVar);
        jVar.addListener(bVar, executor);
        return bVar;
    }
}
