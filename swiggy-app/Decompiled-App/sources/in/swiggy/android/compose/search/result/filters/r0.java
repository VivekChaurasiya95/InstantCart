package in.swiggy.android.compose.search.result.filters;

import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36823a;
    public final /* synthetic */ Ref$BooleanRef b;

    public /* synthetic */ r0(Ref$BooleanRef ref$BooleanRef, int i2) {
        this.f36823a = i2;
        this.b = ref$BooleanRef;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f36823a;
        Ref$BooleanRef ref$BooleanRef = this.b;
        switch (i2) {
            case 0:
                ref$BooleanRef.f87424a = true;
                break;
            case 1:
                ref$BooleanRef.f87424a = false;
                break;
            default:
                ref$BooleanRef.f87424a = true;
                break;
        }
    }
}
