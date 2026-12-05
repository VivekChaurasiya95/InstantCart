package in.swiggy.android.fragments.actionButton;

import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.mndutils.navigation.v1;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51361a;
    public final /* synthetic */ ActionButtonDialogFragment b;

    public /* synthetic */ b(ActionButtonDialogFragment actionButtonDialogFragment, int i2) {
        this.f51361a = i2;
        this.b = actionButtonDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String type;
        int i2 = this.f51361a;
        ActionButtonDialogFragment actionButtonDialogFragment = this.b;
        switch (i2) {
            case 0:
                e eVar = ActionButtonDialogFragment.g2;
                if (((Boolean) obj).booleanValue()) {
                    actionButtonDialogFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            case 1:
                u4 u4Var = (u4) obj;
                e eVar2 = ActionButtonDialogFragment.g2;
                u4Var.getClass();
                if (u4Var instanceof v1) {
                    in.swiggy.android.discovery.services.a aVar = actionButtonDialogFragment.e2;
                    if (aVar == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    aVar.l(((v1) u4Var).f57405a);
                }
                return Unit.f87273a;
            default:
                CTA cta = (CTA) obj;
                k kVar = actionButtonDialogFragment.c2;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                if (cta == null || (type = cta.getType()) == null) {
                    type = "deeplink";
                }
                k.v(kVar, type, cta != null ? cta.getLink() : null, null, 4);
                actionButtonDialogFragment.dismissAllowingStateLoss();
                return Unit.f87273a;
        }
    }
}
