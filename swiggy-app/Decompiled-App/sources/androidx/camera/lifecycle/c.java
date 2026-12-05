package androidx.camera.lifecycle;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f1962a;
    public final LifecycleOwner b;

    public c(LifecycleOwner lifecycleOwner, d dVar) {
        this.b = lifecycleOwner;
        this.f1962a = dVar;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        d dVar = this.f1962a;
        synchronized (dVar.f1963a) {
            try {
                c cVarC = dVar.c(lifecycleOwner);
                if (cVarC == null) {
                    return;
                }
                dVar.g(lifecycleOwner);
                Iterator it = ((Set) dVar.f1964c.get(cVarC)).iterator();
                while (it.hasNext()) {
                    dVar.b.remove((a) it.next());
                }
                dVar.f1964c.remove(cVarC);
                cVarC.b.getLifecycle().removeObserver(cVarC);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(LifecycleOwner lifecycleOwner) {
        this.f1962a.f(lifecycleOwner);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(LifecycleOwner lifecycleOwner) {
        this.f1962a.g(lifecycleOwner);
    }
}
