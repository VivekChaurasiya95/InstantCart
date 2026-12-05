package in.swiggy.android.dovoucher.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47538a;
    public final /* synthetic */ j b;

    public /* synthetic */ h(j jVar, int i2) {
        this.f47538a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f47538a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(jVar.I0().n(in.swiggy.android.commonsui.ui.g.dimen_180dp));
            case 1:
                return Integer.valueOf(jVar.I0().n(in.swiggy.android.commonsui.ui.g.dimen_270dp));
            case 2:
                jVar.T0();
                return Unit.f87273a;
            default:
                jVar.F0();
                return Unit.f87273a;
        }
    }
}
