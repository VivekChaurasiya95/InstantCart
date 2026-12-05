package in.swiggy.android.mxn.databinding;

import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentManager;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.StylizedText;
import in.swiggy.android.nux.loginsignup.notificationpermission.model.DialogOptions;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58421a;
    public Object b;

    public /* synthetic */ c1(Object obj, int i2) {
        this.f58421a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        String link;
        CTA ctaA;
        CTA ctaA2;
        String type;
        Function2 function2;
        String link2;
        String str = "";
        switch (this.f58421a) {
            case 0:
                ((in.swiggy.android.mxn.feature.home.fliptext.c) this.b).onClick();
                return null;
            case 1:
                in.swiggy.android.mxn.feature.habitforming.m mVar = (in.swiggy.android.mxn.feature.habitforming.m) this.b;
                if (((in.swiggy.android.commons.utils.contextservice.b) mVar.f58909d).H()) {
                    mVar.y.invoke();
                }
                return null;
            case 2:
                in.swiggy.android.mxn.grid.viewmodels.browsabililty.b bVar = (in.swiggy.android.mxn.grid.viewmodels.browsabililty.b) this.b;
                in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a aVar = bVar.f59529k;
                AnalyticsData analyticsData = aVar.f59535e;
                String str2 = aVar.b;
                bVar.Z0(analyticsData != null ? analyticsData.getExtraData() : null);
                AnalyticsData analyticsData2 = aVar.f59535e;
                in.swiggy.android.listingkit.interfaces.c.d0(bVar, str2, null, analyticsData2 != null ? analyticsData2.getExtraData() : null, 6);
                in.swiggy.android.listingkit.handlers.c cVar = bVar.f59531m;
                if (cVar != null) {
                    cVar.I2(new in.swiggy.android.listingkit.rvactions.d(str2), bVar);
                }
                return null;
            case 3:
                in.swiggy.android.mxn.feature.stackedwidget.tabs.c cVar2 = (in.swiggy.android.mxn.feature.stackedwidget.tabs.c) this.b;
                if (!cVar2.f59240m.b) {
                    cVar2.onClick();
                    cVar2.f59239l.invoke(cVar2.f59229a.getId());
                }
                return null;
            case 4:
                in.swiggy.android.mxn.feature.stackedwidget.tabs.i iVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.i) this.b;
                if (!iVar.f59268m.b) {
                    iVar.onClick();
                    iVar.f59261f.invoke(iVar.f59257a.getId());
                }
                return null;
            case 5:
                ((in.swiggy.android.mxn.feature.home.swiggyonenba.d) this.b).onClick();
                return null;
            case 6:
                in.swiggy.android.mxn.menu.d dVar = (in.swiggy.android.mxn.menu.d) this.b;
                in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) dVar.b;
                boolean zH = bVar2.H();
                ObservableBoolean observableBoolean = dVar.f60011c;
                if (zH) {
                    observableBoolean.f(false);
                    observableBoolean.f(true);
                    bVar2.M(in.swiggy.android.mxn.menu.d.class, "Swipe back to view this offer");
                } else {
                    observableBoolean.f(false);
                }
                return null;
            case 7:
                in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a aVar2 = (in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a) this.b;
                in.swiggy.android.listingkit.interfaces.k kVar = aVar2.f59858f;
                in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model.a aVar3 = aVar2.f59856d;
                StylizedText stylizedText = aVar3.f59863a;
                Analytics analytics = aVar3.f59865d;
                Cta cta = stylizedText.getCta();
                if (cta == null || (link = cta.getLink()) == null) {
                    link = "swiggy://externalWidget?banner_type=IMAGE&cross_button_position=TOP_RIGHT&card_type=HALF_CARD&url=android/static-assets/images/obd_comms_halfcard.png&ratio=1.5&dismissable=true";
                }
                in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", link, null, 4);
                HashMap map = new HashMap();
                map.put("bl", "IM");
                Map<String, String> extraData = analytics.getExtraData();
                if (extraData != null) {
                    map.putAll(extraData);
                }
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f59857e;
                String str3 = aVar2.f59859g;
                String context = analytics.getContext();
                aVar2.f59857e.d(aVar4.s(str3, "obd-comms-click", "-", 9999, context == null ? "" : context, map));
                return null;
            case 8:
                in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b bVar3 = (in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b) this.b;
                bVar3.K0(false);
                in.swiggy.android.listingkit.interfaces.k kVar2 = bVar3.f58673d;
                in.swiggy.android.tejas.commons.reminderWidgetV2.models.f fVar = bVar3.f58671a;
                in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF = fVar.f();
                if (cVarF != null && (ctaA2 = cVarF.a()) != null && (type = ctaA2.getType()) != null) {
                    str = type;
                }
                in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF2 = fVar.f();
                in.swiggy.android.listingkit.interfaces.k.v(kVar2, str, (cVarF2 == null || (ctaA = cVarF2.a()) == null) ? null : ctaA.getLink(), null, 4);
                return null;
            case 9:
                ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o) this.b).onClick();
                return null;
            case 10:
                ((in.swiggy.android.mxn.generated.callback.a) this.b).a();
                return null;
            case 11:
                in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a aVar5 = (in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) this.b;
                aVar5.T3().d(aVar5.T3().f(9999, "pn-permission", "click-dismiss-pn", "-", in.swiggy.android.feature.home.bookinghud.f.t(DialogOptions.NOT_NOW)));
                aVar5.U3();
                return null;
            case 12:
                in.swiggy.android.nux.loginsignup.ui.otp.f fVar2 = (in.swiggy.android.nux.loginsignup.ui.otp.f) this.b;
                fVar2.C2.setValue(Boolean.TRUE);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("OnboardingFlowType", "ExpressOnboarding");
                fVar2.a4().d(fVar2.a4().f(9999, "otp-verify", "edit-phone-number", "-", JSONObjectInstrumentation.toString(jSONObject)));
                return null;
            case 13:
                in.swiggy.android.orderdetails.viewmodel.d dVar2 = ((in.swiggy.android.orderdetails.databinding.c) this.b).C;
                if (dVar2 != null) {
                    dVar2.b.invoke(dVar2.f61215a);
                }
                return null;
            case 14:
                in.swiggy.android.overlays.imRatingCrouton.ui.b bVar4 = (in.swiggy.android.overlays.imRatingCrouton.ui.b) ((in.swiggy.android.clusterwidget.databinding.i) this.b).B;
                if (bVar4 != null && (function2 = bVar4.f61405k) != null) {
                }
                return null;
            case 15:
                ((in.swiggy.android.feature.print.viewmodels.z) this.b).W3();
                return null;
            case 16:
                in.swiggy.android.feature.print.viewmodels.h hVar = (in.swiggy.android.feature.print.viewmodels.h) this.b;
                hVar.S3();
                in.swiggy.android.feature.print.b bVar5 = hVar.f49806i;
                if (bVar5 != null) {
                    in.swiggy.android.feature.print.b.d(bVar5, EventType.CLICK, "store-menu-print-customize-instamart", "click-delete", androidx.compose.ui.unit.a.q("docID", hVar.f49801d.f49741a.b()), 8);
                    return null;
                }
                Intrinsics.l("printActionsImpl");
                throw null;
            case 17:
                in.swiggy.android.feature.print.viewmodels.b0 b0Var = (in.swiggy.android.feature.print.viewmodels.b0) this.b;
                ObservableBoolean observableBoolean2 = b0Var.f49773f;
                if (!observableBoolean2.b) {
                    observableBoolean2.f(true);
                    b0Var.a();
                    in.swiggy.android.feature.print.viewmodels.c cVar3 = b0Var.f49780m;
                    if (cVar3 != null) {
                        in.swiggy.android.tejas.print.data.z zVar = b0Var.f49769a;
                        if (b0Var.f49770c == null) {
                            Intrinsics.l("dataParser");
                            throw null;
                        }
                        in.swiggy.android.feature.print.model.i iVarC = in.swiggy.android.feature.print.d.c(zVar.d(), zVar.g());
                        in.swiggy.android.feature.print.viewmodels.d dVar3 = cVar3.f49781a;
                        in.swiggy.android.feature.print.viewmodels.q qVar = dVar3.x;
                        if (qVar != null) {
                            qVar.x1(dVar3.f49785d.f49732e.a(), iVarC);
                        }
                        dVar3.S3(iVarC);
                        for (in.swiggy.android.feature.print.viewmodels.b0 b0Var2 : dVar3.s) {
                            if (b0Var2 != null) {
                                in.swiggy.android.tejas.print.data.z zVar2 = b0Var2.f49769a;
                                if (b0Var2.f49770c == null) {
                                    Intrinsics.l("dataParser");
                                    throw null;
                                }
                                if (!in.swiggy.android.feature.print.d.c(zVar2.d(), zVar2.g()).equals(iVarC)) {
                                    b0Var2.f49773f.f(false);
                                    b0Var2.a();
                                }
                            }
                        }
                    }
                }
                return null;
            case 18:
                ((in.swiggy.android.print.generated.callback.a) this.b).a();
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                FragmentManager supportFragmentManager = ((in.swiggy.android.restaurantlistingpage.i) this.b).D.f62858e.getSupportFragmentManager();
                if (supportFragmentManager != null) {
                    supportFragmentManager.popBackStack();
                }
                return null;
            case 20:
                ((in.swiggy.android.searchcommons.tabs.g) this.b).onClick();
                return null;
            case 21:
                ((in.swiggy.android.searchcommons.tabs.i) this.b).onClick();
                return null;
            case 22:
                ((in.swiggy.android.customisationsheets.sheets.ui.f) this.b).run();
                return null;
            case 23:
                ((in.swiggy.android.searchpagecommons.filterpopup.a) this.b).b.invoke();
                return null;
            case 24:
                in.swiggy.android.searchpagecommons.filterpopup.b bVar6 = (in.swiggy.android.searchpagecommons.filterpopup.b) this.b;
                int i2 = bVar6.f63825c;
                Facet facet = bVar6.b;
                kotlin.jvm.functions.d dVar4 = bVar6.f63826d;
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = bVar6.f63824a;
                if (nVar != null) {
                    dVar4.invoke(nVar, facet, Boolean.valueOf(nVar.h()), Integer.valueOf(i2));
                } else if (facet != null) {
                    dVar4.invoke(nVar, facet, Boolean.valueOf(facet.getSelected()), Integer.valueOf(i2));
                }
                return null;
            case 25:
                ((in.swiggy.android.searchresults.categories.a) this.b).f63961c.invoke();
                return null;
            case 26:
                ((in.swiggy.android.searchresults.categories.d) this.b).a();
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.searchresults.instamartfeedback.b) this.b).onClick();
                return null;
            case 28:
                in.swiggy.android.searchsuggestion.m0 m0Var = (in.swiggy.android.searchsuggestion.m0) this.b;
                in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar6 = m0Var.f64207k;
                CTA ctaA3 = aVar6.a();
                String strConcat = (ctaA3 == null || (link2 = ctaA3.getLink()) == null) ? null : link2.concat("&submitAction=DEEPLINK_TOOLTIP");
                in.swiggy.android.listingkit.interfaces.k kVar3 = m0Var.f64200d;
                if (kVar3 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k.v(kVar3, "deeplink", strConcat, null, 4);
                String strA = m0Var.a();
                int i3 = in.swiggy.android.searchsuggestion.l0.f64197a[m0Var.f64203g.ordinal()];
                String str4 = i3 != 1 ? i3 != 2 ? "presearch" : "DO-presearch" : "DO-Event-presearch";
                in.swiggy.android.analytics.interfaces.a aVar7 = m0Var.f64199c;
                if (aVar7 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarF3 = aVar7.f(9999, str4, "click-as-tooltip", aVar6.b(), strA);
                in.swiggy.android.analytics.interfaces.a aVar8 = m0Var.f64199c;
                if (aVar8 != null) {
                    aVar8.d(cVarF3);
                    return null;
                }
                Intrinsics.l("eventHandler");
                throw null;
            default:
                ((in.swiggy.android.searchsuggestion.j0) this.b).onClick();
                return null;
        }
    }

    public /* synthetic */ c1(int i2) {
        this.f58421a = i2;
    }
}
