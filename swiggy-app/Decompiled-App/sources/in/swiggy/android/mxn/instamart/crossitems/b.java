package in.swiggy.android.mxn.instamart.crossitems;

import androidx.camera.core.imagecapture.k;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.o;
import in.swiggy.android.imCart.operations.e;
import in.swiggy.android.imCart.operations.f;
import in.swiggy.android.imCart.p;
import in.swiggy.android.imCart.q;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.grid.nativemxn.i;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.viewmodelfactoryutils.l;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.q1;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f59789a;
    public y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.k f59790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f59791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f59792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f59793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a f59794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f59795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f59796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mvvm.base.a f59797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets_kit.crossitems.b f59798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f59799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f59800m;
    public final j0 n;
    public WidgetVariant o;
    public HashMap p;
    public String q;
    public u1 r;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c s;
    public String t;
    public final Lazy u;

    public b() {
        in.swiggy.android.instamart_widgets_kit.crossitems.b bVar = new in.swiggy.android.instamart_widgets_kit.crossitems.b();
        this.f59798k = bVar;
        this.f59800m = bVar.f55023c;
        this.n = bVar.f55025e;
        this.o = WidgetVariant.VARIANT_INSTAMART_SEARCH;
        this.p = new HashMap();
        this.q = "";
        this.u = LazyKt.lazy(new i(6));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    public final Object a(in.swiggy.android.imCart.operations.i iVar, ArrayList arrayList, HashMap map, ArrayList arrayList2, boolean z, String str, SuspendLambda suspendLambda) {
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2;
        String str2;
        String str3;
        Variation variation;
        String str4;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVarX0;
        Variation variation2;
        Object next;
        f fVar = iVar instanceof f ? (f) iVar : null;
        if (fVar != null) {
            in.swiggy.android.imCart.data.l lVar = fVar.b;
            if (lVar == null || (variation2 = lVar.f52274c) == null || !variation2.isSwitchItem()) {
                cVarX0 = null;
            } else {
                kotlin.sequences.f fVar2 = new kotlin.sequences.f(s.f(s.i(s.f(CollectionsKt.L(arrayList), a.b), new in.swiggy.android.mxn.feature.reels.analytics.a(8)), a.f59787c));
                do {
                    if (!fVar2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = fVar2.next();
                } while (!Intrinsics.e(((in.swiggy.android.widget.instamart.item.kit.interfaces.a) next).h(), fVar.f52426g));
                in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar = (in.swiggy.android.widget.instamart.item.kit.interfaces.a) next;
                if (aVar != null) {
                    cVarX0 = aVar.x0();
                } else {
                    cVarX0 = null;
                }
            }
            cVar = cVarX0;
        } else {
            cVar = null;
        }
        boolean z2 = (fVar == null || (str4 = fVar.f52426g) == null || !str4.equals(this.f59796i)) ? false : true;
        in.swiggy.android.mvvm.base.a aVar2 = this.f59797j;
        in.swiggy.android.instamart_widgets_kit.crossitems.a aVar3 = aVar2 instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a ? (in.swiggy.android.instamart_widgets_kit.crossitems.a) aVar2 : null;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVarK = aVar3 != null ? aVar3.K() : null;
        if (fVar != null) {
            String str5 = fVar.f52426g;
            in.swiggy.android.imCart.data.l lVar2 = fVar.b;
            boolean z3 = (lVar2 == null || (variation = lVar2.f52274c) == null || !variation.isSwitchItem()) ? false : true;
            boolean z4 = fVar.f52424e;
            if (!z3 || !z4 || z || !Intrinsics.e(str5, this.t) || cVar == null || cVar != this.s || !cVar.c()) {
                cVar2 = this.s;
                if (cVar2 != null) {
                    cVar2.a();
                }
                this.s = null;
                this.t = null;
            }
        } else {
            cVar2 = this.s;
            if (cVar2 != null) {
                cVar2.a();
            }
            this.s = null;
            this.t = null;
        }
        if (fVar != null) {
            boolean z5 = fVar.f52424e;
            if (z) {
                if (cVar != null) {
                    cVar.a();
                }
                return Unit.f87273a;
            }
            u1 u1Var = this.r;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.r = null;
            if (!z5 || cVar == null || (z2 && !(cVarK == cVar && cVar.c()))) {
                if (!z5 && cVar != null) {
                    cVar.a();
                }
                this.s = null;
                this.t = null;
            } else {
                cVar.d();
                this.s = cVar;
                this.t = fVar.f52426g;
            }
            this.r = n.w((d0) this.u.getF87262a(), null, null, new CrossSellItemHandler$cartUpdated$2(this, iVar, arrayList, map, arrayList2, str, cVar, null), 3);
            return Unit.f87273a;
        }
        boolean z6 = iVar instanceof e;
        if (!z6) {
            u1 u1Var2 = this.r;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.f59796i = null;
            Object objA = this.f59798k.a(suspendLambda);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objA != coroutineSingletons) {
                objA = Unit.f87273a;
            }
            return objA == coroutineSingletons ? objA : Unit.f87273a;
        }
        e eVar = z6 ? (e) iVar : null;
        String str6 = "";
        if (eVar == null || (str2 = eVar.f52420e) == null) {
            str2 = "";
        }
        e eVar2 = z6 ? (e) iVar : null;
        if (eVar2 != null && (str3 = eVar2.f52417a) != null) {
            str6 = str3;
        }
        Object objF = f(str2, str6, false, suspendLambda);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objF != coroutineSingletons2) {
            objF = Unit.f87273a;
        }
        return objF == coroutineSingletons2 ? objF : Unit.f87273a;
    }

    public final String b() {
        y yVar = this.b;
        if (yVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        e0 cart = yVar.getCart();
        if (cart instanceof c0) {
            return in.swiggy.android.discovery.viewmodels.l.L(((c0) cart).f52017a.f52260a).c(StoreType.PRIMARY);
        }
        return null;
    }

    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a c() {
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = this.f59794g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartDependenciesProvider");
        throw null;
    }

    public final Object d(q qVar, ArrayList arrayList, HashMap map, ArrayList arrayList2, boolean z, String str, SuspendLambda suspendLambda) {
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.s;
        if (cVar != null) {
            cVar.a();
        }
        this.s = null;
        this.t = null;
        if (!(qVar instanceof p)) {
            if (!(qVar instanceof o)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            o oVar = (o) qVar;
            String str2 = oVar.f52408a;
            if (str2 == null || str2.length() == 0) {
                return Unit.f87273a;
            }
            Object objF = f(str2, oVar.b, true, suspendLambda);
            return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
        }
        if (z) {
            return Unit.f87273a;
        }
        String str3 = ((p) qVar).b;
        if (str3 == null || str3.length() == 0) {
            return Unit.f87273a;
        }
        u1 u1Var = this.r;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.r = null;
        this.r = n.w((d0) this.u.getF87262a(), null, null, new CrossSellItemHandler$handleCrossSellOps$2(this, str3, qVar, arrayList, map, arrayList2, str, null), 3);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(in.swiggy.android.tejas.feature.listing.l lVar, String str, int i2, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar, ContinuationImpl continuationImpl) {
        CrossSellItemHandler$handleSuccessResponse$1 crossSellItemHandler$handleSuccessResponse$1;
        Object next;
        if (continuationImpl instanceof CrossSellItemHandler$handleSuccessResponse$1) {
            crossSellItemHandler$handleSuccessResponse$1 = (CrossSellItemHandler$handleSuccessResponse$1) continuationImpl;
            int i3 = crossSellItemHandler$handleSuccessResponse$1.f59767c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                crossSellItemHandler$handleSuccessResponse$1.f59767c = i3 - Integer.MIN_VALUE;
            } else {
                crossSellItemHandler$handleSuccessResponse$1 = new CrossSellItemHandler$handleSuccessResponse$1(this, continuationImpl);
            }
        } else {
            crossSellItemHandler$handleSuccessResponse$1 = new CrossSellItemHandler$handleSuccessResponse$1(this, continuationImpl);
        }
        Object obj = crossSellItemHandler$handleSuccessResponse$1.f59766a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = crossSellItemHandler$handleSuccessResponse$1.f59767c;
        if (i4 == 0) {
            kotlin.l.b(obj);
            this.f59796i = str;
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            map.put(kotlin.jvm.internal.q.a(CrossSellItemsEntity.class), this.o);
            int i5 = 0;
            for (ListingCardEntity listingCardEntity : lVar.i()) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e) {
                    ((in.swiggy.android.tejas.feature.home.model.stackedwidget.e) listingCardEntity).a().r();
                }
                int i6 = i5 + 1;
                l lVar2 = this.f59791d;
                if (lVar2 == null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarC = lVar2.c(i6, listingCardEntity, arrayList, map, BusinessLine.Instamart, new x(this, 20), this.p);
                if (aVarC != null) {
                    arrayList.add(aVarC);
                }
                i5 = i6;
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a));
            in.swiggy.android.mvvm.base.a aVar = next instanceof in.swiggy.android.mvvm.base.a ? (in.swiggy.android.mvvm.base.a) next : null;
            in.swiggy.android.instamart_widgets_kit.crossitems.a aVar2 = aVar instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a ? (in.swiggy.android.instamart_widgets_kit.crossitems.a) aVar : null;
            if (aVar == null || aVar2 == null) {
                return Boolean.FALSE;
            }
            aVar2.d3();
            aVar2.U0(z);
            aVar2.P(z2);
            aVar2.b2(z3);
            aVar2.q3(cVar);
            this.f59797j = aVar;
            crossSellItemHandler$handleSuccessResponse$1.f59767c = 1;
            if (this.f59798k.b(i2 + 1, aVar, crossSellItemHandler$handleSuccessResponse$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Boolean.TRUE;
    }

    public final Object f(String str, String str2, boolean z, SuspendLambda suspendLambda) {
        List list;
        int i2;
        if (Intrinsics.e(str, this.f59796i)) {
            y yVar = this.b;
            if (yVar == null) {
                Intrinsics.l("cart");
                throw null;
            }
            e0 cart = yVar.getCart();
            in.swiggy.android.imCart.data.i iVar = cart instanceof c0 ? ((c0) cart).f52017a : null;
            boolean z2 = false;
            if (iVar != null && (list = iVar.b) != null) {
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = list2.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.imCart.data.l) it.next()).f52273a, str2) && (i2 = i2 + 1) < 0) {
                            a0.o();
                            throw null;
                        }
                    }
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z2 || z) {
                u1 u1Var = this.r;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.f59796i = null;
                Object objA = this.f59798k.a(suspendLambda);
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:273:0x040c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object g(String str, String str2, Boolean bool, String str3, String str4, ArrayList arrayList, HashMap map, ArrayList arrayList2, boolean z, String str5, String str6, boolean z2, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar, ContinuationImpl continuationImpl) throws Exception {
        CrossSellItemHandler$showCrossSell$1 crossSellItemHandler$showCrossSell$1;
        int i2;
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList3;
        boolean z3;
        boolean z4;
        Object objK;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2;
        boolean z5;
        List list;
        int i3;
        int i4;
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList4;
        ArrayList arrayList5;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3;
        String str7 = str;
        boolean z6 = z;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar4 = cVar;
        if (continuationImpl instanceof CrossSellItemHandler$showCrossSell$1) {
            crossSellItemHandler$showCrossSell$1 = (CrossSellItemHandler$showCrossSell$1) continuationImpl;
            int i5 = crossSellItemHandler$showCrossSell$1.f59776j;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                crossSellItemHandler$showCrossSell$1.f59776j = i5 - Integer.MIN_VALUE;
            } else {
                crossSellItemHandler$showCrossSell$1 = new CrossSellItemHandler$showCrossSell$1(this, continuationImpl);
            }
        } else {
            crossSellItemHandler$showCrossSell$1 = new CrossSellItemHandler$showCrossSell$1(this, continuationImpl);
        }
        Object objE = crossSellItemHandler$showCrossSell$1.f59774h;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = crossSellItemHandler$showCrossSell$1.f59776j;
        try {
            if (i6 != 0) {
                if (i6 == 1) {
                    boolean z7 = crossSellItemHandler$showCrossSell$1.f59772f;
                    boolean z8 = crossSellItemHandler$showCrossSell$1.f59771e;
                    int i7 = crossSellItemHandler$showCrossSell$1.f59773g;
                    z5 = crossSellItemHandler$showCrossSell$1.f59770d;
                    boolean z9 = crossSellItemHandler$showCrossSell$1.f59769c;
                    cVar2 = crossSellItemHandler$showCrossSell$1.b;
                    String str8 = crossSellItemHandler$showCrossSell$1.f59768a;
                    try {
                        kotlin.l.b(objE);
                        i2 = i7;
                        z6 = z9;
                        objK = objE;
                        z3 = z8;
                        z4 = z7;
                        str7 = str8;
                    } catch (Exception e2) {
                        e = e2;
                        cVar4 = cVar2;
                        if (cVar4 != null) {
                            cVar4.a();
                        }
                        throw e;
                    }
                } else {
                    if (i6 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cVar3 = crossSellItemHandler$showCrossSell$1.b;
                    kotlin.l.b(objE);
                }
                if (!((Boolean) objE).booleanValue() && cVar3 != null) {
                    cVar3.a();
                }
                return Unit.f87273a;
            }
            kotlin.l.b(objE);
            this.p = map == null ? new HashMap() : map;
            this.f59799l = arrayList2;
            str7.getClass();
            arrayList.getClass();
            c();
            Iterator it = arrayList.iterator();
            boolean z10 = false;
            int i8 = 0;
            loop0: while (true) {
                if (!it.hasNext()) {
                    i8 = -1;
                    break;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if ((aVar instanceof u) && ((arrayList5 = ((u) aVar).I) == null || !arrayList5.isEmpty())) {
                    Iterator it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof q1) {
                            break loop0;
                        }
                    }
                }
                i8++;
            }
            if (i8 != -1) {
                try {
                    c();
                    Iterator it3 = arrayList.iterator();
                    i4 = 0;
                    loop2: while (true) {
                        if (!it3.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it3.next();
                        if ((aVar2 instanceof u) && ((arrayList4 = ((u) aVar2).I) == null || !arrayList4.isEmpty())) {
                            for (in.swiggy.android.mvvm.base.a aVar3 : arrayList4) {
                                if (aVar3 instanceof q1) {
                                    in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar4 = aVar3 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar3 : null;
                                    if (Intrinsics.e(aVar4 != null ? aVar4.h() : null, str7)) {
                                        break loop2;
                                    }
                                }
                            }
                        }
                        i4++;
                    }
                    List listSubList = arrayList.subList(0, i4);
                    listSubList.getClass();
                    List list2 = listSubList;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a) {
                                i4--;
                                break;
                            }
                        }
                    }
                } catch (Exception unused) {
                    i4 = -1;
                }
                i2 = i4;
            } else {
                try {
                    c();
                    Iterator it5 = arrayList.iterator();
                    i2 = 0;
                    loop8: while (true) {
                        if (!it5.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) it5.next();
                        if ((aVar5 instanceof u) && ((arrayList3 = ((u) aVar5).I) == null || !arrayList3.isEmpty())) {
                            for (in.swiggy.android.mvvm.base.a aVar6 : arrayList3) {
                                if (aVar6 instanceof h1) {
                                    in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar7 = aVar6 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar6 : null;
                                    if (Intrinsics.e(aVar7 != null ? aVar7.h() : null, str7)) {
                                        break loop8;
                                    }
                                }
                            }
                        }
                        i2++;
                    }
                    List listSubList2 = arrayList.subList(0, i2);
                    listSubList2.getClass();
                    List list3 = listSubList2;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it6 = list3.iterator();
                        while (it6.hasNext()) {
                            if (((in.swiggy.android.mvvm.base.a) it6.next()) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a) {
                                i2--;
                                break;
                            }
                        }
                    }
                } catch (Exception unused2) {
                    i2 = -1;
                }
            }
            if (i2 == -1 || !Intrinsics.e(bool, Boolean.TRUE)) {
                if (cVar4 != null) {
                    cVar4.a();
                }
                return Unit.f87273a;
            }
            c();
            Iterator it7 = arrayList.iterator();
            int i9 = 0;
            while (true) {
                if (!it7.hasNext()) {
                    i9 = -1;
                    break;
                }
                in.swiggy.android.mvvm.base.a aVar8 = (in.swiggy.android.mvvm.base.a) it7.next();
                if ((aVar8 instanceof u) && ((((in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(((u) aVar8).I)) instanceof h1) || (((in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(((u) aVar8).I)) instanceof q1))) {
                    Object objFirstOrNull = CollectionsKt.firstOrNull(((u) aVar8).I);
                    in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar9 = objFirstOrNull instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) objFirstOrNull : null;
                    if (Intrinsics.e(aVar9 != null ? aVar9.h() : null, str7)) {
                        break;
                    }
                }
                i9++;
            }
            z3 = i9 != -1;
            c();
            Iterator it8 = arrayList.iterator();
            int i10 = 0;
            while (true) {
                if (!it8.hasNext()) {
                    i10 = -1;
                    break;
                }
                in.swiggy.android.mvvm.base.a aVar10 = (in.swiggy.android.mvvm.base.a) it8.next();
                if ((aVar10 instanceof u) && ((((in.swiggy.android.mvvm.base.a) CollectionsKt.W(1, ((u) aVar10).I)) instanceof h1) || (((in.swiggy.android.mvvm.base.a) CollectionsKt.W(1, ((u) aVar10).I)) instanceof q1))) {
                    Object objW = CollectionsKt.W(1, ((u) aVar10).I);
                    in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar11 = objW instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) objW : null;
                    if (Intrinsics.e(aVar11 != null ? aVar11.h() : null, str7)) {
                        break;
                    }
                }
                i10++;
            }
            z4 = i10 != -1;
            if (str7.equals(this.f59796i)) {
                return Unit.f87273a;
            }
            y yVar = this.b;
            if (yVar == null) {
                Intrinsics.l("cart");
                throw null;
            }
            e0 cart = yVar.getCart();
            in.swiggy.android.imCart.data.i iVar = cart instanceof c0 ? ((c0) cart).f52017a : null;
            if (iVar != null && (list = iVar.b) != null) {
                List list4 = list;
                if ((list4 instanceof Collection) && list4.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it9 = list4.iterator();
                    i3 = 0;
                    while (it9.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.imCart.data.l) it9.next()).f52273a, str2) && (i3 = i3 + 1) < 0) {
                            a0.o();
                            throw null;
                        }
                    }
                }
                if (i3 == 1) {
                    z10 = true;
                }
            }
            if (z10 || z6) {
                try {
                    k kVar = this.f59789a;
                    if (kVar == null) {
                        Intrinsics.l("crossIMCrossSellItemsRepository");
                        throw null;
                    }
                    in.swiggy.koordinates.compass.core.b bVar = this.f59792e;
                    if (bVar == null) {
                        Intrinsics.l("locationContext");
                        throw null;
                    }
                    double d2 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.f85061a;
                    in.swiggy.koordinates.compass.core.b bVar2 = this.f59792e;
                    if (bVar2 == null) {
                        Intrinsics.l("locationContext");
                        throw null;
                    }
                    double d3 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a.b;
                    in.swiggy.android.instamart.repository.k kVar2 = this.f59790c;
                    if (kVar2 == null) {
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    }
                    String strF = kVar2.f(StoreType.PRIMARY);
                    if (strF == null) {
                        strF = b();
                    }
                    String str9 = strF;
                    in.swiggy.android.instamart.repository.k kVar3 = this.f59790c;
                    if (kVar3 == null) {
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    }
                    String strF2 = kVar3.f(StoreType.SECONDARY);
                    in.swiggy.android.instamart.repository.k kVar4 = this.f59790c;
                    if (kVar4 == null) {
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    }
                    String strC = kVar4.c();
                    String str10 = this.f59795h;
                    if (str10 == null) {
                        Intrinsics.l("screenName");
                        throw null;
                    }
                    kotlinx.coroutines.flow.n nVarS = kVar.s(str2, d2, d3, str9, strF2, strC, str10, str3, str4, str5, str6);
                    crossSellItemHandler$showCrossSell$1.f59768a = str7;
                    crossSellItemHandler$showCrossSell$1.b = cVar4;
                    crossSellItemHandler$showCrossSell$1.f59769c = z6;
                    crossSellItemHandler$showCrossSell$1.f59770d = z2;
                    crossSellItemHandler$showCrossSell$1.f59773g = i2;
                    crossSellItemHandler$showCrossSell$1.f59771e = z3;
                    crossSellItemHandler$showCrossSell$1.f59772f = z4;
                    crossSellItemHandler$showCrossSell$1.f59776j = 1;
                    objK = kotlinx.coroutines.flow.i.k(nVarS, crossSellItemHandler$showCrossSell$1);
                    if (objK != obj) {
                        cVar2 = cVar4;
                        z5 = z2;
                    }
                    return obj;
                } catch (Exception e3) {
                    e = e3;
                    if (cVar4 != null) {
                        cVar4.a();
                    }
                    throw e;
                }
            }
            if (cVar4 != null) {
                cVar4.a();
            }
            return Unit.f87273a;
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
            if (fVar instanceof h) {
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c();
                crossSellItemHandler$showCrossSell$1.f59768a = null;
                crossSellItemHandler$showCrossSell$1.b = cVar2;
                crossSellItemHandler$showCrossSell$1.f59769c = z6;
                crossSellItemHandler$showCrossSell$1.f59770d = z5;
                crossSellItemHandler$showCrossSell$1.f59773g = i2;
                crossSellItemHandler$showCrossSell$1.f59771e = z3;
                crossSellItemHandler$showCrossSell$1.f59772f = z4;
                crossSellItemHandler$showCrossSell$1.f59776j = 2;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar5 = cVar2;
                objE = e(lVar, str7, i2, z3, z4, z5, cVar5, crossSellItemHandler$showCrossSell$1);
                if (objE != obj) {
                    cVar3 = cVar5;
                    if (!((Boolean) objE).booleanValue()) {
                        cVar3.a();
                    }
                }
                return obj;
            }
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar6 = cVar2;
            if (cVar6 != null) {
                cVar6.a();
            }
            return Unit.f87273a;
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}
