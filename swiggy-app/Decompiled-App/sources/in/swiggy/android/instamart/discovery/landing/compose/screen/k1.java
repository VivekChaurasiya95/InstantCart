package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53779a;
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y b;

    public /* synthetic */ k1(androidx.compose.foundation.lazy.grid.y yVar, int i2) {
        this.f53779a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f53779a;
        androidx.compose.foundation.lazy.grid.y yVar = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(yVar.f3882d.a());
            case 1:
                return Integer.valueOf(yVar.f3882d.b());
            case 2:
                return Boolean.valueOf(!yVar.f3886h.a());
            case 3:
                androidx.compose.foundation.lazy.grid.p pVarH = yVar.h();
                androidx.compose.foundation.lazy.grid.q qVar = (androidx.compose.foundation.lazy.grid.q) CollectionsKt.d0(pVarH.f3849m);
                return new Pair(Integer.valueOf(qVar != null ? qVar.f3850a : -1), Integer.valueOf(pVarH.p));
            default:
                return Boolean.valueOf(yVar.f3886h.a());
        }
    }
}
