package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4919a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ m1(q1 q1Var, int i2) {
        this.f4919a = i2;
        this.b = q1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4919a;
        q1 q1Var = this.b;
        switch (i2) {
            case 0:
                q1Var.d(((androidx.compose.ui.geometry.b) obj).f6991a, androidx.compose.foundation.text.selection.v.f5222a);
                break;
            case 1:
                androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) obj;
                q1Var.f(androidx.compose.ui.input.pointer.y.l(qVar, false));
                qVar.a();
                break;
            default:
                androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) obj;
                q1Var.f(androidx.compose.ui.input.pointer.y.l(qVar2, false));
                qVar2.a();
                break;
        }
        return Unit.f87273a;
    }
}
