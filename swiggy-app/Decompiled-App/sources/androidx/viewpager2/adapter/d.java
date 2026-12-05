package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.appcompat.app.y;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f12259a;
    public final /* synthetic */ y b;

    public d(Handler handler, y yVar) {
        this.f12259a = handler;
        this.b = yVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f12259a.removeCallbacks(this.b);
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
