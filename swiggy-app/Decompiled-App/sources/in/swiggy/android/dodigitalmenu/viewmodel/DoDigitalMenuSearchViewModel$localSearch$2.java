package in.swiggy.android.dodigitalmenu.viewmodel;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuSearchViewModel$localSearch$2", f = "DoDigitalMenuSearchViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/dish/dishviewmodels/c0;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuSearchViewModel$localSearch$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.dish.dishviewmodels.c0>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f46317a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuSearchViewModel$localSearch$2(r rVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46317a = rVar;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuSearchViewModel$localSearch$2(this.f46317a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuSearchViewModel$localSearch$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.localsearch.text.d dVar = this.f46317a.z;
        if (dVar == null) {
            return EmptyList.f87280a;
        }
        in.swiggy.android.dls.compose.addbutton.u uVar = new in.swiggy.android.dls.compose.addbutton.u(22);
        String str = this.b;
        ArrayList arrayListC = dVar.c(str, uVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : arrayListC) {
            if (((in.swiggy.android.dish.dishviewmodels.c0) obj2).u4()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayListC) {
            if (!((in.swiggy.android.dish.dishviewmodels.c0) obj3).u4()) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayListJ0 = CollectionsKt.j0(arrayList2, arrayList);
        com.facebook.appevents.j.H("local_digital_menu_search_enabled", kotlin.collections.p0.g(new Pair("error_code", String.valueOf((Object) 200)), new Pair("remote_results_count", new Integer(0)), new Pair("local_results_count", new Integer(arrayListJ0.size())), new Pair("search_query", str)));
        return arrayListJ0;
    }
}
