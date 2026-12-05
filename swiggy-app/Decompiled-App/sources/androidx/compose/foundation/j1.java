package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3516a;
    public final /* synthetic */ k1 b;

    public /* synthetic */ j1(k1 k1Var, int i2) {
        this.f3516a = i2;
        this.b = k1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f3516a;
        k1 k1Var = this.b;
        switch (i2) {
            case 0:
                k1Var.c1();
                return Unit.f87273a;
            default:
                return new androidx.compose.ui.geometry.b(k1Var.w);
        }
    }
}
