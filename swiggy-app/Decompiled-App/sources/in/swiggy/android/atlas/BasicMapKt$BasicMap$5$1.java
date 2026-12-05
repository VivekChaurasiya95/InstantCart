package in.swiggy.android.atlas;

import androidx.compose.foundation.layout.c2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.atlas.BasicMapKt$BasicMap$5$1", f = "BasicMap.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BasicMapKt$BasicMap$5$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.maps.android.compose.c f30432a;
    public final /* synthetic */ c2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f30433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicMapKt$BasicMap$5$1(com.google.maps.android.compose.c cVar, c2 c2Var, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f30432a = cVar;
        this.b = c2Var;
        this.f30433c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BasicMapKt$BasicMap$5$1(this.f30432a, this.b, this.f30433c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BasicMapKt$BasicMap$5$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (!((Boolean) ((w2) this.f30432a.f23398a).getValue()).booleanValue()) {
            this.f30433c.setValue(this.b);
        }
        return Unit.f87273a;
    }
}
