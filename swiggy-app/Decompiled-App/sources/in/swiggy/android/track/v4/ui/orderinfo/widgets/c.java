package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67321a;
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f67322c;

    public /* synthetic */ c(int i2, h1 h1Var, in.swiggy.android.track.v4.data.trackactions.g gVar) {
        this.f67321a = i2;
        this.b = gVar;
        this.f67322c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67321a;
        h1 h1Var = this.f67322c;
        in.swiggy.android.track.v4.data.trackactions.g gVar = this.b;
        switch (i2) {
            case 0:
                if (gVar.f66732g != null) {
                    h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                    in.swiggy.android.orderdetails.viewmodel.account.c cVar = gVar.f66738m;
                    Boolean bool = (Boolean) h1Var.getValue();
                    bool.getClass();
                    cVar.invoke(bool);
                }
                break;
            default:
                gVar.f66736k.invoke();
                h1Var.setValue(Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }
}
