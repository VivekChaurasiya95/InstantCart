package in.swiggy.android.widget.menu.header.compose;

import androidx.compose.animation.core.w1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.header.compose.MenuHeaderRendererKt$BrandPagesAffordance$1$1", f = "MenuHeaderRenderer.kt", l = {1051, 1052, 1056, 1057, 1063}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHeaderRendererKt$BrandPagesAffordance$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75336a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f75337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f75338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderRendererKt$BrandPagesAffordance$1$1(boolean z, androidx.compose.animation.core.b bVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f75337c = bVar;
        this.f75338d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHeaderRendererKt$BrandPagesAffordance$1$1(this.b, this.f75337c, this.f75338d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderRendererKt$BrandPagesAffordance$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        if (androidx.compose.animation.core.b.c(r14.f75337c, r1, r2, null, null, r14, 12) == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
    
        if (r14.f75337c.f(r0, r14) == r7) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Float f2;
        w1 w1VarI;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75336a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b) {
                this.f75336a = 1;
                if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                    List list = h0.f75457a;
                    f2 = new Float(40.0f);
                    w1VarI = androidx.compose.animation.core.c.i(800, 0, null, 6);
                    this.f75336a = 2;
                    if (androidx.compose.animation.core.b.c(this.f75337c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                        this.f75336a = 3;
                        if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                            Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            w1 w1VarI2 = androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6);
                            this.f75336a = 4;
                        }
                    }
                }
            } else {
                Float f4 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f75336a = 5;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            List list2 = h0.f75457a;
            f2 = new Float(40.0f);
            w1VarI = androidx.compose.animation.core.c.i(800, 0, null, 6);
            this.f75336a = 2;
            if (androidx.compose.animation.core.b.c(this.f75337c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                this.f75336a = 3;
                if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                    Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1 w1VarI3 = androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6);
                    this.f75336a = 4;
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 2) {
            kotlin.l.b(obj);
            this.f75336a = 3;
            if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                Float f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI4 = androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6);
                this.f75336a = 4;
            }
            return coroutineSingletons;
        }
        if (i2 == 3) {
            kotlin.l.b(obj);
            Float f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            w1 w1VarI5 = androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6);
            this.f75336a = 4;
        } else if (i2 == 4) {
            kotlin.l.b(obj);
            this.f75338d.invoke();
        } else {
            if (i2 != 5) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
