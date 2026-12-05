package in.swiggy.android.compose.instamart.print.viewmodel;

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
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintPreviewViewModel$scheduleApplyToAllVisibilityCheck$1", f = "InstamartPrintPreviewViewModel.kt", l = {920}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintPreviewViewModel$scheduleApplyToAllVisibilityCheck$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f33603a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f33605d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintPreviewViewModel$scheduleApplyToAllVisibilityCheck$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33605d = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintPreviewViewModel$scheduleApplyToAllVisibilityCheck$1(this.f33605d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintPreviewViewModel$scheduleApplyToAllVisibilityCheck$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        LinkedHashMap linkedHashMap;
        in.swiggy.android.tejas.feature.print.c cVarA;
        k kVar = this.f33605d;
        in.swiggy.android.feature.print.c cVar = kVar.f33694d;
        q0 q0Var = kVar.w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33604c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            LinkedHashMap linkedHashMap2 = cVar.f49719f;
            if (linkedHashMap2.size() <= 1) {
                Object value = q0Var.getValue();
                b0 b0Var = value instanceof b0 ? (b0) value : null;
                if (b0Var != null) {
                    b0 b0VarA = b0.a(b0Var, null, null, false, false, false, 59);
                    q0Var.getClass();
                    q0Var.l(null, b0VarA);
                }
                return Unit.f87273a;
            }
            LinkedHashMap linkedHashMap3 = cVar.f49719f;
            if (linkedHashMap3.size() <= 1) {
                z = true;
            } else {
                Collection collectionValues = linkedHashMap3.values();
                collectionValues.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.tejas.feature.print.c cVarA2 = ((in.swiggy.android.tejas.feature.print.a) it.next()).a();
                    if (cVarA2 != null) {
                        arrayList.add(cVarA2);
                    }
                }
                if (arrayList.size() == linkedHashMap3.size()) {
                    String strU3 = kVar.U3();
                    if (strU3 == null) {
                        Set setKeySet = linkedHashMap3.keySet();
                        setKeySet.getClass();
                        Object objT = CollectionsKt.T(setKeySet);
                        objT.getClass();
                        strU3 = (String) objT;
                    }
                    in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) linkedHashMap3.get(strU3);
                    if (aVar != null && (cVarA = aVar.a()) != null) {
                        boolean zZ3 = kVar.Z3(strU3);
                        if (!linkedHashMap3.isEmpty()) {
                            Iterator it2 = linkedHashMap3.entrySet().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it2.next();
                                    String str = (String) entry.getKey();
                                    in.swiggy.android.tejas.feature.print.c cVarA3 = ((in.swiggy.android.tejas.feature.print.a) entry.getValue()).a();
                                    if (cVarA3 != null) {
                                        boolean z2 = (zZ3 && kVar.Z3(str) && cVarA3.d() != cVarA.d()) ? false : true;
                                        if (cVarA3.b() != cVarA.b() || !Intrinsics.e(cVarA3.c(), cVarA.c()) || !Intrinsics.e(cVarA3.e(), cVarA.e()) || !z2) {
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
            this.f33603a = linkedHashMap2;
            this.b = z;
            this.f33604c = 1;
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
            linkedHashMap = this.f33603a;
            kotlin.l.b(obj);
        }
        if (z) {
            Object value2 = q0Var.getValue();
            b0 b0Var2 = value2 instanceof b0 ? (b0) value2 : null;
            if (b0Var2 != null) {
                b0 b0VarA2 = b0.a(b0Var2, null, null, false, false, false, 59);
                q0Var.getClass();
                q0Var.l(null, b0VarA2);
            }
        } else {
            Object value3 = q0Var.getValue();
            b0 b0Var3 = value3 instanceof b0 ? (b0) value3 : null;
            if (b0Var3 != null) {
                b0 b0VarA3 = b0.a(b0Var3, null, null, true, false, true, 35);
                q0Var.getClass();
                q0Var.l(null, b0VarA3);
            }
            k.j4(kVar, EventType.IMPRESSION, "impression-apply-customization-alldocs", p0.g(new Pair("doc_type", kVar.V3()), new Pair("total_no_of_docs", String.valueOf(linkedHashMap.size()))), 8);
        }
        return Unit.f87273a;
    }
}
