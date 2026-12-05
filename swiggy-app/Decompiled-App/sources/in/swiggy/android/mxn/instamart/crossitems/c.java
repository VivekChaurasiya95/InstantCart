package in.swiggy.android.mxn.instamart.crossitems;

import androidx.camera.core.imagecapture.k;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.grid.nativemxn.i;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.e;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.viewmodelfactoryutils.l;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f59801a;
    public y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.k f59802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f59803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f59804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f59805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f59806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f59807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f59808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f59809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f59810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f59811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u1 f59812m;
    public final Lazy n;

    public c() {
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f59807h = j0VarB;
        this.f59808i = j0VarB;
        j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f59809j = j0VarB2;
        this.f59810k = j0VarB2;
        this.f59811l = new HashMap();
        this.n = LazyKt.lazy(new i(7));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:153:0x020f  */
    /* JADX WARN: Code duplicated, block: B:157:0x022e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0239  */
    /* JADX WARN: Code duplicated, block: B:162:0x0249  */
    /* JADX WARN: Code duplicated, block: B:164:0x025e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0273  */
    /* JADX WARN: Code duplicated, block: B:177:0x0284  */
    /* JADX WARN: Code duplicated, block: B:178:0x0287  */
    /* JADX WARN: Code duplicated, block: B:181:0x028c  */
    /* JADX WARN: Code duplicated, block: B:188:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:209:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0157, code lost:
    
        if (r0.emit(r1, r3) == r4) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x02b7, code lost:
    
        if (r0 == r4) goto L190;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(c cVar, in.swiggy.android.imCart.operations.i iVar, ArrayList arrayList, HashMap map, ArrayList arrayList2, IMProductWithAnalytics iMProductWithAnalytics, HashMap map2, ContinuationImpl continuationImpl) {
        PDPCrossSellItemHandler$onIncrement$1 pDPCrossSellItemHandler$onIncrement$1;
        boolean z;
        HashMap map3;
        List list;
        int i2;
        InstamartProduct item;
        in.swiggy.android.imCart.data.l lVar;
        Variation variation;
        String brandName;
        in.swiggy.android.imCart.data.l lVar2;
        Variation variation2;
        String category;
        in.swiggy.android.imCart.data.l lVar3;
        Variation variation3;
        String superCategory;
        String str;
        f fVar;
        ArrayList arrayList3;
        HashMap map4;
        int i3;
        Iterator it;
        Object next;
        in.swiggy.android.mvvm.base.a aVar;
        Object objEmit;
        int i4;
        l lVar4;
        in.swiggy.android.mvvm.base.a aVarC;
        cVar.getClass();
        if (continuationImpl instanceof PDPCrossSellItemHandler$onIncrement$1) {
            pDPCrossSellItemHandler$onIncrement$1 = (PDPCrossSellItemHandler$onIncrement$1) continuationImpl;
            int i5 = pDPCrossSellItemHandler$onIncrement$1.f59786d;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                pDPCrossSellItemHandler$onIncrement$1.f59786d = i5 - Integer.MIN_VALUE;
            } else {
                pDPCrossSellItemHandler$onIncrement$1 = new PDPCrossSellItemHandler$onIncrement$1(cVar, continuationImpl);
            }
        } else {
            pDPCrossSellItemHandler$onIncrement$1 = new PDPCrossSellItemHandler$onIncrement$1(cVar, continuationImpl);
        }
        Object obj = pDPCrossSellItemHandler$onIncrement$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = pDPCrossSellItemHandler$onIncrement$1.f59786d;
        if (i6 != 0) {
            if (i6 == 1) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            if (i6 == 2) {
                map3 = pDPCrossSellItemHandler$onIncrement$1.f59784a;
                kotlin.l.b(obj);
                fVar = (f) obj;
                if (fVar instanceof h) {
                    in.swiggy.android.tejas.feature.listing.l lVar5 = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c();
                    pDPCrossSellItemHandler$onIncrement$1.f59784a = null;
                    pDPCrossSellItemHandler$onIncrement$1.f59786d = 3;
                    arrayList3 = new ArrayList();
                    map4 = new HashMap();
                    if (map3 != null) {
                        map4.putAll(map3);
                    }
                    map4.put(q.a(CrossSellItemsEntity.class), WidgetVariant.VARIANT_PDP);
                    i3 = 0;
                    for (ListingCardEntity listingCardEntity : lVar5.i()) {
                        if (listingCardEntity instanceof e) {
                            ((e) listingCardEntity).a().r();
                        }
                        i4 = i3 + 1;
                        lVar4 = cVar.f59803d;
                        if (lVar4 != null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        aVarC = lVar4.c(i4, listingCardEntity, arrayList3, map4, BusinessLine.Instamart, new x(cVar, 21), cVar.f59811l);
                        if (aVarC != null) {
                            arrayList3.add(aVarC);
                        }
                        i3 = i4;
                    }
                    it = arrayList3.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a));
                    if (next instanceof in.swiggy.android.mvvm.base.a) {
                        aVar = (in.swiggy.android.mvvm.base.a) next;
                    } else {
                        aVar = null;
                    }
                    in.swiggy.android.instamart_widgets_kit.crossitems.a aVar2 = aVar instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a ? (in.swiggy.android.instamart_widgets_kit.crossitems.a) aVar : null;
                    if (aVar != null || aVar2 == null) {
                        objEmit = Unit.f87273a;
                    } else {
                        aVar2.d3();
                        aVar2.U0(false);
                        aVar2.P(false);
                        objEmit = cVar.f59807h.emit(new Pair(new Integer(0), aVar), pDPCrossSellItemHandler$onIncrement$1);
                        if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            objEmit = Unit.f87273a;
                        }
                    }
                }
                return Unit.f87273a;
            }
            if (i6 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        boolean z2 = iVar instanceof in.swiggy.android.imCart.operations.f;
        in.swiggy.android.imCart.operations.f fVar2 = z2 ? (in.swiggy.android.imCart.operations.f) iVar : null;
        String str2 = (fVar2 == null || (str = fVar2.f52421a) == null) ? "" : str;
        cVar.f59811l = map == null ? new HashMap() : map;
        cVar.f59806g = arrayList2;
        in.swiggy.android.imCart.operations.f fVar3 = z2 ? (in.swiggy.android.imCart.operations.f) iVar : null;
        String str3 = (fVar3 == null || (lVar3 = fVar3.b) == null || (variation3 = lVar3.f52274c) == null || (superCategory = variation3.getSuperCategory()) == null) ? "" : superCategory;
        in.swiggy.android.imCart.operations.f fVar4 = z2 ? (in.swiggy.android.imCart.operations.f) iVar : null;
        String str4 = (fVar4 == null || (lVar2 = fVar4.b) == null || (variation2 = lVar2.f52274c) == null || (category = variation2.getCategory()) == null) ? "" : category;
        in.swiggy.android.imCart.operations.f fVar5 = z2 ? (in.swiggy.android.imCart.operations.f) iVar : null;
        String str5 = (fVar5 == null || (lVar = fVar5.b) == null || (variation = lVar.f52274c) == null || (brandName = variation.getBrandName()) == null || StringsKt.T(brandName)) ? null : brandName;
        if (!str2.equals((iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null) ? null : item.getProductId())) {
            return Unit.f87273a;
        }
        y yVar = cVar.b;
        if (yVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        e0 cart = yVar.getCart();
        in.swiggy.android.imCart.data.i iVar2 = cart instanceof c0 ? ((c0) cart).f52017a : null;
        if (iVar2 == null || (list = iVar2.b) == null) {
            z = false;
        } else {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it2 = list2.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if (Intrinsics.e(((in.swiggy.android.imCart.data.l) it2.next()).f52273a, str2) && (i2 = i2 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            if (i2 == 1) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            if (c(arrayList)) {
                u1 u1Var = cVar.f59812m;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                j0 j0Var = cVar.f59809j;
                Integer num = new Integer(0);
                pDPCrossSellItemHandler$onIncrement$1.f59784a = null;
                pDPCrossSellItemHandler$onIncrement$1.f59786d = 1;
            }
            return Unit.f87273a;
        }
        if (!c(arrayList)) {
            k kVar = cVar.f59801a;
            if (kVar == null) {
                Intrinsics.l("crossIMCrossSellItemsRepository");
                throw null;
            }
            in.swiggy.koordinates.compass.core.b bVar = cVar.f59804e;
            if (bVar == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            double d2 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.f85061a;
            in.swiggy.koordinates.compass.core.b bVar2 = cVar.f59804e;
            if (bVar2 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            double d3 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a.b;
            in.swiggy.android.instamart.repository.k kVar2 = cVar.f59802c;
            if (kVar2 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVar2.f(storeType);
            if (strF == null) {
                y yVar2 = cVar.b;
                if (yVar2 == null) {
                    Intrinsics.l("cart");
                    throw null;
                }
                e0 cart2 = yVar2.getCart();
                strF = cart2 instanceof c0 ? in.swiggy.android.discovery.viewmodels.l.L(((c0) cart2).f52017a.f52260a).c(storeType) : null;
            }
            String str6 = strF;
            in.swiggy.android.instamart.repository.k kVar3 = cVar.f59802c;
            if (kVar3 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strF2 = kVar3.f(StoreType.SECONDARY);
            in.swiggy.android.instamart.repository.k kVar4 = cVar.f59802c;
            if (kVar4 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            n nVarS = kVar.s(str2, d2, d3, str6, strF2, kVar4.c(), "store-item-view-instamart", str3, str4, str5, null);
            pDPCrossSellItemHandler$onIncrement$1.f59784a = map2;
            pDPCrossSellItemHandler$onIncrement$1.f59786d = 2;
            Object objK = kotlinx.coroutines.flow.i.k(nVarS, pDPCrossSellItemHandler$onIncrement$1);
            if (objK != coroutineSingletons) {
                obj = objK;
                map3 = map2;
                fVar = (f) obj;
                if (fVar instanceof h) {
                    in.swiggy.android.tejas.feature.listing.l lVar6 = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c();
                    pDPCrossSellItemHandler$onIncrement$1.f59784a = null;
                    pDPCrossSellItemHandler$onIncrement$1.f59786d = 3;
                    arrayList3 = new ArrayList();
                    map4 = new HashMap();
                    if (map3 != null) {
                        map4.putAll(map3);
                    }
                    map4.put(q.a(CrossSellItemsEntity.class), WidgetVariant.VARIANT_PDP);
                    i3 = 0;
                    while (r1.hasNext()) {
                        if (listingCardEntity instanceof e) {
                            ((e) listingCardEntity).a().r();
                        }
                        i4 = i3 + 1;
                        lVar4 = cVar.f59803d;
                        if (lVar4 != null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        aVarC = lVar4.c(i4, listingCardEntity, arrayList3, map4, BusinessLine.Instamart, new x(cVar, 21), cVar.f59811l);
                        if (aVarC != null) {
                            arrayList3.add(aVarC);
                        }
                        i3 = i4;
                    }
                    it = arrayList3.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a));
                    if (next instanceof in.swiggy.android.mvvm.base.a) {
                        aVar = (in.swiggy.android.mvvm.base.a) next;
                    } else {
                        aVar = null;
                    }
                    if (aVar instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a) {
                    }
                    if (aVar != null) {
                        objEmit = Unit.f87273a;
                    } else {
                        objEmit = Unit.f87273a;
                    }
                }
            }
        }
        return Unit.f87273a;
        return coroutineSingletons;
    }

    public static boolean c(ArrayList arrayList) {
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9  */
    public final Object b(in.swiggy.android.imCart.operations.i iVar, ArrayList arrayList, HashMap map, ArrayList arrayList2, IMProductWithAnalytics iMProductWithAnalytics, HashMap map2, SuspendLambda suspendLambda) {
        String str;
        Object objEmit;
        boolean z;
        List list;
        int i2;
        InstamartProduct item;
        if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            this.f59812m = kotlinx.coroutines.n.w((d0) this.n.getF87262a(), null, null, new PDPCrossSellItemHandler$cartUpdated$2(this, iVar, arrayList, map, arrayList2, iMProductWithAnalytics, map2, null), 3);
            return Unit.f87273a;
        }
        boolean z2 = iVar instanceof in.swiggy.android.imCart.operations.e;
        j0 j0Var = this.f59809j;
        if (!z2) {
            u1 u1Var = this.f59812m;
            if (u1Var != null) {
                u1Var.e(null);
            }
            Object objEmit2 = j0Var.emit(new Integer(0), suspendLambda);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objEmit2 != coroutineSingletons) {
                objEmit2 = Unit.f87273a;
            }
            return objEmit2 == coroutineSingletons ? objEmit2 : Unit.f87273a;
        }
        in.swiggy.android.imCart.operations.e eVar = z2 ? (in.swiggy.android.imCart.operations.e) iVar : null;
        if (eVar == null || (str = eVar.f52417a) == null) {
            str = "";
        }
        if (str.equals((iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null) ? null : item.getProductId()) && c(arrayList)) {
            y yVar = this.b;
            if (yVar == null) {
                Intrinsics.l("cart");
                throw null;
            }
            e0 cart = yVar.getCart();
            in.swiggy.android.imCart.data.i iVar2 = cart instanceof c0 ? ((c0) cart).f52017a : null;
            if (iVar2 == null || (list = iVar2.b) == null) {
                z = false;
            } else {
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = list2.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.imCart.data.l) it.next()).f52273a, str) && (i2 = i2 + 1) < 0) {
                            a0.o();
                            throw null;
                        }
                    }
                }
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                u1 u1Var2 = this.f59812m;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                objEmit = j0Var.emit(new Integer(0), suspendLambda);
                if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objEmit = Unit.f87273a;
                }
            } else {
                objEmit = Unit.f87273a;
            }
        } else {
            objEmit = Unit.f87273a;
        }
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }
}
