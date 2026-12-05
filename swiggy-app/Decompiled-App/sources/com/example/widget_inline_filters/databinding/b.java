package com.example.widget_inline_filters.databinding;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.view.d2;
import androidx.databinding.ObservableBoolean;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsui.constants.UIConstant;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.clusterwidget.ClusterWidget;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment;
import in.swiggy.android.dash.databinding.t;
import in.swiggy.android.dash.g;
import in.swiggy.android.dash.timeline.list.viewModel.u;
import in.swiggy.android.dash.tracking.TrackingService;
import in.swiggy.android.discovery.pageviewmodels.z;
import in.swiggy.android.discovery.reorder.n;
import in.swiggy.android.discovery.splitpage.e;
import in.swiggy.android.discovery.splitpage.f;
import in.swiggy.android.discovery.splitpage.j;
import in.swiggy.android.discovery.splitpage.m;
import in.swiggy.android.discovery.usecases.b2;
import in.swiggy.android.discovery.usecases.o;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.discovery.usecases.y;
import in.swiggy.android.dodineoutwidgets.viewmodels.h;
import in.swiggy.android.feature.rating.viewmodel.i;
import in.swiggy.android.feature.search.e0;
import in.swiggy.android.fragments.ActiveConversationHalfFragment;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.y1;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15878a;
    public Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f15878a = i2;
        this.b = obj;
    }

    public b a(o oVar) {
        this.b = oVar;
        return this;
    }

    public b b(in.swiggy.android.searchresults.categories.b bVar) {
        this.b = bVar;
        return this;
    }

    public b c(in.swiggy.android.smart_filters.localsearch.c cVar) {
        this.b = cVar;
        return this;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        switch (this.f15878a) {
            case 0:
                in.swiggy.android.widget.inlineFilters.viewmodels.a aVar = (in.swiggy.android.widget.inlineFilters.viewmodels.a) this.b;
                ObservableBoolean observableBoolean = aVar.f73580i;
                if (!observableBoolean.b) {
                    aVar.f73574c.f(aVar.f73575d);
                    observableBoolean.f(true);
                    aVar.onClick();
                }
                return null;
            case 1:
                in.swiggy.android.accounts.help.b bVar = (in.swiggy.android.accounts.help.b) this.b;
                bVar.f29618d.invoke();
                bVar.f29619e.invoke();
                return null;
            case 2:
                ((ClusterWidget) this.b).s();
                return Unit.f87273a;
            case 3:
                ActiveConversationHalfFragment activeConversationHalfFragment = ((in.swiggy.android.mvvm.viewmodels.a) this.b).E.f57902e;
                if (activeConversationHalfFragment != null) {
                    activeConversationHalfFragment.dismiss();
                    activeConversationHalfFragment.X.finish();
                    in.swiggy.android.feature.chatbubble.v2.manager.b bVar2 = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
                    in.swiggy.android.feature.chatbubble.v2.manager.b.b(activeConversationHalfFragment.requireContext());
                }
                return null;
            case 4:
                ((o) this.b).w4();
                return null;
            case 5:
                ((in.swiggy.android.smart_filters.localsearch.c) this.b).getClass();
                return null;
            case 6:
                ((in.swiggy.android.searchresults.categories.b) this.b).g();
                return null;
            case 7:
                y yVar = (y) this.b;
                yVar.f43013e.setValue(new l(y1.f57429a));
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) yVar.X3().get();
                q qVar = yVar.f43012d;
                ((in.swiggy.android.analytics.interfaces.a) yVar.X3().get()).d(aVar2.v(9999, qVar.s(), "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.g(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, null, qVar.e(), qVar.e(), 9)));
                return null;
            case 8:
                ((n) this.b).c();
                return null;
            case 9:
                ((in.swiggy.android.feature.listing.reminderbanner.b) this.b).onClick();
                return null;
            case 10:
                ((h) this.b).b();
                return null;
            case 11:
                in.swiggy.android.feature.search.presearchquery.a aVar3 = (in.swiggy.android.feature.search.presearchquery.a) this.b;
                String businessLineId = aVar3.D ? MarketPlaces.INSTAMART.getMarketplace().getBusinessLineId() : null;
                if (businessLineId != null && !StringsKt.T(businessLineId)) {
                    aVar3.o.d(aVar3.o.s(aVar3.f50479j, "click-clear-pre-search", "-", 9999, businessLineId, (Map) aVar3.I.getF87262a()));
                }
                if (businessLineId != null) {
                    k.v(aVar3.f50475f, "clear_recent_search", null, p0.e(new Pair("business_line", businessLineId)), 2);
                    aVar3.G = EmptyList.f87280a;
                    aVar3.V3(null, null);
                }
                return null;
            case 12:
                in.swiggy.android.feature.rating.viewmodel.c cVar = (in.swiggy.android.feature.rating.viewmodel.c) this.b;
                String str = cVar.f50008a;
                ObservableBoolean observableBoolean2 = cVar.f50011e;
                observableBoolean2.f(!observableBoolean2.b);
                if (observableBoolean2.b) {
                    cVar.f50009c.invoke(str);
                } else {
                    cVar.f50010d.invoke(str);
                }
                return null;
            case 13:
                i iVar = (i) this.b;
                String str2 = iVar.f50041j;
                String strF = p.f(iVar.f50034c.f50031h);
                if (strF != null) {
                    in.swiggy.android.analytics.interfaces.a aVar4 = iVar.f50036e;
                    String str3 = iVar.f50034c.f50031h;
                    if (str3 == null) {
                        str3 = "";
                    }
                    in.swiggy.android.overlays.imRatingCrouton.util.a.d(aVar4, str2, str3, iVar.f50042k);
                    iVar.f50037f.h("OPEN_PDP", null, in.swiggy.android.commonapp.navigator.a.r(str2), p0.e(new Pair("INSTAMART_PRODUCT_ID", strF)));
                }
                return null;
            case 14:
                f fVar = (f) this.b;
                if (fVar.f42523f.b == 0) {
                    String link = fVar.f42519a.a().getCta().getLink();
                    if (link == null || !StringsKt.K(link, "/login", false)) {
                        String str4 = fVar.f42524g;
                        if (str4 != null) {
                            in.swiggy.android.discovery.services.a aVar5 = fVar.f42528k;
                            if (aVar5 == null) {
                                Intrinsics.l("clickActionNavigatorService");
                                throw null;
                            }
                            aVar5.c(str4, null, null);
                        }
                    } else {
                        in.swiggy.android.repositories.interfaces.a aVar6 = fVar.f42529l;
                        if (aVar6 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) ((in.swiggy.android.repositories.saveablecontexts.f) aVar6).O.i(fVar.o).l(new e(0, new in.swiggy.android.discovery.splitpage.c(fVar, 1)), new e(1, new z(4)));
                        fVar.r = lambdaSubscriber;
                        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, fVar.q);
                        in.swiggy.android.discovery.services.a aVar7 = fVar.f42528k;
                        if (aVar7 == null) {
                            Intrinsics.l("clickActionNavigatorService");
                            throw null;
                        }
                        aVar7.e("SplitCardErrorViewModel", false);
                        p.b(fVar.p, new in.swiggy.android.discovery.splitpage.c(fVar, 0));
                    }
                }
                return null;
            case 15:
                j jVar = (j) this.b;
                jVar.f42543e.f(jVar.f42545g);
                jVar.onClick();
                return null;
            case 16:
                in.swiggy.android.discovery.splitpage.l lVar = (in.swiggy.android.discovery.splitpage.l) this.b;
                lVar.p.f(true);
                lVar.f42554e.f(lVar.f42556g);
                lVar.onClick();
                return null;
            case 17:
                m mVar = (m) this.b;
                mVar.f42563e.f(mVar.f42565g);
                mVar.onClick();
                return null;
            case 18:
                in.swiggy.android.discovery.splitpage.o oVar = (in.swiggy.android.discovery.splitpage.o) this.b;
                oVar.f42576e.f(oVar.f42578g);
                oVar.onClick();
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                e0 e0Var = (e0) this.b;
                io.reactivex.disposables.b bVar3 = (io.reactivex.disposables.b) e0Var.h3.b;
                if (bVar3 != null) {
                    bVar3.dispose();
                }
                e0Var.g3.f(false);
                return null;
            case 20:
                b2 b2Var = (b2) this.b;
                b2Var.getClass();
                ArrayList arrayListA = in.swiggy.android.widget.instamart.item.kit.a.a(BusinessLine.Instamart, null, p0.g(new Pair("type", "cta"), new Pair("bl", "IM")), "store-menu-instamart");
                b2Var.f42788i.d(b2Var.f42788i.s("store-menu-instamart", "click-wishlist-cta", "-", 9999, null, androidx.compose.ui.unit.a.q("bl", "IM")));
                b2Var.f42784e.setValue(new l(new r0(b2Var.f42789j ? "swiggy://stores/instamart/wishlist?showShoppingList=true" : "swiggy://stores/instamart/wishlist", arrayListA, null)));
                return null;
            case 21:
                ((in.swiggy.android.commonapp.generated.callback.a) this.b).a();
                return null;
            case 22:
                FullScreenVideoActivityV2 fullScreenVideoActivityV2 = (FullScreenVideoActivityV2) this.b;
                Intent intent = fullScreenVideoActivityV2.getIntent();
                if (intent == null) {
                    d2.o(fullScreenVideoActivityV2, "Activity ", " has a null Intent");
                    return null;
                }
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    return extras;
                }
                d2.i("Activity ", fullScreenVideoActivityV2, " has null extras in ", intent);
                return null;
            case 23:
                in.swiggy.android.dash.alternativeselection.f fVar2 = (in.swiggy.android.dash.alternativeselection.f) this.b;
                fVar2.f40752k.invoke();
                com.google.android.exoplayer2.text.pgs.c cVar2 = fVar2.f40748g;
                cVar2.u(in.swiggy.android.dash.i.fragment_alternative_selection_negative);
                AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) cVar2.b;
                ((in.swiggy.android.dash.databinding.f) alternativeSelectionFragment.t1()).J.setBackground(alternativeSelectionFragment.getResources().getDrawable(g.red_gradient, null));
                com.bumptech.glide.f.n(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, new in.swiggy.android.dash.alternativeselection.a(fVar2, 10));
                in.swiggy.android.analytics.interfaces.a aVar8 = fVar2.f40750i;
                aVar8.d(aVar8.t("store-item-confirmation", "reject-item", "-", 9999));
                return null;
            case 24:
                ((in.swiggy.android.dash.tracking.bottomsheet.a) this.b).b.f41211a.onBackPress();
                return null;
            case 25:
                in.swiggy.android.dash.tracking.n nVar = (in.swiggy.android.dash.tracking.n) this.b;
                nVar.j0.f(false);
                nVar.k0.f(false);
                TrackingService trackingService = nVar.H;
                if (trackingService.f41207c == null) {
                    trackingService.f41207c = BottomSheetBehavior.y(((t) trackingService.f41206a.t1()).A);
                }
                BottomSheetBehavior bottomSheetBehavior = trackingService.f41207c;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.L(3);
                }
                return null;
            case 26:
                in.swiggy.android.dash.alternativeselection.list.a aVar9 = (in.swiggy.android.dash.alternativeselection.list.a) this.b;
                aVar9.f40755a.invoke(aVar9);
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                u uVar = (u) this.b;
                uVar.F.invoke(uVar.D);
                return null;
            case 28:
                in.swiggy.android.dash.orderdetails.refund.g gVar = (in.swiggy.android.dash.orderdetails.refund.g) this.b;
                in.swiggy.android.analytics.interfaces.a aVar10 = gVar.f40872f;
                aVar10.d(aVar10.t("order-details", "click-what-is-rrn", gVar.f40873g, 9999));
                gVar.f40871e.d();
                return null;
            default:
                in.swiggy.android.dash.timeline.list.viewModel.component.k kVar = (in.swiggy.android.dash.timeline.list.viewModel.component.k) this.b;
                kVar.f41063e.invoke(kVar.f41064f);
                return null;
        }
    }

    public /* synthetic */ b(int i2) {
        this.f15878a = i2;
    }
}
