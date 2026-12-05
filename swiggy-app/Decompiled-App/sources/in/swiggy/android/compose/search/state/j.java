package in.swiggy.android.compose.search.state;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37514a;
    public final /* synthetic */ l b;

    public /* synthetic */ j(l lVar, int i2) {
        this.f37514a = i2;
        this.b = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f37514a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.h4();
                in.swiggy.android.commonapp.search.compose.result.overlays.k kVar = lVar.f37525m;
                boolean z = kVar.f31646i;
                if (!z) {
                    kVar.f31643f.f42624a++;
                    if (!z) {
                        kVar.f31639a.f();
                    }
                }
                return Unit.f87273a;
            case 1:
                return lVar.t.f34586c;
            case 2:
                return lVar.t.f34586c;
            case 3:
                return lVar.t.f34596m;
            default:
                return Boolean.valueOf(!lVar.x && lVar.C);
        }
    }
}
