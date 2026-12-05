package in.swiggy.android.composer.feature.manageAddress;

import androidx.compose.material.SnackbarDuration;
import androidx.compose.material.SnackbarResult;
import androidx.compose.material.i3;
import androidx.compose.material.q3;
import defpackage.e;
import in.swiggy.android.composer.feature.manageAddress.state.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.manageAddress.AddressScreenKt$AddressScreen$2$5$1$1", f = "AddressScreen.kt", l = {199}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressScreenKt$AddressScreen$2$5$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37953a;
    public final /* synthetic */ i3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f37954c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressScreenKt$AddressScreen$2$5$1$1(i3 i3Var, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i3Var;
        this.f37954c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressScreenKt$AddressScreen$2$5$1$1(this.b, this.f37954c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressScreenKt$AddressScreen$2$5$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37953a;
        h hVar = this.f37954c;
        if (i2 == 0) {
            l.b(obj);
            q3 q3Var = this.b.f5655a;
            String str = hVar.f38002a;
            this.f37953a = 1;
            obj = q3Var.a(str, null, SnackbarDuration.Short, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (d.f37968a[((SnackbarResult) obj).ordinal()] == 1) {
            hVar.b.invoke();
        }
        return Unit.f87273a;
    }
}
