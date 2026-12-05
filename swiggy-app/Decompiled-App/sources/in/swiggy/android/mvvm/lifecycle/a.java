package in.swiggy.android.mvvm.lifecycle;

import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements in.swiggy.android.mvvm.base.a {
    private WeakReference<LifecycleOwner> lifecycleOwner;

    public final WeakReference<LifecycleOwner> getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public /* bridge */ void onRelease() {
    }

    public final void setLifecycleOwner(WeakReference<LifecycleOwner> weakReference) {
        this.lifecycleOwner = weakReference;
    }
}
