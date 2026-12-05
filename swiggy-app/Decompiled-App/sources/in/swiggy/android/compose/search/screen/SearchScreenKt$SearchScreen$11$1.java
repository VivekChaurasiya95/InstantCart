package in.swiggy.android.compose.search.screen;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchScreenKt$SearchScreen$11$1", f = "SearchScreen.kt", l = {221}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchScreenKt$SearchScreen$11$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37271a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f37272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f37273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f37274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchScreenKt$SearchScreen$11$1(boolean z, androidx.compose.animation.core.b bVar, f1 f1Var, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f37272c = bVar;
        this.f37273d = f1Var;
        this.f37274e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchScreenKt$SearchScreen$11$1(this.b, this.f37272c, this.f37273d, this.f37274e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchScreenKt$SearchScreen$11$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SearchScreenKt$SearchScreen$11$1 searchScreenKt$SearchScreen$11$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37271a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b) {
                Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, a.f37282d, 2);
                this.f37271a = 1;
                searchScreenKt$SearchScreen$11$1 = this;
                if (androidx.compose.animation.core.b.c(this.f37272c, f2, w1VarI, null, null, searchScreenKt$SearchScreen$11$1, 12) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (searchScreenKt$SearchScreen$11$1.f37273d.f36100f) {
                ((Function1) searchScreenKt$SearchScreen$11$1.f37274e.getValue()).invoke(in.swiggy.android.compose.search.core.o.f36124a);
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        searchScreenKt$SearchScreen$11$1 = this;
        if (searchScreenKt$SearchScreen$11$1.f37273d.f36100f) {
            ((Function1) searchScreenKt$SearchScreen$11$1.f37274e.getValue()).invoke(in.swiggy.android.compose.search.core.o.f36124a);
        }
        return Unit.f87273a;
    }
}
