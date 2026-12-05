package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69862a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f69863c;

    public /* synthetic */ d(boolean z, Object obj, int i2) {
        this.f69862a = i2;
        this.b = z;
        this.f69863c = obj;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f69862a;
        Object obj = this.f69863c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                if (z) {
                    ((Function1) ((androidx.compose.runtime.h1) obj).getValue()).invoke(null);
                }
                break;
            default:
                if (z) {
                    ((Function1) obj).invoke(null);
                }
                break;
        }
    }
}
