package in.swiggy.android.widget.unserviceable.restaurant.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import in.swiggy.android.compose.search.navigation.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78958a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f78959c;

    public /* synthetic */ e(int i2, h1 h1Var, y2 y2Var) {
        this.f78958a = i2;
        this.b = y2Var;
        this.f78959c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f78958a;
        h1 h1Var = this.f78959c;
        y2 y2Var = this.b;
        switch (i2) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.e(b0Var, null, new h0(4, h1Var, y2Var));
                break;
            default:
                if (((Boolean) y2Var.getValue()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                break;
        }
        return Unit.f87273a;
    }
}
