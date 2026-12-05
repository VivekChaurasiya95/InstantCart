package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36822a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ r(int i2, h1 h1Var) {
        this.f36822a = i2;
        this.b = h1Var;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f36822a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                h1Var.setValue(Boolean.FALSE);
                break;
            case 1:
                ((Function1) h1Var.getValue()).invoke(Boolean.FALSE);
                break;
            case 2:
                ((Function1) h1Var.getValue()).invoke(Boolean.FALSE);
                break;
            case 3:
                h1Var.setValue(0L);
                break;
            case 4:
                g1 g1Var = (g1) h1Var.getValue();
                if (g1Var != null) {
                    g1Var.e(null);
                }
                break;
            case 5:
                h1Var.setValue(Boolean.FALSE);
                break;
            case 6:
                h1Var.setValue(Boolean.FALSE);
                break;
            default:
                h1Var.setValue(Boolean.TRUE);
                break;
        }
    }
}
