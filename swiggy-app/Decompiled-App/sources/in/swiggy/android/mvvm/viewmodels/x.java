package in.swiggy.android.mvvm.viewmodels;

import in.swiggy.android.mvvm.home.d1;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58240a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ x(a0 a0Var, int i2) {
        this.f58240a = i2;
        this.b = a0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.tejas.oldapi.network.responses.a0 a0Var;
        in.swiggy.android.tejas.oldapi.network.responses.a0 refundStatusDetails;
        in.swiggy.android.tejas.oldapi.network.responses.a0 refundStatusDetails2;
        in.swiggy.android.tejas.oldapi.network.responses.f refundsDetail;
        String link;
        in.swiggy.android.tejas.oldapi.network.responses.g cta;
        in.swiggy.android.tejas.oldapi.network.responses.g cta2;
        int i2 = this.f58240a;
        String link2 = null;
        a0 a0Var2 = this.b;
        switch (i2) {
            case 0:
                a0Var2.r = true;
                a0Var2.h();
                in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) a0Var2.a().s();
                if (Intrinsics.e((pVar == null || (refundStatusDetails2 = pVar.getRefundStatusDetails()) == null) ? null : Boolean.valueOf(refundStatusDetails2.getIsUserRefundStatusChanged()), Boolean.TRUE)) {
                    a0Var = (pVar == null || (refundStatusDetails = pVar.getRefundStatusDetails()) == null) ? null : in.swiggy.android.tejas.oldapi.network.responses.a0.a(refundStatusDetails);
                } else {
                    a0Var = new in.swiggy.android.tejas.oldapi.network.responses.a0(0);
                }
                com.bumptech.glide.f.m(new in.swiggy.android.feature.collection.compose.b(23, a0Var2, pVar, a0Var), 200L, TimeUnit.MILLISECONDS);
                io.reactivex.disposables.a aVar = a0Var2.f57989c;
                dagger.a aVar2 = a0Var2.f57995i;
                if (aVar2 != null) {
                    aVar.b(((in.swiggy.android.tejas.payment.manager.d) aVar2.get()).a().p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.menupage.viewmodel.q(12), 27), new f(9, new in.swiggy.android.menupage.viewmodel.q(13))));
                    return Unit.f87273a;
                }
                Intrinsics.l("refundsManager");
                throw null;
            case 1:
                if (a0Var2.a().s() != null) {
                    d1 d1Var = a0Var2.b;
                    dagger.a aVar3 = a0Var2.f57994h;
                    if (aVar3 == null) {
                        Intrinsics.l("webConstants");
                        throw null;
                    }
                    d1Var.a(new in.swiggy.android.mvvm.home.a0(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) aVar3.get())).N));
                    in.swiggy.android.tejas.oldapi.network.responses.p pVar2 = (in.swiggy.android.tejas.oldapi.network.responses.p) a0Var2.a().s();
                    if (pVar2 != null && (refundsDetail = pVar2.getRefundsDetail()) != null) {
                        in.swiggy.android.commoninterfaces.f fVar = a0Var2.f57997k;
                        if (fVar == null) {
                            Intrinsics.l("screenNameFromActivityProvider");
                            throw null;
                        }
                        in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) a0Var2.b().get()).f(9999, fVar.R(), "click-refund-crouton", "", refundsDetail.a());
                        cVarF.getClass();
                        ((in.swiggy.android.analytics.interfaces.a) a0Var2.b().get()).d(cVarF);
                    }
                    com.facebook.appevents.internal.e.G(a0Var2);
                }
                return Unit.f87273a;
            case 2:
                a0Var2.q = true;
                a0Var2.c().t(Boolean.FALSE);
                in.swiggy.android.analytics.gtm.c cVarT = ((in.swiggy.android.analytics.interfaces.a) a0Var2.b().get()).t("ux4-home-page", "click-close", (String) a0Var2.n.getF87262a(), 9999);
                cVarT.getClass();
                ((in.swiggy.android.analytics.interfaces.a) a0Var2.b().get()).d(cVarT);
                return Unit.f87273a;
            default:
                if (a0Var2.a().s() != null) {
                    in.swiggy.android.tejas.oldapi.network.responses.p pVar3 = (in.swiggy.android.tejas.oldapi.network.responses.p) a0Var2.a().s();
                    if (pVar3 != null) {
                        in.swiggy.android.tejas.oldapi.network.responses.f fVarC = pVar3.c();
                        link = (fVarC == null || (cta2 = fVarC.getCta()) == null) ? null : cta2.getLink();
                        if (link == null) {
                            link = "";
                        }
                    } else {
                        link = null;
                    }
                    if (link != null && link.length() != 0) {
                        a0Var2.c().t(Boolean.FALSE);
                        d1 d1Var2 = a0Var2.b;
                        in.swiggy.android.tejas.oldapi.network.responses.p pVar4 = (in.swiggy.android.tejas.oldapi.network.responses.p) a0Var2.a().s();
                        if (pVar4 != null) {
                            in.swiggy.android.tejas.oldapi.network.responses.f fVarC2 = pVar4.c();
                            if (fVarC2 != null && (cta = fVarC2.getCta()) != null) {
                                link2 = cta.getLink();
                            }
                            if (link2 == null) {
                                link2 = "";
                            }
                        }
                        d1Var2.a(new in.swiggy.android.mvvm.home.m(link2 != null ? link2 : ""));
                        in.swiggy.android.analytics.gtm.c cVarT2 = ((in.swiggy.android.analytics.interfaces.a) a0Var2.b().get()).t("ux4-home-page", "click-payment-crouton", (String) a0Var2.n.getF87262a(), 9999);
                        cVarT2.getClass();
                        ((in.swiggy.android.analytics.interfaces.a) a0Var2.b().get()).d(cVarT2);
                    }
                }
                return Unit.f87273a;
        }
    }
}
