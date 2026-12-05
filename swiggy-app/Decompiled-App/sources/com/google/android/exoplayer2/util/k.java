package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19716a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f19718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f19719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f19720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Serializable f19721g;

    public k(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, t tVar, i iVar) {
        this.b = tVar;
        this.f19719e = copyOnWriteArraySet;
        this.f19718d = iVar;
        this.f19720f = new ArrayDeque();
        this.f19721g = new ArrayDeque();
        this.f19717c = tVar.a(looper, new com.google.android.exoplayer2.source.i(this, 1));
    }

    public void a(Object obj) {
        if (this.f19716a) {
            return;
        }
        obj.getClass();
        ((CopyOnWriteArraySet) this.f19719e).add(new j(obj));
    }

    public void b() {
        v vVar = (v) this.f19717c;
        ArrayDeque arrayDeque = (ArrayDeque) this.f19720f;
        ArrayDeque arrayDeque2 = (ArrayDeque) this.f19721g;
        if (arrayDeque2.isEmpty()) {
            return;
        }
        Handler handler = vVar.f19755a;
        Handler handler2 = vVar.f19755a;
        if (!handler.hasMessages(0)) {
            u uVarB = v.b();
            Message messageObtainMessage = handler2.obtainMessage(0);
            uVarB.f19754a = messageObtainMessage;
            messageObtainMessage.getClass();
            handler2.sendMessageAtFrontOfQueue(messageObtainMessage);
            uVarB.a();
        }
        boolean zIsEmpty = arrayDeque.isEmpty();
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        if (zIsEmpty) {
            while (!arrayDeque.isEmpty()) {
                ((Runnable) arrayDeque.peekFirst()).run();
                arrayDeque.removeFirst();
            }
        }
    }

    public void c(int i2, h hVar) {
        ((ArrayDeque) this.f19721g).add(new androidx.activity.q(new CopyOnWriteArraySet((CopyOnWriteArraySet) this.f19719e), i2, hVar, 8));
    }

    public void d(Object obj) {
        CopyOnWriteArraySet<j> copyOnWriteArraySet = (CopyOnWriteArraySet) this.f19719e;
        for (j jVar : copyOnWriteArraySet) {
            if (jVar.f19713a.equals(obj)) {
                i iVar = (i) this.f19718d;
                jVar.f19715d = true;
                if (jVar.f19714c) {
                    iVar.f(jVar.f19713a, jVar.b.c());
                }
                copyOnWriteArraySet.remove(jVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    public LinkedHashMap e(EventType eventType, String str) {
        String strValueOf;
        String strValueOf2;
        String impressionObjectName;
        String str2;
        in.swiggy.android.widget.instamart.item.kit.b bVar = (in.swiggy.android.widget.instamart.item.kit.b) this.f19718d;
        int i2 = bVar.f74366c;
        eventType.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.f19721g;
        if (analyticsData == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        int i3 = bVar.b;
        int i4 = bVar.f74365a;
        GridItemOrdering gridItemOrdering = bVar.f74368e;
        gridItemOrdering.getClass();
        GridItemOrdering gridItemOrdering2 = GridItemOrdering.COLUMN_WISE;
        if (gridItemOrdering == gridItemOrdering2) {
            strValueOf = String.valueOf(in.swiggy.android.widget.instamart.item.kit.a.b(i2, i4));
        } else {
            int i5 = i2 + 1;
            try {
                if (i3 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i5 = (i2 % i3) + 1;
                strValueOf = String.valueOf(i5);
            } catch (Exception unused) {
            }
        }
        if (gridItemOrdering == gridItemOrdering2) {
            int i6 = i2 + 1;
            try {
                if (i4 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i6 = (i2 % i4) + 1;
                strValueOf2 = String.valueOf(i6);
            } catch (Exception unused2) {
            }
        } else {
            strValueOf2 = String.valueOf(in.swiggy.android.widget.instamart.item.kit.a.b(i2, i3));
        }
        in.swiggy.android.widget.instamart.item.kit.a.c(linkedHashMap);
        linkedHashMap.putAll(p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i2 + 1)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, strValueOf), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, strValueOf2)));
        int[] iArr = in.swiggy.android.mxn.gifting.actionHandler.a.f59310a;
        int i7 = iArr[eventType.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                impressionObjectName = eventType.getObjName();
            } else {
                impressionObjectName = analyticsData.getClickObjectName();
                if (impressionObjectName == null) {
                    str2 = "-";
                }
            }
            str2 = impressionObjectName;
        } else {
            impressionObjectName = analyticsData.getImpressionObjectName();
            if (impressionObjectName == null) {
                str2 = "-";
            } else {
                str2 = impressionObjectName;
            }
        }
        String strValueOf3 = linkedHashMap.containsKey("vposw") ? (String) linkedHashMap.get("vposw") : String.valueOf(i2);
        if (str != null) {
            linkedHashMap.put("storeId", str);
        }
        Object obj = this.f19719e;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, str2, value == null ? "-" : value, strValueOf3, analyticsData.getContext(), linkedHashMap);
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj;
        if (iArr[eventType.ordinal()] == 1) {
            aVar2.a(cVarI);
            return null;
        }
        aVar2.d(cVarI);
        return linkedHashMap;
    }

    public void f(int i2, h hVar) {
        c(i2, hVar);
        b();
    }

    public void g(String str, String str2, String str3) {
        ListingMenuItem data;
        MenuItem menuItem;
        MenuItemV2Entity asMenuItemV2Entity;
        ListingMenuItem data2;
        Restaurant restaurant;
        LinkedHashMap linkedHashMap;
        Map<String, String> extraData;
        ProductCardWidgetDataModel productCardWidgetDataModel = (ProductCardWidgetDataModel) this.b;
        MenuItemV2Entity asMenuItemV2Entity2 = productCardWidgetDataModel.getAsMenuItemV2Entity();
        if (asMenuItemV2Entity2 == null || (data = asMenuItemV2Entity2.getData()) == null || (menuItem = data.getMenuItem()) == null || (asMenuItemV2Entity = productCardWidgetDataModel.getAsMenuItemV2Entity()) == null || (data2 = asMenuItemV2Entity.getData()) == null || (restaurant = data2.getRestaurant()) == null) {
            return;
        }
        String strM = defpackage.w.m(restaurant.mId, "~", menuItem.mId);
        Object obj = this.f19719e;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj;
        String str4 = (String) this.f19717c;
        Integer intOrNull = StringsKt.toIntOrNull(str3);
        int iIntValue = (intOrNull != null ? intOrNull.intValue() : 0) + 1;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("rest_id", restaurant.mId);
        linkedHashMap2.put("item_id", menuItem.mId);
        String str5 = restaurant.adTrackingID;
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap2.put("adTrackingId", str5);
        linkedHashMap2.put("verticalTiles", str2);
        linkedHashMap2.put("horizontalTiles", str2);
        linkedHashMap2.put("horizontalPosition", str3 == null ? "-" : str3);
        linkedHashMap2.put("actual_price", String.valueOf(menuItem.n()));
        linkedHashMap2.put("shown_price", String.valueOf(menuItem.e()));
        String strC = kotlin.jvm.internal.m.r().c(linkedHashMap2);
        strC.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.f19721g;
        if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) {
            linkedHashMap = null;
        } else {
            linkedHashMap = new LinkedHashMap(extraData);
            ArrayList arrayList = new ArrayList();
            int i2 = menuItem.itemLevelDiscount;
            boolean z = i2 == 1 || i2 == 3;
            Boolean bool = menuItem.isBolt;
            if (bool != null && bool.booleanValue()) {
                arrayList.add("Bolt");
            }
            Boolean bool2 = menuItem.isBestSeller;
            if (bool2 != null && bool2.booleanValue()) {
                arrayList.add("Bestseller");
            }
            if (z) {
                arrayList.add("BXGY");
            }
            linkedHashMap.put("Badges", CollectionsKt.b0(arrayList, null, null, null, null, 63));
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str4, str, strM, iIntValue, strC, linkedHashMap);
        cVarS.getClass();
        ((in.swiggy.android.analytics.interfaces.a) obj).d(cVarS);
    }

    public k(Looper looper, t tVar, i iVar) {
        this(new CopyOnWriteArraySet(), looper, tVar, iVar);
    }

    public k(ProductCardWidgetDataModel productCardWidgetDataModel, String str, in.swiggy.android.widget.instamart.item.kit.b bVar, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.d dVar) {
        productCardWidgetDataModel.getClass();
        str.getClass();
        aVar.getClass();
        this.b = productCardWidgetDataModel;
        this.f19717c = str;
        this.f19718d = bVar;
        this.f19719e = aVar;
        this.f19720f = dVar;
        this.f19721g = productCardWidgetDataModel.getAnalyticsData();
    }
}
