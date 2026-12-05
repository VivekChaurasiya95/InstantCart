package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.compose.runtime.h1;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67318a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ a(int i2, h1 h1Var) {
        this.f67318a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67318a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                h1Var.setValue(Boolean.TRUE);
                break;
            case 1:
                h1Var.setValue(Boolean.TRUE);
                break;
            case 2:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.widget.discovery.card.compose.kit.e.f70416a);
                break;
            case 3:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.widget.discovery.card.compose.kit.i.f70423a);
                break;
            case 4:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.widget.discovery.card.compose.kit.h.f70422a);
                break;
            case 5:
                h1Var.setValue(Boolean.TRUE);
                break;
            case 6:
                h1Var.setValue(Boolean.TRUE);
                break;
            case 7:
                h1Var.setValue(Boolean.FALSE);
                break;
            case 8:
                h1Var.setValue(Boolean.TRUE);
                break;
            case 9:
                h1Var.setValue(Boolean.TRUE);
                break;
            case 10:
                h1Var.setValue(Boolean.FALSE);
                break;
            case 11:
                h1Var.setValue(SpotlightDismissReason.BACK_PRESS);
                break;
            default:
                h1Var.setValue(Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }
}
