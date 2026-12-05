package in.swiggy.android.feature.menuv2.viewmodel;

import androidx.lifecycle.ViewModel;
import in.swiggy.android.commonsui.ui.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49598a;
    public final /* synthetic */ ViewModel b;

    public /* synthetic */ j(ViewModel viewModel, int i2) {
        this.f49598a = i2;
        this.b = viewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49598a;
        ViewModel viewModel = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) viewModel;
                in.swiggy.android.commons.utils.contextservice.c cVar = kVar.f49603h;
                if (cVar != null) {
                    return in.swiggy.android.commons.utils.contextservice.c.l(cVar, kVar.f49606k, kVar.f49605j, kVar.f49600e.getImageId(), null, 56);
                }
                Intrinsics.l("contextService");
                throw null;
            case 1:
                k kVar2 = (k) viewModel;
                in.swiggy.android.listingkit.handlers.a aVar = kVar2.f49602g;
                if (aVar != null) {
                    aVar.Q0(kVar2.f49599d);
                }
                return Unit.f87273a;
            default:
                return ((g) viewModel).b.getString(n.default_offer_popup_cta_text);
        }
    }
}
