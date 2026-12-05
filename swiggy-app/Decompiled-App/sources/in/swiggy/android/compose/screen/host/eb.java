package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class eb implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34875a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ eb(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f34875a = i2;
        this.b = h1Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f34875a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                h1Var.setValue(bool);
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                h1Var.setValue(bool2);
                break;
            default:
                ((Function1) h1Var.getValue()).invoke((xf) obj);
                break;
        }
        return Unit.f87273a;
    }
}
