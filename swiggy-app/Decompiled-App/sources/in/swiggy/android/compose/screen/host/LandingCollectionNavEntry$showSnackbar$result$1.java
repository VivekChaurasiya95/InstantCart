package in.swiggy.android.compose.screen.host;

import androidx.compose.material.SnackbarDuration;
import androidx.compose.material.SnackbarResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionNavEntry$showSnackbar$result$1", f = "LandingCollectionNavEntry.kt", l = {614}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/compose/material/SnackbarResult;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/compose/material/SnackbarResult;"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionNavEntry$showSnackbar$result$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super SnackbarResult>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34037a;
    public final /* synthetic */ androidx.compose.material.q3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.t1 f34038c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionNavEntry$showSnackbar$result$1(androidx.compose.material.q3 q3Var, in.swiggy.android.widget.compose.kit.t1 t1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = q3Var;
        this.f34038c = t1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionNavEntry$showSnackbar$result$1(this.b, this.f34038c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionNavEntry$showSnackbar$result$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34037a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.widget.compose.kit.t1 t1Var = this.f34038c;
        String str = t1Var.f69967a;
        String str2 = t1Var.f69968c;
        SnackbarDuration snackbarDuration = SnackbarDuration.Indefinite;
        this.f34037a = 1;
        Object objA = this.b.a(str, str2, snackbarDuration, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
