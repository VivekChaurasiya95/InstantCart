package androidx.compose.foundation.selection;

import androidx.compose.ui.autofill.r;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4501a;
    public final /* synthetic */ b0 b;

    public /* synthetic */ i(b0 b0Var, int i2) {
        this.f4501a = i2;
        this.b = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4501a;
        boolean z = false;
        b0 b0Var = this.b;
        r rVar = (r) obj;
        switch (i2) {
            case 0:
                Boolean boolA = ((androidx.compose.ui.autofill.g) rVar).a();
                if (boolA != null) {
                    y.p(b0Var, boolA.booleanValue() ? ToggleableState.On : ToggleableState.Off);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                Boolean boolA2 = ((androidx.compose.ui.autofill.g) rVar).a();
                if (boolA2 != null) {
                    y.p(b0Var, boolA2.booleanValue() ? ToggleableState.On : ToggleableState.Off);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
