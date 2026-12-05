package in.swiggy.android.widget.background.layout.compose;

import androidx.compose.animation.core.w1;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.widget.background.layout.compose.kit.BackgroundLayoutLoadingState;
import in.swiggy.android.widget.background.layout.compose.kit.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.background.layout.compose.BackgroundLayoutRenderer$Render$1$1", f = "BackgroundLayoutRenderer.kt", l = {102, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, 112}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BackgroundLayoutRenderer$Render$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68950a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f68951c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundLayoutRenderer$Render$1$1(m mVar, androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mVar;
        this.f68951c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BackgroundLayoutRenderer$Render$1$1(this.b, this.f68951c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundLayoutRenderer$Render$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r14.f68951c.f(r15, r14) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (androidx.compose.animation.core.b.c(r7, r8, r9, null, null, r14, 12) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r7.f(r14, r14) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f68950a;
        if (i2 == 0) {
            l.b(obj);
            m mVar = this.b;
            if (mVar.f69047l) {
                BackgroundLayoutLoadingState backgroundLayoutLoadingState = mVar.f69042g;
                BackgroundLayoutLoadingState backgroundLayoutLoadingState2 = BackgroundLayoutLoadingState.Ready;
                androidx.compose.animation.core.b bVar = this.f68951c;
                if (backgroundLayoutLoadingState == backgroundLayoutLoadingState2) {
                    Float f2 = new Float(1.0f);
                    w1 w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 200, null, 4);
                    this.f68950a = 2;
                } else {
                    Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f68950a = 3;
                }
            } else {
                Float f4 = new Float(1.0f);
                this.f68950a = 1;
            }
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
