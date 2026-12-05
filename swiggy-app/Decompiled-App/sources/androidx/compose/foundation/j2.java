package androidx.compose.foundation;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3517a;
    public final /* synthetic */ l2 b;

    public /* synthetic */ j2(l2 l2Var, int i2) {
        this.f3517a = i2;
        this.b = l2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f3517a;
        boolean z = false;
        l2 l2Var = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(l2Var.g() < l2Var.f());
            case 1:
                return Boolean.valueOf(l2Var.g() > 0);
            case 2:
                return Boolean.valueOf(l2Var.g() > 0);
            case 3:
                return new Pair(Integer.valueOf(l2Var.g()), Boolean.valueOf(l2Var.f3534g.a()));
            case 4:
                if (l2Var.f() > 0 && l2Var.g() < l2Var.f()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (l2Var.f() > 0 && l2Var.g() < l2Var.f()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
