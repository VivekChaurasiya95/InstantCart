package in.swiggy.android.discovery.viewmodels;

import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43250a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f43250a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarE;
        List info;
        RemoteLottieEntity remoteLottieEntity;
        CTA ctaAction;
        String screenName;
        String clickObjectName;
        String value;
        Cta ctaC;
        String strF;
        int i2 = this.f43250a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.dls.componentkit.dineout.loyalty.a(iVar.f43254c);
            case 1:
                in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar = iVar.x0;
                if (kVar != null && (aVarE = kVar.e()) != null && (info = aVarE.getInfo()) != null && (remoteLottieEntity = (RemoteLottieEntity) info.get(0)) != null && (ctaAction = remoteLottieEntity.getData().getCtaAction()) != null) {
                    AnalyticsData analytics = remoteLottieEntity.getData().getAnalytics();
                    in.swiggy.android.analytics.interfaces.a aVarJ = iVar.j();
                    if (analytics == null || (screenName = analytics.getScreenName()) == null) {
                        screenName = iVar.y;
                    }
                    if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
                        clickObjectName = "cashback-pill";
                    }
                    if (analytics == null || (value = analytics.getValue()) == null) {
                        value = "-";
                    }
                    in.swiggy.android.analytics.gtm.c cVarQ = aVarJ.q(screenName, clickObjectName, value, String.valueOf(analytics != null ? analytics.getPosition() : null), analytics != null ? analytics.getContext() : null);
                    cVarQ.getClass();
                    iVar.j().d(cVarQ);
                    in.swiggy.android.listingkit.interfaces.k kVar2 = iVar.f43260i;
                    if (kVar2 != null) {
                        in.swiggy.android.listingkit.interfaces.k.v(kVar2, ctaAction.getType(), ctaAction.getLink(), null, 4);
                    }
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar3 = iVar.x0;
                if (kVar3 != null && (ctaC = kVar3.c()) != null) {
                    in.swiggy.android.analytics.interfaces.a aVarJ2 = iVar.j();
                    String str = iVar.y;
                    in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar4 = iVar.x0;
                    String str2 = (kVar4 == null || (strF = kVar4.f()) == null) ? "" : strF;
                    String strN = ((in.swiggy.android.repositories.saveablecontexts.f) iVar.f43255d).N();
                    String str3 = strN == null ? "" : strN;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar5 = iVar.x0;
                    in.swiggy.android.analytics.gtm.c cVarI = aVarJ2.i(str, "click-join-one-home-pill", str2, "-", str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar, kVar5 != null ? kVar5.getRequestId() : null, null, 2));
                    cVarI.getClass();
                    iVar.j().d(cVarI);
                    in.swiggy.android.listingkit.interfaces.k kVar6 = iVar.f43260i;
                    if (kVar6 != null) {
                        String type = ctaC.getType();
                        String link = ctaC.getLink();
                        String strConcat = link != null ? link : "";
                        if (StringsKt.K(strConcat, "SWIGGY_ONE", false)) {
                            strConcat = strConcat.concat(StringsKt.K(strConcat, "?", false) ? "&" : "?").concat("source_widget_type=swiggy-one-home-pill&source_banner_id=");
                        }
                        in.swiggy.android.listingkit.interfaces.k.v(kVar6, type, strConcat, null, 4);
                    }
                }
                return Unit.f87273a;
            case 3:
                iVar.y("change_location");
                iVar.A0 = true;
                iVar.a();
                return Unit.f87273a;
            case 4:
                iVar.z0 = false;
                Function0 function0 = iVar.y0;
                if (function0 != null) {
                    function0.invoke();
                }
                iVar.y("no_thanks");
                return Unit.f87273a;
            case 5:
                iVar.z0 = false;
                Function0 function1 = iVar.y0;
                if (function1 != null) {
                    function1.invoke();
                }
                iVar.y("outside_half_card");
                return Unit.f87273a;
            default:
                iVar.z0 = true;
                iVar.j().a(iVar.j().t(iVar.y, "click-tooltip", "gps_and_location_far_off", 9999));
                in.swiggy.android.utils.w.f68109i.put(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) iVar.b).f85010f.getValue()).toString(), Boolean.TRUE);
                return Unit.f87273a;
        }
    }
}
