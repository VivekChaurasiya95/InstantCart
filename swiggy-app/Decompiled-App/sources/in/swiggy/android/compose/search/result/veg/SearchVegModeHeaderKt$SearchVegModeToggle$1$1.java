package in.swiggy.android.compose.search.result.veg;

import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.r0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.veg.SearchVegModeHeaderKt$SearchVegModeToggle$1$1", f = "SearchVegModeHeader.kt", l = {147, 149, 157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchVegModeHeaderKt$SearchVegModeToggle$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37173a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f37174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37175d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVegModeHeaderKt$SearchVegModeToggle$1$1(androidx.compose.animation.core.b bVar, f fVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f37174c = fVar;
        this.f37175d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchVegModeHeaderKt$SearchVegModeToggle$1$1(this.b, this.f37174c, this.f37175d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchVegModeHeaderKt$SearchVegModeToggle$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r9.f(r0, r17) == r7) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37173a;
        androidx.compose.animation.core.b bVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.f37173a = 1;
            if (bVar.f(f2, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.f37173a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        if (this.f37174c.f37199g && !this.f37175d) {
            Float f4 = new Float(1.0f);
            r0 r0VarF = androidx.compose.animation.core.c.f(6, androidx.compose.animation.core.c.i(1000, 0, d.f37193a, 2), RepeatMode.Reverse, 0L, 8);
            this.f37173a = 2;
            if (androidx.compose.animation.core.b.c(this.b, f4, r0VarF, null, null, this, 12) != coroutineSingletons) {
                Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f37173a = 3;
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
