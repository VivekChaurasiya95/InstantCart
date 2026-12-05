package androidx.viewpager2.adapter;

import android.widget.FrameLayout;
import androidx.core.view.x0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f12256a;
    public final /* synthetic */ i b;

    public b(i iVar, j jVar) {
        this.b = iVar;
        this.f12256a = jVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        i iVar = this.b;
        if (iVar.f12269e.isStateSaved()) {
            return;
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
        j jVar = this.f12256a;
        FrameLayout frameLayout = (FrameLayout) jVar.f11577a;
        WeakHashMap weakHashMap = x0.f10008a;
        if (frameLayout.isAttachedToWindow()) {
            iVar.B(jVar);
        }
    }
}
