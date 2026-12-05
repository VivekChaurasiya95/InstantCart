package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5235a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ y0(int i2, Function0 function0) {
        this.f5235a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5235a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                return (androidx.compose.ui.geometry.b) function0.invoke();
            case 1:
                ((androidx.sqlite.a) obj).getClass();
                return function0.invoke();
            case 2:
                ((String) obj).getClass();
                return function0.invoke();
            case 3:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                androidx.compose.ui.semantics.y.e(b0Var, null, new com.moengage.core.internal.utils.b(1, function0));
                return Unit.f87273a;
            default:
                obj.getClass();
                return function0.invoke();
        }
    }
}
