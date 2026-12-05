package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuProgressCircle$2$1", f = "MenuCartFooter.kt", l = {1452, 1456, 1457, 1459, 1461, 1469}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuProgressCircle$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34168a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f34170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f34171e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuProgressCircle$2$1(boolean z, androidx.compose.animation.core.b bVar, boolean z2, boolean z3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f34169c = bVar;
        this.f34170d = z2;
        this.f34171e = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuProgressCircle$2$1(this.b, this.f34169c, this.f34170d, this.f34171e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuProgressCircle$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r3.f(r13, r12) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r3.f(r13, r12) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (androidx.compose.animation.core.b.c(r5, r6, r7, null, null, r12, 12) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        if (r5.f(r12, r12) == r0) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34168a;
        androidx.compose.animation.core.b bVar = this.f34169c;
        switch (i2) {
            case 0:
                kotlin.l.b(obj);
                if (this.b) {
                    if (!this.f34170d) {
                        this.f34168a = 4;
                        if (kotlinx.coroutines.n.l(250L, this) != coroutineSingletons) {
                            z = this.f34171e;
                            androidx.compose.animation.core.b bVar2 = this.f34169c;
                            if (z) {
                                Float f2 = new Float(1.0f);
                                this.f34168a = 6;
                            } else {
                                Float f3 = new Float(1.0f);
                                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                                this.f34168a = 5;
                            }
                        }
                    } else {
                        this.f34168a = 2;
                        if (kotlinx.coroutines.n.l(500L, this) != coroutineSingletons) {
                            Float f4 = new Float(1.0f);
                            this.f34168a = 3;
                        }
                    }
                    break;
                } else {
                    Float f5 = new Float(1.0f);
                    this.f34168a = 1;
                    break;
                }
                return coroutineSingletons;
            case 1:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 2:
                kotlin.l.b(obj);
                Float f6 = new Float(1.0f);
                this.f34168a = 3;
                break;
            case 3:
            case 5:
            case 6:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 4:
                kotlin.l.b(obj);
                z = this.f34171e;
                androidx.compose.animation.core.b bVar3 = this.f34169c;
                if (z) {
                    Float f7 = new Float(1.0f);
                    this.f34168a = 6;
                } else {
                    Float f8 = new Float(1.0f);
                    androidx.compose.animation.core.w1 w1VarI2 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                    this.f34168a = 5;
                }
                break;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
