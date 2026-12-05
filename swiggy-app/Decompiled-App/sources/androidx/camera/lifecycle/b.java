package androidx.camera.lifecycle;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.u;
import androidx.camera.core.l;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements LifecycleObserver, l {
    public final LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.internal.f f1960c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1959a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1961d = false;

    public b(LifecycleOwner lifecycleOwner, androidx.camera.core.internal.f fVar) {
        this.b = lifecycleOwner;
        this.f1960c = fVar;
        if (lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            fVar.d();
        } else {
            fVar.s();
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // androidx.camera.core.l
    public final t a() {
        return this.f1960c.p;
    }

    @Override // androidx.camera.core.l
    public final u b() {
        return this.f1960c.q;
    }

    public final LifecycleOwner c() {
        LifecycleOwner lifecycleOwner;
        synchronized (this.f1959a) {
            lifecycleOwner = this.b;
        }
        return lifecycleOwner;
    }

    public final List d() {
        List listUnmodifiableList;
        synchronized (this.f1959a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f1960c.w());
        }
        return listUnmodifiableList;
    }

    public final void j() {
        synchronized (this.f1959a) {
            try {
                if (this.f1961d) {
                    return;
                }
                onStop(this.b);
                this.f1961d = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        synchronized (this.f1959a) {
            androidx.camera.core.internal.f fVar = this.f1960c;
            fVar.z((ArrayList) fVar.w());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        this.f1960c.f1661a.g(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        this.f1960c.f1661a.g(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        synchronized (this.f1959a) {
            try {
                if (!this.f1961d) {
                    this.f1960c.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        synchronized (this.f1959a) {
            try {
                if (!this.f1961d) {
                    this.f1960c.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        synchronized (this.f1959a) {
            try {
                if (this.f1961d) {
                    this.f1961d = false;
                    if (this.b.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                        onStart(this.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
