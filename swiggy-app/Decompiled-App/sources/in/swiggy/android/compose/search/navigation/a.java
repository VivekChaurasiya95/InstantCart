package in.swiggy.android.compose.search.navigation;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36330a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ a(int i2, h1 h1Var) {
        this.f36330a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f36330a;
        in.swiggy.android.compose.search.core.u uVar = in.swiggy.android.compose.search.core.u.f36146a;
        in.swiggy.android.compose.search.core.q qVar = in.swiggy.android.compose.search.core.q.f36138a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                ((j) h1Var.getValue()).b.invoke(qVar);
                return Unit.f87273a;
            case 1:
                ((j) h1Var.getValue()).b.invoke(uVar);
                return Unit.f87273a;
            case 2:
                Boolean bool = (Boolean) ((Function0) h1Var.getValue()).invoke();
                bool.getClass();
                return bool;
            case 3:
                ((j) h1Var.getValue()).b.invoke(qVar);
                return Unit.f87273a;
            case 4:
                ((j) h1Var.getValue()).b.invoke(uVar);
                return Unit.f87273a;
            case 5:
                ((j) h1Var.getValue()).b.invoke(in.swiggy.android.compose.search.core.i.f36112a);
                return Unit.f87273a;
            default:
                ((j) h1Var.getValue()).b.invoke(qVar);
                return Unit.f87273a;
        }
    }
}
