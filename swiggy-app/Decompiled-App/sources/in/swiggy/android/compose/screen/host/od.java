package in.swiggy.android.compose.screen.host;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.Map;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class od {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f35348a;
    public final Object b;

    public od() {
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.b = j0VarB;
        this.f35348a = kotlinx.coroutines.flow.i.c(j0VarB);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    public Object a(double d2, double d3, String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4, String str5, String str6, Map map, String str7, FlowContext flowContext, Map map2, Map map3, boolean z4, String str8, Map map4, Map map5, String str9, boolean z5, String str10, String str11, String str12, ContinuationImpl continuationImpl) {
        MenuListingComposeRepository$fetchEntities$1 menuListingComposeRepository$fetchEntities$1;
        String str13;
        Object dVar;
        MenuListingComposeRepository$fetchEntities$1 menuListingComposeRepository$fetchEntities$2;
        CoroutineSingletons coroutineSingletons;
        Object objC;
        Object obj;
        Object objI;
        in.swiggy.android.tejas.feature.landing.a aVar = (in.swiggy.android.tejas.feature.landing.a) this.b;
        if (continuationImpl instanceof MenuListingComposeRepository$fetchEntities$1) {
            menuListingComposeRepository$fetchEntities$1 = (MenuListingComposeRepository$fetchEntities$1) continuationImpl;
            int i2 = menuListingComposeRepository$fetchEntities$1.f34460d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuListingComposeRepository$fetchEntities$1.f34460d = i2 - Integer.MIN_VALUE;
            } else {
                menuListingComposeRepository$fetchEntities$1 = new MenuListingComposeRepository$fetchEntities$1(this, continuationImpl);
            }
        } else {
            menuListingComposeRepository$fetchEntities$1 = new MenuListingComposeRepository$fetchEntities$1(this, continuationImpl);
        }
        MenuListingComposeRepository$fetchEntities$1 menuListingComposeRepository$fetchEntities$3 = menuListingComposeRepository$fetchEntities$1;
        Object obj2 = menuListingComposeRepository$fetchEntities$3.b;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuListingComposeRepository$fetchEntities$3.f34460d;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            in.swiggy.android.commons.utils.w.e("ComposeCollectionFetch", "fetchEntities(collectionName=" + str2 + ", collectionId=" + str3 + ", isCollectionDeeplink=" + z + ", tags=" + str4 + ", layout=" + str5 + ", isFavourites=" + z2 + ", isHidden=" + z3 + ", userSignal=" + str10 + RemoteSettings.FORWARD_SLASH_STRING + str11 + ", filtered=" + z5 + ")");
            if (!z) {
                str13 = str3;
            } else if (str3 == null) {
                str13 = str2;
            } else {
                str13 = !StringsKt.T(str3) ? str3 : null;
                if (str13 == null) {
                    str13 = str2;
                }
            }
            String str14 = str13;
            CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
            in.swiggy.android.tejas.feature.restaurant.model.d dVar2 = new in.swiggy.android.tejas.feature.restaurant.model.d(str6, str8, map, null, map5, map4, null, z5, null, str4, (str == null || StringsKt.T(str)) ? null : str, (str13 == null || StringsKt.T(str13)) ? null : str13, 0L, str9, null, null, null, null, map2, null, null, null, str10, str11, null, map3, z4, null, false, flowContext, null, null, null, null, null, null, -650395320, 15);
            if (z2) {
                String strValueOf = String.valueOf(d2);
                String strValueOf2 = String.valueOf(d3);
                menuListingComposeRepository$fetchEntities$3.f34460d = 1;
                Object objB = aVar.b(strValueOf, strValueOf2, dVar2, menuListingComposeRepository$fetchEntities$3);
                if (objB != coroutineSingletons3) {
                    return objB;
                }
            } else if (z3) {
                String strValueOf3 = String.valueOf(d2);
                String strValueOf4 = String.valueOf(d3);
                menuListingComposeRepository$fetchEntities$3.f34460d = 2;
                Object objF = aVar.f(strValueOf3, strValueOf4, dVar2, menuListingComposeRepository$fetchEntities$3);
                if (objF != coroutineSingletons3) {
                    return objF;
                }
            } else if (z) {
                String str15 = str14 == null ? "" : str14;
                menuListingComposeRepository$fetchEntities$3.f34460d = 3;
                String strValueOf5 = String.valueOf(d2);
                String strValueOf6 = String.valueOf(d3);
                if (Intrinsics.e(str5, "MEAL_COLLECTION")) {
                    objI = aVar.j(str15, strValueOf5, strValueOf6, dVar2, menuListingComposeRepository$fetchEntities$3);
                } else {
                    objI = (Intrinsics.e(str4, "layout_VALUE_MEALS") || Intrinsics.e(str4, "layout_VALUE_MEALS_CUISINE") || Intrinsics.e(str5, "ITEM_COLLECTION")) ? aVar.i(str15, strValueOf5, strValueOf6, dVar2, menuListingComposeRepository$fetchEntities$3) : aVar.a(str15, strValueOf5, strValueOf6, "", dVar2, menuListingComposeRepository$fetchEntities$3);
                }
                if (objI != coroutineSingletons3) {
                    return objI;
                }
            } else {
                if (str10 == null && str11 == null) {
                    menuListingComposeRepository$fetchEntities$2 = menuListingComposeRepository$fetchEntities$3;
                    coroutineSingletons = coroutineSingletons3;
                    dVar = null;
                } else {
                    menuListingComposeRepository$fetchEntities$2 = menuListingComposeRepository$fetchEntities$3;
                    coroutineSingletons = coroutineSingletons3;
                    dVar = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str10, str11, null, null, false, null, false, null, null, null, null, null, null, null, -12582913, 15);
                }
                if (dVar == null) {
                    String collectionId = dVar2.getCollectionId();
                    dVar = collectionId != null ? new in.swiggy.android.tejas.feature.landing.b(collectionId, (String) this.f35348a, 2) : null;
                }
                in.swiggy.android.tejas.feature.listing.pagination.model.a aVar2 = new in.swiggy.android.tejas.feature.listing.pagination.model.a(4, str6, map);
                menuListingComposeRepository$fetchEntities$2.f34458a = dVar;
                menuListingComposeRepository$fetchEntities$2.f34460d = 4;
                Object obj3 = dVar;
                objC = aVar.c(str2, d2, d3, (1024 & 16) != 0 ? null : aVar2, (1024 & 32) != 0 ? null : obj3, (1024 & 64) != 0 ? null : str12, (1024 & 128) != 0 ? null : str7, (1024 & 256) != 0 ? kotlin.collections.p0.c() : null, null, (1024 & 1024) != 0 ? null : null, menuListingComposeRepository$fetchEntities$2);
                coroutineSingletons3 = coroutineSingletons;
                if (objC != coroutineSingletons3) {
                    obj = obj3;
                }
            }
            return coroutineSingletons3;
        }
        if (i3 == 1) {
            kotlin.l.b(obj2);
            return obj2;
        }
        if (i3 == 2) {
            kotlin.l.b(obj2);
            return obj2;
        }
        if (i3 == 3) {
            kotlin.l.b(obj2);
            return obj2;
        }
        if (i3 != 4) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        obj = menuListingComposeRepository$fetchEntities$3.f34458a;
        kotlin.l.b(obj2);
        objC = obj2;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objC;
        String strF = obj != null ? kotlin.jvm.internal.q.a(obj.getClass()).f() : null;
        in.swiggy.android.commons.utils.w.e("ComposeCollectionFetch", "landing branch: requestBody=" + strF + ", responseClass=" + kotlin.jvm.internal.q.a(fVar.getClass()).f());
        return objC;
    }

    public od(in.swiggy.android.tejas.feature.landing.a aVar) {
        this.b = aVar;
        this.f35348a = androidx.compose.ui.unit.a.g();
    }

    public od(in.swiggy.android.widget.list.paging.c0 c0Var) {
        c0Var.getClass();
        this.b = c0Var;
    }
}
