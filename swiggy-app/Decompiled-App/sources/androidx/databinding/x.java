package androidx.databinding;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class x implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f10138a;

    public x(z zVar) {
        this.f10138a = new WeakReference(zVar);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        z zVar = (z) this.f10138a.get();
        if (zVar != null) {
            zVar.j();
        }
    }
}
