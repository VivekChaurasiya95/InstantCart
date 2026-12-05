package in.swiggy.android.widget.rig.compose.factory;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarkerType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.listing.rig.model.ContainerStyling;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.rig.compose.kit.RigBaseMarkerType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOfferKind;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends in.swiggy.android.widget.compose.kit.o {
    public final com.google.android.gms.measurement.internal.v A;
    public final kotlinx.coroutines.flow.e0 B;
    public LambdaSubscriber C;
    public boolean D;
    public boolean E;
    public boolean F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RIGEntity f77478a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.maps.l f77483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.d f77484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d f77485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.searchresults.guidedsearch.d f77486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f77487k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f77488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f77489m;
    public final boolean n;
    public final boolean o;
    public final Map p;
    public final Map q;
    public final Function0 r;
    public final Restaurant s;
    public final boolean t;
    public final in.swiggy.android.listingkit.handlers.a u;
    public final Lazy v;
    public final List w;
    public final List x;
    public final ArrayList y;
    public final RestaurantEntity z;

    /* JADX WARN: Code duplicated, block: B:117:0x041a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0422  */
    /* JADX WARN: Code duplicated, block: B:128:0x043f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0445  */
    /* JADX WARN: Code duplicated, block: B:144:0x0470  */
    /* JADX WARN: Code duplicated, block: B:146:0x0478  */
    /* JADX WARN: Code duplicated, block: B:149:0x0483  */
    /* JADX WARN: Code duplicated, block: B:151:0x0486  */
    /* JADX WARN: Code duplicated, block: B:152:0x048b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0493  */
    /* JADX WARN: Code duplicated, block: B:190:0x053e  */
    /* JADX WARN: Code duplicated, block: B:226:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:229:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:230:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0371  */
    /* JADX WARN: Code duplicated, block: B:72:0x037c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0380  */
    /* JADX WARN: Code duplicated, block: B:87:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:99:0x03e7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v44, types: [in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker] */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r16v2, types: [in.swiggy.android.widget.rig.compose.kit.e, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4, types: [in.swiggy.android.widget.rig.compose.kit.f] */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r2v24, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r40v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r42v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r47v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r47v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    public e(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, in.swiggy.android.analytics.attribution.b bVar2, in.swiggy.android.analytics.attribution.b bVar3, String str, com.google.android.gms.maps.l lVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.d dVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d dVar2, in.swiggy.android.searchresults.guidedsearch.d dVar3, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar, Optional optional, boolean z, boolean z2, boolean z3, Map map, Map map2, Function0 function0) throws Throwable {
        List list;
        ?? arrayList;
        ArrayList arrayList2;
        ?? K;
        ?? fVar;
        boolean z4;
        String str2;
        in.swiggy.android.widget.rig.compose.kit.h hVar;
        String str3;
        in.swiggy.android.widget.rig.compose.kit.e eVarA;
        CharSequence charSequence;
        CharSequence charSequence2;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        in.swiggy.android.widget.rig.compose.kit.i iVar;
        in.swiggy.android.widget.rig.compose.kit.b bVar4;
        RigBaseSlaIcon rigBaseSlaIcon;
        DlsFontV2 dlsFontV2B0;
        Float fValueOf;
        ContainerStyling containerStyling;
        Float itemSpacing;
        int iFloatValue;
        TextInfoV2 titleInfo;
        LabelFont font;
        TextInfoV2 titleInfo2;
        aVar.getClass();
        kVar.getClass();
        optional.getClass();
        this.f77478a = rIGEntity;
        this.b = analyticsData;
        this.f77479c = bVar;
        this.f77480d = bVar2;
        this.f77481e = bVar3;
        this.f77482f = str;
        this.f77483g = lVar;
        this.f77484h = dVar;
        this.f77485i = dVar2;
        this.f77486j = dVar3;
        this.f77487k = aVar;
        this.f77488l = kVar;
        this.f77489m = z;
        this.n = z2;
        this.o = z3;
        this.p = map;
        this.q = map2;
        this.r = function0;
        this.s = rIGEntity.getData().getRestaurant();
        boolean z5 = rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_REVAMPED;
        this.t = z5;
        Throwable th = null;
        this.u = (in.swiggy.android.listingkit.handlers.a) optional.orElse(null);
        this.v = LazyKt.lazy(new c(this, 0));
        if (z5) {
            list = EmptyList.f87280a;
        } else {
            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(rIGEntity.getData().getMenuItems(), 10));
            int i2 = 0;
            for (Iterator it = r1.iterator(); it.hasNext(); it = it) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    Throwable th2 = th;
                    kotlin.collections.a0.p();
                    throw th2;
                }
                ListingMenuItem listingMenuItem = (ListingMenuItem) next;
                Restaurant restaurant = this.s;
                CTA cta = this.f77478a.getData().getCta();
                AnalyticsData analyticsDataH = h(listingMenuItem);
                AnalyticsData analyticsData2 = this.b;
                in.swiggy.android.analytics.attribution.b bVar5 = this.f77480d;
                Map map3 = this.p;
                i2 = i3;
                arrayList3.add(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.j(listingMenuItem, restaurant, cta, analyticsDataH, analyticsData2, bVar5, i3, map3 != null ? kotlin.collections.p0.o(map3) : th, this.f77478a.getContextMetadata(), "", "", this.f77478a.getData().getId(), this.n, this.o, false, this.u));
                th = th;
            }
            list = arrayList3;
        }
        ?? r16 = th;
        this.w = list;
        if (this.t) {
            arrayList = new ArrayList(kotlin.collections.b0.q(this.f77478a.getData().getMenuItems(), 10));
            int i4 = 0;
            for (Iterator it2 = r1.iterator(); it2.hasNext(); it2 = it2) {
                Object next2 = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw r16;
                }
                ListingMenuItem listingMenuItem2 = (ListingMenuItem) next2;
                Restaurant restaurant2 = this.s;
                CTA cta2 = this.f77478a.getData().getCta();
                AnalyticsData analyticsDataH2 = h(listingMenuItem2);
                AnalyticsData analyticsData3 = this.b;
                in.swiggy.android.analytics.attribution.b bVar6 = this.f77481e;
                Map map4 = this.p;
                i4 = i5;
                arrayList.add(new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k(listingMenuItem2, restaurant2, cta2, analyticsDataH2, analyticsData3, bVar6, i5, map4 != null ? kotlin.collections.p0.o(map4) : r16, this.f77478a.getContextMetadata(), "", "", this.f77478a.getData().getId(), this.n, this.o, false, this.u));
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        this.x = arrayList;
        if (this.t) {
            Iterable<in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k> iterable = (Iterable) arrayList;
            arrayList2 = new ArrayList(kotlin.collections.b0.q(iterable, 10));
            for (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k kVar2 : iterable) {
                String str4 = kVar2.f73292a.getMenuItem().mId;
                if (str4 == null) {
                    str4 = "";
                }
                arrayList2.add(new in.swiggy.android.widget.rig.compose.kit.g(in.swiggy.android.nux.loginlimit.h.Q(this.f77485i.a(kVar2), this.r), androidx.compose.ui.unit.a.i(kVar2.f73297g, str4, "_")));
            }
        } else {
            List<in.swiggy.android.widget.horizontal.menu.item.compose.factory.j> list2 = this.w;
            ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list2, 10));
            for (in.swiggy.android.widget.horizontal.menu.item.compose.factory.j jVar : list2) {
                String str5 = jVar.f73160a.getMenuItem().mId;
                if (str5 == null) {
                    str5 = "";
                }
                arrayList4.add(new in.swiggy.android.widget.rig.compose.kit.g(in.swiggy.android.nux.loginlimit.h.Q(this.f77484h.a(jVar), this.r), androidx.compose.ui.unit.a.i(jVar.f73165g, str5, "_")));
            }
            arrayList2 = arrayList4;
        }
        this.y = arrayList2;
        RestaurantEntity restaurantEntity = new RestaurantEntity(this.s, null, this.f77478a.getData().getCta(), null, null, null, false, null, null, 506, null);
        restaurantEntity.setContextMetadata(this.f77478a.getContextMetadata());
        this.z = restaurantEntity;
        this.A = new com.google.android.gms.measurement.internal.v(28);
        com.google.android.gms.maps.l lVar2 = this.f77483g;
        RIGEntity rIGEntity2 = this.f77478a;
        AnalyticsData analyticsData4 = this.b;
        String screenName = analyticsData4 != null ? analyticsData4.getScreenName() : r16;
        screenName = screenName == 0 ? "" : screenName;
        RigBaseComposeViewModel$_itemFlow$1 rigBaseComposeViewModel$_itemFlow$1 = new RigBaseComposeViewModel$_itemFlow$1(1, this, e.class, "onNestedImpression", "onNestedImpression(Lin/swiggy/android/widget/rig/compose/kit/RigImpressionAction;)V", 0);
        Restaurant restaurant3 = rIGEntity2.getData().getRestaurant();
        in.swiggy.android.widget.restaurant.commons.k kVar3 = new in.swiggy.android.widget.restaurant.commons.k(restaurant3, null, (in.swiggy.android.commons.utils.contextservice.c) lVar2.f21193a, (in.swiggy.android.mvvm.services.k) lVar2.b, null, (in.swiggy.android.repositories.interfaces.b) lVar2.f21194c, (SharedPreferences) lVar2.f21195d, (in.swiggy.android.apputils.configurablerating.b) lVar2.f21196e, false, rIGEntity2.getData().getDishSrpOfferVariantType(), (IFeatureFlags) lVar2.f21197f, (in.swiggy.android.commonsui.utils.dls.j) lVar2.f21199h, (in.swiggy.android.commonsui.utils.dls.i) lVar2.f21198g, false, null, rIGEntity2.getData().getHeaderAction(), null, new in.swiggy.android.widget.grid.dish.first.compose.factory.j(restaurant3, lVar2, screenName, rIGEntity2, 7), null, 705058);
        String id = rIGEntity2.getData().getId();
        if (id != null) {
            K = StringsKt.T(id) ? r16 : id;
            if (K == 0) {
                String widgetId = rIGEntity2.getWidgetId();
                K = StringsKt.T(widgetId) ? r16 : widgetId;
                if (K == 0) {
                    K = defpackage.w.k("rig_", restaurant3.mId);
                }
            }
        } else {
            String widgetId2 = rIGEntity2.getWidgetId();
            if (StringsKt.T(widgetId2)) {
            }
            if (K == 0) {
                K = defpackage.w.k("rig_", restaurant3.mId);
            }
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) lVar2.f21193a;
        Restaurant restaurant4 = kVar3.f77207a;
        RxPersonalisationMarker rxPersonalisationMarker = restaurant4.rxPersonalisationMarker;
        if (rxPersonalisationMarker != null) {
            ?? r11 = o.f77555a.contains(rxPersonalisationMarker.getMarkerType()) ? rxPersonalisationMarker : r16;
            if (r11 != 0) {
                fVar = new in.swiggy.android.widget.rig.compose.kit.f(r11.getText(), r11.getMarkerType() == RxPersonalisationMarkerType.MARKER_TYPE_HIGHLY_RATED ? RigBaseMarkerType.HIGHLY_RATED : RigBaseMarkerType.PERSONALISED);
            } else {
                fVar = r16;
            }
        } else {
            fVar = r16;
        }
        if (kVar3.P.b) {
            ObservableField observableField = kVar3.O;
            CharSequence charSequence3 = (CharSequence) observableField.b;
            if (charSequence3 != null && !StringsKt.T(charSequence3)) {
                String str6 = (String) observableField.b;
                hVar = new in.swiggy.android.widget.rig.compose.kit.h(str6 == null ? "" : str6, RigBaseOfferKind.CASHBACK, r16);
            } else if (kVar3.S.b || ((mVar = kVar3.u) != null && mVar.f77228j)) {
                z4 = kVar3.y.b;
                ObservableField observableField2 = kVar3.J;
                if (!z4 && (charSequence2 = (CharSequence) observableField2.b) != null && !StringsKt.T(charSequence2)) {
                    String str7 = (String) observableField2.b;
                    hVar = new in.swiggy.android.widget.rig.compose.kit.h(str7 == null ? "" : str7, RigBaseOfferKind.POCKET_HERO, null);
                } else if (kVar3.f() || (charSequence = (CharSequence) observableField2.b) == null || StringsKt.T(charSequence)) {
                    str2 = kVar3.q;
                    if (StringsKt.T(str2)) {
                        hVar = null;
                    } else {
                        RigBaseOfferKind rigBaseOfferKind = RigBaseOfferKind.SOS;
                        str3 = kVar3.r;
                        str3 = StringsKt.T(str3) ? null : str3;
                        if (str3 != null) {
                            eVarA = lVar2.a(str3);
                        } else {
                            eVarA = null;
                        }
                        hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind, eVarA);
                    }
                } else {
                    String str8 = (String) observableField2.b;
                    hVar = new in.swiggy.android.widget.rig.compose.kit.h(str8 == null ? "" : str8, !StringsKt.T(com.bumptech.glide.f.u(restaurant4)) ? RigBaseOfferKind.DEAL : RigBaseOfferKind.STANDARD, null);
                }
            } else {
                ObservableField observableField3 = kVar3.R;
                CharSequence charSequence4 = (CharSequence) observableField3.b;
                if (charSequence4 == null || StringsKt.T(charSequence4)) {
                    z4 = kVar3.y.b;
                    ObservableField observableField4 = kVar3.J;
                    if (!z4) {
                        if (kVar3.f()) {
                            str2 = kVar3.q;
                            if (StringsKt.T(str2)) {
                                RigBaseOfferKind rigBaseOfferKind2 = RigBaseOfferKind.SOS;
                                str3 = kVar3.r;
                                if (StringsKt.T(str3)) {
                                }
                                if (str3 != null) {
                                    eVarA = lVar2.a(str3);
                                } else {
                                    eVarA = null;
                                }
                                hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind2, eVarA);
                            } else {
                                hVar = null;
                            }
                        } else {
                            str2 = kVar3.q;
                            if (StringsKt.T(str2)) {
                                RigBaseOfferKind rigBaseOfferKind3 = RigBaseOfferKind.SOS;
                                str3 = kVar3.r;
                                if (StringsKt.T(str3)) {
                                }
                                if (str3 != null) {
                                    eVarA = lVar2.a(str3);
                                } else {
                                    eVarA = null;
                                }
                                hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind3, eVarA);
                            } else {
                                hVar = null;
                            }
                        }
                    } else if (kVar3.f()) {
                        str2 = kVar3.q;
                        if (StringsKt.T(str2)) {
                            RigBaseOfferKind rigBaseOfferKind4 = RigBaseOfferKind.SOS;
                            str3 = kVar3.r;
                            if (StringsKt.T(str3)) {
                            }
                            if (str3 != null) {
                                eVarA = lVar2.a(str3);
                            } else {
                                eVarA = null;
                            }
                            hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind4, eVarA);
                        } else {
                            hVar = null;
                        }
                    } else {
                        str2 = kVar3.q;
                        if (StringsKt.T(str2)) {
                            RigBaseOfferKind rigBaseOfferKind5 = RigBaseOfferKind.SOS;
                            str3 = kVar3.r;
                            if (StringsKt.T(str3)) {
                            }
                            if (str3 != null) {
                                eVarA = lVar2.a(str3);
                            } else {
                                eVarA = null;
                            }
                            hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind5, eVarA);
                        } else {
                            hVar = null;
                        }
                    }
                } else {
                    String str9 = (String) observableField3.b;
                    hVar = new in.swiggy.android.widget.rig.compose.kit.h(str9 == null ? "" : str9, RigBaseOfferKind.FREE_DELIVERY, null);
                }
            }
        } else {
            if (kVar3.S.b) {
            }
            z4 = kVar3.y.b;
            ObservableField observableField5 = kVar3.J;
            if (!z4) {
                if (kVar3.f()) {
                    str2 = kVar3.q;
                    if (StringsKt.T(str2)) {
                        RigBaseOfferKind rigBaseOfferKind6 = RigBaseOfferKind.SOS;
                        str3 = kVar3.r;
                        if (StringsKt.T(str3)) {
                        }
                        if (str3 != null) {
                            eVarA = lVar2.a(str3);
                        } else {
                            eVarA = null;
                        }
                        hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind6, eVarA);
                    } else {
                        hVar = null;
                    }
                } else {
                    str2 = kVar3.q;
                    if (StringsKt.T(str2)) {
                        RigBaseOfferKind rigBaseOfferKind7 = RigBaseOfferKind.SOS;
                        str3 = kVar3.r;
                        if (StringsKt.T(str3)) {
                        }
                        if (str3 != null) {
                            eVarA = lVar2.a(str3);
                        } else {
                            eVarA = null;
                        }
                        hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind7, eVarA);
                    } else {
                        hVar = null;
                    }
                }
            } else if (kVar3.f()) {
                str2 = kVar3.q;
                if (StringsKt.T(str2)) {
                    RigBaseOfferKind rigBaseOfferKind8 = RigBaseOfferKind.SOS;
                    str3 = kVar3.r;
                    if (StringsKt.T(str3)) {
                    }
                    if (str3 != null) {
                        eVarA = lVar2.a(str3);
                    } else {
                        eVarA = null;
                    }
                    hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind8, eVarA);
                } else {
                    hVar = null;
                }
            } else {
                str2 = kVar3.q;
                if (StringsKt.T(str2)) {
                    RigBaseOfferKind rigBaseOfferKind9 = RigBaseOfferKind.SOS;
                    str3 = kVar3.r;
                    if (StringsKt.T(str3)) {
                    }
                    if (str3 != null) {
                        eVarA = lVar2.a(str3);
                    } else {
                        eVarA = null;
                    }
                    hVar = new in.swiggy.android.widget.rig.compose.kit.h(str2, rigBaseOfferKind9, eVarA);
                } else {
                    hVar = null;
                }
            }
        }
        in.swiggy.android.widget.restaurant.commons.m mVar2 = kVar3.u;
        if (mVar2 == null) {
            iVar = null;
        } else {
            mVar2 = kVar3.h() ? mVar2 : null;
            if (mVar2 != null) {
                String str10 = mVar2.f77223e;
                str10 = StringsKt.T(str10) ? null : str10;
                SwiggyOneInfo swiggyOneInfo = restaurant4.swiggyOneInfo;
                Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
                RigBaseOneType rigBaseOneType = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType()) ? RigBaseOneType.ONE_LITE : (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? RigBaseOneType.ONE_BLACK : RigBaseOneType.ONE;
                String str11 = mVar2.f77225g;
                RigBaseOneType rigBaseOneType2 = rigBaseOneType;
                in.swiggy.android.commons.utils.contextservice.b bVar7 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                iVar = new in.swiggy.android.widget.rig.compose.kit.i(str10, rigBaseOneType2, (!mVar2.f77226h || StringsKt.T(str11)) ? null : str11, bVar7.N((int) kVar3.v), bVar7.N(((Number) mVar2.f77221c.getF87262a()).intValue()), bVar7.N(((Number) mVar2.f77222d.getF87262a()).intValue()), bVar7.N(mVar2.n.b), bVar7.N(mVar2.f77229k));
            } else {
                iVar = null;
            }
        }
        String str12 = kVar3.d0;
        String str13 = !StringsKt.T(str12) ? str12 : null;
        HeaderAction headerAction = kVar3.f77215j;
        String title = (headerAction == null || (titleInfo2 = headerAction.getTitleInfo()) == null || (title = titleInfo2.getTitle()) == null) ? "" : title;
        title = (!kVar3.p0.b || StringsKt.T(title)) ? null : title;
        if (title != null) {
            if (headerAction != null && (titleInfo = headerAction.getTitleInfo()) != null && (font = titleInfo.getFont()) != null) {
                dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null);
                if (dlsFontV2B0 == null) {
                }
                TextStyleV2 textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (headerAction != null || (containerStyling = headerAction.getContainerStyling()) == null) {
                    containerStyling = new ContainerStyling(new PaddingInfo(fValueOf, fValueOf, fValueOf, fValueOf), 2);
                }
                itemSpacing = containerStyling.getItemSpacing();
                if (itemSpacing != null) {
                    iFloatValue = (int) itemSpacing.floatValue();
                } else {
                    iFloatValue = 0;
                }
                bVar4 = new in.swiggy.android.widget.rig.compose.kit.b(title, textStyleV2L0, kVar3.r0, kVar3.s0, ((in.swiggy.android.commons.utils.contextservice.b) cVar).N(iFloatValue));
            }
            dlsFontV2B0 = DlsFontV2.V2OverlineNeutralBlack;
            TextStyleV2 textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
            fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            if (headerAction != null) {
                containerStyling = new ContainerStyling(new PaddingInfo(fValueOf, fValueOf, fValueOf, fValueOf), 2);
            } else {
                containerStyling = new ContainerStyling(new PaddingInfo(fValueOf, fValueOf, fValueOf, fValueOf), 2);
            }
            itemSpacing = containerStyling.getItemSpacing();
            if (itemSpacing != null) {
                iFloatValue = (int) itemSpacing.floatValue();
            } else {
                iFloatValue = 0;
            }
            bVar4 = new in.swiggy.android.widget.rig.compose.kit.b(title, textStyleV2L1, kVar3.r0, kVar3.s0, ((in.swiggy.android.commons.utils.contextservice.b) cVar).N(iFloatValue));
        } else {
            bVar4 = null;
        }
        String str14 = kVar3.f77218m;
        String str15 = str14 == null ? "" : str14;
        String str16 = restaurant4.mId;
        String str17 = str16 == null ? "" : str16;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar8 = kVar3.T;
        String str18 = bVar8.u;
        boolean z6 = bVar8.v;
        String str19 = bVar8.A;
        String str20 = (!z6 || StringsKt.T(str19)) ? null : str19;
        String str21 = bVar8.E;
        String str22 = (str21 == null || !bVar8.F || StringsKt.T(str21)) ? null : str21;
        if (bVar8.y) {
            RestaurantSla restaurantSla = restaurant4.sla;
            rigBaseSlaIcon = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS ? RigBaseSlaIcon.ONE_BLACK_EXPRESS : RigBaseSlaIcon.BOLT;
        } else {
            rigBaseSlaIcon = null;
        }
        String str23 = kVar3.t;
        str23 = (!kVar3.x.b || StringsKt.T(str23)) ? null : str23;
        in.swiggy.android.widget.rig.compose.kit.e eVarA2 = str23 != null ? lVar2.a(str23) : null;
        in.swiggy.android.widget.rig.compose.kit.h hVar2 = str13 == null ? hVar : null;
        in.swiggy.android.widget.rig.compose.kit.i iVar2 = str13 == null ? iVar : null;
        boolean z7 = bVar4 == null && kVar3.q0.b;
        List listJ = kotlin.collections.a0.j(str14, str18, z6 ? str19 : null);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : listJ) {
            String str24 = (String) obj;
            if (str24 != null && !StringsKt.T(str24)) {
                arrayList5.add(obj);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList5, ", ", null, null, null, 62);
        in.swiggy.dls.componentkit.rating.b bVar9 = bVar8.H;
        this.B = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.rig.compose.kit.m(K, new in.swiggy.android.widget.rig.compose.kit.c(str15, str17, kVar3.U, fVar, str18, str20, str22, rigBaseSlaIcon, eVarA2, hVar2, iVar2, str13, kVar3.e0, bVar4, z7, strB0, new in.swiggy.android.widget.rig.compose.kit.l(bVar9.f81564a, bVar9.b, bVar9.f81565c, ((in.swiggy.android.commons.utils.contextservice.b) cVar).N(((in.swiggy.android.mvvm.services.k) lVar2.b).n(bVar9.f81567e)))), arrayList2, rIGEntity2.getIsPartOfRdgCollection(), defpackage.w.m(restaurant3.mName, ", ", str18), rigBaseComposeViewModel$_itemFlow$1)));
    }

    public static JSONObject o(PriceComparisonCommsItem priceComparisonCommsItem) {
        JSONObject jSONObject = new JSONObject();
        String identifier = priceComparisonCommsItem.getIdentifier();
        if (identifier == null) {
            identifier = "";
        }
        jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, identifier);
        PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
        String text = textbox != null ? textbox.getText() : null;
        jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, text != null ? text : "");
        return jSONObject;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.B;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.analytics.attribution.b bVar2;
        String clickObjectName;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        bVar.getClass();
        if (this.D || !((Boolean) this.r.invoke()).booleanValue()) {
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.rig.compose.kit.k.f77733a) || bVar.equals(in.swiggy.android.widget.rig.compose.kit.a.f77631a)) {
            Restaurant restaurant = this.s;
            boolean zQ = restaurant.q();
            AnalyticsData analyticsData = this.b;
            if (zQ && (orderabilityCommunication = restaurant.orderabilityCommunication) != null && (title = orderabilityCommunication.getTitle()) != null) {
                String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                String str = restaurant.mId;
                String text = title.getText();
                Map mapQ = androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()));
                in.swiggy.android.analytics.interfaces.a aVar = this.f77487k;
                aVar.d(aVar.i(screenName, "click-dish-preorder-comm", str, null, text, mapQ));
            }
            new d(this).onClick();
            if (analyticsData != null && (clickObjectName = analyticsData.getClickObjectName()) != null) {
                i(analyticsData, clickObjectName, false, this.n);
            }
            if (this.f77478a.getData().getCta() != null || (bVar2 = this.f77479c) == null) {
                return;
            }
            this.f77487k.k(bVar2);
        }
    }

    public final String g(String str) {
        String str2;
        if (str == null) {
            str = "{}";
        }
        String strJ = in.swiggy.android.searchutils.c.j(in.swiggy.android.searchutils.c.b(str, "adFlag", String.valueOf(this.s.isPromoted)));
        RIGEntity rIGEntity = this.f77478a;
        String id = rIGEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        String strB = in.swiggy.android.searchutils.c.b(strJ, "widget_name", id);
        Map map = this.p;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strB = in.swiggy.android.searchutils.c.d(strB, "tab_name", str2);
        }
        String dishGroupTitle = rIGEntity.getData().getDishGroupTitle();
        return in.swiggy.android.searchutils.c.d(strB, "rig_title", dishGroupTitle != null ? dishGroupTitle : "");
    }

    public final AnalyticsData h(ListingMenuItem listingMenuItem) {
        String screenName;
        AnalyticsData analyticsData;
        AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
        AnalyticsData analyticsData2 = this.b;
        if (itemAnalyticsData == null) {
            String str = this.f77482f;
            if (str != null) {
                analyticsData = new AnalyticsData(str, listingMenuItem.getMenuItem().mId, null, null, null, null, null, null, 252, null);
            } else {
                if (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) {
                    screenName = "explore";
                }
                analyticsData = new AnalyticsData(screenName, defpackage.w.m(listingMenuItem.getRestaurant().mId, "~", listingMenuItem.getMenuItem().mId), "{}", "impression_horizontal_end", "click-item", null, null, null, 224, null);
            }
            itemAnalyticsData = analyticsData;
        }
        AnalyticsData analyticsDataCopyWithExtraParams = itemAnalyticsData.copyWithExtraParams((Map) this.v.getF87262a());
        analyticsDataCopyWithExtraParams.setPosition(analyticsData2 != null ? analyticsData2.getPosition() : null);
        analyticsDataCopyWithExtraParams.setContext(g(analyticsDataCopyWithExtraParams.getContext()));
        return analyticsDataCopyWithExtraParams;
    }

    public final void i(AnalyticsData analyticsData, String str, boolean z, boolean z2) {
        HighPriorityMetaData highPriorityMetaData;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 0;
        String strG = g(analyticsData.getContext());
        Map<String, String> extraData = analyticsData.getExtraData();
        in.swiggy.android.analytics.interfaces.a aVar = this.f77487k;
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, str, value, iIntValue, strG, extraData);
        if (z2) {
            Restaurant restaurant = this.s;
            RIGEntity rIGEntity = this.f77478a;
            com.google.android.gms.measurement.internal.v vVar = this.A;
            if (z) {
                cVarS.getClass();
                RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
                highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
                vVar.getClass();
                aVar.r(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, restaurant));
            } else {
                cVarS.getClass();
                RequestContextMetadata contextMetadata2 = rIGEntity.getContextMetadata();
                highPriorityMetaData = contextMetadata2 != null ? contextMetadata2.getHighPriorityMetaData() : null;
                vVar.getClass();
                aVar.b(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, restaurant));
            }
        }
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.D || this.C != null) {
            return;
        }
        this.C = this.f77486j.f(this.s, new in.swiggy.android.widget.restaurant.commons.i(2));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        AnalyticsData analyticsData;
        String impressionObjectName;
        if (this.D || !((Boolean) this.r.invoke()).booleanValue() || (analyticsData = this.b) == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            return;
        }
        i(analyticsData.copyWithModifiedContext(g(analyticsData.getContext())), impressionObjectName, true, this.n);
    }
}
