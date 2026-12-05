package in.swiggy.address.formV2.ui.voice;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.pager.h0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.address.formV2.statemanagers.common.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.ranges.r;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.ui.voice.WaveformKt$WaveFormVisualizer$1$2$1", f = "Waveform.kt", l = {101, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, 112}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class WaveformKt$WaveFormVisualizer$1$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28326a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f28327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f28328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f28329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f28330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f28331g;

    /* JADX INFO: renamed from: in.swiggy.address.formV2.ui.voice.WaveformKt$WaveFormVisualizer$1$2$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.ui.voice.WaveformKt$WaveFormVisualizer$1$2$1$1", f = "Waveform.kt", l = {91}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28332a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e0 f28333c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.animation.core.b bVar, e0 e0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f28333c = e0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f28333c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f28332a;
            if (i2 == 0) {
                l.b(obj);
                float fC = r.c(1.0f - ((Number) this.b.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                Float f2 = new Float(1.0f);
                w1 w1VarI = androidx.compose.animation.core.c.i((int) (this.f28333c.a() * 1000 * fC), 0, a0.f2464d, 2);
                Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f28332a = 1;
                if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, f3, null, this, 8) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformKt$WaveFormVisualizer$1$2$1(e0 e0Var, androidx.compose.animation.core.b bVar, h1 h1Var, int i2, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f28327c = e0Var;
        this.f28328d = bVar;
        this.f28329e = h1Var;
        this.f28330f = i2;
        this.f28331g = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        WaveformKt$WaveFormVisualizer$1$2$1 waveformKt$WaveFormVisualizer$1$2$1 = new WaveformKt$WaveFormVisualizer$1$2$1(this.f28327c, this.f28328d, this.f28329e, this.f28330f, this.f28331g, dVar);
        waveformKt$WaveFormVisualizer$1$2$1.b = obj;
        return waveformKt$WaveFormVisualizer$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaveformKt$WaveFormVisualizer$1$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r9.f(r11, r10) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
    
        if (r11.collect(r2, r10) == r1) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28326a;
        h1 h1Var = this.f28329e;
        e0 e0Var = this.f28327c;
        androidx.compose.animation.core.b bVar = this.f28328d;
        if (i2 == 0) {
            l.b(obj);
            if (!e0Var.f27979e) {
                if (e0Var.f27980f) {
                    Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.b = d0Var;
                    this.f28326a = 1;
                    if (bVar.f(f2, this) != coroutineSingletons) {
                    }
                } else if (((Number) bVar.d()).floatValue() == 1.0f) {
                    Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.b = d0Var;
                    this.f28326a = 2;
                }
                return coroutineSingletons;
            }
            n.w(d0Var, null, null, new AnonymousClass1(bVar, e0Var, null), 3);
            if (e0Var.f27978d) {
                g gVarI = i.i(t.y(new h0(this.f28330f, bVar, 7)));
                f fVar = new f(h1Var, d0Var, this.f28331g);
                this.b = null;
                this.f28326a = 3;
            }
            return Unit.f87273a;
        }
        if (i2 == 1) {
            l.b(obj);
            if (e0Var.f27978d) {
                g gVarI2 = i.i(t.y(new h0(this.f28330f, bVar, 7)));
                f fVar2 = new f(h1Var, d0Var, this.f28331g);
                this.b = null;
                this.f28326a = 3;
            }
        } else if (i2 == 2) {
            l.b(obj);
            h1Var.setValue(EmptySet.f87282a);
            if (e0Var.f27978d) {
                g gVarI3 = i.i(t.y(new h0(this.f28330f, bVar, 7)));
                f fVar3 = new f(h1Var, d0Var, this.f28331g);
                this.b = null;
                this.f28326a = 3;
            }
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
