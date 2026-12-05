package in.swiggy.android.dash.databinding;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dish.search.MenuPreSearchItemViewModel$imageClick$$inlined$launch$1;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.Params;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.QuizProgressUpdatePayload;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40781a;
    public Object b;

    public /* synthetic */ h1(int i2) {
        this.f40781a = i2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        CTA primaryCta;
        String link;
        String requestId;
        String type;
        int i2 = this.f40781a;
        in.swiggy.android.dishkit.n nVar = in.swiggy.android.dishkit.n.f43890a;
        switch (i2) {
            case 0:
                ((in.swiggy.android.dash.tracking.cards.viewmodels.f) this.b).c();
                return null;
            case 1:
                ObservableBoolean observableBoolean = ((in.swiggy.android.dash.feedback.viewmodels.a) this.b).f40803c;
                observableBoolean.f(!observableBoolean.b);
                return null;
            case 2:
                ((in.swiggy.android.dash.tracking.cards.viewmodels.g) this.b).c();
                return null;
            case 3:
                ((in.swiggy.android.dash.tracking.cards.viewmodels.h) this.b).c();
                return null;
            case 4:
                ((in.swiggy.android.dash.tracking.cards.viewmodels.k) this.b).c();
                return null;
            case 5:
                ((in.swiggy.android.dash.tracking.cards.viewmodels.m) this.b).c();
                return null;
            case 6:
                ((in.swiggy.android.dash.tracking.cards.viewmodels.n) this.b).c();
                return null;
            case 7:
                ((in.swiggy.android.feature.search.clearfilter.a) this.b).onClick();
                return null;
            case 8:
                ((in.swiggy.android.feature.diagnostics.filestorage.items.b) this.b).m4();
                return null;
            case 9:
                ((in.swiggy.android.irctc.a) this.b).f55260a.invoke();
                return null;
            case 10:
                in.swiggy.android.feature.search.facets.o oVar = (in.swiggy.android.feature.search.facets.o) this.b;
                oVar.f50330a.invoke();
                oVar.n();
                return null;
            case 11:
                in.swiggy.android.irctc.header.b bVar = (in.swiggy.android.irctc.header.b) this.b;
                in.swiggy.android.listingkit.handlers.a aVar = bVar.f55300k;
                if (aVar != null) {
                    aVar.Q0(bVar.f55291a);
                }
                return null;
            case 12:
                in.swiggy.android.feature.progressivebanner.g gVar = (in.swiggy.android.feature.progressivebanner.g) this.b;
                String str = gVar.b;
                Banner banner = gVar.f49899m;
                in.swiggy.android.tejas.feature.home.model.progressivebanner.e eVar = gVar.f49888a;
                if (!Intrinsics.e(gVar.S, "completed") && (primaryCta = banner.getPrimaryCta()) != null && (link = primaryCta.getLink()) != null) {
                    QuizProgressUpdatePayload quizProgressUpdatePayload = (QuizProgressUpdatePayload) gVar.f49897k.s();
                    String str2 = "";
                    if (quizProgressUpdatePayload != null) {
                        Params params = quizProgressUpdatePayload.f65810a;
                        if (params != null) {
                            String str3 = params.f65805a;
                            if (str3 == null) {
                                str3 = "";
                            }
                            Pair pair = new Pair("attemptedQuestions", str3);
                            String str4 = params.b;
                            if (str4 == null) {
                                str4 = "";
                            }
                            Pair pair2 = new Pair("totalQuestions", str4);
                            Pair pair3 = new Pair("source", str);
                            String strC = eVar.a().c();
                            if (strC == null) {
                                strC = "";
                            }
                            link = in.swiggy.android.feature.progressivebanner.g.I0(link, kotlin.collections.p0.i(pair, pair2, pair3, new Pair("widgetId", strC)));
                        }
                    } else {
                        Pair pair4 = new Pair("source", str);
                        String strC2 = eVar.a().c();
                        if (strC2 == null) {
                            strC2 = "";
                        }
                        link = in.swiggy.android.feature.progressivebanner.g.I0(link, kotlin.collections.p0.i(pair4, new Pair("widgetId", strC2)));
                    }
                    in.swiggy.android.listingkit.interfaces.k kVar = gVar.f49892f;
                    CTA primaryCta2 = banner.getPrimaryCta();
                    if (primaryCta2 != null && (type = primaryCta2.getType()) != null) {
                        str2 = type;
                    }
                    kVar.c(null, str2, link);
                    in.swiggy.android.analytics.interfaces.a aVar2 = gVar.f49894h;
                    String str5 = gVar.b;
                    String strC3 = eVar.a().c();
                    int i3 = gVar.f49889c;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata = eVar.getContextMetadata();
                    if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                        requestId = "null";
                    }
                    String strC4 = eVar.a().c();
                    aVar3.getClass();
                    HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strC4);
                    mapC.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, gVar.S);
                    gVar.f49894h.d(aVar2.s(str5, "click-quiz-widget", strC3, i3, "-", mapC));
                }
                return null;
            case 13:
                ((in.swiggy.android.dish.crouton.b) this.b).S3();
                return null;
            case 14:
                ((in.swiggy.android.dish.customisation.viewmodels.g) this.b).f43437i.y();
                return null;
            case 15:
                in.swiggy.android.dish.customisation.viewmodels.j jVar = (in.swiggy.android.dish.customisation.viewmodels.j) this.b;
                String str6 = jVar.f43460g;
                if (str6 != null) {
                    in.swiggy.android.dish.customisation.viewmodels.h hVar = new in.swiggy.android.dish.customisation.viewmodels.h(jVar, 0);
                    LambdaSubscriber lambdaSubscriber = jVar.r;
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                    in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar4 = jVar.f43458e;
                    String str7 = jVar.f43459f.m().mId;
                    str7.getClass();
                    androidx.compose.foundation.i iVar = new androidx.compose.foundation.i(27, jVar, hVar, str6);
                    aVar4.getClass();
                    ((MutableLiveData) aVar4.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.f(str7, iVar)));
                }
                return null;
            case 16:
                in.swiggy.android.dish.dishviewmodels.l0 l0Var = (in.swiggy.android.dish.dishviewmodels.l0) this.b;
                l0Var.f43613f.d(l0Var.f43614g);
                return null;
            case 17:
                ((in.swiggy.android.dish.pdp.viewmodels.a) this.b).z.f43725a.setValue(new in.swiggy.android.commons.utils.l(nVar));
                return null;
            case 18:
                in.swiggy.android.dish.dishviewmodels.i0 i0Var = (in.swiggy.android.dish.dishviewmodels.i0) this.b;
                in.swiggy.android.dishkit.interfaces.a aVar5 = i0Var.f43572f;
                if (aVar5 != null) {
                    ListingMenuItem listingMenuItem = new ListingMenuItem(i0Var.f43568a, i0Var.b, null, null, null, 28, null);
                    Restaurant restaurant = i0Var.b;
                    AnalyticsData analyticsData = i0Var.f43569c;
                    aVar5.F(listingMenuItem, null, analyticsData != null ? analyticsData.copyWithModifiedContext(i0Var.c("item_info")) : null, (224 & 64) != 0 ? null : null, restaurant, null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : null, (224 & 128) != 0 ? false : false);
                }
                if (i0Var.f().b.b) {
                    i0Var.f43568a.isFromMenuCrossSellSource = true;
                    in.swiggy.dls.componentkit.menuitem.i0 i0Var2 = (in.swiggy.dls.componentkit.menuitem.i0) i0Var.P.b;
                    i0Var.m("add-item", i0Var2 != null ? Integer.valueOf(i0Var2.f81074a + 1) : null, kotlin.collections.p0.c(), "click-qr-menu-more-info");
                }
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.dodigitalmenu.viewmodel.u uVar = ((in.swiggy.android.dish.dishviewmodels.d) this.b).A0;
                if (uVar != null) {
                    uVar.invoke();
                }
                return null;
            case 20:
                ((in.swiggy.android.dish.pdp.viewmodels.h) this.b).D.f43725a.setValue(new in.swiggy.android.commons.utils.l(nVar));
                return null;
            case 21:
                in.swiggy.android.dish.search.b bVar2 = (in.swiggy.android.dish.search.b) this.b;
                bVar2.getClass();
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(bVar2), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuPreSearchItemViewModel$imageClick$$inlined$launch$1(null, bVar2), 2);
                bVar2.f43813j.d(bVar2.f43813j.q("menu-pre-search", "click-image", bVar2.f43815l.mId, "", ""));
                return null;
            case 22:
                in.swiggy.android.dish.reorder.a aVar6 = (in.swiggy.android.dish.reorder.a) this.b;
                in.swiggy.android.menucommons.datamodel.h1 h1Var = aVar6.f43799i;
                if (h1Var == null) {
                    Intrinsics.l("metaRestaurantData");
                    throw null;
                }
                Restaurant restaurantA = h1Var.a();
                String str8 = restaurantA != null ? restaurantA.mId : null;
                in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f43798h;
                if (aVar7 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                if (str8 == null) {
                    str8 = "-";
                }
                in.swiggy.android.analytics.gtm.c cVarG = aVar7.g("menu", "click-reorder-footer", str8, "-");
                in.swiggy.android.analytics.interfaces.a aVar8 = aVar6.f43798h;
                if (aVar8 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar8.d(cVarG);
                in.swiggy.android.listingkit.handlers.a aVar9 = aVar6.f43796f;
                if (aVar9 != null) {
                    aVar9.Q0(aVar6.f43794d);
                }
                return null;
            case 23:
                ((in.swiggy.android.dish.customisation.viewmodels.c0) this.b).run();
                return null;
            case 24:
                ((in.swiggy.android.dish.customisation.viewmodels.f0) this.b).l4();
                return null;
            case 25:
                ((in.swiggy.android.dish.customisation.viewmodels.c0) this.b).run();
                return null;
            case 26:
                ((in.swiggy.android.dish.customisation.viewmodels.a) this.b).run();
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.dish.customisation.viewmodels.a) this.b).run();
                return null;
            case 28:
                ((in.swiggy.android.dish.customisation.viewmodels.e) this.b).r.f(false);
                return null;
            default:
                ((in.swiggy.android.dish.customisation.viewmodels.r) this.b).run();
                return null;
        }
    }
}
