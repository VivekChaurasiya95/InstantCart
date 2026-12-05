package in.swiggy.android.instamart_widgets.pdp.infocard;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_widgets.h;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.menupage.subpages.pockethero.PocketHeroOfferPopUpFragment;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardSectionInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.w;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54780a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f54780a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object failure;
        ?? arrayList;
        Throwable th;
        Long min;
        Long max;
        Long selectedMax;
        Long selectedMin;
        List listSplit$default;
        Set setI0;
        int i2 = this.f54780a;
        String str = "";
        Throwable th2 = null;
        th2 = null;
        boolean z = true;
        boolean z2 = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                if (!eVar.f54787j) {
                    eVar.v.f(true);
                }
                return Unit.f87273a;
            case 1:
                ((in.swiggy.android.instamart_widgets.pdp.productdetailscta.a) obj).f54832g.f(true);
                return Unit.f87273a;
            case 2:
                HashMap map = ((in.swiggy.android.instamart_widgets.pdp.tabular.b) obj).f54846e;
                return Boolean.valueOf((map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) == WidgetVariant.VARIANT_PDP);
            case 3:
                in.swiggy.android.instamart_widgets.rxdescription.a aVar = (in.swiggy.android.instamart_widgets.rxdescription.a) obj;
                j jVar = aVar.f54883a;
                BusinessLine businessLine = BusinessLine.Instamart;
                k kVar = aVar.f54885d;
                return j.a(jVar, businessLine, Integer.valueOf(kVar.n(g.dimen_60dp)), Integer.valueOf(kVar.n(g.dimen_40dp)), false, false, 994);
            case 4:
                in.swiggy.android.instamart_widgets.searchresults.nofilter.a aVar2 = (in.swiggy.android.instamart_widgets.searchresults.nofilter.a) obj;
                dagger.a aVar3 = aVar2.f54895i;
                if (aVar3 == null) {
                    Intrinsics.l("instamartSearchDataRepository");
                    throw null;
                }
                String str2 = ((in.swiggy.android.instamart.repository.g) aVar3.get()).a().f53999a;
                String str3 = str2 == null ? "-" : str2;
                in.swiggy.android.instamart.repository.k kVar2 = aVar2.f54896j;
                if (kVar2 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                String strF = kVar2.f(StoreType.PRIMARY);
                Pair pair = new Pair("storeId", strF != null ? strF : "-");
                Pair pair2 = new Pair("bl", "IM");
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                ArrayList arrayListW4 = ((o0) aVar2.f54890d.f55049c.b).w4();
                aVar4.getClass();
                Map mapG = p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayListW4)));
                try {
                    kotlin.k kVar3 = Result.b;
                    com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
                    in.swiggy.android.repositories.listing.d dVar = aVar2.f54898l;
                    if (dVar == null) {
                        Intrinsics.l("sortFilterContext");
                        throw null;
                    }
                    ArrayList<in.swiggy.android.tejas.oldapi.models.listing.b> arrayList2 = dVar.f62805f;
                    if (arrayList2 != null) {
                        for (in.swiggy.android.tejas.oldapi.models.listing.b bVar : arrayList2) {
                            String type = bVar.getType();
                            in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                            if (Intrinsics.e(type, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE)) {
                                l range = bVar.getRange();
                                long jLongValue = 0;
                                long jLongValue2 = (range == null || (selectedMin = range.getSelectedMin()) == null) ? 0L : selectedMin.longValue();
                                if (range != null && (selectedMax = range.getSelectedMax()) != null) {
                                    jLongValue = selectedMax.longValue();
                                }
                                boolean z3 = (range == null || (min = range.getMin()) == null || jLongValue2 != min.longValue() || (max = range.getMax()) == null || jLongValue != max.longValue()) ? z2 : z;
                                th = th2;
                                k kVar4 = aVar2.f54897k;
                                if (kVar4 == null) {
                                    Intrinsics.l("resourceService");
                                    throw th;
                                }
                                int i3 = h.post_min_camel_casing;
                                String title = bVar.getTitle();
                                if (title == null) {
                                    title = "";
                                }
                                String strD = kVar4.d(i3, title);
                                k kVar5 = aVar2.f54897k;
                                if (kVar5 == null) {
                                    Intrinsics.l("resourceService");
                                    throw th;
                                }
                                int i4 = h.post_max_camel_casing;
                                String title2 = bVar.getTitle();
                                if (title2 == null) {
                                    title2 = "";
                                }
                                String strD2 = kVar5.d(i4, title2);
                                if (z3) {
                                    w wVar = w.INSTANCE;
                                    fVar.f(strD, wVar);
                                    fVar.f(strD2, wVar);
                                } else {
                                    in.swiggy.android.feature.logout.a.S(fVar, strD, String.valueOf(jLongValue2));
                                    in.swiggy.android.feature.logout.a.S(fVar, strD2, String.valueOf(jLongValue));
                                }
                            } else {
                                th = th2;
                                List optionList = bVar.getOptionList();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj2 : optionList) {
                                    in.swiggy.android.tejas.oldapi.models.listing.c cVar = (in.swiggy.android.tejas.oldapi.models.listing.c) obj2;
                                    if (cVar.g() && cVar.h()) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    arrayList4.add(((in.swiggy.android.tejas.oldapi.models.listing.c) it.next()).getOption());
                                }
                                String title3 = bVar.getTitle();
                                if (title3 == null) {
                                    title3 = "";
                                }
                                ArrayList arrayList5 = new ArrayList();
                                Iterator it2 = arrayList4.iterator();
                                while (it2.hasNext()) {
                                    d0 d0VarC = m.c((String) it2.next());
                                    d0VarC.getClass();
                                    arrayList5.add(d0VarC);
                                }
                                fVar.f(title3, new kotlinx.serialization.json.d(arrayList5));
                            }
                            th2 = th;
                            z = true;
                            z2 = false;
                        }
                    }
                    Throwable th3 = th2;
                    in.swiggy.android.repositories.listing.d dVar2 = aVar2.f54898l;
                    if (dVar2 == null) {
                        Intrinsics.l("sortFilterContext");
                        throw th3;
                    }
                    ArrayList arrayList6 = dVar2.f62807h;
                    if (arrayList6 != null) {
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj3 : arrayList6) {
                            in.swiggy.android.tejas.oldapi.models.listing.e eVar2 = (in.swiggy.android.tejas.oldapi.models.listing.e) obj3;
                            if (eVar2.h() && eVar2.i()) {
                                arrayList7.add(obj3);
                            }
                        }
                        arrayList = new ArrayList(b0.q(arrayList7, 10));
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((in.swiggy.android.tejas.oldapi.models.listing.e) it3.next()).getTitle());
                        }
                    } else {
                        arrayList = EmptyList.f87280a;
                    }
                    k kVar6 = aVar2.f54897k;
                    if (kVar6 == null) {
                        Intrinsics.l("resourceService");
                        throw th3;
                    }
                    String string = kVar6.getString(h.imw_sort);
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it4 = ((Iterable) arrayList).iterator();
                    while (it4.hasNext()) {
                        d0 d0VarC2 = m.c((String) it4.next());
                        d0VarC2.getClass();
                        arrayList8.add(d0VarC2);
                    }
                    fVar.f(string, new kotlinx.serialization.json.d(arrayList8));
                    Map mapB = kotlin.collections.o0.b(new Pair("filtersApplied", fVar.b().toString()));
                    kotlinx.serialization.json.a aVar5 = kotlinx.serialization.json.b.f88604d;
                    aVar5.getClass();
                    z1 z1Var = z1.f88597a;
                    failure = aVar5.d(new r0(z1Var, z1Var), mapB);
                    kotlin.k kVar7 = Result.b;
                    Object obj4 = str;
                    if (!(failure instanceof Result.Failure)) {
                        obj4 = failure;
                    }
                    return new AnalyticsData("store-menu-search-instamart", str3, (String) obj4, "impression-filter-no-items", null, null, null, mapG, 112, null);
                } catch (Throwable th4) {
                    kotlin.k kVar8 = Result.b;
                    failure = new Result.Failure(th4);
                }
                break;
            case 5:
                in.swiggy.android.instamart_widgets.searchresults.shimmer.a aVar6 = (in.swiggy.android.instamart_widgets.searchresults.shimmer.a) obj;
                aVar6.f54902d.f(new in.swiggy.android.commonsui.ui.view.j(aVar6.f54904f, TextColor.TEXT_COLOR_MED_EMPHASIS, TextStyleV2.BODY2_NEUTRAL_MEDIUM, 3500L, 0L));
                aVar6.f54903e.f(new in.swiggy.android.commonsui.ui.view.j(aVar6.f54905g, TextColor.SPECIAL_POSITIVE, TextStyleV2.BODY2_NEUTRAL_BOLD, 2800L, 700L));
                return Unit.f87273a;
            case 6:
                return ((in.swiggy.android.instamart_widgets_kit.multivariant.a) obj).f55027c;
            case 7:
                in.swiggy.android.commonapp.navigator.e eVar3 = SplitPageOverlayFragment.W1;
                return new in.swiggy.android.commonsui.lifecycle.a((SplitPageOverlayFragment) obj);
            case 8:
                return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(((in.swiggy.android.instamartcommons.pathways.a) obj).f55247g).f69592a);
            case 9:
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.listing.unserviceability.model.b bVar2 = ((in.swiggy.android.instamartcommons.viewmodels.a) obj).f55249a;
                RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = bVar2.getWidgetId();
                aVar7.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            case 10:
                return (in.swiggy.android.analytics.interfaces.a) ((in.swiggy.android.itemcollection.quicks.analytics.a) obj).b.get();
            case 11:
                ((in.swiggy.android.locationhalfcard.handler.a) obj).invoke();
                return Unit.f87273a;
            case 12:
                ((in.swiggy.android.locationhalfcard.handler.b) obj).invoke();
                return Unit.f87273a;
            case 13:
                return Integer.valueOf(((in.swiggy.android.menu.componentviewmodel.pop.b) obj).f4().n(g.dimen_48dp));
            case 14:
                return Integer.valueOf(((in.swiggy.android.menu.componentviewmodel.pop.c) obj).Y3().n(g.dimen_140dp));
            case 15:
                return new in.swiggy.android.menupage.m((in.swiggy.android.menupage.c) obj);
            case 16:
                String value = ((in.swiggy.android.menupage.factories.f) obj).f56263c.getValue("disable_menu_optimisations_v2");
                return Boolean.valueOf(com.facebook.appevents.j.O(value != null ? value : "true", false));
            case 17:
                String value2 = ((in.swiggy.android.menupage.factories.h) obj).f56276g.getValue("disable_menu_optimisations_v2");
                return Boolean.valueOf(com.facebook.appevents.j.O(value2 != null ? value2 : "true", false));
            case 18:
                in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.c cVar2 = (in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.c) obj;
                in.swiggy.android.analytics.interfaces.a aVar8 = cVar2.f56593j;
                if (aVar8 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                if (aVar8 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                Restaurant restaurant = cVar2.f56588e;
                String str4 = restaurant != null ? restaurant.mId : null;
                HalfCardPopUpInfoData halfCardPopUpInfoData = (HalfCardPopUpInfoData) cVar2.f56595l.getValue();
                String str5 = str;
                if (halfCardPopUpInfoData != null) {
                    HalfCardSectionInfoData halfCardPopUpHeader = halfCardPopUpInfoData.getHalfCardPopUpHeader();
                    str5 = str;
                    if (halfCardPopUpHeader != null) {
                        String message = halfCardPopUpHeader.getMessage();
                        str5 = str;
                        if (message != null) {
                            str5 = message;
                        }
                    }
                }
                aVar8.d(aVar8.q("menu", "click-es-comms-half-card-ack", str4, "", in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.c.R3(cVar2, str5)));
                cVar2.f56587d.a();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                RestaurantSla restaurantSla = ((in.swiggy.android.menupage.subpages.outletselector.viewmodels.c) obj).f56641d.mSla;
                return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
            case 20:
                PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment = (PocketHeroOfferPopUpFragment) obj;
                pocketHeroOfferPopUpFragment.u1().K3("CTA");
                pocketHeroOfferPopUpFragment.dismissAllowingStateLoss();
                return Unit.f87273a;
            case 21:
                com.facebook.network.connectionclass.b.f16362a.f16366e.remove((in.swiggy.android.mndutils.a) obj);
                return Unit.f87273a;
            case 22:
                SharedPreferences sharedPreferences = ((in.swiggy.android.mndutils.e) obj).f57122a;
                Map<String, ?> all = sharedPreferences.getAll();
                all.getClass();
                Iterator<Map.Entry<String, ?>> it5 = all.entrySet().iterator();
                while (it5.hasNext()) {
                    String key = it5.next().getKey();
                    key.getClass();
                    if (StringsKt.K(key, "home-store-", false)) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.getClass();
                        editorEdit.remove(key);
                        editorEdit.apply();
                    }
                }
                com.facebook.appevents.internal.e.P(sharedPreferences, "home_old_cache_cleared", Boolean.TRUE);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.mndutils.litemode.e eVar4 = (in.swiggy.android.mndutils.litemode.e) obj;
                if (eVar4.r) {
                    return Unit.f87273a;
                }
                eVar4.r = true;
                eVar4.T3(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                eVar4.V3(0);
                eVar4.W3();
                return Unit.f87273a;
            case 24:
                in.swiggy.android.commonsui.model.e eVar5 = (in.swiggy.android.commonsui.model.e) obj;
                return new LabelViewAttributes(eVar5.f32302a, eVar5.b, eVar5.f32303c, eVar5.f32304d);
            case 25:
                kotlin.reflect.k[] kVarArr = MvvmBottomSheetDialogFragment.V1;
                return ((MvvmBottomSheetDialogFragment) obj).U;
            case 26:
                in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar9 = (in.swiggy.android.mvvm.viewmodels.dynamicWidget.a) obj;
                kotlin.reflect.k[] kVarArr2 = in.swiggy.android.mvvm.viewmodels.dynamicWidget.a.J;
                in.swiggy.android.commonapp.navigator.e eVar6 = aVar9.w;
                kotlin.reflect.k[] kVarArr3 = in.swiggy.android.mvvm.viewmodels.dynamicWidget.a.J;
                String str6 = (String) eVar6.getValue(aVar9, kVarArr3[2]);
                String str7 = str6 == null ? "" : str6;
                k kVar9 = aVar9.p;
                if (kVar9 == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                List list = (List) aVar9.v.getValue(aVar9, kVarArr3[1]);
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                return new in.swiggy.android.widget.multisizemxn.item.d(null, str7, kVar9, list, null, null, null, 225);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String string2 = ((in.swiggy.android.mvvm.viewmodels.settings.d) obj).a4().getString("android_communication_channels", "whatsapp,sms");
                return (string2 == null || (listSplit$default = StringsKt__StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null)) == null || (setI0 = CollectionsKt.I0(listSplit$default)) == null) ? EmptySet.f87282a : setI0;
            case 28:
                String value3 = ((in.swiggy.android.mxn.ads.c) obj).b.getValue("enable_android_google_ads_v2");
                if (value3 == null) {
                    value3 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return Boolean.valueOf(Boolean.valueOf(com.facebook.appevents.j.O(value3, false)).equals(Boolean.TRUE));
            default:
                return Boolean.valueOf(in.swiggy.android.network.interceptors.v.t(((in.swiggy.android.mxn.analytics.d) obj).f58282e, "vertical_listing_per_load_impression", "true"));
        }
    }
}
