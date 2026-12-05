package in.swiggy.android.widget.list.paging;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.compose.screen.host.t5;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetPager$handleSuccessResponse$newItems$1", f = "WidgetPager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/widget/compose/kit/h0;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class WidgetPager$handleSuccessResponse$newItems$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.widget.compose.kit.h0>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f74631a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f74632c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetPager$handleSuccessResponse$newItems$1(c0 c0Var, s sVar, u uVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f74631a = c0Var;
        this.b = sVar;
        this.f74632c = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WidgetPager$handleSuccessResponse$newItems$1(this.f74631a, this.b, this.f74632c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WidgetPager$handleSuccessResponse$newItems$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i iVar;
        String str;
        int i2;
        Iterator it;
        boolean z;
        List listK;
        androidx.camera.view.c cVar;
        int iB;
        Collection collectionC;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        c0 c0Var = this.f74631a;
        androidx.camera.view.c cVar2 = c0Var.f74652i;
        LinkedHashSet linkedHashSet = c0Var.f74654k;
        i0 i0Var = c0Var.f74648e;
        ArrayList arrayList = new ArrayList();
        s sVar = this.b;
        boolean z2 = false;
        boolean z3 = sVar.f74701a == WidgetLoadType.Refresh;
        if (z3) {
            c0Var.o = 0;
        }
        int size = z3 ? c0Var.t.size() : c0Var.f74653j.f74668d.size() + c0Var.o;
        Iterator it2 = this.f74632c.f74705a.iterator();
        int i4 = 0;
        int i5 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i6 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) next;
            String strM1 = i0Var.M1(listingCardEntity);
            if (strM1 == null || !linkedHashSet.contains(strM1)) {
                int i7 = size + i4 + i5;
                WidgetListLoadSource widgetListLoadSource = sVar.b;
                a0 a0Var = sVar.f74702c;
                i iVar2 = new i(widgetListLoadSource, i7, a0Var != null ? a0Var.f74639a : null, c0Var.n);
                Iterator it3 = c0Var.b.iterator();
                if (it3.hasNext()) {
                    it3.next().getClass();
                    defpackage.e.c();
                    return null;
                }
                i0Var.e3(listingCardEntity, iVar2);
                if (i0Var.q1(listingCardEntity, iVar2)) {
                    in.swiggy.android.widget.compose.kit.h hVarF1 = i0Var.F1(listingCardEntity, iVar2);
                    int i8 = hVarF1.f69877a;
                    int i9 = c0Var.f74649f;
                    in.swiggy.android.widget.compose.kit.h hVarA = in.swiggy.android.widget.compose.kit.h.a(hVarF1, i8 + i9, hVarF1.b + i9, null, false, null, null, null, null, null, null, null, null, 33554428);
                    Function2 function2 = c0Var.f74651h;
                    if (function2 == null || (listK = kotlin.collections.a0.k(function2.invoke(listingCardEntity, Integer.valueOf(hVarA.f69877a)))) == null) {
                        iVar = iVar2;
                        str = strM1;
                        i2 = 1;
                        WidgetPager$mapEntities$1$itemSlots$2 widgetPager$mapEntities$1$itemSlots$2 = new WidgetPager$mapEntities$1$itemSlots$2(0, c0Var, c0.class, "nextHostSlotId", "nextHostSlotId()Ljava/lang/String;", 0);
                        cVar2.getClass();
                        String str2 = (String) widgetPager$mapEntities$1$itemSlots$2.invoke();
                        List listE = cVar2.e(listingCardEntity, in.swiggy.android.widget.compose.kit.h.a(hVarA, 0, 0, null, cVar2.f1976a, p0.k((Map) cVar2.b, hVarA.f69880e), null, str2, (in.swiggy.android.widget.compose.kit.j0) ((Function1) cVar2.f1977c).invoke(str2), null, (BusinessLine) cVar2.f1978d, null, (ThemeCategories) cVar2.f1979e, 33290855));
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listE, 10));
                        int i10 = 0;
                        for (Object obj2 : listE) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            Iterator it4 = it2;
                            ArrayList arrayList3 = arrayList2;
                            androidx.camera.view.c cVar3 = cVar2;
                            arrayList3.add(androidx.camera.view.c.c(cVar3, (in.swiggy.android.widget.compose.kit.h0) obj2, i10 == 0 ? str2 : (String) widgetPager$mapEntities$1$itemSlots$2.invoke(), false, null, 4));
                            listingCardEntity = listingCardEntity;
                            cVar2 = cVar3;
                            i10 = i11;
                            arrayList2 = arrayList3;
                            it2 = it4;
                        }
                        it = it2;
                        z = false;
                        listK = arrayList2;
                    } else {
                        it = it2;
                        str = strM1;
                        iVar = iVar2;
                        z = z2;
                        i2 = 1;
                    }
                    cVar = cVar2;
                    ListingCardEntity listingCardEntity2 = listingCardEntity;
                    if (listK.isEmpty()) {
                        i0Var.J(listingCardEntity2, iVar);
                    } else {
                        i iVar3 = iVar;
                        for (t5 t5Var : c0Var.f74646c) {
                            ListingCardEntity listingCardEntity3 = c0Var.n;
                            t5Var.getClass();
                            if (t5Var.f35605a.f35038h) {
                                if ((listingCardEntity2 instanceof RIGEntity) && listingCardEntity3 != null && !(listingCardEntity3 instanceof RIGEntity)) {
                                    i3 = 16;
                                } else if (!(listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.collection.model.f) || listingCardEntity3 == null || (listingCardEntity3 instanceof GridEntity)) {
                                    collectionC = EmptyList.f87280a;
                                } else {
                                    i3 = 8;
                                }
                                collectionC = kotlin.collections.z.c(new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.b(androidx.camera.camera2.internal.l.i(iVar3.b, "landing_collection_divider_"), i3))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534));
                            } else {
                                collectionC = EmptyList.f87280a;
                            }
                            arrayList.addAll(collectionC);
                        }
                        arrayList.addAll(listK);
                        c0Var.n = listingCardEntity2;
                        if (str != null) {
                            linkedHashSet.add(str);
                        }
                        cVar.getClass();
                        List list = (List) ((Map) ((Lazy) cVar.f1980f).getF87262a()).get(kotlin.jvm.internal.q.a(listingCardEntity2.getClass()));
                        if (list != null) {
                            Iterator it5 = list.iterator();
                            if (!it5.hasNext()) {
                                retrofit2.b.a();
                                return null;
                            }
                            iB = ((in.swiggy.android.widget.compose.kit.f) it5.next()).b(listingCardEntity2);
                            while (it5.hasNext()) {
                                int iB2 = ((in.swiggy.android.widget.compose.kit.f) it5.next()).b(listingCardEntity2);
                                if (iB < iB2) {
                                    iB = iB2;
                                }
                            }
                        } else {
                            iB = i2;
                        }
                        i5 = (iB - 1) + i5;
                        Iterator it6 = listK.iterator();
                        while (it6.hasNext()) {
                            i0Var.N1(listingCardEntity2, iVar3, (in.swiggy.android.widget.compose.kit.h0) it6.next());
                        }
                    }
                } else {
                    it = it2;
                    cVar = cVar2;
                    z = z2;
                }
            } else {
                it = it2;
                cVar = cVar2;
                z = z2;
            }
            it2 = it;
            cVar2 = cVar;
            i4 = i6;
            z2 = z;
        }
        c0Var.o += i5;
        return arrayList;
    }
}
