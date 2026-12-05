package androidx.compose.material;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m3 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5747a;
    public final /* synthetic */ p3 b;

    public /* synthetic */ m3(p3 p3Var, int i2) {
        this.f5747a = i2;
        this.b = p3Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f5747a;
        p3 p3Var = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.m mVar = p3Var.f5818d;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(SnackbarResult.Dismissed);
                }
                return Boolean.TRUE;
            default:
                kotlinx.coroutines.m mVar2 = p3Var.f5818d;
                if (mVar2.x()) {
                    kotlin.k kVar2 = Result.b;
                    mVar2.resumeWith(SnackbarResult.ActionPerformed);
                }
                return Unit.f87273a;
        }
    }
}
