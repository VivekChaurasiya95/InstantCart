package in.swiggy.android.widget.menu.header.compose;

import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.w0;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75634a;
    public final /* synthetic */ m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f75635c;

    public /* synthetic */ r(m1 m1Var, y2 y2Var, int i2) {
        this.f75634a = i2;
        this.b = m1Var;
        this.f75635c = y2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f75634a;
        y2 y2Var = this.f75635c;
        m1 m1Var = this.b;
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        switch (i2) {
            case 0:
                w0Var.b(m1Var.J ? ((Number) y2Var.getValue()).floatValue() : 1.0f);
                break;
            case 1:
                w0Var.b(m1Var.J ? ((Number) y2Var.getValue()).floatValue() : 1.0f);
                break;
            default:
                w0Var.b(m1Var.J ? ((Number) y2Var.getValue()).floatValue() : 1.0f);
                break;
        }
        return Unit.f87273a;
    }
}
