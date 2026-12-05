package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f8034a;

    public e1(l1 l1Var) {
        this.f8034a = l1Var;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        ((DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1) this.f8034a.b).invoke();
    }
}
