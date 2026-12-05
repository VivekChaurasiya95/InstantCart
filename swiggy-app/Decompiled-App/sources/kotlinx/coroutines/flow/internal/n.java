package kotlinx.coroutines.flow.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends kotlinx.coroutines.internal.q {
    @Override // kotlinx.coroutines.m1
    public final boolean B(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return x(th);
    }
}
