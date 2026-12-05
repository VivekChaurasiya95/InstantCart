package in.swiggy.android.analytics.thirdparty.moengage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSlug;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderExtraEventParams;
import in.swiggy.android.tejas.feature.user.a0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.models.cart.x0;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.analytics.generated.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f30118a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f30120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f30121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dataencryption.userdetails.a f30122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AppType f30123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30124h;

    public b(Context context, SharedPreferences sharedPreferences, AppType appType, in.swiggy.android.dataencryption.userdetails.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, boolean z) {
        context.getClass();
        sharedPreferences.getClass();
        appType.getClass();
        sharedPreferences.getClass();
        this.f30118a = aVar2;
        this.b = sharedPreferences;
        this.f30119c = z;
        this.f30120d = context;
        this.f30121e = aVar2;
        this.f30122f = aVar;
        this.f30123g = appType;
        this.f30124h = true;
    }

    public final HashMap A(String str) {
        String superType;
        a0 a0VarI;
        HashMap map = new HashMap();
        in.swiggy.android.repositories.interfaces.a aVar = this.f30118a;
        String string = (aVar != null ? Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar).V()) : "NULL").toString();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        map.put("Is Super", upperCase);
        if (aVar == null || (a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).I()) == null || (superType = a0VarI.getSuperType()) == null) {
            superType = "NULL";
        }
        map.put("Super Plan Type", superType);
        if (str == null || str.length() == 0) {
            str = "NULL";
        }
        map.put("Address ID", str);
        return map;
    }

    public final void B() {
        in.swiggy.android.repositories.interfaces.a aVar = this.f30121e;
        if (aVar != null) {
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
            if (fVar.T()) {
                in.swiggy.android.dataencryption.userdetails.a aVar2 = this.f30122f;
                dagger.a aVar3 = aVar2.f41394a;
                dagger.a aVar4 = aVar2.f41394a;
                String strE = ((in.swiggy.android.dataencryption.userdetails.g) aVar3.get()).e();
                Context context = this.f30120d;
                context.getClass();
                com.moengage.core.analytics.a.d(context, "USER_ATTRIBUTE_USER_FIRST_NAME", strE, null, 24);
                String strF = ((in.swiggy.android.dataencryption.userdetails.g) aVar4.get()).f();
                if (!StringsKt.T(strF)) {
                    com.moengage.core.analytics.a.d(context, "USER_ATTRIBUTE_USER_MOBILE", strF, null, 24);
                }
                com.moengage.core.analytics.a.d(context, "USER_ATTRIBUTE_USER_EMAIL", ((in.swiggy.android.dataencryption.userdetails.g) aVar4.get()).d(), null, 24);
                String strT = fVar.t();
                strT.getClass();
                com.moengage.core.analytics.a.b(context, strT);
            }
        }
    }

    public final void C(String str, HashMap map) {
        String strJ;
        int i2;
        String strG;
        if (map == null) {
            map = new HashMap();
        }
        SharedPreferences sharedPreferences = this.b;
        String str2 = "NULL";
        String string = sharedPreferences.getString("current_city_id", "NULL");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences.getString("current_city_name", "NULL");
        if (string2 == null) {
            string2 = "";
        }
        in.swiggy.android.repositories.interfaces.a aVar = this.f30118a;
        if (aVar == null || (strJ = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).J()) == null) {
            strJ = "NULL";
        }
        map.put("SWUID", strJ);
        try {
            i2 = Integer.parseInt(string);
        } catch (Exception unused) {
            i2 = Integer.parseInt("0");
        }
        map.put("User City ID", Integer.valueOf(i2));
        if (!com.google.android.play.core.appupdate.b.v0(string2)) {
            string2 = "NULL";
        }
        map.put("User City Name", string2);
        map.put("Platform", LoggingConstants.THREE_DS_ANDROID);
        map.put("Is Accessibility On", this.f30119c ? "TRUE" : "FALSE");
        if (aVar != null && (strG = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).G()) != null) {
            str2 = strG;
        }
        map.put("Session ID", str2);
        androidx.compose.ui.graphics.layer.a aVar2 = new androidx.compose.ui.graphics.layer.a(2);
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            Object value = entry.getValue();
            if (str3 == null) {
                str3 = "";
            }
            aVar2.a(value, str3);
        }
        Context context = this.f30120d;
        context.getClass();
        str.getClass();
        t tVar = q.f24491c;
        if (tVar == null) {
            return;
        }
        tVar.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVar, context, str, aVar2, 2)));
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void a() {
        C("One Buy Clicked", null);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void b() {
        C("One Plans Viewed", null);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void c(Order order) {
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void d(String str, boolean z, String str2, String str3, List list, List list2, List list3) {
        List list4;
        str.getClass();
        HashMap map = new HashMap();
        if (!com.google.android.play.core.appupdate.b.v0(str)) {
            str = "NULL";
        }
        map.put("Search Keyword", str);
        if (z) {
            map.put("Search Status", "TRUE");
            map.put("Search Tab", str3);
        } else {
            map.put("Search Status", "FALSE");
            map.put("Search Tab", "NULL");
        }
        if (str2 == null) {
            str2 = "NULL";
        }
        map.put("Search type", str2);
        List list5 = list;
        if (list5 == null || list5.isEmpty()) {
            List list6 = list2;
            if (list6 != null && !list6.isEmpty() && (list4 = list3) != null && !list4.isEmpty()) {
                map.put("Resto IDs", list2 != null ? CollectionsKt.b0(list2, null, null, null, new in.swiggy.android.accounts.components.ui.header.e(29), 31) : null);
                map.put("Item IDs", list3 != null ? CollectionsKt.b0(list3, null, null, null, new a(0), 31) : null);
            }
        } else {
            map.put("Resto IDs", list != null ? CollectionsKt.b0(list, null, null, null, new a(9), 31) : null);
            map.put("Item IDs", "NULL");
        }
        C(n.f30136a.X(this.f30123g), map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void e(String str, String str2, String str3, com.google.android.play.core.integrity.d dVar) {
        HashMap map = new HashMap();
        if (str3.length() == 0) {
            map.put("Collection Applied", "FALSE");
            map.put("Collection Details", "NULL");
        } else {
            map.put("Collection Applied", "TRUE");
            map.put("Collection Details", str3);
        }
        String strC = "0";
        if (str == null) {
            str = "0";
        }
        map.put("Collection ID", str);
        if (str2 == null) {
            str2 = "NULL";
        }
        map.put("Collection Name", str2);
        map.put("Type of Collection", "Dish");
        String strC2 = dVar != null ? dVar.c() : null;
        if (strC2 != null && strC2.length() != 0) {
            strC = dVar != null ? dVar.c() : null;
        }
        map.put("Address ID", strC);
        C(d.f30126a.X(this.f30123g), map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void f(String str, String str2, String str3) {
        C("Home Page Viewed", A(str));
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void g(String str, String str2) {
        HashMap map = new HashMap();
        if (str2 == null) {
            str2 = "NULL";
        }
        map.put(EntityTileTextContainer.TITLE, str2);
        if (str == null) {
            str = "NULL";
        }
        map.put("ID", str);
        C("Landing Page Bottom Floating CTA Clicked", map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void h(String str, String str2) {
        B();
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void i(DashOrderExtraEventParams dashOrderExtraEventParams, int i2) {
        Object dashStoreId;
        String dashStoreName;
        String couponCode;
        String paymentMethods;
        Object quantity;
        Double orderTotal;
        List dashStoreCategoryIdList;
        List dashStoreCategoryNameList;
        HashMap map = new HashMap();
        Object obj = "0";
        if (dashOrderExtraEventParams == null || (dashStoreId = dashOrderExtraEventParams.getDashStoreId()) == null) {
            dashStoreId = "0";
        }
        map.put("Stores ID", dashStoreId);
        String str = "NULL";
        if (dashOrderExtraEventParams == null || (dashStoreName = dashOrderExtraEventParams.getDashStoreName()) == null) {
            dashStoreName = "NULL";
        }
        map.put("Stores Name", dashStoreName);
        List dashStoreCategoryNameList2 = dashOrderExtraEventParams != null ? dashOrderExtraEventParams.getDashStoreCategoryNameList() : null;
        if (dashStoreCategoryNameList2 == null || dashStoreCategoryNameList2.isEmpty()) {
            map.put("Category Name", "NULL");
        } else {
            map.put("Category Name", (dashOrderExtraEventParams == null || (dashStoreCategoryNameList = dashOrderExtraEventParams.getDashStoreCategoryNameList()) == null) ? null : CollectionsKt.b0(dashStoreCategoryNameList, null, null, null, new a(2), 31));
        }
        List dashStoreCategoryIdList2 = dashOrderExtraEventParams != null ? dashOrderExtraEventParams.getDashStoreCategoryIdList() : null;
        if (dashStoreCategoryIdList2 == null || dashStoreCategoryIdList2.isEmpty()) {
            map.put("Category View ID", "0");
        } else {
            map.put("Category View ID", (dashOrderExtraEventParams == null || (dashStoreCategoryIdList = dashOrderExtraEventParams.getDashStoreCategoryIdList()) == null) ? null : CollectionsKt.b0(dashStoreCategoryIdList, null, null, null, new a(3), 31));
        }
        if (dashOrderExtraEventParams == null || (couponCode = dashOrderExtraEventParams.getCouponCode()) == null) {
            couponCode = "NULL";
        }
        map.put("Coupon Used", couponCode);
        String couponCode2 = dashOrderExtraEventParams != null ? dashOrderExtraEventParams.getCouponCode() : null;
        map.put("Coupon Applied Flag", (couponCode2 == null || couponCode2.length() == 0) ? "FALSE" : "TRUE");
        map.put("Total Bill Paid", (dashOrderExtraEventParams == null || (orderTotal = dashOrderExtraEventParams.getOrderTotal()) == null) ? "0" : Integer.valueOf((int) orderTotal.doubleValue()));
        if (dashOrderExtraEventParams == null || (paymentMethods = dashOrderExtraEventParams.getPaymentMethods()) == null) {
            paymentMethods = "NULL";
        }
        map.put("Payment Method", paymentMethods);
        if (dashOrderExtraEventParams != null && (quantity = dashOrderExtraEventParams.getQuantity()) != null) {
            obj = quantity;
        }
        map.put("Quantity", obj);
        if (i2 != 1) {
            if (i2 != 4) {
                return;
            }
            C("IM Order Confirmed", map);
            return;
        }
        String storeType = dashOrderExtraEventParams != null ? dashOrderExtraEventParams.getStoreType() : null;
        if (storeType != null && storeType.length() != 0) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = storeType.toUpperCase(locale);
            upperCase.getClass();
            str = upperCase.equals("UNLISTED") ? "TRUE" : "FALSE";
        }
        map.put("Is BA Order", str);
        C("Stores Order Confirmed", map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void j(String str, HashMap map) {
        str.getClass();
        C(str, map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void k(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.tejas.oldapi.models.order.Order order) {
        String str;
        String str2;
        String str3;
        String str4;
        String annotationString;
        String str5;
        List<OrderItem> list;
        List<OrderItem> list2;
        Address address;
        String str6;
        List<x0> list3;
        List<x0> list4;
        HashMap map = new HashMap();
        String strB0 = null;
        Restaurant restaurantD = order != null ? order.d() : null;
        if (restaurantD == null || (str = restaurantD.mName) == null) {
            str = "NULL";
        }
        map.put("Restaurant Name", str);
        if (restaurantD == null || (str2 = restaurantD.mId) == null) {
            str2 = "NULL";
        }
        map.put("Restaurant ID", str2);
        String str7 = order != null ? order.mCouponApplied : null;
        if (str7 == null || str7.length() == 0) {
            str3 = "NULL";
        } else {
            str3 = order != null ? order.mCouponApplied : null;
        }
        map.put("Coupon Used", str3);
        String str8 = order != null ? order.mCouponApplied : null;
        map.put("Coupon Applied Flag", (str8 == null || str8.length() == 0) ? "No" : "Yes");
        String str9 = IdManager.DEFAULT_VERSION_NAME;
        map.put("Total Bill Paid", order != null ? Double.valueOf(order.mTotalAmount) : IdManager.DEFAULT_VERSION_NAME);
        if (order == null || (str4 = order.mOrderPaymentMethod) == null) {
            str4 = "NULL";
        }
        map.put("Payment Method", str4);
        String str10 = order != null ? order.mIsFirstOrder : null;
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = "TRUE".toLowerCase(locale);
        lowerCase.getClass();
        map.put("Repeat", Intrinsics.e(str10, lowerCase) ? "FALSE" : "TRUE");
        in.swiggy.android.repositories.interfaces.a aVar2 = this.f30118a;
        if (order != null && (list4 = order.mSubscriptionItems) != null && !list4.isEmpty()) {
            Iterator<x0> it = order.mSubscriptionItems.iterator();
            while (true) {
                if (!it.hasNext()) {
                    String string = (aVar2 != null ? Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).V()) : "NULL").toString();
                    Locale locale2 = Locale.getDefault();
                    locale2.getClass();
                    String upperCase = string.toUpperCase(locale2);
                    upperCase.getClass();
                    map.put("Is Super", upperCase);
                    map.put("Super Bought", "FALSE");
                    break;
                }
                x0 next = it.next();
                if (Intrinsics.e(next != null ? next.getSuperVersion() : null, "SUPER_V2")) {
                    map.put("Is Super", "TRUE");
                    map.put("Super Bought", "TRUE");
                    break;
                }
            }
        } else {
            String string2 = (aVar2 != null ? Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).V()) : "NULL").toString();
            Locale locale3 = Locale.getDefault();
            locale3.getClass();
            String upperCase2 = string2.toUpperCase(locale3);
            upperCase2.getClass();
            map.put("Is Super", upperCase2);
            map.put("Super Bought", "NULL");
        }
        String strB1 = (order == null || (list3 = order.mSubscriptionItems) == null) ? null : CollectionsKt.b0(list3, null, null, null, new a(4), 31);
        if (strB1 == null || strB1.length() == 0) {
            strB1 = "NULL";
        }
        map.put("Super PLan Type Added", strB1);
        if (order != null && (str6 = order.orderDeliveryCharge) != null) {
            str9 = str6;
        }
        map.put("Del Fee", str9);
        if (order == null || (address = order.mDeliveryAddress) == null || (annotationString = address.getAnnotationString()) == null) {
            annotationString = "NULL";
        }
        map.put("Address Type", annotationString);
        map.put("Quantity", (order == null || (list2 = order.mOrderItems) == null) ? "0" : Integer.valueOf(list2.size()));
        if (order == null || (str5 = order.mOrderId) == null) {
            str5 = "NULL";
        }
        map.put("Order ID", str5);
        List<OrderItem> list5 = order != null ? order.mOrderItems : null;
        if (list5 == null || list5.isEmpty()) {
            map.put("Item Categories", "NULL");
        } else {
            if (order != null && (list = order.mOrderItems) != null) {
                strB0 = CollectionsKt.b0(list, null, null, null, new a(5), 31);
            }
            map.put("Item Categories", strB0);
        }
        C(h.f30130a.X(this.f30123g), map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void l(String str) {
        str.getClass();
        if (com.moengage.firebase.a.b == null) {
            synchronized (com.moengage.firebase.a.class) {
                if (com.moengage.firebase.a.b == null) {
                    com.moengage.firebase.a.b = new com.moengage.firebase.a(0);
                }
            }
        }
        com.moengage.firebase.a aVar = com.moengage.firebase.a.b;
        aVar.getClass();
        aVar.p(this.f30120d, str);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void m(DashOrderExtraEventParams dashOrderExtraEventParams) {
        String paymentMethods;
        String city;
        String pudoPickUpArea;
        String pudoDropOffArea;
        String pudoPickUpAddress;
        String pudoDropOffAddress;
        String itemPackageDetailsType;
        String itemPackageDetails;
        String couponCode;
        Double orderTotal;
        HashMap map = new HashMap();
        String str = "NULL";
        if (dashOrderExtraEventParams == null || (paymentMethods = dashOrderExtraEventParams.getPaymentMethods()) == null) {
            paymentMethods = "NULL";
        }
        map.put("Payment Method", paymentMethods);
        if (dashOrderExtraEventParams == null || (city = dashOrderExtraEventParams.getCity()) == null) {
            city = "NULL";
        }
        map.put("User City Name", city);
        if (dashOrderExtraEventParams == null || (pudoPickUpArea = dashOrderExtraEventParams.getPudoPickUpArea()) == null) {
            pudoPickUpArea = "NULL";
        }
        map.put("Pickup Area", pudoPickUpArea);
        if (dashOrderExtraEventParams == null || (pudoDropOffArea = dashOrderExtraEventParams.getPudoDropOffArea()) == null) {
            pudoDropOffArea = "NULL";
        }
        map.put("Drop Off Area", pudoDropOffArea);
        if (dashOrderExtraEventParams == null || (pudoPickUpAddress = dashOrderExtraEventParams.getPudoPickUpAddress()) == null) {
            pudoPickUpAddress = "NULL";
        }
        map.put("Pick Up Address", pudoPickUpAddress);
        if (dashOrderExtraEventParams == null || (pudoDropOffAddress = dashOrderExtraEventParams.getPudoDropOffAddress()) == null) {
            pudoDropOffAddress = "NULL";
        }
        map.put("Drop Off Address", pudoDropOffAddress);
        if (dashOrderExtraEventParams == null || (itemPackageDetailsType = dashOrderExtraEventParams.getItemPackageDetailsType()) == null) {
            itemPackageDetailsType = "NULL";
        }
        map.put("Use Case", itemPackageDetailsType);
        String itemPackageDetails2 = dashOrderExtraEventParams != null ? dashOrderExtraEventParams.getItemPackageDetails() : null;
        if (itemPackageDetails2 == null || itemPackageDetails2.length() == 0) {
            itemPackageDetails = "NULL";
        } else {
            itemPackageDetails = dashOrderExtraEventParams != null ? dashOrderExtraEventParams.getItemPackageDetails() : null;
        }
        map.put("Use Case Details", itemPackageDetails);
        map.put("Total Bill Amount", (dashOrderExtraEventParams == null || (orderTotal = dashOrderExtraEventParams.getOrderTotal()) == null) ? "0" : Integer.valueOf((int) orderTotal.doubleValue()));
        if (dashOrderExtraEventParams != null && (couponCode = dashOrderExtraEventParams.getCouponCode()) != null) {
            str = couponCode;
        }
        map.put("Coupon Used", str);
        String couponCode2 = dashOrderExtraEventParams != null ? dashOrderExtraEventParams.getCouponCode() : null;
        map.put("Coupon Applied Flag", (couponCode2 == null || couponCode2.length() == 0) ? "FALSE" : "TRUE");
        C("Pudo Order Confirmed", map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void n(String str) {
        HashMap map = new HashMap();
        map.put("Source", str);
        C("One Page with bottom widget viewed", map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void o(Restaurant restaurant, com.google.android.play.core.integrity.d dVar, Boolean bool) {
        String str;
        String str2;
        String strB;
        String strA;
        String str3;
        String[] strArr;
        Badges badges;
        List imageBadges;
        Badges badges2;
        AggregatedDiscountInfo aggregatedDiscountInfo;
        List longDescription;
        AggregatedDiscountInfo aggregatedDiscountInfo2;
        RestaurantSla restaurantSla;
        RestaurantSlug restaurantSlug;
        boolean zBooleanValue = bool.booleanValue();
        HashMap map = new HashMap();
        if (restaurant == null || (str = restaurant.mName) == null) {
            str = "NULL";
        }
        map.put("Restaurant Name", str);
        String strC = "0";
        if (restaurant == null || (str2 = restaurant.mId) == null) {
            str2 = "0";
        }
        map.put("Restaurant ID", str2);
        if (restaurant == null || (strB = restaurant.b()) == null) {
            strB = "NULL";
        }
        map.put("Restaurant Area", strB);
        if (restaurant == null || (restaurantSlug = restaurant.mRestaurantSlug) == null || (strA = restaurantSlug.a()) == null) {
            strA = "NULL";
        }
        map.put("Restaurant City", strA);
        map.put("Restaurant Delivery Time", (restaurant == null || (restaurantSla = restaurant.sla) == null) ? "0" : Integer.valueOf(restaurantSla.deliveryTime));
        String strF = null;
        List shortDescription = (restaurant == null || (aggregatedDiscountInfo2 = restaurant.mAggregatedDiscountInfo) == null) ? null : aggregatedDiscountInfo2.getShortDescription();
        if (shortDescription == null || shortDescription.isEmpty()) {
            map.put("Restaurant Tagged Coupon", "NULL");
        } else {
            map.put("Restaurant Tagged Coupon", (restaurant == null || (aggregatedDiscountInfo = restaurant.mAggregatedDiscountInfo) == null || (longDescription = aggregatedDiscountInfo.getLongDescription()) == null) ? null : CollectionsKt.b0(longDescription, null, null, null, new a(6), 31));
        }
        map.put("Restaurant Fav Flag", restaurant != null ? Boolean.valueOf(restaurant.isFavourite) : "NULL");
        map.put("Serviceability", restaurant != null ? Boolean.valueOf(!restaurant.s()) : "NULL");
        map.put("Veg Opt In Flag", zBooleanValue ? "TRUE" : "FALSE");
        map.put("Pure Veg", restaurant != null ? Boolean.valueOf(restaurant.isVeg) : "NULL");
        if ((restaurant != null ? restaurant.parentId : null) != null && !Intrinsics.e(restaurant.parentId, "0")) {
            str3 = restaurant.parentId;
        } else if (restaurant == null || (str3 = restaurant.mId) == null) {
            str3 = "0";
        }
        map.put("Parent ID", str3);
        String strC2 = dVar != null ? dVar.c() : null;
        if (strC2 != null && strC2.length() != 0) {
            strC = dVar != null ? dVar.c() : null;
        }
        map.put("Address ID", strC);
        List imageBadges2 = (restaurant == null || (badges2 = restaurant.restaurantBadges) == null) ? null : badges2.getImageBadges();
        if (imageBadges2 == null || imageBadges2.isEmpty()) {
            map.put("Safety", "NULL");
        } else {
            map.put("Safety", (restaurant == null || (badges = restaurant.restaurantBadges) == null || (imageBadges = badges.getImageBadges()) == null) ? null : CollectionsKt.b0(imageBadges, null, null, null, new a(7), 31));
        }
        map.put("Menulet", "NULL");
        String[] strArr2 = restaurant != null ? restaurant.mCuisinesList : null;
        if (strArr2 == null || strArr2.length == 0) {
            map.put(in.swiggy.android.tejas.commons.oldapi.models.restaurant.j.LABEL_TYPE_CUISINES, "NULL");
        } else {
            if (restaurant != null && (strArr = restaurant.mCuisinesList) != null) {
                strF = x.F(strArr, new a(8), 31);
            }
            map.put(in.swiggy.android.tejas.commons.oldapi.models.restaurant.j.LABEL_TYPE_CUISINES, strF);
        }
        C(l.f30134a.X(this.f30123g), map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void p(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.tejas.oldapi.models.order.Order order) {
        String str;
        String str2;
        String str3;
        String str4;
        String annotationString;
        String str5;
        List<OrderItem> list;
        List<OrderItem> list2;
        Address address;
        v0 v0VarJ0;
        String str6;
        List<x0> list3;
        List<x0> list4;
        HashMap map = new HashMap();
        String strB0 = null;
        Restaurant restaurantD = order != null ? order.d() : null;
        if (restaurantD == null || (str = restaurantD.mName) == null) {
            str = "NULL";
        }
        map.put("Restaurant Name", str);
        if (restaurantD == null || (str2 = restaurantD.mId) == null) {
            str2 = "NULL";
        }
        map.put("Restaurant ID", str2);
        String str7 = order != null ? order.mCouponApplied : null;
        if (str7 == null || str7.length() == 0) {
            str3 = "NULL";
        } else {
            str3 = order != null ? order.mCouponApplied : null;
        }
        map.put("Coupon Used", str3);
        String str8 = order != null ? order.mCouponApplied : null;
        map.put("Coupon Applied Flag", (str8 == null || str8.length() == 0) ? "No" : "Yes");
        String str9 = IdManager.DEFAULT_VERSION_NAME;
        map.put("Total Bill Paid", order != null ? Double.valueOf(order.mTotalAmount) : IdManager.DEFAULT_VERSION_NAME);
        if (order == null || (str4 = order.mOrderPaymentMethod) == null) {
            str4 = "NULL";
        }
        map.put("Payment Method", str4);
        String str10 = order != null ? order.mIsFirstOrder : null;
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = "TRUE".toLowerCase(locale);
        lowerCase.getClass();
        map.put("Repeat", Intrinsics.e(str10, lowerCase) ? "FALSE" : "TRUE");
        in.swiggy.android.repositories.interfaces.a aVar2 = this.f30118a;
        if (order != null && (list4 = order.mSubscriptionItems) != null && !list4.isEmpty()) {
            Iterator<x0> it = order.mSubscriptionItems.iterator();
            while (true) {
                if (!it.hasNext()) {
                    String string = (aVar2 != null ? Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).V()) : "NULL").toString();
                    Locale locale2 = Locale.getDefault();
                    locale2.getClass();
                    String upperCase = string.toUpperCase(locale2);
                    upperCase.getClass();
                    map.put("Is Super", upperCase);
                    map.put("Super Bought", "FALSE");
                    break;
                }
                x0 next = it.next();
                if (Intrinsics.e(next != null ? next.getSuperVersion() : null, "SUPER_V2")) {
                    map.put("Is Super", "TRUE");
                    map.put("Super Bought", "TRUE");
                    break;
                }
            }
        } else {
            String string2 = (aVar2 != null ? Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).V()) : "NULL").toString();
            Locale locale3 = Locale.getDefault();
            locale3.getClass();
            String upperCase2 = string2.toUpperCase(locale3);
            upperCase2.getClass();
            map.put("Is Super", upperCase2);
            map.put("Super Bought", "NULL");
        }
        String strB1 = (order == null || (list3 = order.mSubscriptionItems) == null) ? null : CollectionsKt.b0(list3, null, null, null, new in.swiggy.android.accounts.components.ui.header.e(28), 31);
        if (strB1 == null || strB1.length() == 0) {
            strB1 = "NULL";
        }
        map.put("Super PLan Type Added", strB1);
        if (aVar != null && (v0VarJ0 = aVar.j0()) != null && (str6 = v0VarJ0.mDeliveryCharge) != null) {
            str9 = str6;
        }
        map.put("Del Fee", str9);
        if (order == null || (address = order.mDeliveryAddress) == null || (annotationString = address.getAnnotationString()) == null) {
            annotationString = "NULL";
        }
        map.put("Address Type", annotationString);
        map.put("Quantity", (order == null || (list2 = order.mOrderItems) == null) ? "0" : Integer.valueOf(list2.size()));
        if (order == null || (str5 = order.mOrderId) == null) {
            str5 = "NULL";
        }
        map.put("Order ID", str5);
        List<OrderItem> list5 = order != null ? order.mOrderItems : null;
        if (list5 == null || list5.isEmpty()) {
            map.put("Item Categories", "NULL");
        } else {
            if (order != null && (list = order.mOrderItems) != null) {
                strB0 = CollectionsKt.b0(list, null, null, null, new a(1), 31);
            }
            map.put("Item Categories", strB0);
        }
        C(f.f30128a.X(this.f30123g), map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void q(String str) {
        C(str, null);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void r(String str, String str2) {
        HashMap map = new HashMap();
        if (str2 == null) {
            str2 = "NULL";
        }
        map.put(EntityTileTextContainer.TITLE, str2);
        if (str == null) {
            str = "NULL";
        }
        map.put("ID", str);
        C("Landing Page Bottom Floating CTA Viewed", map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void s(String str) {
        if (this.f30124h) {
            androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
            Context context = this.f30120d;
            context.getClass();
            t tVar = q.f24491c;
            if (tVar != null) {
                tVar.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVar, context, "Log In", aVar, 2)));
            }
            B();
            this.f30124h = false;
        }
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void t(double d2, double d3) {
        com.moengage.core.analytics.a.d(this.f30120d, "lastLocation", new com.moengage.core.model.d(d2, d3), null, 24);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void u(String str, String str2, String str3) {
        C("Toing Home Page Viewed", A(str));
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void v() {
        com.moengage.core.analytics.a.d(this.f30120d, "signedUpOn", new Date(), null, 24);
        B();
        C("Sign Up", null);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void w() {
        C("Food Home Page Viewed", com.airbnb.lottie.compose.a.s("Is Filter Applied", "FALSE", "Filter Details", "NULL"));
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void x(int i2, String str) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "NULL";
        }
        map.put("Error Text", str);
        map.put("Error Code", Integer.valueOf(i2));
        map.put("Payment Method", "NULL");
        map.put("Total Bill Paid", IdManager.DEFAULT_VERSION_NAME);
        map.put("Order ID", "NULL");
        C(j.f30132a.X(this.f30123g), map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void y(String str, String str2) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "NULL";
        }
        map.put("Name", str);
        if (str2 == null) {
            str2 = "NULL";
        }
        map.put("ID", str2);
        C("Generic Page Landing", map);
    }

    @Override // in.swiggy.android.analytics.generated.a
    public final void z() {
        Context context = this.f30120d;
        context.getClass();
        t tVar = q.f24491c;
        if (tVar != null) {
            com.moengage.core.internal.f fVarC = com.moengage.core.internal.h.c(tVar);
            t tVar2 = fVarC.f24093a;
            try {
                tVar2.c().e(new com.moengage.core.internal.executor.e("LOGOUT_USER", false, new com.moengage.core.internal.d(fVarC, context, 0)));
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(fVarC, 13), 4);
            }
        }
        this.f30124h = true;
    }
}
