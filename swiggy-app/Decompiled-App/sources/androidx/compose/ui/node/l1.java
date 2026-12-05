package androidx.compose.ui.node;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l1 implements Comparator {
    public static final l1 b = new l1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7837a;

    public /* synthetic */ l1(int i2) {
        this.f7837a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f7837a) {
            case 0:
                f0 f0Var = (f0) obj;
                f0 f0Var2 = (f0) obj2;
                int iF = Intrinsics.f(f0Var2.q, f0Var.q);
                return iF != 0 ? iF : Intrinsics.f(f0Var.hashCode(), f0Var2.hashCode());
            default:
                f0 f0Var3 = (f0) obj;
                f0 f0Var4 = (f0) obj2;
                int iF2 = Intrinsics.f(f0Var3.q, f0Var4.q);
                return iF2 != 0 ? iF2 : Intrinsics.f(f0Var3.hashCode(), f0Var4.hashCode());
        }
    }
}
