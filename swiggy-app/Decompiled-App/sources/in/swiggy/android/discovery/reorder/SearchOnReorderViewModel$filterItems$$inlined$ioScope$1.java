package in.swiggy.android.discovery.reorder;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.reorder.SearchOnReorderViewModel$filterItems$$inlined$ioScope$1", f = "SearchOnReorderViewModel.kt", l = {180}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SearchOnReorderViewModel$filterItems$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42317a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f42318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f42319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f42320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Set f42321f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchOnReorderViewModel$filterItems$$inlined$ioScope$1(kotlin.coroutines.d dVar, u uVar) {
        super(2, dVar);
        this.f42318c = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchOnReorderViewModel$filterItems$$inlined$ioScope$1 searchOnReorderViewModel$filterItems$$inlined$ioScope$1 = new SearchOnReorderViewModel$filterItems$$inlined$ioScope$1(dVar, this.f42318c);
        searchOnReorderViewModel$filterItems$$inlined$ioScope$1.b = obj;
        return searchOnReorderViewModel$filterItems$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchOnReorderViewModel$filterItems$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f9 A[LOOP:0: B:37:0x00f3->B:39:0x00f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:45:0x012d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0134  */
    /* JADX WARN: Code duplicated, block: B:49:0x0145  */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x019d  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x015b A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ArrayList arrayList;
        Set setI0;
        String strA;
        String string;
        Object objD;
        Set set;
        Iterable iterable;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        Iterator it;
        boolean zE;
        boolean z;
        int i2;
        in.swiggy.android.itemcollection.quicks.analytics.a aVar;
        in.swiggy.android.analytics.gtm.c cVarV;
        int i3;
        in.swiggy.android.tejas.feature.discovery.c cVar;
        boolean z2;
        in.swiggy.android.viewmodelfactoryutils.l lVar;
        ArrayList arrayList4;
        in.swiggy.android.mvvm.base.a aVarB;
        in.swiggy.android.mxn.grid.viewmodels.itemcollection.f fVar;
        u uVar = this.f42318c;
        ObservableArrayList observableArrayList = uVar.s;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f42317a;
        if (i4 == 0) {
            kotlin.l.b(obj);
            arrayList = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : observableArrayList) {
                if (obj2 instanceof in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList(b0.q(arrayList5, 10));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                arrayList6.add(((in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) it2.next()).f59635a.getRestaurant().mId);
            }
            setI0 = CollectionsKt.I0(arrayList6);
            String str2 = (String) uVar.F.b;
            if (str2 == null || (strA = StringsKt.u0(str2).toString()) == null) {
                strA = "";
            }
            for (in.swiggy.android.searchcommons.emoji.a aVar2 : uVar.v) {
                aVar2.getClass();
                strA.getClass();
                strA = aVar2.a(strA, true);
            }
            string = StringsKt.u0(strA).toString();
            int length = string.length();
            p pVar = uVar.f42355d;
            if (length <= 1) {
                iterable = pVar.f42350e;
            } else {
                this.b = null;
                this.f42319d = arrayList;
                this.f42320e = string;
                this.f42321f = setI0;
                this.f42317a = 1;
                pVar.getClass();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new ReorderSearchRepository$getSearchResults$2(pVar, string, null), this);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                set = setI0;
            }
            arrayList2 = arrayList;
            str = string;
            Iterable iterable2 = iterable;
            arrayList3 = new ArrayList(b0.q(iterable2, 10));
            it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((in.swiggy.android.tejas.feature.discovery.c) it.next()).a().getRestaurant().mId);
            }
            zE = Intrinsics.e(CollectionsKt.I0(arrayList3), setI0);
            boolean z3 = !zE;
            z = false;
            i2 = 0;
            for (Object obj3 : iterable2) {
                i3 = i2 + 1;
                if (i2 >= 0) {
                    a0.p();
                    throw null;
                }
                cVar = (in.swiggy.android.tejas.feature.discovery.c) obj3;
                z2 = z;
                lVar = uVar.f42359h;
                if (lVar != null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                arrayList4 = arrayList2;
                aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, i2, cVar, arrayList4, null, null, null, null, 120);
                if (aVarB == null) {
                    if (aVarB instanceof in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) {
                        fVar = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) aVarB;
                        str.getClass();
                        fVar.x = str;
                        if (!zE) {
                            fVar.f59635a.setAreAllItemsVisible(z2);
                        }
                    }
                    arrayList4.add(aVarB);
                }
                z = z2;
                arrayList2 = arrayList4;
                i2 = i3;
            }
            ArrayList arrayList7 = arrayList2;
            in.swiggy.android.pagination.d.e(uVar.y, true, null, uVar.f42357f.o(-1, "#F0F0F5"), new Integer(in.swiggy.android.pagination.e.transparent_ic_listing_footer), arrayList7, false, 0, 0, 0, 482);
            if (observableArrayList.isEmpty() && str.length() > 1) {
                aVar = uVar.p;
                if (aVar != null) {
                    Intrinsics.l("quicksAnalyticsHandler");
                    throw null;
                }
                cVarV = aVar.a().v(9999, aVar.f55332a, "impression-null-search", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str)));
                if (cVarV != null) {
                    aVar.a().a(cVarV);
                }
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1(null, uVar, arrayList7, str, z3), 2);
            return Unit.f87273a;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        set = this.f42321f;
        String str3 = this.f42320e;
        ArrayList arrayList8 = this.f42319d;
        kotlin.l.b(obj);
        string = str3;
        arrayList = arrayList8;
        objD = obj;
        iterable = (List) objD;
        setI0 = set;
        arrayList2 = arrayList;
        str = string;
        Iterable iterable3 = iterable;
        arrayList3 = new ArrayList(b0.q(iterable3, 10));
        it = iterable3.iterator();
        while (it.hasNext()) {
            arrayList3.add(((in.swiggy.android.tejas.feature.discovery.c) it.next()).a().getRestaurant().mId);
        }
        zE = Intrinsics.e(CollectionsKt.I0(arrayList3), setI0);
        boolean z4 = !zE;
        z = false;
        i2 = 0;
        while (r0.hasNext()) {
            i3 = i2 + 1;
            if (i2 >= 0) {
                a0.p();
                throw null;
            }
            cVar = (in.swiggy.android.tejas.feature.discovery.c) obj3;
            z2 = z;
            lVar = uVar.f42359h;
            if (lVar != null) {
                Intrinsics.l("viewModelFactory");
                throw null;
            }
            arrayList4 = arrayList2;
            aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, i2, cVar, arrayList4, null, null, null, null, 120);
            if (aVarB == null) {
                if (aVarB instanceof in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) {
                    fVar = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) aVarB;
                    str.getClass();
                    fVar.x = str;
                    if (!zE) {
                        fVar.f59635a.setAreAllItemsVisible(z2);
                    }
                }
                arrayList4.add(aVarB);
            }
            z = z2;
            arrayList2 = arrayList4;
            i2 = i3;
        }
        ArrayList arrayList9 = arrayList2;
        in.swiggy.android.pagination.d.e(uVar.y, true, null, uVar.f42357f.o(-1, "#F0F0F5"), new Integer(in.swiggy.android.pagination.e.transparent_ic_listing_footer), arrayList9, false, 0, 0, 0, 482);
        if (observableArrayList.isEmpty()) {
            aVar = uVar.p;
            if (aVar != null) {
                Intrinsics.l("quicksAnalyticsHandler");
                throw null;
            }
            cVarV = aVar.a().v(9999, aVar.f55332a, "impression-null-search", "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, "Food"), new Pair("query", str)));
            if (cVarV != null) {
                aVar.a().a(cVarV);
            }
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1(null, uVar, arrayList9, str, z4), 2);
        return Unit.f87273a;
    }
}
