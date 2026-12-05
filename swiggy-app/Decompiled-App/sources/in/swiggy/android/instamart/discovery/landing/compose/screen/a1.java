package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53626a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ a1(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f53626a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f53626a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                h1Var.setValue(bool);
                break;
            default:
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) obj;
                cVar.getClass();
                ((Function1) h1Var.getValue()).invoke(cVar);
                break;
        }
        return Unit.f87273a;
    }
}
