package in.swiggy.address.v5.utils;

import androidx.compose.runtime.h1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29212a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f29212a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = this.f29212a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                lifecycleOwner.getClass();
                event.getClass();
                ((Function2) obj).invoke(lifecycleOwner, event);
                break;
            default:
                h1 h1Var = (h1) obj;
                lifecycleOwner.getClass();
                event.getClass();
                if (event == Lifecycle.Event.ON_RESUME) {
                    h1Var.setValue(Boolean.FALSE);
                }
                break;
        }
    }
}
