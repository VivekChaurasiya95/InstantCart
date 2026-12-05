package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.widgetvm.TrackStatusWidgetViewModel$animateScaleAndOpacity$1", f = "TrackStatusWidgetViewModel.kt", l = {453, 474}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackStatusWidgetViewModel$animateScaleAndOpacity$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f67632a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f67634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackStatusWidgetViewModel$animateScaleAndOpacity$1(d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67634d = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackStatusWidgetViewModel$animateScaleAndOpacity$1(this.f67634d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackStatusWidgetViewModel$animateScaleAndOpacity$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (kotlinx.coroutines.n.l(r3, r12) == r2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009e, code lost:
    
        if (kotlinx.coroutines.n.l(6, r12) == r2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        return r2;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009e -> B:31:0x00a1). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j2;
        long j3;
        int i2;
        d0 d0Var = this.f67634d;
        ObservableInt observableInt = d0Var.L;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f67633c;
        if (i3 != 0) {
            if (i3 == 1) {
                j2 = this.f67632a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.b;
                j3 = this.f67632a;
                kotlin.l.b(obj);
            }
            if (i2 == 50) {
                return Unit.f87273a;
            }
            i2++;
            float f2 = i2;
            float f3 = f2 / 50.0f;
            float f4 = (1.0f * f3) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            d0Var.J.f(((-6.0f) * f3) + 7.0f);
            d0Var.K.f(f4);
            if (i2 == 47) {
                observableInt.f(4);
                d0Var.M.f(0);
                d0Var.N.f(true);
            }
            d0Var.Q.f(((100.0f - f2) / 100.0f) * (-15.0f));
            this.f67632a = j3;
            this.b = i2;
            this.f67633c = 2;
        } else {
            kotlin.l.b(obj);
            if (d0Var.E.b) {
                in.swiggy.android.track.v4.data.statuswidget.model.i iVar = d0Var.f67670d.f66656c;
                String str = iVar != null ? iVar.f66629h : null;
                if (str == null || str.length() == 0) {
                    j2 = 2800;
                } else {
                    j2 = 5500;
                }
            } else {
                j2 = 2800;
            }
            this.f67632a = j2;
            this.f67633c = 1;
        }
        observableInt.f(0);
        d0Var.d4();
        j3 = j2;
        i2 = 0;
        float f5 = i2;
        float f6 = f5 / 50.0f;
        float f7 = (1.0f * f6) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        d0Var.J.f(((-6.0f) * f6) + 7.0f);
        d0Var.K.f(f7);
        if (i2 == 47) {
            observableInt.f(4);
            d0Var.M.f(0);
            d0Var.N.f(true);
        }
        d0Var.Q.f(((100.0f - f5) / 100.0f) * (-15.0f));
        this.f67632a = j3;
        this.b = i2;
        this.f67633c = 2;
    }
}
