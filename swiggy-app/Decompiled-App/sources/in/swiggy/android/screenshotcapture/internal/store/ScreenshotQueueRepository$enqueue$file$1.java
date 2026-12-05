package in.swiggy.android.screenshotcapture.internal.store;

import android.app.Application;
import defpackage.w;
import in.swiggy.android.screenshotcapture.kit.ImageFormat;
import in.swiggy.android.screenshotcapture.kit.q;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.store.ScreenshotQueueRepository$enqueue$file$1", f = "ScreenshotQueueRepository.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/io/File;"}, k = 3, mv = {2, 2, 0})
final class ScreenshotQueueRepository$enqueue$file$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super File>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f63167a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f63168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageFormat f63169d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotQueueRepository$enqueue$file$1(i iVar, q qVar, byte[] bArr, ImageFormat imageFormat, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63167a = iVar;
        this.b = qVar;
        this.f63168c = bArr;
        this.f63169d = imageFormat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenshotQueueRepository$enqueue$file$1(this.f63167a, this.b, this.f63168c, this.f63169d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotQueueRepository$enqueue$file$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        com.moengage.core.internal.utils.f fVar = this.f63167a.b;
        String str = this.b.f63362a;
        str.getClass();
        byte[] bArr = this.f63168c;
        bArr.getClass();
        ImageFormat imageFormat = this.f63169d;
        imageFormat.getClass();
        File file = new File(((Application) fVar.f24608a).getFilesDir(), "screenshots");
        file.mkdirs();
        File file2 = new File(file, w.m(str, CLConstants.DOT_SALT_DELIMETER, imageFormat.getFileExtension()));
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            return file2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
