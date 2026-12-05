package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5423a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5424c;

    public /* synthetic */ a1(int i2, Object obj, Object obj2) {
        this.f5423a = i2;
        this.b = obj;
        this.f5424c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.compose.runtime.z1 z1Var;
        int i2 = this.f5423a;
        Object obj = this.f5424c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return new c1((DrawerValue) obj2, (Function1) obj);
            default:
                p3 p3Var = (p3) obj2;
                h1 h1Var = (h1) obj;
                if (!Intrinsics.e(p3Var, h1Var.f5629a)) {
                    kotlin.collections.f0.A(h1Var.b, new androidx.compose.foundation.o1(p3Var, 17));
                    androidx.compose.runtime.y1 y1Var = h1Var.f5630c;
                    if (y1Var != null && (z1Var = y1Var.f6837a) != null) {
                        z1Var.c(y1Var, null);
                    }
                }
                return Unit.f87273a;
        }
    }
}
