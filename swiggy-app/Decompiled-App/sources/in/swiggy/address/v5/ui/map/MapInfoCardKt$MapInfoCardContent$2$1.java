package in.swiggy.address.v5.ui.map;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.MapInfoCardKt$MapInfoCardContent$2$1", f = "MapInfoCard.kt", l = {335, 343}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MapInfoCardKt$MapInfoCardContent$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29117a;
    public final /* synthetic */ in.swiggy.address.v5.ui.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f29118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f29119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f29120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapInfoCardKt$MapInfoCardContent$2$1(in.swiggy.address.v5.ui.k kVar, androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f29118c = d0Var;
        this.f29119d = h1Var;
        this.f29120e = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MapInfoCardKt$MapInfoCardContent$2$1(this.b, this.f29118c, this.f29119d, this.f29120e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MapInfoCardKt$MapInfoCardContent$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (r7.f(r9, 0, r8) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29117a;
        h1 h1Var = this.f29120e;
        h1 h1Var2 = this.f29119d;
        androidx.compose.foundation.lazy.d0 d0Var = this.f29118c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                g gVar = new g(t.y(new androidx.compose.foundation.lazy.e(d0Var, 5)), 0);
                this.f29117a = 1;
                if (kotlinx.coroutines.flow.i.k(gVar, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            h1Var.setValue(new Integer(d0Var.f3759e.a()));
            h1Var2.setValue(Boolean.FALSE);
            return Unit.f87273a;
            in.swiggy.address.v5.ui.k kVar = this.b;
            int iX = CollectionsKt.X(kVar.f29063g, kVar.f29064h);
            if (iX >= 0 && (iX != d0Var.f3759e.a() || d0Var.f3759e.b() != 0)) {
                h1Var2.setValue(Boolean.TRUE);
                this.f29117a = 2;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            h1Var.setValue(new Integer(d0Var.f3759e.a()));
            h1Var2.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
