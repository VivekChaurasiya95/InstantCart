package in.swiggy.android.widget.menu.header.compose;

import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75636a;
    public final /* synthetic */ y2 b;

    public /* synthetic */ s(y2 y2Var, int i2) {
        this.f75636a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f75636a;
        y2 y2Var = this.b;
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        switch (i2) {
            case 0:
                w0Var.b(((Number) y2Var.getValue()).floatValue());
                break;
            case 1:
                w0Var.o(((Number) y2Var.getValue()).floatValue());
                w0Var.t(((Number) y2Var.getValue()).floatValue());
                break;
            case 2:
                w0Var.m(((Number) y2Var.getValue()).floatValue());
                break;
            case 3:
                w0Var.o(((Number) y2Var.getValue()).floatValue());
                w0Var.t(((Number) y2Var.getValue()).floatValue());
                break;
            case 4:
                w0Var.o(((Number) y2Var.getValue()).floatValue());
                w0Var.t(((Number) y2Var.getValue()).floatValue());
                break;
            default:
                w0Var.o(((Number) y2Var.getValue()).floatValue());
                w0Var.t(((Number) y2Var.getValue()).floatValue());
                break;
        }
        return Unit.f87273a;
    }
}
