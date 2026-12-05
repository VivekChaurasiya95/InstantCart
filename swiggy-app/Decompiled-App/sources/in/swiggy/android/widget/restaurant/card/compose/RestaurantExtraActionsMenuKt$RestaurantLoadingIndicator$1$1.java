package in.swiggy.android.widget.restaurant.card.compose;

import androidx.compose.runtime.q2;
import in.swiggy.android.compose.screen.host.a8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.RestaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1", f = "RestaurantExtraActionsMenu.kt", l = {172, 174}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RestaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$LongRef f76794a;
    public Ref$LongRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f76796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f76797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f76798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f76799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q2 f76800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q2 f76801i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1(boolean z, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, q2 q2Var, q2 q2Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f76796d = z;
        this.f76797e = h1Var;
        this.f76798f = h1Var2;
        this.f76799g = h1Var3;
        this.f76800h = q2Var;
        this.f76801i = q2Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1(this.f76796d, this.f76797e, this.f76798f, this.f76799g, this.f76800h, this.f76801i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$LongRef ref$LongRef;
        Ref$LongRef ref$LongRef2;
        Ref$LongRef ref$LongRef3;
        androidx.compose.material.z zVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76795c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!this.f76796d) {
                return Unit.f87273a;
            }
            ref$LongRef = new Ref$LongRef();
            a8 a8Var = new a8(21);
            this.f76794a = ref$LongRef;
            this.b = ref$LongRef;
            this.f76795c = 1;
            obj = androidx.compose.runtime.j.u(a8Var, this);
            if (obj != coroutineSingletons) {
                ref$LongRef2 = ref$LongRef;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            ref$LongRef = this.b;
            ref$LongRef2 = this.f76794a;
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$LongRef ref$LongRef4 = this.f76794a;
            kotlin.l.b(obj);
            ref$LongRef3 = ref$LongRef4;
        }
        do {
            zVar = new androidx.compose.material.z(ref$LongRef3, this.f76797e, this.f76798f, this.f76799g, this.f76800h, this.f76801i, 6);
            this.f76794a = ref$LongRef3;
            this.b = null;
            this.f76795c = 2;
        } while (androidx.compose.runtime.j.u(zVar, this) != coroutineSingletons);
        return coroutineSingletons;
        ref$LongRef.f87428a = ((Number) obj).longValue();
        ref$LongRef3 = ref$LongRef2;
        do {
            zVar = new androidx.compose.material.z(ref$LongRef3, this.f76797e, this.f76798f, this.f76799g, this.f76800h, this.f76801i, 6);
            this.f76794a = ref$LongRef3;
            this.b = null;
            this.f76795c = 2;
        } while (androidx.compose.runtime.j.u(zVar, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
