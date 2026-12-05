package in.swiggy.android.feature.print.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.analytics.utils.EventType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.print.viewmodels.PrintConfigurationControllersViewModel$checkAndUpdateCheckboxVisibility$1", f = "PrintConfigurationControllersViewModel.kt", l = {130}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrintConfigurationControllersViewModel$checkAndUpdateCheckboxVisibility$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f49751a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f49753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintConfigurationControllersViewModel$checkAndUpdateCheckboxVisibility$1(r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f49753d = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrintConfigurationControllersViewModel$checkAndUpdateCheckboxVisibility$1(this.f49753d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrintConfigurationControllersViewModel$checkAndUpdateCheckboxVisibility$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        LinkedHashMap linkedHashMap;
        in.swiggy.android.tejas.print.data.o oVar;
        r rVar = this.f49753d;
        in.swiggy.android.feature.print.c cVar = rVar.f49831e;
        ObservableInt observableInt = rVar.f49838l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49752c;
        Object obj2 = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            LinkedHashMap linkedHashMap2 = cVar.f49719f;
            if (linkedHashMap2.size() <= 1) {
                observableInt.f(8);
                return Unit.f87273a;
            }
            if (linkedHashMap2.isEmpty() || linkedHashMap2.size() == 1) {
                z = true;
            } else {
                Collection collectionValues = linkedHashMap2.values();
                collectionValues.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.tejas.feature.print.c cVarA = ((in.swiggy.android.tejas.feature.print.a) it.next()).a();
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                }
                if (!arrayList.isEmpty() && arrayList.size() == linkedHashMap2.size()) {
                    in.swiggy.android.feature.print.model.k kVar = cVar.f49717d;
                    Set setEntrySet = linkedHashMap2.entrySet();
                    setEntrySet.getClass();
                    for (Object obj3 : setEntrySet) {
                        Object key = ((Map.Entry) obj3).getKey();
                        in.swiggy.android.feature.print.model.b bVar = rVar.f49836j;
                        if (Intrinsics.e(key, (bVar == null || (oVar = bVar.b) == null) ? null : oVar.a())) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    Map.Entry entry = (Map.Entry) obj2;
                    if (entry == null) {
                        Set setEntrySet2 = linkedHashMap2.entrySet();
                        setEntrySet2.getClass();
                        Object objT = CollectionsKt.T(setEntrySet2);
                        objT.getClass();
                        entry = (Map.Entry) objT;
                    }
                    in.swiggy.android.tejas.feature.print.c cVarA2 = ((in.swiggy.android.tejas.feature.print.a) entry.getValue()).a();
                    if (cVarA2 != null) {
                        Object key2 = entry.getKey();
                        key2.getClass();
                        boolean zT3 = r.T3((String) key2, kVar);
                        Set setEntrySet3 = linkedHashMap2.entrySet();
                        setEntrySet3.getClass();
                        Set set = setEntrySet3;
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            Iterator it2 = set.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Map.Entry entry2 = (Map.Entry) it2.next();
                                    Object key3 = entry2.getKey();
                                    key3.getClass();
                                    String str = (String) key3;
                                    in.swiggy.android.tejas.feature.print.c cVarA3 = ((in.swiggy.android.tejas.feature.print.a) entry2.getValue()).a();
                                    if (cVarA3 != null) {
                                        boolean z2 = (zT3 && r.T3(str, kVar) && cVarA3.d() != cVarA2.d()) ? false : true;
                                        if (cVarA3.b() != cVarA2.b() || !Intrinsics.e(cVarA3.c(), cVarA2.c()) || !Intrinsics.e(cVarA3.e(), cVarA2.e()) || !z2) {
                                        }
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                z = false;
            }
            this.f49751a = linkedHashMap2;
            this.b = z;
            this.f49752c = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            linkedHashMap = linkedHashMap2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.b;
            linkedHashMap = this.f49751a;
            kotlin.l.b(obj);
        }
        if (z) {
            observableInt.f(8);
        } else {
            rVar.f49839m.f(false);
            rVar.n.f(true);
            observableInt.f(0);
            Object obj4 = rVar.f49833g.get();
            obj4.getClass();
            in.swiggy.android.feature.print.b.d((in.swiggy.android.feature.print.b) obj4, EventType.IMPRESSION, "store-menu-print-customize-instamart", "impression-apply-customization-alldocs", p0.g(new Pair("doc_type", r.S3(linkedHashMap)), new Pair("total_no_of_docs", String.valueOf(linkedHashMap.size()))), 8);
        }
        return Unit.f87273a;
    }
}
