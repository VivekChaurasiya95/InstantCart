package in.swiggy.android.widget.menu.filter.badge.compose;

import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75198a;
    public final /* synthetic */ in.swiggy.android.widget.menu.filter.badge.compose.kit.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f75199c;

    public /* synthetic */ d(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, String str, int i2) {
        this.f75198a = i2;
        this.b = lVar;
        this.f75199c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f75198a;
        String str = this.f75199c;
        in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar = this.b;
        b0 b0Var = (b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                y.h(b0Var, lVar.b);
                y.o(b0Var, str);
                break;
            default:
                b0Var.getClass();
                y.h(b0Var, lVar.b);
                y.o(b0Var, str);
                break;
        }
        return Unit.f87273a;
    }
}
