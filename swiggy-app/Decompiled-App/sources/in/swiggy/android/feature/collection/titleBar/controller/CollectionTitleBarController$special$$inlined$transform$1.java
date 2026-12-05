package in.swiggy.android.feature.collection.titleBar.controller;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.titleBar.controller.CollectionTitleBarController$special$$inlined$transform$1", f = "CollectionTitleBarController.kt", l = {36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
public final class CollectionTitleBarController$special$$inlined$transform$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48205a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f48206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f48207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionTitleBarController$special$$inlined$transform$1(e0 e0Var, kotlin.coroutines.d dVar, b bVar) {
        super(2, dVar);
        this.f48206c = e0Var;
        this.f48207d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CollectionTitleBarController$special$$inlined$transform$1 collectionTitleBarController$special$$inlined$transform$1 = new CollectionTitleBarController$special$$inlined$transform$1(this.f48206c, dVar, this.f48207d);
        collectionTitleBarController$special$$inlined$transform$1.b = obj;
        return collectionTitleBarController$special$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CollectionTitleBarController$special$$inlined$transform$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48205a;
        if (i2 == 0) {
            l.b(obj);
            a aVar = new a((kotlinx.coroutines.flow.h) this.b, this.f48207d, 1);
            this.b = null;
            this.f48205a = 1;
            if (this.f48206c.f87960a.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
