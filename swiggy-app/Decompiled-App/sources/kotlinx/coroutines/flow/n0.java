package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88058a;

    @Override // kotlinx.coroutines.flow.m0
    public final g a(kotlinx.coroutines.flow.internal.v vVar) {
        switch (this.f88058a) {
            case 0:
                return new j(SharingCommand.START, 1);
            default:
                return new j(vVar, 2);
        }
    }

    public final String toString() {
        switch (this.f88058a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
