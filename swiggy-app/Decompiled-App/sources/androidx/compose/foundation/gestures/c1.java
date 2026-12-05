package androidx.compose.foundation.gestures;

import androidx.compose.ui.focus.FocusStateImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3346a;
    public final /* synthetic */ e1 b;

    public /* synthetic */ c1(e1 e1Var, int i2) {
        this.f3346a = i2;
        this.b = e1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f3346a;
        e1 e1Var = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(e1Var.n);
            default:
                androidx.compose.ui.focus.z zVar = e1Var.P;
                if (!zVar.f7911a.n) {
                    return null;
                }
                FocusStateImpl focusStateImplF1 = zVar.f1();
                if (!focusStateImplF1.getHasFocus()) {
                    return null;
                }
                if (focusStateImplF1.isFocused()) {
                    return zVar.d1(null);
                }
                androidx.compose.ui.focus.z zVarI = ((androidx.compose.ui.focus.m) androidx.compose.ui.node.k.k(zVar).getFocusOwner()).i();
                if (zVarI != null) {
                    return zVarI.d1(androidx.compose.ui.node.k.i(zVar));
                }
                return null;
        }
    }
}
