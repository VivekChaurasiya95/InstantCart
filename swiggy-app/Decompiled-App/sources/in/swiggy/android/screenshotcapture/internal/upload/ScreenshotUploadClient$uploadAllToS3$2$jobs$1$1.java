package in.swiggy.android.screenshotcapture.internal.upload;

import in.swiggy.android.screenshotcapture.kit.v;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadClient$uploadAllToS3$2$jobs$1$1", f = "ScreenshotUploadClient.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/screenshotcapture/internal/upload/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/screenshotcapture/internal/upload/c;"}, k = 3, mv = {2, 2, 0})
final class ScreenshotUploadClient$uploadAllToS3$2$jobs$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63275a;
    public final /* synthetic */ Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.screenshotcapture.kit.k f63276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f63277d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotUploadClient$uploadAllToS3$2$jobs$1$1(Map map, in.swiggy.android.screenshotcapture.kit.k kVar, p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = map;
        this.f63276c = kVar;
        this.f63277d = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenshotUploadClient$uploadAllToS3$2$jobs$1$1(this.b, this.f63276c, this.f63277d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotUploadClient$uploadAllToS3$2$jobs$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63275a;
        in.swiggy.android.screenshotcapture.kit.k kVar = this.f63276c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            v vVar = (v) this.b.get(kVar.f63349a);
            if (vVar == null || vVar.getIn.juspay.hypersdk.core.PaymentConstants.URL java.lang.String().length() == 0 || vVar.getFormData().isEmpty()) {
                return new c(kVar.f63349a, new d(1, null));
            }
            File file = new File(kVar.b);
            k kVar2 = this.f63277d.b;
            String str = vVar.getIn.juspay.hypersdk.core.PaymentConstants.URL java.lang.String();
            String str2 = kVar.f63351d;
            Map formData = vVar.getFormData();
            this.f63275a = 1;
            obj = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.e.f31962c, new S3Uploader$upload$2(file, str2, str, kVar2, formData, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return new c(kVar.f63349a, (g) obj);
    }
}
