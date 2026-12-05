package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4902a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ l0(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f4902a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f4902a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) h1Var.getValue();
                bool.booleanValue();
                return bool;
            default:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) h1Var.getValue();
                if (c0Var != null) {
                    return c0Var;
                }
                androidx.compose.foundation.internal.a.d("Required value was null.");
                androidx.work.impl.model.p.e();
                return null;
        }
    }
}
