package in.swiggy.android.feature.bottombar;

import androidx.compose.foundation.lazy.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47766a;
    public final /* synthetic */ b0 b;

    public /* synthetic */ d(int i2, b0 b0Var) {
        this.f47766a = i2;
        this.b = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f47766a;
        b0 b0Var = this.b;
        Boolean bool = (Boolean) obj;
        bool.getClass();
        switch (i2) {
            case 0:
                b0Var.invoke(bool);
                break;
            default:
                b0Var.invoke(bool);
                break;
        }
        return Unit.f87273a;
    }
}
