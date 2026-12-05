package in.swiggy.android.compose.screen.host;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionNavEntry$Content$10$1", f = "LandingCollectionNavEntry.kt", l = {248}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionNavEntry$Content$10$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33992a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l6 f33993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f33994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.navigation.e f33995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f33996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f33997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f33998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f33999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.material.q3 f34000j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionNavEntry$Content$10$1(in.swiggy.android.widget.compose.kit.b2 b2Var, l6 l6Var, j1 j1Var, in.swiggy.android.compose.navigation.e eVar, boolean z, Context context, androidx.compose.runtime.h1 h1Var, kotlinx.coroutines.d0 d0Var, androidx.compose.material.q3 q3Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b2Var;
        this.f33993c = l6Var;
        this.f33994d = j1Var;
        this.f33995e = eVar;
        this.f33996f = z;
        this.f33997g = context;
        this.f33998h = h1Var;
        this.f33999i = d0Var;
        this.f34000j = q3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionNavEntry$Content$10$1(this.b, this.f33993c, this.f33994d, this.f33995e, this.f33996f, this.f33997g, this.f33998h, this.f33999i, this.f34000j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionNavEntry$Content$10$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33992a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.b;
            d6 d6Var = new d6(this.f33993c, this.f33994d, this.f33995e, this.f33996f, this.f33997g, this.f33998h, this.f33999i, this.f34000j);
            this.f33992a = 1;
            if (d0Var.f87958a.collect(d6Var, this) == coroutineSingletons) {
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
