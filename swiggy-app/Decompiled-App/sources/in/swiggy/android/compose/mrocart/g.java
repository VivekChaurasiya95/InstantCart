package in.swiggy.android.compose.mrocart;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33784a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ g(int i2, Function0 function0) {
        this.f33784a = i2;
        this.b = function0;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        int i2 = this.f33784a;
        Function0 function0 = this.b;
        lifecycleOwner.getClass();
        switch (i2) {
            case 0:
                lifecycleOwner.getLifecycle().removeObserver(this);
                function0.invoke();
                break;
            default:
                lifecycleOwner.getLifecycle().removeObserver(this);
                function0.invoke();
                break;
        }
    }
}
