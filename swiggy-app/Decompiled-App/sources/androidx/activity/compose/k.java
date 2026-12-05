package androidx.activity.compose;

import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements LifecycleStopOrDisposeEffectResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f147a;

    public k(LifecycleStartStopEffectScope lifecycleStartStopEffectScope, n nVar) {
        this.f147a = nVar;
    }

    @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
    public final void runStopOrDisposeEffect() {
        n nVar = this.f147a;
        nVar.f151a.setEnabled(false);
        nVar.b.g(false);
    }
}
