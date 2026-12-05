package in.swiggy.android.widget.restaurant.commons;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import defpackage.w;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferComm;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferPresentationInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantOfferPresentationInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarkerType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.feature.listing.rig.model.ContainerStyling;
import in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction;
import in.swiggy.android.tejas.feature.listing.rig.model.SRPOfferVariantType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes8.dex */
public final class k {
    public final String A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final ObservableInt E;
    public final ObservableInt F;
    public final ObservableFloat G;
    public final TextColor H;
    public final IconColor I;
    public final ObservableField J;
    public final Lazy K;
    public final boolean L;
    public final AggregatedDiscountInfoV4 M;
    public final Lazy N;
    public final ObservableField O;
    public final ObservableBoolean P;
    public final Lazy Q;
    public final ObservableField R;
    public final ObservableBoolean S;
    public final in.swiggy.android.widget.restaurant.commons.commons.b T;
    public final boolean U;
    public final boolean V;
    public final boolean W;
    public final ObservableBoolean X;
    public float Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f77207a;
    public final boolean a0;
    public final Function0 b;
    public final boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77208c;
    public final boolean c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f77209d;
    public final String d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f77210e;
    public final TextColor e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SRPOfferVariantType f77211f;
    public final boolean f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f77212g;
    public final boolean g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f77213h;
    public final int h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f77214i;
    public final ObservableBoolean i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HeaderAction f77215j;
    public final ObservableBoolean j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f77216k;
    public final ObservableBoolean k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.slot.b f77217l;
    public final in.swiggy.android.dls.c l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f77218m;
    public final ObservableField m0;
    public final String n;
    public final ObservableBoolean n0;
    public final String o;
    public final ObservableInt o0;
    public final String p;
    public final ObservableBoolean p0;
    public final String q;
    public final ObservableBoolean q0;
    public final String r;
    public final TextColor r0;
    public final String s;
    public final IconColor s0;
    public String t;
    public final LabelFont t0;
    public m u;
    public final Drawable u0;
    public float v;
    public final Lazy v0;
    public final int w;
    public final in.swiggy.android.widget.commons.offers.b w0;
    public final ObservableBoolean x;
    public final boolean x0;
    public final ObservableBoolean y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:289:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:294:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:307:0x062d  */
    /* JADX WARN: Code duplicated, block: B:343:0x06df  */
    /* JADX WARN: Code duplicated, block: B:410:0x0833 A[EDGE_INSN: B:410:0x0833->B:411:0x0834 BREAK  A[LOOP:2: B:403:0x0816->B:441:?]] */
    public k(Restaurant restaurant, Function0 function0, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.repositories.interfaces.b bVar2, SharedPreferences sharedPreferences, in.swiggy.android.apputils.configurablerating.b bVar3, boolean z, SRPOfferVariantType sRPOfferVariantType, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, boolean z2, TextColor textColor, HeaderAction headerAction, in.swiggy.android.widget.restaurant.commons.model.a aVar, Function1 function1, in.swiggy.dls.componentkit.slot.b bVar4, int i2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int iN;
        String strConcat;
        String strM;
        String strM2;
        String strI;
        boolean z7;
        List discountInfosList;
        m mVar;
        m mVar2;
        OfferComm offerCommP;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4;
        List discountInfosList2;
        Object next;
        DiscountCalloutInfo discountCalloutInfo;
        String strF;
        String secondaryDiscountCallout;
        String strF2;
        String subHeader;
        SwiggyOneLogo logoCtx;
        String logo;
        TextInfoV2 titleInfo;
        LabelFont font;
        ContainerStyling containerStyling;
        String arrowColor;
        IconColor iconColorD0;
        TextInfoV2 titleInfo2;
        String color;
        String str;
        Function0 l0Var = (i2 & 2) != 0 ? new l0(29) : function0;
        final int i3 = 0;
        boolean z8 = (i2 & 4) == 0;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (i2 & 8) != 0 ? null : cVar;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5 = (i2 & 32) != 0 ? null : bVar;
        boolean z9 = (i2 & 512) != 0 ? true : z;
        SRPOfferVariantType sRPOfferVariantType2 = (i2 & 1024) != 0 ? SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT : sRPOfferVariantType;
        boolean z10 = (i2 & 16384) != 0 ? false : z2;
        TextColor textColor2 = (32768 & i2) != 0 ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor;
        HeaderAction headerAction2 = (65536 & i2) != 0 ? null : headerAction;
        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = (131072 & i2) != 0 ? null : aVar;
        Function1 aVar3 = (i2 & 262144) != 0 ? new in.swiggy.android.widget.page.section.navigator.compose.factory.a(20) : function1;
        in.swiggy.dls.componentkit.slot.b bVar6 = (i2 & 524288) != 0 ? null : bVar4;
        restaurant.getClass();
        kVar.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        bVar3.getClass();
        sRPOfferVariantType2.getClass();
        iFeatureFlags.getClass();
        jVar.getClass();
        iVar.getClass();
        textColor2.getClass();
        this.f77207a = restaurant;
        this.b = l0Var;
        this.f77208c = z8;
        this.f77209d = cVar2;
        this.f77210e = kVar;
        this.f77211f = sRPOfferVariantType2;
        this.f77212g = iFeatureFlags;
        this.f77213h = jVar;
        this.f77214i = iVar;
        this.f77215j = headerAction2;
        this.f77216k = aVar3;
        this.f77217l = bVar6;
        this.f77218m = restaurant.mName;
        String strD = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.t = "";
        this.w = 20;
        this.x = new ObservableBoolean(false);
        this.y = new ObservableBoolean(false);
        this.z = "";
        this.A = androidx.camera.camera2.internal.l.o(restaurant.mTotalRatingsString, " ratings");
        final int i4 = 1;
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i5 = i4;
                k kVar2 = this.b;
                switch (i5) {
                    case 0:
                        String str2 = kVar2.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.f77213h, false, Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar2.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar2.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar2.c();
                        boolean z11 = !kVar2.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar2.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar2.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar2.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z11), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar2.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar2.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar2.f77207a);
                    case 5:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar2.f77207a;
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        final int i5 = 2;
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i6 = i5;
                k kVar2 = this.b;
                switch (i6) {
                    case 0:
                        String str2 = kVar2.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.f77213h, false, Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar2.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar2.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar2.c();
                        boolean z11 = !kVar2.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar2.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar2.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar2.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z11), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar2.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar2.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar2.f77207a);
                    case 5:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar2.f77207a;
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        final int i6 = 3;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i7 = i6;
                k kVar2 = this.b;
                switch (i7) {
                    case 0:
                        String str2 = kVar2.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.f77213h, false, Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar2.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar2.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar2.c();
                        boolean z11 = !kVar2.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar2.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar2.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar2.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z11), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar2.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar2.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar2.f77207a);
                    case 5:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar2.f77207a;
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        this.E = new ObservableInt();
        this.F = new ObservableInt();
        this.G = new ObservableFloat();
        TextColor textColor3 = restaurant.t() ? TextColor.COLOR_SECONDARY_ONE_BLCK : textColor2;
        this.H = textColor3;
        this.I = restaurant.t() ? IconColor.COLOR_SECONDARY_ONE_BLCK : in.swiggy.android.instamart_widgets.di.b.d0(textColor2);
        this.J = new ObservableField("");
        final int i7 = 4;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i8 = i7;
                k kVar2 = this.b;
                switch (i8) {
                    case 0:
                        String str2 = kVar2.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.f77213h, false, Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar2.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar2.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar2.c();
                        boolean z11 = !kVar2.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar2.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar2.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar2.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z11), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar2.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar2.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar2.f77207a);
                    case 5:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar2.f77207a;
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        this.L = g0.d(iFeatureFlags);
        this.M = restaurant.mAggregatedDiscountInfoV4;
        final int i8 = 5;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i9 = i8;
                k kVar2 = this.b;
                switch (i9) {
                    case 0:
                        String str2 = kVar2.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.f77213h, false, Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar2.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar2.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar2.c();
                        boolean z11 = !kVar2.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar2.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar2.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar2.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z11), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar2.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar2.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar2.f77207a);
                    case 5:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar2.f77207a;
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        this.O = new ObservableField("");
        this.P = new ObservableBoolean(false);
        final int i9 = 6;
        this.Q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i10 = i9;
                k kVar2 = this.b;
                switch (i10) {
                    case 0:
                        String str2 = kVar2.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.f77213h, false, Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar2.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar2.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar2.c();
                        boolean z11 = !kVar2.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar2.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar2.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar2.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z11), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar2.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar2.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar2.f77207a);
                    case 5:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar2.f77207a;
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        this.R = new ObservableField("");
        this.S = new ObservableBoolean(false);
        this.T = new in.swiggy.android.widget.restaurant.commons.commons.b(restaurant, kVar, bVar5, bVar2, sharedPreferences, bVar3, z10, textColor3, aVar2);
        this.U = this.f77207a.isPromoted && this.f77208c;
        this.V = (!this.f77207a.isPromoted || (str = this.f77207a.adTrackingID) == null || StringsKt.T(str)) ? false : true;
        if (z9) {
            Iterable iterable = this.f77207a.widgetBadges;
            Iterable iterable2 = iterable == null ? EmptyList.f87280a : iterable;
            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                Iterator it = iterable2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) it.next();
                        if (dVar.b() == BadgePosition.BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING && !dVar.a().isEmpty()) {
                            z3 = false;
                        }
                    }
                }
            }
            z3 = true;
        } else {
            z3 = false;
        }
        this.W = z3;
        this.X = new ObservableBoolean(this.f77207a.enableWidgetBadges);
        final int i10 = 7;
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i11 = i10;
                k kVar2 = this.b;
                switch (i11) {
                    case 0:
                        String str2 = kVar2.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.f77213h, false, Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar2.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar2.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar2.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar2.c();
                        boolean z11 = !kVar2.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar2.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar2.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar2.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z11), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar2.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar2.f77210e.f(kVar2.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar2.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar2.f77207a);
                    case 5:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar2.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar2.f77207a;
                        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        boolean zV0 = com.google.android.play.core.appupdate.b.v0(this.f77207a.b());
        this.a0 = zV0;
        String strH = this.f77207a.h();
        boolean z11 = strH == null || strH.length() == 0;
        this.b0 = !z11;
        this.c0 = zV0 && !z11;
        String text = this.f77207a.j().getText();
        text = text == null ? "" : text;
        this.d0 = text;
        String color2 = this.f77207a.j().getColor();
        int iF = in.swiggy.android.dlsutils.e.f(color2 == null ? String.valueOf(g.orderability_comms_default_color_token) : color2, "button_background_primary");
        TextColor textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.e0 = in.swiggy.android.dlsutils.e.g(iF, textColor4);
        this.f0 = !StringsKt.T(text);
        RxPersonalisationMarkerType rxPersonalisationMarkerType = RxPersonalisationMarkerType.MARKER_TYPE_FAVOURITE;
        RxPersonalisationMarkerType rxPersonalisationMarkerType2 = RxPersonalisationMarkerType.MARKER_TYPE_HIGHLY_RATED;
        Set setU = x.U(new RxPersonalisationMarkerType[]{rxPersonalisationMarkerType, rxPersonalisationMarkerType2});
        RxPersonalisationMarker rxPersonalisationMarker = this.f77207a.rxPersonalisationMarker;
        this.g0 = CollectionsKt.N(setU, rxPersonalisationMarker != null ? rxPersonalisationMarker.getMarkerType() : null);
        this.i0 = new ObservableBoolean(false);
        this.j0 = new ObservableBoolean(false);
        boolean z12 = this.f77207a.isFavourite;
        this.k0 = new ObservableBoolean(z12);
        this.l0 = new in.swiggy.android.dls.c(z12, new i(0), null, null);
        this.m0 = new ObservableField("");
        this.n0 = new ObservableBoolean(false);
        this.o0 = new ObservableInt(0);
        this.p0 = new ObservableBoolean(false);
        this.q0 = new ObservableBoolean(false);
        HeaderAction headerAction3 = this.f77215j;
        this.r0 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f((headerAction3 == null || (titleInfo2 = headerAction3.getTitleInfo()) == null || (color = titleInfo2.getColor()) == null) ? String.valueOf(g.view_items_text_default_color) : color, "button_background_primary"), textColor4);
        HeaderAction headerAction4 = this.f77215j;
        this.s0 = (headerAction4 == null || (containerStyling = headerAction4.getContainerStyling()) == null || (arrowColor = containerStyling.getArrowColor()) == null || (iconColorD0 = in.swiggy.android.instamart_widgets.di.b.d0(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(arrowColor, "button_background_primary"), textColor4))) == null) ? IconColor.TEXT_COLOR_BUTTON_SECONDARY : iconColorD0;
        HeaderAction headerAction5 = this.f77215j;
        this.t0 = (headerAction5 == null || (titleInfo = headerAction5.getTitleInfo()) == null || (font = titleInfo.getFont()) == null) ? LabelFont.V2OverlineNeutralBlack : font;
        in.swiggy.android.mvvm.services.k kVar2 = this.f77210e;
        this.u0 = kVar2 != null ? kVar2.f(this.f77207a.rxPersonalisationMarker.getMarkerType() == rxPersonalisationMarkerType2 ? d.star_high_rated : in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp) : null;
        this.v0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0034  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN2;
                int i11 = i3;
                k kVar3 = this.b;
                switch (i11) {
                    case 0:
                        String str2 = kVar3.f77207a.mImagePath;
                        if (str2 == null) {
                            str2 = "";
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.f77213h, false, Integer.valueOf(kVar3.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), Integer.valueOf(kVar3.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)), true, false, 496);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar3.f77214i;
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
                        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.dls.componentkit.nuggets.a aVar4 = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
                        in.swiggy.android.dls.onelabel.c cVarD = kVar3.d();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarC = kVar3.c();
                        boolean z13 = !kVar3.f77207a.q();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVarB = kVar3.b();
                        in.swiggy.dls.componentkit.nuggets.imagechicletcard.b bVar7 = in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e;
                        in.swiggy.android.dls.c cVar3 = kVar3.l0;
                        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
                        IFeatureFlags iFeatureFlags2 = kVar3.f77212g;
                        iFeatureFlags2.getClass();
                        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar4, cVarD, cVarC, Boolean.valueOf(z13), fVarB, Boolean.FALSE, bVar7, cVar3, false, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(kVar3.f77212g) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), false, null, null, 25088);
                    case 1:
                        return kVar3.f77210e.f(kVar3.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : in.swiggy.dls.componentkit.f.dls_ck_offers_icon);
                    case 2:
                        return kVar3.f77210e.f(kVar3.e() ? in.swiggy.dls.componentkit.f.dls_ck_flash_deal : d.offer_tag);
                    case 3:
                        return kVar3.f77210e.f(d.ic_toing_offer_tag_12);
                    case 4:
                        return com.bumptech.glide.f.u(kVar3.f77207a);
                    case 5:
                        return kVar3.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    case 6:
                        return kVar3.f77210e.f(in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter);
                    default:
                        Restaurant restaurant2 = kVar3.f77207a;
                        in.swiggy.android.mvvm.services.k kVar4 = kVar3.f77210e;
                        if (restaurant2.isPromoted) {
                            iN2 = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                        } else {
                            SwiggyOneInfo swiggyOneInfo = restaurant2.swiggyOneInfo;
                            if (swiggyOneInfo != null) {
                                Integer badgeType = swiggyOneInfo.getBadgeType();
                                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType != null && badgeType.intValue() == badgeType2) {
                                    iN2 = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                                } else {
                                    iN2 = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                                }
                            } else {
                                iN2 = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                            }
                        }
                        return Integer.valueOf(iN2);
                }
            }
        });
        in.swiggy.android.widget.commons.offers.b bVar7 = new in.swiggy.android.widget.commons.offers.b(this.f77207a, this.f77210e, false, in.swiggy.android.commonsui.ui.g.dimen_14dp, in.swiggy.android.commonsui.ui.g.dimen_68dp);
        bVar7.f69608e = true;
        bVar7.a();
        this.w0 = bVar7;
        SwiggyOneInfo swiggyOneInfo = this.f77207a.swiggyOneInfo;
        this.x0 = com.google.android.play.core.appupdate.b.v0((swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null || (logo = logoCtx.getLogo()) == null) ? "" : logo);
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(this.f77207a);
        if (aggregatedDiscountInfoV3X != null) {
            StringBuilder sb = new StringBuilder();
            String header = aggregatedDiscountInfoV3X.getHeader();
            header = header == null ? "" : header;
            sb.append(header);
            if (com.google.android.play.core.appupdate.b.v0(header) && (subHeader = aggregatedDiscountInfoV3X.getSubHeader()) != null && subHeader.length() != 0) {
                sb.append(" ");
            }
            String subHeader2 = aggregatedDiscountInfoV3X.getSubHeader();
            if (subHeader2 != null && (strF2 = p.f(subHeader2)) != null) {
                sb.append(strF2);
            }
            if (com.google.android.play.core.appupdate.b.v0(sb.toString()) && (secondaryDiscountCallout = aggregatedDiscountInfoV3X.getSecondaryDiscountCallout()) != null && secondaryDiscountCallout.length() != 0) {
                sb.append(" ");
            }
            String secondaryDiscountCallout2 = aggregatedDiscountInfoV3X.getSecondaryDiscountCallout();
            if (secondaryDiscountCallout2 != null && (strF = p.f(secondaryDiscountCallout2)) != null) {
                sb.append(strF);
            }
            this.n = o6.o(sb.toString());
            DiscountCalloutInfo discountCalloutInfo2 = aggregatedDiscountInfoV3X.getDiscountCalloutInfo();
            if (discountCalloutInfo2 != null && !this.L) {
                sb.append((com.google.android.play.core.appupdate.b.v0(this.n) ? " + " : "") + discountCalloutInfo2.getMessage());
            }
            this.n = in.swiggy.android.dodineoutwidgets.di.a.j(sb.toString());
        }
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfo = this.f77207a.restaurantOfferPresentationInfo;
        StringBuilder sb2 = new StringBuilder();
        List offerPresentationInfo = restaurantOfferPresentationInfo != null ? restaurantOfferPresentationInfo.getOfferPresentationInfo() : null;
        if (offerPresentationInfo != null) {
            sb2.append(((OfferPresentationInfo) CollectionsKt.U(offerPresentationInfo)).getShortDesc());
            int size = offerPresentationInfo.size();
            for (int i11 = 1; i11 < size; i11++) {
                sb2.append(" + " + ((OfferPresentationInfo) offerPresentationInfo.get(i11)).getShortDesc());
            }
            this.q = sb2.toString();
            this.r = ((OfferPresentationInfo) CollectionsKt.U(offerPresentationInfo)).getIcon().getRelativeUrl();
        }
        ObservableBoolean observableBoolean = this.P;
        if (this.L && (aggregatedDiscountInfoV4 = this.M) != null && (discountInfosList2 = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
            Iterator it2 = discountInfosList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((AggregatedDiscountInfoV3) next).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
            if (aggregatedDiscountInfoV3 != null && (discountCalloutInfo = aggregatedDiscountInfoV3.getDiscountCalloutInfo()) != null) {
                String message = discountCalloutInfo.getMessage();
                if (message == null || message.length() == 0) {
                    observableBoolean.f(false);
                } else {
                    String message2 = discountCalloutInfo.getMessage();
                    this.O.f(com.google.android.play.core.appupdate.b.K(message2 == null ? "" : message2));
                    observableBoolean.f(!this.f0);
                }
            }
        }
        ObservableBoolean observableBoolean2 = this.S;
        if (this.L) {
            String strH2 = h0.H(this.f77207a);
            if (strH2 == null || strH2.length() == 0) {
                observableBoolean2.f(false);
            } else {
                this.R.f(in.swiggy.android.dodineoutwidgets.di.a.j(strH2));
                observableBoolean2.f(!this.f0);
            }
        }
        if (g0.f(this.f77212g) && (offerCommP = h0.P(this.f77207a)) != null) {
            String description = offerCommP.getDescription();
            description = description == null ? "" : description;
            this.z = description;
            this.y.f((StringsKt.T(description) || !StringsKt.T(a()) || this.P.b) ? false : true);
        }
        in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f77209d;
        in.swiggy.android.mvvm.services.k kVar3 = this.f77210e;
        j0 j0Var = new j0(this, 18);
        if (cVar3 != null && kVar3 != null) {
            j0Var.invoke(cVar3, kVar3);
        }
        int i12 = j.b[this.f77211f.ordinal()];
        if (i12 == 1) {
            z4 = false;
            z5 = true;
        } else if (i12 != 2) {
            z5 = false;
            z4 = false;
        } else {
            z5 = false;
            z4 = true;
        }
        this.i0.f((com.google.android.play.core.appupdate.b.v0(this.n) || ((mVar2 = this.u) != null && mVar2.f77228j)) && (z5 || z4));
        ObservableBoolean observableBoolean3 = this.j0;
        if (com.google.android.play.core.appupdate.b.v0(this.n) || ((mVar = this.u) != null && mVar.f77228j)) {
            m mVar3 = this.u;
            if ((mVar3 != null ? ((Boolean) mVar3.f77230l.getF87262a()).booleanValue() : true) && z4) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        observableBoolean3.f(z6);
        in.swiggy.android.mvvm.services.k kVar4 = this.f77210e;
        if (z4) {
            if (kVar4 != null) {
                iN = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
            } else {
                iN = 0;
            }
        } else if (kVar4 != null) {
            iN = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        } else {
            iN = 0;
        }
        this.h0 = iN;
        m mVar4 = this.u;
        if (mVar4 != null && mVar4.f77228j) {
            int length = this.n.length();
            int i13 = this.w;
            if (length > i13) {
                strConcat = b0.I(i13, this.n).concat("…");
            } else {
                strConcat = this.n;
            }
        } else {
            strConcat = this.n;
        }
        this.s = strConcat;
        ObservableField observableField = this.J;
        if (e()) {
            strM = !StringsKt.T(this.n) ? w.m(this.n, " | ", a()) : a();
        } else {
            boolean z13 = this.y.b;
            String str2 = this.n;
            strM = z13 ? !StringsKt.T(str2) ? w.m(this.n, " + ", this.z) : this.z : str2;
        }
        observableField.f(in.swiggy.android.dodineoutwidgets.di.a.j(strM));
        if (!StringsKt.T(this.z)) {
            boolean zP = kotlin.text.x.p(this.z, "with", false);
            String str3 = this.z;
            strD = zP ? w.D(" + ", str3, " PocketHero") : w.D(" + ", str3, "with PocketHero");
        }
        if (this.y.b) {
            strM2 = androidx.camera.camera2.internal.l.o(this.n, strD);
        } else {
            boolean zE = e();
            String str4 = this.n;
            strM2 = zE ? !StringsKt.T(str4) ? w.m(this.n, " | ", a()) : a() : str4;
        }
        this.o = in.swiggy.android.dodineoutwidgets.di.a.j(strM2);
        ObservableField observableField2 = this.m0;
        String strG = this.f77207a.g();
        strG.getClass();
        if (strG.length() == 0) {
            strI = null;
        } else {
            this.f77207a.g();
            in.swiggy.android.commons.utils.contextservice.c cVar4 = this.f77209d;
            if (cVar4 != null) {
                String strG2 = this.f77207a.g();
                strG2.getClass();
                strI = in.swiggy.android.commons.utils.contextservice.c.i(-1, this.f77210e.n(in.swiggy.android.commonsui.ui.g.dimen_19dp), 224, cVar4, null, strG2, false, true);
            } else {
                strI = null;
            }
        }
        observableField2.f(strI);
        ObservableBoolean observableBoolean4 = this.n0;
        CharSequence charSequence = (CharSequence) this.m0.b;
        observableBoolean4.f(!(charSequence == null || charSequence.length() == 0));
        if (this.f77207a.enableWidgetBadges) {
            this.n0.f(false);
        }
        ObservableInt observableInt = this.o0;
        boolean z14 = this.n0.b;
        in.swiggy.android.mvvm.services.k kVar5 = this.f77210e;
        observableInt.f(z14 ? kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_6dp) : kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        ObservableBoolean observableBoolean5 = this.p0;
        HeaderAction headerAction6 = this.f77215j;
        observableBoolean5.f((headerAction6 != null ? headerAction6.getTitleInfo() : null) != null);
        this.q0.f(!observableBoolean5.b);
        ArrayList arrayList = new ArrayList();
        String str5 = (String) this.R.b;
        String str6 = (String) this.J.b;
        if (str5 != null && !StringsKt.T(str5)) {
            arrayList.add(str5);
        }
        if (str6 != null && !StringsKt.T(str6)) {
            arrayList.add(str6);
        }
        if (!arrayList.isEmpty()) {
            this.p = com.google.android.play.core.appupdate.b.K(CollectionsKt.b0(arrayList, " • ", null, null, null, 62));
        }
        if (this.f0) {
            return;
        }
        Restaurant restaurant2 = this.f77207a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Pair("offers", Boolean.valueOf((StringsKt.T(this.n) || f() || this.o.length() > 0) ? false : true)));
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV5 = this.M;
        if (aggregatedDiscountInfoV5 != null && (discountInfosList = aggregatedDiscountInfoV5.getDiscountInfosList()) != null) {
            List list = discountInfosList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((AggregatedDiscountInfoV3) it3.next()).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT) {
                            if (!this.P.b) {
                                z7 = true;
                                break;
                            }
                        }
                    }
                    z7 = false;
                    break;
                }
            }
            z7 = false;
            break;
        }
        z7 = false;
        break;
        arrayList2.add(new Pair("cashBackOffer", Boolean.valueOf(z7)));
        arrayList2.add(new Pair("swiggyOneOffer", Boolean.valueOf((restaurant2.swiggyOneInfo == null || h()) ? false : true)));
        arrayList2.add(new Pair("AdTag", Boolean.valueOf(restaurant2.isPromoted && !this.U)));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((Boolean) ((Pair) obj).b).booleanValue()) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add((String) ((Pair) it4.next()).f87263a);
        }
        this.f77216k.invoke(arrayList4);
    }

    public final String a() {
        return (String) this.K.getF87262a();
    }

    public final in.swiggy.dls.componentkit.nuggets.imagechicletcard.f b() {
        String text;
        TextMessage subTitle;
        String text2;
        TextMessage title;
        TextMessage subTitle2;
        TextMessage title2;
        Restaurant restaurant = this.f77207a;
        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
        if (((orderabilityCommunication == null || (title2 = orderabilityCommunication.getTitle()) == null) ? null : title2.getText()) == null) {
            OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
            if (((orderabilityCommunication2 == null || (subTitle2 = orderabilityCommunication2.getSubTitle()) == null) ? null : subTitle2.getText()) == null) {
                return null;
            }
        }
        OrderabilityCommunication orderabilityCommunication3 = restaurant.orderabilityCommunication;
        String str = "";
        if (orderabilityCommunication3 == null || (title = orderabilityCommunication3.getTitle()) == null || (text = title.getText()) == null) {
            text = "";
        }
        OrderabilityCommunication orderabilityCommunication4 = restaurant.orderabilityCommunication;
        if (orderabilityCommunication4 != null && (subTitle = orderabilityCommunication4.getSubTitle()) != null && (text2 = subTitle.getText()) != null) {
            str = text2;
        }
        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.f(text, str);
    }

    public final in.swiggy.dls.componentkit.nuggets.imagechicletcard.c c() {
        IFeatureFlags iFeatureFlags = this.f77212g;
        boolean zF = g0.f(iFeatureFlags);
        boolean zD = g0.d(iFeatureFlags);
        Restaurant restaurant = this.f77207a;
        OfferType offerTypeM = h0.M(restaurant, zF, zD);
        boolean z = j.f77206a[offerTypeM.ordinal()] == 1;
        in.swiggy.android.widget.commons.offers.b bVar = this.w0;
        if ((com.google.android.play.core.appupdate.b.v0(bVar.f69611h) || z) && restaurant.q()) {
            return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.c(bVar.f69611h, bVar.f69612i, null, null, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(h0.L(restaurant, false, g0.f(iFeatureFlags), g0.d(iFeatureFlags)), offerTypeM, 10), 12);
        }
        return null;
    }

    public final in.swiggy.android.dls.onelabel.c d() {
        String str;
        if (!this.x0) {
            return null;
        }
        SwiggyOneInfo swiggyOneInfo = this.f77207a.swiggyOneInfo;
        Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
        int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
        if (badgeType != null && badgeType.intValue() == badgeType2) {
            str = "LITE";
        } else {
            str = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? "BLACK" : "ONE";
        }
        return new in.swiggy.android.dls.onelabel.c(str);
    }

    public final boolean e() {
        return (StringsKt.T(a()) || this.f0) ? false : true;
    }

    public final boolean f() {
        return ((!this.y.b && !e() && StringsKt.T(this.n)) || this.P.b || this.f0) ? false : true;
    }

    public final int g() {
        SwiggyOneInfo swiggyOneInfo = this.f77207a.swiggyOneInfo;
        Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
        int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
        float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ObservableFloat observableFloat = this.G;
        ObservableInt observableInt = this.F;
        ObservableInt observableInt2 = this.E;
        in.swiggy.android.mvvm.services.k kVar = this.f77210e;
        if (badgeType != null && badgeType.intValue() == badgeType2) {
            observableInt2.f(kVar != null ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp) : 0);
            observableInt.f(kVar != null ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp) : 0);
            if (kVar != null) {
                fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp);
            }
            observableFloat.f(fN);
            return in.swiggy.android.dls.i.dls_ck_one_blck_star;
        }
        observableInt2.f(kVar != null ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp) : 0);
        observableInt.f(kVar != null ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_9dp) : 0);
        if (kVar != null) {
            fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        }
        observableFloat.f(fN);
        return in.swiggy.dls.componentkit.f.ic_one_8dp;
    }

    public final boolean h() {
        m mVar = this.u;
        return (mVar == null || !mVar.f77228j || this.f0) ? false : true;
    }
}
