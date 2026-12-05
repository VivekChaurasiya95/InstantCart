package androidx.navigation3.ui;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.instamart.giftcard.customization.ui.n;
import in.swiggy.android.compose.screen.host.ag;
import in.swiggy.android.compose.screen.host.bg;
import in.swiggy.android.compose.screen.host.pc;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.suggestion.r;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.grid.dish.first.compose.a1;
import in.swiggy.android.widget.grid.dish.first.compose.kit.h0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11202a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f11208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f11209i;

    public /* synthetic */ h(int i2, Ref$ObjectRef ref$ObjectRef, ListingCardEntity listingCardEntity, in.swiggy.android.menupage.factories.h hVar, AnalyticsData analyticsData, List list, HashMap map, BusinessLine businessLine) {
        this.f11202a = 5;
        this.f11204d = i2;
        this.f11205e = ref$ObjectRef;
        this.f11206f = listingCardEntity;
        this.f11207g = hVar;
        this.f11208h = analyticsData;
        this.b = list;
        this.f11203c = map;
        this.f11209i = businessLine;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ArrayList arrayList;
        int i2 = this.f11202a;
        int i3 = this.f11204d;
        Object obj3 = this.f11209i;
        Object obj4 = this.f11203c;
        Object obj5 = this.b;
        Object obj6 = this.f11208h;
        Object obj7 = this.f11207g;
        Object obj8 = this.f11206f;
        Object obj9 = this.f11205e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                d.a((androidx.navigation3.scene.f) obj9, (androidx.navigationevent.compose.f) obj8, (q) obj7, (androidx.compose.ui.c) obj6, (Function1) obj5, (Function1) obj4, (Function2) obj3, (m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                n.j((String) obj9, (String) obj8, (String) obj7, (String) obj6, (Function1) obj5, (Function1) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                ag.f((bg) obj9, (pc) obj8, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (q) obj7, (m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.search.screen.a.a((f1) obj9, (List) obj8, (r) obj6, (in.swiggy.android.widget.compose.factory.a) obj5, (Function0) obj4, (Function0) obj3, (q) obj7, (m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.header_widget.ui.q.f((in.swiggy.android.header_widget.data.a) obj9, (in.swiggy.android.header_widget.data.c) obj8, (Function0) obj6, (Function1) obj5, (Function0) obj4, (Function0) obj3, (q) obj7, (m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 5:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj9;
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj8;
                in.swiggy.android.menupage.factories.h hVar = (in.swiggy.android.menupage.factories.h) obj7;
                AnalyticsData analyticsData = (AnalyticsData) obj6;
                List list = (List) obj5;
                HashMap map = (HashMap) obj4;
                BusinessLine businessLine = (BusinessLine) obj3;
                int iIntValue = ((Integer) obj).intValue();
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj2;
                listingCardEntity2.getClass();
                if (i3 != 0) {
                    if (i3 <= 0) {
                        return null;
                    }
                    in.swiggy.android.menu.category.h hVar2 = (in.swiggy.android.menu.category.h) ref$ObjectRef.f87429a;
                    if (((hVar2 == null || (arrayList = hVar2.f55691f) == null) ? 0 : arrayList.size()) >= i3) {
                        return null;
                    }
                }
                RestaurantEntity restaurantEntityI = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().i();
                if (restaurantEntityI != null) {
                    hVar.f56273d.getClass();
                    if (listingCardEntity2 instanceof MenuItemEntity) {
                        ((MenuItemEntity) listingCardEntity2).getData().setRestaurant(restaurantEntityI.getData());
                    }
                }
                ListingCardEntity listingCardEntityB = hVar.b.b(listingCardEntity2, analyticsData != null ? analyticsData.getContext() : null, null, iIntValue);
                if (listingCardEntityB == null) {
                    return null;
                }
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(hVar.f56274e, list.size(), listingCardEntityB, list, map, businessLine, null, null, 96);
                return aVarB == null ? in.swiggy.android.viewmodelfactoryutils.e.b(hVar.f56275f, list.size(), listingCardEntityB, list, map, null, null, null, 112) : aVarB;
            default:
                ((Integer) obj2).intValue();
                a1.d((h0) obj9, (in.swiggy.android.dls.imageloading.a) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, Object obj4, kotlin.f fVar, kotlin.f fVar2, kotlin.f fVar3, int i2, int i3) {
        this.f11202a = i3;
        this.f11205e = obj;
        this.f11206f = obj2;
        this.f11207g = obj3;
        this.f11208h = obj4;
        this.b = fVar;
        this.f11203c = fVar2;
        this.f11209i = fVar3;
        this.f11204d = i2;
    }

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, Object obj4, Function0 function0, Function0 function1, q qVar, int i2, int i3) {
        this.f11202a = i3;
        this.f11205e = obj;
        this.f11206f = obj2;
        this.f11208h = obj3;
        this.b = obj4;
        this.f11203c = function0;
        this.f11209i = function1;
        this.f11207g = qVar;
        this.f11204d = i2;
    }
}
