package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36792a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f36794d;

    public /* synthetic */ o(y2 y2Var, h1 h1Var, h1 h1Var2, int i2) {
        this.f36792a = i2;
        this.b = y2Var;
        this.f36793c = h1Var;
        this.f36794d = h1Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f36792a;
        h1 h1Var = this.f36794d;
        h1 h1Var2 = this.f36793c;
        y2 y2Var = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    ((Function1) h1Var.getValue()).invoke(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 1:
                if (((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    ((Function1) h1Var.getValue()).invoke(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 2:
                if (((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    ((Function1) h1Var.getValue()).invoke(Boolean.TRUE);
                }
                return Unit.f87273a;
            default:
                Regex regex = t.f36827a;
                return Boolean.valueOf(((Boolean) h1Var2.getValue()).booleanValue() && ((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue());
        }
    }
}
