package in.swiggy.android.feature.inAppUpi;

import in.swiggy.android.commons.exceptions.SwiggyInternalErrorException;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.inAppUpi.InAppUPIManager$saveGstResponseHandling$2", f = "InAppUPIManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/b;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class InAppUPIManager$saveGstResponseHandling$2 extends SuspendLambda implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49189a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.inappupi.b f49190c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppUPIManager$saveGstResponseHandling$2(e eVar, in.swiggy.android.tejas.feature.inappupi.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f49190c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InAppUPIManager$saveGstResponseHandling$2 inAppUPIManager$saveGstResponseHandling$2 = new InAppUPIManager$saveGstResponseHandling$2(this.b, this.f49190c, dVar);
        inAppUPIManager$saveGstResponseHandling$2.f49189a = obj;
        return inAppUPIManager$saveGstResponseHandling$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InAppUPIManager$saveGstResponseHandling$2) create((f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws SwiggyInternalErrorException {
        f fVar = (f) this.f49189a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (fVar instanceof h) {
            String strB = this.f49190c.b();
            strB.getClass();
            com.facebook.appevents.internal.e.P(this.b.c(), "android_in_app_upi_gst_hash", strB);
        } else if ((fVar instanceof g) && (((g) fVar).a() instanceof in.swiggy.android.tejas.commons.error.g)) {
            throw new SwiggyInternalErrorException(null);
        }
        return Unit.f87273a;
    }
}
