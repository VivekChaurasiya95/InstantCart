package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4007a;
    public final /* synthetic */ k1 b;

    public /* synthetic */ i1(k1 k1Var, int i2) {
        this.f4007a = i2;
        this.b = k1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f4007a;
        k1 k1Var = this.b;
        switch (i2) {
            case 0:
                return Float.valueOf(k1Var.p.g());
            case 1:
                return Float.valueOf(k1Var.p.i());
            default:
                return Float.valueOf(k1Var.p.l() - k1Var.p.h());
        }
    }
}
