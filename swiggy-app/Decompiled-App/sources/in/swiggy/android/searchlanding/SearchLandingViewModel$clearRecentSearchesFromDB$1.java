package in.swiggy.android.searchlanding;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingViewModel$clearRecentSearchesFromDB$1", f = "SearchLandingViewModel.kt", l = {470}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingViewModel$clearRecentSearchesFromDB$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63655a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63656c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingViewModel$clearRecentSearchesFromDB$1(y yVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f63656c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingViewModel$clearRecentSearchesFromDB$1(this.b, this.f63656c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingViewModel$clearRecentSearchesFromDB$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63655a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            y yVar = this.b;
            Iterator it = CollectionsKt.E0(yVar.f63529j).iterator();
            while (it.hasNext()) {
                yVar.t.invoke((in.swiggy.android.mvvm.base.a) it.next(), EmptyList.f87280a);
            }
            if (yVar.R != null) {
                u uVarP4 = yVar.p4();
                this.f63655a = 1;
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new SearchLandingDataProvider$clearRecentSearchesFromDB$2(uVarP4, this.f63656c, null), this);
                if (objD != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objD = Unit.f87273a;
                }
                if (objD == obj2) {
                    return obj2;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
