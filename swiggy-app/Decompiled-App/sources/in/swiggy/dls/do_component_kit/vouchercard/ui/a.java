package in.swiggy.dls.do_component_kit.vouchercard.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83347a;
    public final /* synthetic */ in.swiggy.dls.do_component_kit.vouchercard.datamodel.e b;

    public /* synthetic */ a(in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar, int i2) {
        this.f83347a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f83347a;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar = this.b;
        switch (i2) {
            case 0:
                int i3 = DetailHalfCardView.t;
                eVar.f83319i.invoke();
                break;
            case 1:
                int i4 = DetailHalfCardView.t;
                eVar.f83320j.invoke();
                break;
            case 2:
                int i5 = DetailHalfCardView.t;
                Function0 function0 = eVar.R;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                Function0 function1 = eVar.R;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
        return Unit.f87273a;
    }
}
