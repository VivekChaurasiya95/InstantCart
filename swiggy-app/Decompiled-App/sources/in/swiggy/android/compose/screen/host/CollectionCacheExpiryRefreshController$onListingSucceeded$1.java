package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.CollectionCacheExpiryRefreshController$onListingSucceeded$1", f = "CollectionCacheExpiryRefreshController.kt", l = {28}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CollectionCacheExpiryRefreshController$onListingSucceeded$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33862a;
    public final /* synthetic */ Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.browser.customtabs.d f33863c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionCacheExpiryRefreshController$onListingSucceeded$1(Integer num, androidx.browser.customtabs.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = num;
        this.f33863c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CollectionCacheExpiryRefreshController$onListingSucceeded$1(this.b, this.f33863c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CollectionCacheExpiryRefreshController$onListingSucceeded$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33862a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Integer num = this.b;
            long j2 = 300;
            if (num != null) {
                long jIntValue = num.intValue();
                if (121 <= jIntValue && jIntValue < 300) {
                    j2 = jIntValue;
                } else if (jIntValue < 120) {
                    j2 = 120;
                }
            }
            this.f33862a = 1;
            if (kotlinx.coroutines.n.l(j2 * 1000, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f33863c.b = true;
        return Unit.f87273a;
    }
}
