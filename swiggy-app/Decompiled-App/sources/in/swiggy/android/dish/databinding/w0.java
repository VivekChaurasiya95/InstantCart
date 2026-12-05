package in.swiggy.android.dish.databinding;

import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.feature.dineout.menu.model.MenuImagesEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43512a;
    public Object b;

    public /* synthetic */ w0(Object obj, int i2) {
        this.f43512a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0216  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.docamerapaybill.viewmodels.f fVarE4;
        String str;
        String link;
        Object failure;
        Function0 function0;
        String strN;
        Object next;
        in.swiggy.android.imCart.data.l lVar;
        in.swiggy.android.imCart.data.l lVar2;
        Variation variation;
        ArrayList arrayList;
        String clickObjectName;
        in.swiggy.dls.componentkit.tabs.b bVar;
        ArrayList arrayList2;
        int iIntValue = 0;
        switch (this.f43512a) {
            case 0:
                ((in.swiggy.android.dish.customisation.viewmodels.s) this.b).g4();
                return null;
            case 1:
                ((in.swiggy.android.dish.customisation.viewmodels.r) this.b).run();
                return null;
            case 2:
                ((in.swiggy.android.dish.customisation.viewmodels.v) this.b).run();
                return null;
            case 3:
                ((in.swiggy.android.dish.customisation.viewmodels.f) this.b).run();
                return null;
            case 4:
                ((in.swiggy.android.dish.customisation.viewmodels.v) this.b).run();
                return null;
            case 5:
                ((in.swiggy.android.dish.customisation.viewmodels.y) this.b).T.y();
                return null;
            case 6:
                ((in.swiggy.android.dish.customisation.viewmodels.v) this.b).run();
                return null;
            case 7:
                ((in.swiggy.android.dish.customisation.viewmodels.i0) this.b).w.f(false);
                return null;
            case 8:
                in.swiggy.android.dish.dishviewmodels.d dVar = ((s) this.b).K;
                if (dVar != null) {
                    ObservableBoolean observableBoolean = dVar.W;
                    if (observableBoolean.b) {
                        observableBoolean.f(false);
                    } else {
                        observableBoolean.f(true);
                    }
                    boolean z = observableBoolean.b;
                    ObservableInt observableInt = dVar.Y;
                    if (z) {
                        observableInt.f(in.swiggy.android.mxn.j.volume_mute);
                    } else {
                        observableInt.f(in.swiggy.android.mxn.j.volume_unmute);
                    }
                }
                return null;
            case 9:
                in.swiggy.android.docamerapaybill.viewmodels.e eVar = ((in.swiggy.android.docamerapaybill.databinding.e) this.b).W;
                if (eVar != null && (fVarE4 = eVar.e4()) != null && (str = fVarE4.Z) != null) {
                    fVarE4.f45458f.c(str, null, null);
                    in.swiggy.android.analytics.interfaces.a aVar = fVarE4.Y;
                    if (aVar == null) {
                        Intrinsics.l("mSwiggyEventHandler");
                        throw null;
                    }
                    aVar.d(fVarE4.T3(false));
                }
                return null;
            case 10:
                ((in.swiggy.android.dodineoutwidgets.generated.callback.a) this.b).a();
                return null;
            case 11:
                in.swiggy.android.dogallery.viewmodels.menu.e eVar2 = (in.swiggy.android.dogallery.viewmodels.menu.e) this.b;
                MenuImagesEntity menuImagesEntity = eVar2.f47182c;
                List<MediaCardData> mediaCards = menuImagesEntity.getData().getMediaCards();
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = mediaCards.iterator();
                while (it.hasNext()) {
                    kotlin.collections.f0.u(((MediaCardData) it.next()).getMediaFiles(), arrayList3);
                }
                if (!arrayList3.isEmpty()) {
                    CTA searchCta = menuImagesEntity.getData().getSearchCta();
                    if (searchCta != null && (link = searchCta.getLink()) != null) {
                        if (StringsKt.T(link)) {
                            link = null;
                        }
                        if (link != null) {
                            try {
                                kotlin.k kVar = Result.b;
                                String queryParameter = Uri.parse(link).getQueryParameter("startIndex");
                                failure = queryParameter != null ? StringsKt.toIntOrNull(queryParameter) : null;
                            } catch (Throwable th) {
                                kotlin.k kVar2 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            if (failure instanceof Result.Failure) {
                                failure = null;
                            }
                            Integer num = (Integer) failure;
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                        }
                    }
                    int i2 = iIntValue;
                    in.swiggy.android.discovery.services.d dVar2 = eVar2.f47188i;
                    if (dVar2 == null) {
                        Intrinsics.l("dineoutRestaurantDetailNavigatorService");
                        throw null;
                    }
                    BusinessLine businessLine = eVar2.f47181a;
                    ThemeType themeType = eVar2.b;
                    businessLine.getClass();
                    themeType.getClass();
                    dVar2.f42388a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.interfaces.k(businessLine, themeType, arrayList3, i2, true, true)));
                    break;
                }
                return null;
            case 12:
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar3 = ((in.swiggy.android.dynamicwidget.shared.databinding.a) this.b).y;
                if (eVar3 != null) {
                    in.swiggy.android.mxn.feature.dynamicwidget.a aVar2 = eVar3.T1;
                    if (Intrinsics.e(aVar2.f58770c, Boolean.TRUE) && Intrinsics.e(aVar2.f58771d, Boolean.FALSE) && !aVar2.f58772e && ((function0 = aVar2.b) == null || ((Boolean) function0.invoke()).booleanValue())) {
                        aVar2.f58772e = true;
                        eVar3.U1.f(false);
                        eVar3.X0();
                    }
                }
                return null;
            case 13:
                FilterBottomSheetDiscoveryFragment filterBottomSheetDiscoveryFragment = (FilterBottomSheetDiscoveryFragment) ((in.swiggy.android.feature.offers.newsortfilter.viewmodel.c) this.b).E.f49635e;
                if (filterBottomSheetDiscoveryFragment != null) {
                    filterBottomSheetDiscoveryFragment.dismiss();
                }
                return null;
            case 14:
                in.swiggy.android.viewmodels.j jVar = (in.swiggy.android.viewmodels.j) ((u3) this.b).A;
                if (jVar != null) {
                    jVar.q.invoke(jVar);
                }
                return null;
            case 15:
                in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) this.b;
                in.swiggy.android.tejas.feature.home.model.b bVar2 = yVar.n4().p;
                CTA cta = bVar2 != null ? bVar2.getCta() : null;
                String link2 = cta != null ? cta.getLink() : null;
                if (link2 == null || link2.length() == 0) {
                    yVar.G6();
                } else {
                    yVar.n4().n.f(false);
                    yVar.S.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.r0(link2, null, null)));
                }
                in.swiggy.android.discovery.backToTop.c cVarN4 = yVar.n4();
                int i3 = yVar.e4;
                in.swiggy.android.tejas.feature.home.model.b bVar3 = cVarN4.p;
                Integer num2 = cVarN4.o;
                if (bVar3 != null && num2 != null) {
                    int iIntValue2 = num2.intValue();
                    androidx.appcompat.app.t0 t0Var = cVarN4.f41645c;
                    String requestId = bVar3.getRequestId();
                    String strD = bVar3.d();
                    requestId.getClass();
                    strD.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) t0Var.b;
                    aVar3.d(aVar3.s("food-page", "click-back-to-top-crouton", "", i3, androidx.appcompat.app.t0.h(strD), androidx.appcompat.app.t0.j(iIntValue2, requestId)));
                }
                return null;
            case 16:
                ((in.swiggy.android.food.generated.callback.a) this.b).a();
                return null;
            case 17:
                ((in.swiggy.android.generated.callback.a) this.b).a();
                return null;
            case 18:
                in.swiggy.android.imCart.crouton.l lVar3 = (in.swiggy.android.imCart.crouton.l) this.b;
                lVar3.f52148e.invoke(lVar3.o);
                lVar3.a(true);
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.imCart.halfcard.flashSale.d) this.b).V3();
                return null;
            case 20:
                in.swiggy.android.imCart.customisation.viewModel.f fVar = ((in.swiggy.android.imCart.databinding.e) this.b).Q;
                if (fVar != null) {
                    in.swiggy.android.imCart.listeners.k kVar3 = fVar.f52194e;
                    Variation variation2 = fVar.b;
                    in.swiggy.android.imCart.e0 cart = kVar3.getCart();
                    cart.getClass();
                    if (variation2 != null) {
                        strN = in.swiggy.android.dodineoutwidgets.di.a.n(variation2);
                        if (strN == null) {
                            in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
                            if (c0Var == null) {
                                lVar = null;
                            } else {
                                Iterator it2 = c0Var.f52017a.b.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        lVar2 = (in.swiggy.android.imCart.data.l) next;
                                        if (!Intrinsics.e(lVar2.f52274c.getItemId(), variation2.getItemId())) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                    lVar = (in.swiggy.android.imCart.data.l) next;
                                } while (!Intrinsics.e(lVar2.f52274c.getSpinId(), variation2.getSpinId()));
                                lVar = (in.swiggy.android.imCart.data.l) next;
                            }
                            if (lVar == null || (variation = lVar.f52274c) == null) {
                                strN = null;
                            } else {
                                strN = in.swiggy.android.dodineoutwidgets.di.a.n(variation);
                            }
                        }
                    } else {
                        strN = null;
                    }
                    kVar3.j3(strN);
                }
                return null;
            case 21:
                ((in.swiggy.android.imOverlay.viewmodels.g) this.b).S3();
                return null;
            case 22:
                in.swiggy.android.imOverlay.multivariant.viewmodel.c cVar = (in.swiggy.android.imOverlay.multivariant.viewmodel.c) this.b;
                in.swiggy.android.instamart.utils.e eVar4 = (in.swiggy.android.instamart.utils.e) cVar.D.getF87262a();
                if (eVar4 == null || (bVar = (in.swiggy.dls.componentkit.tabs.b) eVar4.f54190c.getF87262a()) == null || !bVar.a()) {
                    AnalyticsData analyticsData = cVar.s;
                    if (analyticsData != null && (clickObjectName = analyticsData.getClickObjectName()) != null) {
                        cVar.R3(EventType.CLICK, clickObjectName);
                    }
                    HashMap map = new HashMap();
                    String str2 = cVar.t;
                    if (str2 != null) {
                        map.put("INSTAMART_PRODUCT_ID", str2);
                    }
                    String str3 = cVar.u;
                    if (str3 != null) {
                        map.put("INSTAMART_PARENT_PRODUCT_ID", str3);
                    }
                    String str4 = cVar.v;
                    if (str4 != null) {
                        map.put("INSTAMART_SPIN_ID", str4);
                    }
                    BusinessLine businessLine2 = BusinessLine.Instamart;
                    Function0 function1 = cVar.n;
                    ArrayList arrayList4 = function1 != null ? (ArrayList) function1.invoke() : null;
                    AnalyticsData analyticsData2 = cVar.s;
                    Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                    AnalyticsData analyticsData3 = cVar.s;
                    String screenName = analyticsData3 != null ? analyticsData3.getScreenName() : null;
                    businessLine2.getClass();
                    if (extraData != null) {
                        HashMap mapR = androidx.appcompat.widget.a1.r(extraData);
                        if (screenName != null) {
                            mapR.put("screenName", screenName);
                        }
                        arrayList = new ArrayList();
                        if (arrayList4 != null) {
                            arrayList.addAll(arrayList4);
                        }
                        in.swiggy.android.dagger.n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
                        mapR.remove("storeId");
                        arrayList.add(mapR);
                    } else {
                        arrayList = null;
                    }
                    cVar.f52590k.h("OPEN_PDP", null, arrayList, map);
                    Function0 function2 = cVar.f52592m;
                    if (function2 != null) {
                        function2.invoke();
                    }
                }
                return null;
            case 23:
                Function0 function3 = ((in.swiggy.android.imOverlay.multivariant.viewmodel.u) this.b).f52660f;
                if (function3 != null) {
                    function3.invoke();
                }
                return null;
            case 24:
                in.swiggy.android.imPdp.viewmodels.j jVar2 = (in.swiggy.android.imPdp.viewmodels.j) this.b;
                ObservableInt observableInt2 = jVar2.f52888c;
                jVar2.b("click-pdp-instaupgrade-cta", false);
                int i4 = jVar2.o;
                if (i4 > 0) {
                    observableInt2.f(i4);
                    observableInt2.b();
                }
                return null;
            case 25:
                ((in.swiggy.android.imPdp.viewmodels.m0) this.b).f52917g.invoke();
                return null;
            case 26:
                in.swiggy.android.imPdp.viewmodels.b0 b0Var = (in.swiggy.android.imPdp.viewmodels.b0) this.b;
                b0Var.f52834d.invoke();
                ObservableBoolean observableBoolean2 = b0Var.f52833c;
                observableBoolean2.f(!observableBoolean2.b);
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.imPdp.viewmodels.i0 i0Var = (in.swiggy.android.imPdp.viewmodels.i0) this.b;
                i0Var.getClass();
                BusinessLine businessLine3 = BusinessLine.Instamart;
                ArrayList arrayList5 = i0Var.f52881e;
                AnalyticsData analyticsDataL = i0Var.l();
                Map<String, String> extraData2 = analyticsDataL != null ? analyticsDataL.getExtraData() : null;
                String str5 = i0Var.f52878a;
                businessLine3.getClass();
                if (extraData2 != null) {
                    HashMap map2 = new HashMap();
                    map2.putAll(extraData2);
                    map2.put("screenName", str5);
                    arrayList2 = new ArrayList();
                    if (arrayList5 != null) {
                        arrayList2.addAll(arrayList5);
                    }
                    in.swiggy.android.dagger.n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map2);
                    map2.remove("storeId");
                    arrayList2.add(map2);
                } else {
                    arrayList2 = null;
                }
                i0Var.f52879c.h("deeplink", i0Var.b.getLink(), arrayList2, null);
                i0Var.onClick();
                return null;
            case 28:
                in.swiggy.android.imPdp.viewmodels.l0 l0Var = (in.swiggy.android.imPdp.viewmodels.l0) this.b;
                ObservableBoolean observableBoolean3 = l0Var.t;
                boolean z2 = observableBoolean3.b;
                observableBoolean3.f(!z2);
                boolean z3 = l0Var.t.b;
                ObservableInt observableInt3 = l0Var.s;
                if (z3) {
                    observableInt3.f(-2);
                } else {
                    observableInt3.f(((Number) l0Var.r.getF87262a()).intValue());
                }
                l0Var.f52912m.put(Integer.valueOf(l0Var.n), Boolean.valueOf(observableBoolean3.b));
                if (!z2 && observableBoolean3.b) {
                    l0Var.S3("click-show-more", false);
                } else if (z2 && !observableBoolean3.b) {
                    l0Var.S3("click-collapse", false);
                }
                return null;
            default:
                ((in.swiggy.android.imPdp.generated.callback.a) this.b).a();
                return null;
        }
    }

    public /* synthetic */ w0(int i2) {
        this.f43512a = i2;
    }
}
