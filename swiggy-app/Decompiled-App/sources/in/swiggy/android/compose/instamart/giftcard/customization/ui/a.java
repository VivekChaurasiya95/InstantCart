package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import androidx.compose.ui.graphics.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33247a;
    public final /* synthetic */ p b;

    public /* synthetic */ a(p pVar, int i2) {
        this.f33247a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f33247a;
        p pVar = this.b;
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        switch (i2) {
            case 0:
                w0Var.b(((Number) pVar.b.getValue()).floatValue());
                break;
            case 1:
                w0Var.G((-((Number) pVar.f33312a.getValue()).floatValue()) * 0.58f);
                break;
            default:
                w0Var.G(((Number) pVar.f33312a.getValue()).floatValue());
                break;
        }
        return Unit.f87273a;
    }
}
