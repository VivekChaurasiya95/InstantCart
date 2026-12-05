package androidx.compose.foundation.text;

import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5004a;
    public final /* synthetic */ p2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f5005c;

    public /* synthetic */ p(p2 p2Var, Function1 function1, int i2) {
        this.f5004a = i2;
        this.b = p2Var;
        this.f5005c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5004a;
        Function1 function1 = this.f5005c;
        p2 p2Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.text.x0 x0Var = (androidx.compose.ui.text.x0) obj;
                if (p2Var != null) {
                    ((w2) p2Var.f5016a).setValue(x0Var);
                }
                if (function1 != null) {
                    function1.invoke(x0Var);
                }
                return Unit.f87273a;
            default:
                p2Var.f5017c.add(function1);
                return new n2(p2Var, function1);
        }
    }
}
