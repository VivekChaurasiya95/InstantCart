package in.swiggy.android.reels.fragment;

import in.swiggy.android.reels.model.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62455a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f62455a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f62455a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                if (eVar.p) {
                    eVar.f62464l = false;
                    eVar.G.f(true);
                    eVar.R3(g.f62472a);
                    eVar.R.clear();
                    ((in.swiggy.android.pagination.d) eVar.S.getF87262a()).g();
                    eVar.Z3();
                }
                break;
            default:
                eVar.f62464l = true;
                break;
        }
        return Unit.f87273a;
    }
}
