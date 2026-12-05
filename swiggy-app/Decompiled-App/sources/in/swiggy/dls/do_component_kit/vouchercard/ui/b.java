package in.swiggy.dls.do_component_kit.vouchercard.ui;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83348a;
    public final /* synthetic */ in.swiggy.dls.do_component_kit.vouchercard.datamodel.e b;

    public /* synthetic */ b(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar, int i2) {
        this.f83348a = i2;
        this.b = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f83348a;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = this.b;
        switch (i2) {
            case 0:
                int i3 = DetailHalfCardView.t;
                Function0 function0 = eVar.M;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 1:
                int i4 = DetailHalfCardView.t;
                eVar.L.invoke();
                break;
            default:
                int i5 = DetailHalfCardView.t;
                eVar.K.invoke();
                break;
        }
    }
}
