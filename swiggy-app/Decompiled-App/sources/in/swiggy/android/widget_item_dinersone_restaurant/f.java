package in.swiggy.android.widget_item_dinersone_restaurant;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.City;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends m implements in.swiggy.android.widget_item_dinersone_restaurant_kit.h {
    public final int V1;
    public final BusinessLine W1;
    public in.swiggy.swiggy.mxn_kit.dineout.a X1;
    public in.swiggy.android.dochatbot.events.f Y1;
    public final Lazy Z1;
    public final Lazy a2;
    public long b2;
    public final ObservableBoolean c2;
    public final ObservableField d2;
    public final ObservableField e2;
    public final Lazy f2;
    public final Lazy g2;
    public final Lazy h2;
    public final Lazy i2;
    public final Lazy j2;
    public final Lazy k2;
    public final Lazy l2;
    public String m2;
    public String n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(final DinersoneRestaurantEntity dinersoneRestaurantEntity, int i2, int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, String str, int i5, BusinessLine businessLine, in.swiggy.android.exoplayer.b bVar) {
        super(dinersoneRestaurantEntity, i2, i3, i4, aVar, str, true, bVar);
        str.getClass();
        businessLine.getClass();
        this.V1 = i5;
        this.W1 = businessLine;
        final int i6 = 0;
        this.Z1 = LazyKt.lazy(new d(this, 0));
        final int i7 = 1;
        this.a2 = LazyKt.lazy(new d(this, 1));
        this.c2 = new ObservableBoolean(false);
        this.d2 = new ObservableField("");
        this.e2 = new ObservableField("");
        this.f2 = LazyKt.lazy(new d(this, 2));
        this.g2 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget_item_dinersone_restaurant.e
            /* JADX WARN: Code duplicated, block: B:56:0x00c4 A[PHI: r0
  0x00c4: PHI (r0v11 java.lang.String) = (r0v6 java.lang.String), (r0v7 java.lang.String), (r0v14 java.lang.String) binds: [B:65:0x00e2, B:72:0x00fa, B:54:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String logo;
                String str2;
                LocalOfferPresentationV2 paymentOffer;
                LogoCtx offerLogo;
                LocalOfferPresentationV2 couponOffer;
                LogoCtx offerLogo2;
                LocalOfferPresentationV2 vendorOffer;
                LogoCtx offerLogo3;
                String distanceString;
                City city;
                City city2;
                String name;
                City city3;
                int i8 = i6;
                String str3 = "";
                String name2 = null;
                f fVar = this;
                DinersoneRestaurantEntity dinersoneRestaurantEntity2 = dinersoneRestaurantEntity;
                switch (i8) {
                    case 0:
                        LocalOfferInfoV3 offerInfoV3 = dinersoneRestaurantEntity2.getData().getOfferInfoV3();
                        if (offerInfoV3 == null || (vendorOffer = offerInfoV3.getVendorOffer()) == null || (offerLogo3 = vendorOffer.getOfferLogo()) == null || (logo = offerLogo3.getLogo()) == null) {
                            LocalOfferInfoV3 offerInfoV4 = dinersoneRestaurantEntity2.getData().getOfferInfoV3();
                            logo = (offerInfoV4 == null || (couponOffer = offerInfoV4.getCouponOffer()) == null || (offerLogo2 = couponOffer.getOfferLogo()) == null) ? null : offerLogo2.getLogo();
                            if (logo != null) {
                                str2 = logo;
                            } else {
                                LocalOfferInfoV3 offerInfoV5 = dinersoneRestaurantEntity2.getData().getOfferInfoV3();
                                if (offerInfoV5 == null || (paymentOffer = offerInfoV5.getPaymentOffer()) == null || (offerLogo = paymentOffer.getOfferLogo()) == null) {
                                    str2 = null;
                                } else {
                                    logo = offerLogo.getLogo();
                                    str2 = logo;
                                }
                            }
                        } else {
                            str2 = logo;
                        }
                        if (str2 == null || str2.length() == 0) {
                            return "";
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar.c0;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.i(0, 0, 192, cVar, fVar.W1, str2, false, false);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        DinersoneRestaurant data = dinersoneRestaurantEntity2.getData();
                        StringBuilder sb = new StringBuilder();
                        String locality = data.getLocality();
                        if (locality == null) {
                            locality = "";
                        }
                        sb.append(locality);
                        if (sb.length() > 0) {
                            LocationInfo locationInfo = data.getLocationInfo();
                            String name3 = (locationInfo == null || (city3 = locationInfo.getCity()) == null) ? null : city3.getName();
                            if (name3 != null && name3.length() != 0) {
                                sb.append(", ");
                                LocationInfo locationInfo2 = data.getLocationInfo();
                                if (locationInfo2 != null && (city2 = locationInfo2.getCity()) != null && (name = city2.getName()) != null) {
                                    str3 = name;
                                }
                                sb.append(str3);
                                LocationInfo locationInfo3 = data.getLocationInfo();
                                if (locationInfo3 != null && (city = locationInfo3.getCity()) != null) {
                                    name2 = city.getName();
                                }
                                fVar.m2 = String.valueOf(name2);
                            }
                        }
                        LocationInfo locationInfo4 = data.getLocationInfo();
                        if (locationInfo4 != null && (distanceString = locationInfo4.getDistanceString()) != null && distanceString.length() != 0) {
                            if (sb.length() != 0) {
                                sb.append(" • ");
                            }
                            sb.append(locationInfo4.getDistanceString());
                            fVar.n2 = String.valueOf(locationInfo4.getDistanceString());
                        }
                        return sb.toString();
                }
            }
        });
        this.h2 = LazyKt.lazy(new d(this, 3));
        this.i2 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget_item_dinersone_restaurant.e
            /* JADX WARN: Code duplicated, block: B:56:0x00c4 A[PHI: r0
  0x00c4: PHI (r0v11 java.lang.String) = (r0v6 java.lang.String), (r0v7 java.lang.String), (r0v14 java.lang.String) binds: [B:65:0x00e2, B:72:0x00fa, B:54:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String logo;
                String str2;
                LocalOfferPresentationV2 paymentOffer;
                LogoCtx offerLogo;
                LocalOfferPresentationV2 couponOffer;
                LogoCtx offerLogo2;
                LocalOfferPresentationV2 vendorOffer;
                LogoCtx offerLogo3;
                String distanceString;
                City city;
                City city2;
                String name;
                City city3;
                int i8 = i7;
                String str3 = "";
                String name2 = null;
                f fVar = this;
                DinersoneRestaurantEntity dinersoneRestaurantEntity2 = dinersoneRestaurantEntity;
                switch (i8) {
                    case 0:
                        LocalOfferInfoV3 offerInfoV3 = dinersoneRestaurantEntity2.getData().getOfferInfoV3();
                        if (offerInfoV3 == null || (vendorOffer = offerInfoV3.getVendorOffer()) == null || (offerLogo3 = vendorOffer.getOfferLogo()) == null || (logo = offerLogo3.getLogo()) == null) {
                            LocalOfferInfoV3 offerInfoV4 = dinersoneRestaurantEntity2.getData().getOfferInfoV3();
                            logo = (offerInfoV4 == null || (couponOffer = offerInfoV4.getCouponOffer()) == null || (offerLogo2 = couponOffer.getOfferLogo()) == null) ? null : offerLogo2.getLogo();
                            if (logo != null) {
                                str2 = logo;
                            } else {
                                LocalOfferInfoV3 offerInfoV5 = dinersoneRestaurantEntity2.getData().getOfferInfoV3();
                                if (offerInfoV5 == null || (paymentOffer = offerInfoV5.getPaymentOffer()) == null || (offerLogo = paymentOffer.getOfferLogo()) == null) {
                                    str2 = null;
                                } else {
                                    logo = offerLogo.getLogo();
                                    str2 = logo;
                                }
                            }
                        } else {
                            str2 = logo;
                        }
                        if (str2 == null || str2.length() == 0) {
                            return "";
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar.c0;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.i(0, 0, 192, cVar, fVar.W1, str2, false, false);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        DinersoneRestaurant data = dinersoneRestaurantEntity2.getData();
                        StringBuilder sb = new StringBuilder();
                        String locality = data.getLocality();
                        if (locality == null) {
                            locality = "";
                        }
                        sb.append(locality);
                        if (sb.length() > 0) {
                            LocationInfo locationInfo = data.getLocationInfo();
                            String name3 = (locationInfo == null || (city3 = locationInfo.getCity()) == null) ? null : city3.getName();
                            if (name3 != null && name3.length() != 0) {
                                sb.append(", ");
                                LocationInfo locationInfo2 = data.getLocationInfo();
                                if (locationInfo2 != null && (city2 = locationInfo2.getCity()) != null && (name = city2.getName()) != null) {
                                    str3 = name;
                                }
                                sb.append(str3);
                                LocationInfo locationInfo3 = data.getLocationInfo();
                                if (locationInfo3 != null && (city = locationInfo3.getCity()) != null) {
                                    name2 = city.getName();
                                }
                                fVar.m2 = String.valueOf(name2);
                            }
                        }
                        LocationInfo locationInfo4 = data.getLocationInfo();
                        if (locationInfo4 != null && (distanceString = locationInfo4.getDistanceString()) != null && distanceString.length() != 0) {
                            if (sb.length() != 0) {
                                sb.append(" • ");
                            }
                            sb.append(locationInfo4.getDistanceString());
                            fVar.n2 = String.valueOf(locationInfo4.getDistanceString());
                        }
                        return sb.toString();
                }
            }
        });
        this.j2 = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(dinersoneRestaurantEntity, 27));
        this.k2 = LazyKt.lazy(new d(this, 4));
        this.l2 = LazyKt.lazy(new d(this, 5));
        this.m2 = "";
        this.n2 = "";
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant_kit.h
    public final void X(in.swiggy.swiggy.mxn_kit.dineout.a aVar) {
        this.X1 = aVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final void Z0(Map map) {
        String strValueOf;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVarD1 = d1();
        in.swiggy.android.dochatbot.events.f fVar = this.Y1;
        if (fVar == null) {
            Intrinsics.l("analyticsHandler");
            throw null;
        }
        String str = aVarD1.w;
        if (str == null) {
            str = "";
        }
        String str2 = aVarD1.f82778a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.m2;
        String str4 = this.n2;
        String str5 = aVarD1.b;
        if (str5 == null) {
            str5 = "";
        }
        DinersoneRestaurantEntity dinersoneRestaurantEntity = this.N;
        String id = dinersoneRestaurantEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        in.swiggy.swiggy.mxn_kit.dineout.a aVar = this.X1;
        String str6 = aVar != null ? aVar.f85385a : null;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = aVar != null ? aVar.b : null;
        if (str7 == null) {
            str7 = "";
        }
        String str8 = aVar != null ? aVar.f85386c : null;
        if (str8 == null) {
            str8 = "";
        }
        String str9 = aVar != null ? aVar.f85387d : null;
        if (str9 == null) {
            str9 = "";
        }
        String str10 = str;
        long j2 = aVar != null ? aVar.f85388e : 0L;
        if (aVar == null || (strValueOf = String.valueOf(aVar.f85389f)) == null) {
            strValueOf = "0";
        }
        in.swiggy.swiggy.mxn_kit.dineout.a aVar2 = this.X1;
        String str11 = aVar2 != null ? aVar2.f85390g : null;
        if (str11 == null) {
            str11 = "";
        }
        String id2 = dinersoneRestaurantEntity.getData().getId();
        String str12 = id2 == null ? "" : id2;
        int i2 = fVar.f45521a;
        String str13 = strValueOf;
        String str14 = str8;
        String str15 = str7;
        String str16 = str6;
        String str17 = str9;
        String str18 = this.o;
        int i3 = this.V1;
        switch (i2) {
            case 0:
                androidx.compose.ui.unit.a.u(str3, str4, str18);
                fVar.b.d(fVar.b.v(i3 + 1, str18, "click-rx", str12, p0.g(new Pair("entry_source", str11), new Pair("tag", str10), new Pair("rest_name", str2), new Pair(FirebaseAnalytics.Param.LOCATION, str3), new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, str4), new Pair("rating", str5), new Pair("entity", id), new Pair("message", str17), new Pair("conversation_id", str16), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str15), new Pair("parent_message_id", str14), new Pair("message_timestamp", String.valueOf(j2)), new Pair("sender", "BOT"), new Pair("response_time", str13.toString()))));
                return;
            default:
                androidx.compose.ui.unit.a.u(str3, str4, str18);
                fVar.b.d(fVar.b.v(i3 + 1, str18, "click-rx", str12, p0.g(new Pair("entry_source", str11), new Pair("tag", str10), new Pair("rest_name", str2), new Pair(FirebaseAnalytics.Param.LOCATION, str3), new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, str4), new Pair("rating", str5), new Pair("entity", id), new Pair("message", str17), new Pair("conversation_id", str16), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str15), new Pair("parent_message_id", str14), new Pair("message_timestamp", String.valueOf(j2)), new Pair("sender", "BOT"), new Pair("response_time", str13.toString()))));
                return;
        }
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant.m
    public final String a1() {
        return T0().getString(y.coma_string);
    }

    public final in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a d1() {
        return (in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a) this.Z1.getF87262a();
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.V1);
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant.m, in.swiggy.android.widget_item_dinersone_restaurant.c, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.c2.f(false);
        Q0().a();
        boolean z = this.E.b;
        Object obj = z ? "Remove from favorites" : "Add to favorites";
        String str = z ? "Remove from favorites" : "Add to favorites";
        this.d2.f(obj);
        this.e2.f(str);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        String strValueOf;
        if (this.f69577i) {
            return;
        }
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVarD1 = d1();
        in.swiggy.android.dochatbot.events.f fVar = this.Y1;
        if (fVar == null) {
            Intrinsics.l("analyticsHandler");
            throw null;
        }
        String str = aVarD1.w;
        String str2 = aVarD1.f82778a;
        String str3 = this.m2;
        String str4 = this.n2;
        String str5 = aVarD1.b;
        DinersoneRestaurantEntity dinersoneRestaurantEntity = this.N;
        String id = dinersoneRestaurantEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        in.swiggy.swiggy.mxn_kit.dineout.a aVar = this.X1;
        String str6 = aVar != null ? aVar.f85385a : null;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = aVar != null ? aVar.b : null;
        if (str7 == null) {
            str7 = "";
        }
        String str8 = aVar != null ? aVar.f85386c : null;
        if (str8 == null) {
            str8 = "";
        }
        String str9 = aVar != null ? aVar.f85387d : null;
        if (str9 == null) {
            str9 = "";
        }
        long j2 = aVar != null ? aVar.f85388e : 0L;
        if (aVar == null || (strValueOf = String.valueOf(aVar.f85389f)) == null) {
            strValueOf = "0";
        }
        in.swiggy.swiggy.mxn_kit.dineout.a aVar2 = this.X1;
        String str10 = aVar2 != null ? aVar2.f85390g : null;
        if (str10 == null) {
            str10 = "";
        }
        String id2 = dinersoneRestaurantEntity.getData().getId();
        String str11 = id2 == null ? "" : id2;
        int i2 = fVar.f45521a;
        String str12 = strValueOf;
        String str13 = str8;
        String str14 = str7;
        String str15 = str6;
        String str16 = str9;
        String str17 = this.o;
        int i3 = this.V1;
        switch (i2) {
            case 0:
                str17.getClass();
                fVar.b.a(fVar.b.s(str17, "impression-rx", str11, i3 + 1, "", p0.g(new Pair("entry_source", str10), new Pair("tag", str), new Pair("rest_name", str2), new Pair(FirebaseAnalytics.Param.LOCATION, str3), new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, str4), new Pair("rating", str5), new Pair("entity", id), new Pair("message", str16), new Pair("conversation_id", str15), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str14), new Pair("parent_message_id", str13), new Pair("message_timestamp", String.valueOf(j2)), new Pair("sender", "BOT"), new Pair("response_time", str12.toString()))));
                break;
            default:
                str17.getClass();
                fVar.b.a(fVar.b.s(str17, "impression-rx", str11, i3 + 1, "", p0.g(new Pair("entry_source", str10), new Pair("tag", str), new Pair("rest_name", str2), new Pair(FirebaseAnalytics.Param.LOCATION, str3), new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, str4), new Pair("rating", str5), new Pair("entity", id), new Pair("message", str16), new Pair("conversation_id", str15), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str14), new Pair("parent_message_id", str13), new Pair("message_timestamp", String.valueOf(j2)), new Pair("sender", "BOT"), new Pair("response_time", str12.toString()))));
                break;
        }
        this.f69577i = true;
    }
}
