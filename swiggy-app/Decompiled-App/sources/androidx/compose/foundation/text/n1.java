package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4987a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ n1(q1 q1Var, int i2) {
        this.f4987a = i2;
        this.b = q1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f4987a;
        q1 q1Var = this.b;
        switch (i2) {
            case 0:
                q1Var.b();
                break;
            default:
                q1Var.onCancel();
                break;
        }
        return Unit.f87273a;
    }
}
