package in.swiggy.android.commonsui.ui.arch;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.j;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32397a;
    public Object b;

    public g() {
        this.f32397a = 0;
        this.b = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        int i2 = this.f32397a;
        lifecycleOwner.getClass();
        switch (i2) {
            case 0:
                this.b = null;
                break;
            default:
                ((androidx.work.impl.model.e) this.b).b = null;
                break;
        }
    }

    public g(androidx.work.impl.model.e eVar) {
        this.f32397a = 1;
        this.b = eVar;
    }
}
