package in.swiggy.android.compose.search.result.veg;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.veg.SearchVegModeHeaderKt$SearchVegModeHeader$1$1", f = "SearchVegModeHeader.kt", l = {84, 85, 86}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchVegModeHeaderKt$SearchVegModeHeader$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37169a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f37170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f37172e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVegModeHeaderKt$SearchVegModeHeader$1$1(f fVar, androidx.compose.animation.core.b bVar, boolean z, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f37170c = bVar;
        this.f37171d = z;
        this.f37172e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchVegModeHeaderKt$SearchVegModeHeader$1$1(this.b, this.f37170c, this.f37171d, this.f37172e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchVegModeHeaderKt$SearchVegModeHeader$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r15.f(r0, r14) == r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (androidx.compose.animation.core.b.c(r14.f37170c, r8, r9, null, null, r12, 12) == r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r15.f(r14, r12) == r2) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SearchVegModeHeaderKt$SearchVegModeHeader$1$1 searchVegModeHeaderKt$SearchVegModeHeader$1$1;
        f fVar = this.b;
        boolean z = fVar.f37194a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37169a;
        if (i2 == 0) {
            l.b(obj);
            androidx.compose.animation.core.b bVar = this.f37170c;
            if (!z) {
                Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f37169a = 1;
            } else if (fVar.f37198f || this.f37171d) {
                searchVegModeHeaderKt$SearchVegModeHeader$1$1 = this;
                Float f3 = new Float(1.0f);
                searchVegModeHeaderKt$SearchVegModeHeader$1$1.f37169a = 2;
            } else {
                Float f4 = new Float(1.0f);
                w1 w1VarI = androidx.compose.animation.core.c.i(500, 0, d.f37193a, 2);
                this.f37169a = 3;
                searchVegModeHeaderKt$SearchVegModeHeader$1$1 = this;
            }
            return coroutineSingletons;
        }
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        searchVegModeHeaderKt$SearchVegModeHeader$1$1 = this;
        ((Function1) searchVegModeHeaderKt$SearchVegModeHeader$1$1.f37172e.getValue()).invoke(Boolean.valueOf(z));
        return Unit.f87273a;
    }
}
