package in.swiggy.android.compose.search.result.filters;

import androidx.compose.animation.core.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchSmartFilterPMMKt$SearchSmartFilterPMM$1$1", f = "SearchSmartFilterPMM.kt", l = {68, 75}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchSmartFilterPMMKt$SearchSmartFilterPMM$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36654a;
    public final /* synthetic */ t0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f36655c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSmartFilterPMMKt$SearchSmartFilterPMM$1$1(t0 t0Var, androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = t0Var;
        this.f36655c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchSmartFilterPMMKt$SearchSmartFilterPMM$1$1(this.b, this.f36655c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchSmartFilterPMMKt$SearchSmartFilterPMM$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r12.f36655c.f(r13, r12) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (androidx.compose.animation.core.b.c(r12.f36655c, r6, r7, null, null, r12, 12) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36654a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            t0 t0Var = this.b;
            boolean z = t0Var.f36828a;
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (z || t0Var.f36832f) {
                if (z) {
                    f2 = 1.0f;
                }
                Float f3 = new Float(f2);
                w1 w1VarI = androidx.compose.animation.core.c.i(450, 0, new androidx.compose.animation.core.x(13), 2);
                this.f36654a = 1;
            } else {
                Float f4 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f36654a = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
