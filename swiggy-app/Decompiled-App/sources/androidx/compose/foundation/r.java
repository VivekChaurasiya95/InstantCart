package androidx.compose.foundation;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements kotlinx.coroutines.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f4453a;
    public final /* synthetic */ kotlinx.coroutines.d0 b;

    public r(s sVar, kotlinx.coroutines.d0 d0Var) {
        this.f4453a = sVar;
        this.b = d0Var;
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }
}
