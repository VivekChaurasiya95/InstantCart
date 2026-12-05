package in.swiggy.android.compose.screen.host;

import android.os.SystemClock;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$syncBrandPagesPlayback$1", f = "MenuComposeViewModel.kt", l = {2208}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$syncBrandPagesPlayback$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f34407a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pb f34408c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$syncBrandPagesPlayback$1(pb pbVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34408c = pbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$syncBrandPagesPlayback$1(this.f34408c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$syncBrandPagesPlayback$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jElapsedRealtime;
        pb pbVar = this.f34408c;
        kotlinx.coroutines.flow.q0 q0Var = pbVar.r2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f34407a = jElapsedRealtime;
            this.b = 1;
            if (kotlinx.coroutines.n.l(50L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jElapsedRealtime = this.f34407a;
            kotlin.l.b(obj);
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime2 - jElapsedRealtime;
        if (j2 < 0) {
            j2 = 0;
        }
        m8 m8Var = (m8) q0Var.getValue();
        List list = m8Var.f35242a;
        int i3 = m8Var.b;
        c8 c8Var = (c8) CollectionsKt.W(i3, list);
        if (c8Var != null) {
            return Unit.f87273a;
        }
        if (m8Var.f35243c || !m8Var.f35244d || !c8Var.f34745j) {
            return Unit.f87273a;
        }
        long j3 = c8Var.f34743h + j2;
        float fC = kotlin.ranges.r.c((j2 / c8Var.f34742g) + c8Var.f34744i, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        m8 m8VarA = m8.a(m8Var, s0.G(m8Var.f35242a, i3, c8.a(c8Var, 0L, j3, fC, 639)), 0, false, false, 0, 0, 62);
        q0Var.getClass();
        q0Var.l(null, m8VarA);
        if (fC >= 1.0f) {
            pbVar.b4(1);
            return Unit.f87273a;
        }
        jElapsedRealtime = jElapsedRealtime2;
        this.f34407a = jElapsedRealtime;
        this.b = 1;
        if (kotlinx.coroutines.n.l(50L, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        long j4 = jElapsedRealtime3 - jElapsedRealtime;
        if (j4 < 0) {
            j4 = 0;
        }
        m8 m8Var2 = (m8) q0Var.getValue();
        List list2 = m8Var2.f35242a;
        int i4 = m8Var2.b;
        c8 c8Var2 = (c8) CollectionsKt.W(i4, list2);
        if (c8Var2 != null) {
            return Unit.f87273a;
        }
        if (m8Var2.f35243c) {
        }
        return Unit.f87273a;
    }
}
