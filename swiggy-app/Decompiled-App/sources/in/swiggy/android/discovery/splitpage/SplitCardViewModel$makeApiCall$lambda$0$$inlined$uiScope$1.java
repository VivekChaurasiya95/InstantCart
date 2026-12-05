package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.k1;
import in.swiggy.android.discovery.usecases.y1;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.splitpage.SplitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1", f = "SplitCardViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SplitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42502a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f42503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f42504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.splitcard.model.f f42505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42506f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, s sVar, in.swiggy.android.tejas.f fVar, int i2, in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar2, ApiSource apiSource) {
        super(2, dVar);
        this.b = sVar;
        this.f42503c = fVar;
        this.f42504d = i2;
        this.f42505e = fVar2;
        this.f42506f = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SplitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 splitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1 = new SplitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f42503c, this.f42504d, this.f42505e, this.f42506f);
        splitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1.f42502a = obj;
        return splitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.tejas.feature.listing.splitcard.model.e eVarA;
        Object obj2;
        Object obj3;
        in.swiggy.android.discovery.interfaces.f fVar;
        Object next;
        y1 y1Var;
        ObservableField observableField;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        s sVar = this.b;
        ObservableInt observableInt = sVar.T1;
        sVar.j2 = false;
        sVar.e1.f(false);
        in.swiggy.android.tejas.f fVar2 = this.f42503c;
        boolean z = fVar2 instanceof in.swiggy.android.tejas.h;
        ApiSource apiSource = this.f42506f;
        int i2 = this.f42504d;
        if (z) {
            sVar.P.f(false);
            if (sVar.a4().f62804e) {
                in.swiggy.android.repositories.listing.d dVarA4 = sVar.a4();
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar2).c();
                lVar.getClass();
                dVarA4.f62803d = lVar;
                sVar.a4().f62801a.onNext(in.swiggy.android.repositories.listing.b.f62800a);
            }
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar2;
            String str = sVar.D2;
            ObservableBoolean observableBoolean = sVar.x2;
            ObservableField observableField2 = sVar.h2;
            HashMap map = sVar.Z1;
            ObservableInt observableInt2 = sVar.y2;
            ObservableArrayList observableArrayList = sVar.y1;
            in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar3 = this.f42505e;
            fVar3.getClass();
            apiSource.getClass();
            in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB = fVar3.b();
            in.swiggy.android.tejas.feature.home.model.m mVarG = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
            Throwable th = null;
            gVarB.o(mVarG != null ? mVarG.a() : null);
            fVar3.a().addAll(((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i());
            in.swiggy.android.tejas.feature.home.model.m mVarG2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
            int i3 = 1;
            if (mVarG2 != null) {
                sVar.C1.d(mVarG2, ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i(), true);
            }
            ArrayList arrayList = new ArrayList();
            if (apiSource == ApiSource.Filters) {
                ArrayList arrayList2 = (ArrayList) map.get(Integer.valueOf(i2));
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                observableArrayList.clear();
            }
            List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
            listI.getClass();
            HashMap map2 = sVar.f42595i;
            String str2 = map2 != null ? (String) map2.get("page_type") : null;
            if (Intrinsics.e(str2, "contextual_discovery") || Intrinsics.e(str2, "contextual_discovery_half_card")) {
                Object objU = CollectionsKt.U(listI);
                in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar = objU instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.b ? (in.swiggy.android.tejas.feature.listing.splitcard.model.b) objU : null;
                if (bVar == null || (eVarA = bVar.a()) == null) {
                    sVar.d4(new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.q(sVar.Y3().getString(in.swiggy.android.viewmodelfactoryutils.k.instamart_something_went_wrong), null, null, null, null, 30), null, null, 30), i2, apiSource);
                    listI = EmptyList.f87280a;
                } else {
                    in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar4 = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) CollectionsKt.W(i2, eVarA.a());
                    listI = fVar4 != null ? fVar4.a() : null;
                    if (listI == null) {
                        sVar.d4(new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.q(sVar.Y3().getString(in.swiggy.android.viewmodelfactoryutils.k.instamart_something_went_wrong), null, null, null, null, 30), null, null, 30), i2, apiSource);
                        listI = EmptyList.f87280a;
                    }
                }
            }
            Iterator it = listI.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                Object next2 = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    Throwable th2 = th;
                    a0.p();
                    throw th2;
                }
                ListingCardEntity listingCardEntity = (ListingCardEntity) next2;
                dagger.a aVar = sVar.f42597k;
                if (aVar == null) {
                    Throwable th3 = th;
                    Intrinsics.l("viewModelFactory");
                    throw th3;
                }
                Throwable th4 = th;
                Iterator it2 = it;
                in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) aVar.get()).c(s.V3(observableArrayList) + i4, listingCardEntity, arrayList, sVar.f42592f, sVar.f42593g, new q(sVar, i3), sVar.X3());
                ArrayList arrayList3 = arrayList;
                if (aVarC == null) {
                    dagger.a aVar2 = sVar.f42598l;
                    if (aVar2 == null) {
                        Intrinsics.l("widgetRegistry");
                        throw th4;
                    }
                    aVarC = ((in.swiggy.android.listingkit.widgets.c) aVar2.get()).a(s.V3(observableArrayList) + i4, sVar.f42593g, listingCardEntity, sVar.X3(), sVar.f42592f, new q(sVar, 8));
                }
                if (aVarC != null) {
                    if (aVarC instanceof in.swiggy.android.discovery.viewmodels.e) {
                        in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) observableField2.b;
                        if (eVar != null && apiSource == ApiSource.Filters) {
                            ((in.swiggy.android.discovery.viewmodels.e) aVarC).O(eVar);
                        }
                        observableField2.f(aVarC);
                        k1 k1Var = sVar.O;
                        if (k1Var != null && (y1Var = k1Var.C) != null && (observableField = y1Var.f43029i) != null) {
                            observableField.f(aVarC);
                        }
                        sVar.q2 = s.V3(observableArrayList) + i4;
                    }
                    arrayList3.add(aVarC);
                }
                i3 = 1;
                th = th4;
                arrayList = arrayList3;
                i4 = i5;
                it = it2;
            }
            Throwable th5 = th;
            ArrayList arrayList4 = arrayList;
            ArrayList arrayList5 = (ArrayList) map.get(Integer.valueOf(i2));
            if (arrayList5 != null) {
                arrayList5.addAll(arrayList4);
            }
            if (observableInt.b == i2) {
                observableArrayList.addAll(arrayList4);
                sVar.o4();
                observableBoolean.f(true);
                observableBoolean.b();
                sVar.R3();
                in.swiggy.android.pagination.d.e(sVar.C1, false, null, 0, null, null, false, 0, 0, 0, 510);
                sVar.m4(((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i());
                if (apiSource == ApiSource.Filters) {
                    int i6 = -1;
                    if (observableInt2.b != -1) {
                        FilterUiType filterUiType = sVar.s;
                        if (filterUiType == null) {
                            Intrinsics.l("filterUiType");
                            throw th5;
                        }
                        if (filterUiType == FilterUiType.New) {
                            Iterator it3 = observableArrayList.iterator();
                            int i7 = 0;
                            while (it3.hasNext()) {
                                if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                                    i6 = i7;
                                    break;
                                }
                                i7++;
                            }
                            observableInt2.f(i6);
                            sVar.z2.f(0);
                            observableInt2.b();
                        }
                    }
                }
            }
            if (observableArrayList.isEmpty()) {
                String str3 = th5;
                sVar.d4(new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.m(), -2, str3, 22), i2, apiSource);
                sVar.h4(i2, str, "Blank right pane");
                obj2 = str3;
            } else {
                Object obj4 = th5;
                obj2 = obj4;
                if (CollectionsKt.d0(observableArrayList) instanceof in.swiggy.android.discovery.viewmodels.e) {
                    sVar.h4(i2, str, "Blank below filters");
                    obj2 = obj4;
                }
            }
            int i8 = observableInt.b;
            List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
            HashMap map3 = sVar.a2;
            Integer numValueOf = Integer.valueOf(i8);
            if (listF != null) {
                Iterator it4 = listF.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = obj2;
                        break;
                    }
                    next = it4.next();
                } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a));
                obj3 = (HomeConfig) next;
            } else {
                obj3 = obj2;
            }
            map3.put(numValueOf, obj3 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a ? (in.swiggy.android.tejas.feature.listing.splitcard.model.a) obj3 : obj2);
            WeakReference weakReference = sVar.d2;
            if (weakReference != null && (fVar = (in.swiggy.android.discovery.interfaces.f) weakReference.get()) != null) {
                fVar.f1((in.swiggy.android.tejas.feature.listing.splitcard.model.a) map3.get(Integer.valueOf(i8)));
            }
        } else if (fVar2 instanceof in.swiggy.android.tejas.g) {
            sVar.d4((in.swiggy.android.tejas.g) fVar2, i2, apiSource);
        }
        return Unit.f87273a;
    }
}
