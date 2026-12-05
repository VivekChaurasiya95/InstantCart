package in.swiggy.android.commonsui.rv;

import android.view.View;
import androidx.databinding.z;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.rv.ThreadSafeCustomRecyclerViewPool$inflateLayoutBatch$2$1", f = "ThreadSafeCustomRecyclerViewPool.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class ThreadSafeCustomRecyclerViewPool$inflateLayoutBatch$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f32335a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f32337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f32338e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadSafeCustomRecyclerViewPool$inflateLayoutBatch$2$1(View view, g gVar, int i2, BusinessLine businessLine, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f32335a = view;
        this.b = gVar;
        this.f32336c = i2;
        this.f32337d = businessLine;
        this.f32338e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ThreadSafeCustomRecyclerViewPool$inflateLayoutBatch$2$1(this.f32335a, this.b, this.f32336c, this.f32337d, this.f32338e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ThreadSafeCustomRecyclerViewPool$inflateLayoutBatch$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            z zVarA = androidx.databinding.h.a(this.f32335a);
            if (zVarA != null) {
                g.a(this.b, this.f32336c, zVarA, this.f32337d, this.f32338e);
            }
        } catch (Exception e2) {
            LogInstrumentation.d("ThreadSafeCustomRecyclerViewPool", "Error binding view: " + e2);
        } catch (NoClassDefFoundError e3) {
            LogInstrumentation.d("ThreadSafeCustomRecyclerViewPool", "Error binding view: " + e3);
        }
        return Unit.f87273a;
    }
}
