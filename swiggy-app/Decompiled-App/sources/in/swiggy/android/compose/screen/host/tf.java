package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class tf implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f35654a;
    public final /* synthetic */ in.swiggy.android.widget.menu.cross.sell.compose.kit.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.k0 f35655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f35656d;

    public tf(in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar) {
        this.f35654a = aVar;
        this.b = rVar;
        this.f35655c = k0Var;
        this.f35656d = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
            this.f35654a.a(this.b, this.f35655c, this.f35656d, i0Var, 4144);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
