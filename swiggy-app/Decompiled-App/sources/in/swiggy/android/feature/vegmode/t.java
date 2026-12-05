package in.swiggy.android.feature.vegmode;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50617a;
    public final /* synthetic */ u b;

    public /* synthetic */ t(u uVar, int i2) {
        this.f50617a = i2;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50617a;
        b bVar = b.f50581a;
        u uVar = this.b;
        switch (i2) {
            case 0:
                q0 q0Var = uVar.f50629m;
                q0Var.getClass();
                q0Var.l(null, bVar);
                return Unit.f87273a;
            case 1:
                q0 q0Var2 = uVar.f50629m;
                q0Var2.getClass();
                q0Var2.l(null, bVar);
                return Unit.f87273a;
            case 2:
                return Boolean.valueOf(com.facebook.appevents.j.O(uVar.f50621e.getValue("disable_veg_mode_end_transition"), false) ? uVar.f50622f.b() : false);
            default:
                return ((in.swiggy.android.commons.utils.contextservice.b) uVar.f50618a).s();
        }
    }
}
