package in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable;

import androidx.compose.animation.core.w;
import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import com.google.mlkit.common.MlKitException;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable.FabButtonWithTextCurveWidgetKt$FabButtonWithTextCurveWidget$2$1", f = "FabButtonWithTextCurveWidget.kt", l = {PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, 110}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FabButtonWithTextCurveWidgetKt$FabButtonWithTextCurveWidget$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82841a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f82842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f82843d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FabButtonWithTextCurveWidgetKt$FabButtonWithTextCurveWidget$2$1(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f82842c = bVar2;
        this.f82843d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FabButtonWithTextCurveWidgetKt$FabButtonWithTextCurveWidget$2$1(this.b, this.f82842c, this.f82843d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FabButtonWithTextCurveWidgetKt$FabButtonWithTextCurveWidget$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a8 A[PHI: r9 r11 r12
  0x00a8: PHI (r9v4 int) = (r9v3 int), (r9v8 int) binds: [B:25:0x00a5, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r11v4 float) = (r11v3 float), (r11v7 float) binds: [B:25:0x00a5, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r12v4 androidx.compose.animation.core.w) = (r12v3 androidx.compose.animation.core.w), (r12v8 androidx.compose.animation.core.w) binds: [B:25:0x00a5, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7 A[PHI: r9 r12
  0x00b7: PHI (r9v5 int) = (r9v4 int), (r9v9 int) binds: [B:28:0x00b4, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]
  0x00b7: PHI (r12v5 androidx.compose.animation.core.w) = (r12v4 androidx.compose.animation.core.w), (r12v9 androidx.compose.animation.core.w) binds: [B:28:0x00b4, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d1, code lost:
    
        if (androidx.compose.animation.core.b.c(r19.b, r1, r2, null, null, r19, 12) == r7) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        w wVar;
        float f2;
        Float f3;
        w1 w1VarI;
        Float f4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f82841a;
        androidx.compose.animation.core.b bVar = this.f82842c;
        h1 h1Var = this.f82843d;
        if (i3 == 0) {
            l.b(obj);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                this.f82841a = 1;
                i2 = 0;
                wVar = null;
                f2 = 0.0f;
                if (androidx.compose.animation.core.b.c(this.b, f5, w1VarI2, null, null, this, 12) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return Unit.f87273a;
        }
        if (i3 == 1) {
            l.b(obj);
            f2 = 0.0f;
            i2 = 0;
            wVar = null;
        } else {
            if (i3 == 2) {
                l.b(obj);
                f2 = 0.0f;
                i2 = 0;
                wVar = null;
                f3 = new Float(360.0f);
                w1VarI = androidx.compose.animation.core.c.i(700, i2, wVar, 6);
                this.f82841a = 3;
                if (androidx.compose.animation.core.b.c(this.f82842c, f3, w1VarI, null, null, this, 12) != coroutineSingletons) {
                    f4 = new Float(f2);
                    this.f82841a = 4;
                    if (bVar.f(f4, this) != coroutineSingletons) {
                        Float f6 = new Float(1.0f);
                        w1 w1VarI3 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, i2, wVar, 6);
                        this.f82841a = 5;
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                l.b(obj);
                f2 = 0.0f;
                i2 = 0;
                wVar = null;
                f4 = new Float(f2);
                this.f82841a = 4;
                if (bVar.f(f4, this) != coroutineSingletons) {
                    Float f7 = new Float(1.0f);
                    w1 w1VarI4 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, i2, wVar, 6);
                    this.f82841a = 5;
                }
                return coroutineSingletons;
            }
            if (i3 == 4) {
                l.b(obj);
                i2 = 0;
                wVar = null;
                Float f8 = new Float(1.0f);
                w1 w1VarI5 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, i2, wVar, 6);
                this.f82841a = 5;
            } else {
                if (i3 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        }
        h1Var.setValue(Boolean.FALSE);
        return Unit.f87273a;
        Float f9 = new Float(f2);
        this.f82841a = 2;
        if (bVar.f(f9, this) != coroutineSingletons) {
            f3 = new Float(360.0f);
            w1VarI = androidx.compose.animation.core.c.i(700, i2, wVar, 6);
            this.f82841a = 3;
            if (androidx.compose.animation.core.b.c(this.f82842c, f3, w1VarI, null, null, this, 12) != coroutineSingletons) {
                f4 = new Float(f2);
                this.f82841a = 4;
                if (bVar.f(f4, this) != coroutineSingletons) {
                    Float f10 = new Float(1.0f);
                    w1 w1VarI6 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, i2, wVar, 6);
                    this.f82841a = 5;
                }
            }
        }
        return coroutineSingletons;
    }
}
