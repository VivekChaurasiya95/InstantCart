package in.swiggy.android.screenshotcapture.internal;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.screenshotcapture.kit.CaptureTrigger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.ScreenshotCaptureManager$captureAsync$job$1", f = "ScreenshotCaptureManager.kt", l = {PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ScreenshotCaptureManager$captureAsync$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62976a;
    public final /* synthetic */ in.swiggy.android.screenshotcapture.kit.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f62977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f62978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCaptureManager$captureAsync$job$1(in.swiggy.android.screenshotcapture.kit.b bVar, b bVar2, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f62977c = bVar2;
        this.f62978d = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenshotCaptureManager$captureAsync$job$1(this.b, this.f62977c, this.f62978d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotCaptureManager$captureAsync$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r9 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62976a;
        b bVar = this.f62977c;
        in.swiggy.android.screenshotcapture.kit.b bVar2 = this.b;
        if (i2 == 0) {
            l.b(obj);
            if (bVar2.b == CaptureTrigger.LIFECYCLE) {
                long j2 = bVar.f62998a.a().w;
                this.f62976a = 1;
                if (n.l(j2, this) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.android.screenshotcapture.kit.f fVar = (in.swiggy.android.screenshotcapture.kit.f) obj;
        Function1 function1 = this.f62978d;
        if (function1 != null) {
            function1.invoke(fVar);
        }
        return Unit.f87273a;
        this.f62976a = 2;
        obj = bVar.a(bVar2, this);
    }
}
