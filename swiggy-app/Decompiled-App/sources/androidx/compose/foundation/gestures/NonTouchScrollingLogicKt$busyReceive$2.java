package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.NonTouchScrollingLogicKt$busyReceive$2", f = "NonTouchScrollingLogic.kt", l = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class NonTouchScrollingLogicKt$busyReceive$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3188a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.e f3189c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonTouchScrollingLogicKt$busyReceive$2(kotlinx.coroutines.channels.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3189c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        NonTouchScrollingLogicKt$busyReceive$2 nonTouchScrollingLogicKt$busyReceive$2 = new NonTouchScrollingLogicKt$busyReceive$2(this.f3189c, dVar);
        nonTouchScrollingLogicKt$busyReceive$2.b = obj;
        return nonTouchScrollingLogicKt$busyReceive$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NonTouchScrollingLogicKt$busyReceive$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        kotlinx.coroutines.g1 g1Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f3188a;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g1Var = (kotlinx.coroutines.g1) this.b;
            try {
                kotlin.l.b(obj);
                g1Var.e(null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                g1Var.e(null);
                throw th;
            }
        }
        kotlin.l.b(obj);
        u1 u1VarW = kotlinx.coroutines.n.w((kotlinx.coroutines.d0) this.b, null, null, new NonTouchScrollingLogicKt$busyReceive$2$job$1(2, null), 3);
        try {
            kotlinx.coroutines.channels.e eVar = this.f3189c;
            this.b = u1VarW;
            this.f3188a = 1;
            Object objL = eVar.l(this);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objL;
            g1Var = u1VarW;
            g1Var.e(null);
            return obj;
        } catch (Throwable th3) {
            th = th3;
            g1Var = u1VarW;
            g1Var.e(null);
            throw th;
        }
    }
}
