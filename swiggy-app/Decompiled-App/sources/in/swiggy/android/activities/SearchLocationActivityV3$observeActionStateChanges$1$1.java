package in.swiggy.android.activities;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.SearchLocationActivityV3$observeActionStateChanges$1$1", f = "SearchLocationActivityV3.kt", l = {402}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLocationActivityV3$observeActionStateChanges$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29822a;
    public final /* synthetic */ SearchLocationActivityV3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f29823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f29824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLocationActivityV3$observeActionStateChanges$1$1(SearchLocationActivityV3 searchLocationActivityV3, View view, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = searchLocationActivityV3;
        this.f29823c = view;
        this.f29824d = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLocationActivityV3$observeActionStateChanges$1$1(this.b, this.f29823c, this.f29824d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLocationActivityV3$observeActionStateChanges$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29822a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int i3 = SearchLocationActivityV3.B;
            SearchLocationActivityV3 searchLocationActivityV3 = this.b;
            kotlinx.coroutines.flow.d0 d0Var = searchLocationActivityV3.C0().s;
            in.swiggy.address.formV2.f fVar = new in.swiggy.address.formV2.f(searchLocationActivityV3, this.f29823c, this.f29824d, 2);
            this.f29822a = 1;
            if (d0Var.f87958a.collect(fVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
