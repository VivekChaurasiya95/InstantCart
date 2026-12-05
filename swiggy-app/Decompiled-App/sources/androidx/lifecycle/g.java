package androidx.lifecycle;

import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10876a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f10876a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = this.f10876a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                LifecycleKt$eventFlow$1.invokeSuspend$lambda$0((n) obj, lifecycleOwner, event);
                break;
            default:
                Lifecycle._get_currentStateFlow_$lambda$0((q0) obj, lifecycleOwner, event);
                break;
        }
    }
}
