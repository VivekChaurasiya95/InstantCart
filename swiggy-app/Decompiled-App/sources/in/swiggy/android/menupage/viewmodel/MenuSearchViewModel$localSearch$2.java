package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.dish.dishviewmodels.c0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuSearchViewModel$localSearch$2", f = "MenuSearchViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/dish/dishviewmodels/c0;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class MenuSearchViewModel$localSearch$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends c0>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f56901a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f56902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f56903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSearchViewModel$localSearch$2(v vVar, String str, Integer num, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56901a = vVar;
        this.b = str;
        this.f56902c = num;
        this.f56903d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuSearchViewModel$localSearch$2(this.f56901a, this.b, this.f56902c, this.f56903d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuSearchViewModel$localSearch$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        v vVar = this.f56901a;
        in.swiggy.localsearch.text.d dVar = vVar.p0;
        if (dVar == null) {
            return EmptyList.f87280a;
        }
        u uVar = new u(vVar, 1);
        String str = this.b;
        ArrayList arrayListC = dVar.c(str, uVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : arrayListC) {
            if (((c0) obj2).u4()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayListC) {
            if (!((c0) obj3).u4()) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayListJ0 = CollectionsKt.j0(arrayList2, arrayList);
        com.facebook.appevents.j.H("local_menu_search_enabled", p0.g(new Pair("error_code", String.valueOf(this.f56902c)), new Pair("remote_results_count", new Integer(this.f56903d)), new Pair("local_results_count", new Integer(arrayListJ0.size())), new Pair("search_query", str)));
        return arrayListJ0;
    }
}
