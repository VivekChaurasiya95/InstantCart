package androidx.navigation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11058a;
    public final /* synthetic */ q b;

    public /* synthetic */ n(q qVar, int i2) {
        this.f11058a = i2;
        this.b = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f11058a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                androidx.fragment.app.r0 r0Var = qVar.f11084f;
                if (qVar.f11085g) {
                    z = qVar.a() > 1;
                }
                r0Var.setEnabled(z);
                return Unit.f87273a;
            default:
                return new f0(qVar.f11080a, qVar.b.r);
        }
    }
}
