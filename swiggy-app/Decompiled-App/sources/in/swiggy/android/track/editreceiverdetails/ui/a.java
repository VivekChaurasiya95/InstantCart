package in.swiggy.android.track.editreceiverdetails.ui;

import in.swiggy.android.track.editreceiverdetails.data.EditReceiverState;
import in.swiggy.android.track.editreceiverdetails.data.HalfCardDismissEntryPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66321a;
    public final /* synthetic */ in.swiggy.android.track.editreceiverdetails.handlers.a b;

    public /* synthetic */ a(in.swiggy.android.track.editreceiverdetails.handlers.a aVar, int i2) {
        this.f66321a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f66321a;
        in.swiggy.android.track.editreceiverdetails.handlers.a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.a(HalfCardDismissEntryPoint.SUCCESS_OKAY_CTA);
                break;
            case 1:
                aVar.a(HalfCardDismissEntryPoint.DEFAULT);
                break;
            case 2:
                aVar.a(HalfCardDismissEntryPoint.ERROR_OKAY_CTA);
                break;
            case 3:
                in.swiggy.android.track.editreceiverdetails.viewmodel.b bVar = aVar.f66314a;
                in.swiggy.android.doutils.e eVarT3 = bVar.T3();
                String str = bVar.u;
                String strV3 = bVar.V3();
                String str2 = bVar.x;
                if (str2 == null) {
                    str2 = "track_v4";
                }
                in.swiggy.android.doutils.e.c(eVarT3, "click-help-receiver-details-change-fail", str, strV3, str2);
                q0 q0Var = bVar.f66354k;
                String str3 = bVar.u;
                if (str3 == null) {
                    str3 = "";
                }
                EditReceiverState.RedirectHelp redirectHelp = new EditReceiverState.RedirectHelp(str3);
                q0Var.getClass();
                q0Var.l(null, redirectHelp);
                break;
            default:
                aVar.a(HalfCardDismissEntryPoint.DEFAULT);
                break;
        }
        return Unit.f87273a;
    }
}
