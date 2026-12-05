package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.c0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4645a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ t(int i2, h1 h1Var) {
        this.f4645a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4645a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                h1Var.setValue((c0) obj);
                break;
            default:
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                yVar.getClass();
                h1Var.setValue(yVar);
                break;
        }
        return Unit.f87273a;
    }
}
