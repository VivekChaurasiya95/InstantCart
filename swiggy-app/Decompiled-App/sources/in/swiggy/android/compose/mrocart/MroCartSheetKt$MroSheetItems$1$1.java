package in.swiggy.android.compose.mrocart;

import androidx.compose.runtime.h1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartSheetKt$MroSheetItems$1$1", f = "MroCartSheet.kt", l = {417}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MroCartSheetKt$MroSheetItems$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33765a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f33766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f33767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroCartSheetKt$MroSheetItems$1$1(List list, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33766c = list;
        this.f33767d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MroCartSheetKt$MroSheetItems$1$1 mroCartSheetKt$MroSheetItems$1$1 = new MroCartSheetKt$MroSheetItems$1$1(this.f33766c, this.f33767d, dVar);
        mroCartSheetKt$MroSheetItems$1$1.b = obj;
        return mroCartSheetKt$MroSheetItems$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroCartSheetKt$MroSheetItems$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        y yVarA;
        Object next2;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33765a;
        h1 h1Var = this.f33767d;
        List list = this.f33766c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            List<in.swiggy.dls.componentkit.basecrouton.models.i> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(s.f((in.swiggy.dls.componentkit.basecrouton.models.i) it.next()));
            }
            Set setI0 = CollectionsKt.I0(arrayList);
            List list3 = (List) h1Var.getValue();
            ArrayList<y> arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!setI0.contains(((y) obj2).f33829a)) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(b0.q(list2, 10));
                for (in.swiggy.dls.componentkit.basecrouton.models.i iVar : list2) {
                    Iterator it2 = ((List) h1Var.getValue()).iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.e(((y) next2).f33829a, s.f(iVar)));
                    y yVar = (y) next2;
                    arrayList3.add(yVar != null ? y.a(yVar, iVar, null, 13) : new y(s.f(iVar), iVar));
                }
                h1Var.setValue(arrayList3);
            } else {
                int iA = o0.a(b0.q(arrayList2, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (y yVar2 : arrayList2) {
                    Object obj3 = yVar2.f33829a;
                    androidx.compose.animation.core.b bVarA = yVar2.f33830c;
                    if (!yVar2.f33831d) {
                        bVarA = null;
                    }
                    if (bVarA == null) {
                        bVarA = androidx.compose.animation.core.c.a(1.0f);
                    }
                    linkedHashMap.put(obj3, bVarA);
                }
                List<y> list4 = (List) h1Var.getValue();
                ArrayList arrayList4 = new ArrayList(b0.q(list4, 10));
                for (y yVar3 : list4) {
                    androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) linkedHashMap.get(yVar3.f33829a);
                    if (bVar != null) {
                        yVarA = y.a(yVar3, null, bVar, 3);
                    } else {
                        Iterator it3 = list2.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                        } while (!s.f((in.swiggy.dls.componentkit.basecrouton.models.i) next).equals(yVar3.f33829a));
                        in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = (in.swiggy.dls.componentkit.basecrouton.models.i) next;
                        if (iVar2 == null) {
                            iVar2 = yVar3.b;
                        }
                        yVarA = y.a(yVar3, iVar2, null, 13);
                    }
                    arrayList4.add(yVarA);
                }
                h1Var.setValue(arrayList4);
                Collection collectionValues = linkedHashMap.values();
                ArrayList arrayList5 = new ArrayList(b0.q(collectionValues, 10));
                Iterator it4 = collectionValues.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(kotlinx.coroutines.n.w(d0Var, null, null, new MroCartSheetKt$MroSheetItems$1$1$3$1((androidx.compose.animation.core.b) it4.next(), null), 3));
                }
                this.b = null;
                this.f33765a = 1;
                if (kotlinx.coroutines.f.d(arrayList5, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        List<in.swiggy.dls.componentkit.basecrouton.models.i> list5 = list;
        ArrayList arrayList6 = new ArrayList(b0.q(list5, 10));
        for (in.swiggy.dls.componentkit.basecrouton.models.i iVar3 : list5) {
            arrayList6.add(new y(s.f(iVar3), iVar3));
        }
        h1Var.setValue(arrayList6);
        return Unit.f87273a;
    }
}
