package in.swiggy.android.compose.search.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1", f = "SearchHeaderScroll.kt", l = {127}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37216a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f37217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f37218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f37219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f37220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f37221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f37222h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1(boolean z, f fVar, androidx.compose.foundation.lazy.d0 d0Var, float f2, boolean z2, d dVar, float f3, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = z;
        this.f37217c = fVar;
        this.f37218d = d0Var;
        this.f37219e = f2;
        this.f37220f = z2;
        this.f37221g = dVar;
        this.f37222h = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1(this.b, this.f37217c, this.f37218d, this.f37219e, this.f37220f, this.f37221g, this.f37222h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.foundation.lazy.d0 d0Var = this.f37218d;
        androidx.compose.foundation.lazy.z zVar = d0Var.f3759e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37216a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!this.b) {
                return Unit.f87273a;
            }
            f fVar = this.f37217c;
            fVar.f37323g = null;
            fVar.f37324h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            fVar.f37327k = zVar.a() == 0 ? zVar.b() : this.f37219e + 1.0f;
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(d0Var, 10));
            e eVar = new e(this.f37217c, this.f37220f, this.f37221g, this.f37222h, this.f37219e);
            this.f37216a = 1;
            if (f0VarY.collect(eVar, this) == coroutineSingletons) {
                return coroutineSingletons;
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
