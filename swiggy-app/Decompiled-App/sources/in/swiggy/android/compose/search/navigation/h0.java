package in.swiggy.android.compose.search.navigation;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36374a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36375c;

    public /* synthetic */ h0(h1 h1Var, y2 y2Var) {
        this.f36374a = 0;
        this.f36375c = h1Var;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f36374a;
        boolean z = false;
        h1 h1Var = this.f36375c;
        y2 y2Var = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) h1Var.getValue();
                bool.getClass();
                return new Pair(bool, ((f1) y2Var.getValue()).b);
            case 1:
                if (((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((in.swiggy.android.compose.search.result.filters.f) h1Var.getValue()).f36706e.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                if (((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                if (((Boolean) y2Var.getValue()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                return Unit.f87273a;
            default:
                if (((Boolean) y2Var.getValue()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ h0(int i2, h1 h1Var, y2 y2Var) {
        this.f36374a = i2;
        this.b = y2Var;
        this.f36375c = h1Var;
    }
}
