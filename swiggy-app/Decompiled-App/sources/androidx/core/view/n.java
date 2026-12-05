package androidx.core.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9973a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f9974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9975d;

    public /* synthetic */ n(Object obj, Serializable serializable, Object obj2, int i2) {
        this.f9973a = i2;
        this.b = obj;
        this.f9974c = serializable;
        this.f9975d = obj2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = this.f9973a;
        Object obj = this.f9975d;
        Serializable serializable = this.f9974c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                q qVar = (q) obj2;
                Lifecycle.State state = (Lifecycle.State) serializable;
                s sVar = (s) obj;
                qVar.getClass();
                Runnable runnable = qVar.f9987a;
                CopyOnWriteArrayList copyOnWriteArrayList = qVar.b;
                if (event == Lifecycle.Event.upTo(state)) {
                    copyOnWriteArrayList.add(sVar);
                    runnable.run();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    qVar.b(sVar);
                } else if (event == Lifecycle.Event.downFrom(state)) {
                    copyOnWriteArrayList.remove(sVar);
                    runnable.run();
                }
                break;
            case 1:
                LifecycleEffectKt.LifecycleStartEffectImpl$lambda$0$0$0((LifecycleStartStopEffectScope) obj2, (Ref$ObjectRef) serializable, (Function1) obj, lifecycleOwner, event);
                break;
            default:
                LifecycleEffectKt.LifecycleResumeEffectImpl$lambda$0$0$0((LifecycleResumePauseEffectScope) obj2, (Ref$ObjectRef) serializable, (Function1) obj, lifecycleOwner, event);
                break;
        }
    }
}
