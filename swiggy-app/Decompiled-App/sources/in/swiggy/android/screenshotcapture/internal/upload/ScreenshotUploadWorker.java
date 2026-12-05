package in.swiggy.android.screenshotcapture.internal.upload;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import in.juspay.hyper.constants.LogCategory;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/screenshotcapture/internal/upload/ScreenshotUploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "params", "Lin/swiggy/android/screenshotcapture/kit/n;", "flusher", "Lin/swiggy/android/screenshotcapture/internal/config/a;", "configProvider", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/screenshotcapture/kit/n;Lin/swiggy/android/screenshotcapture/internal/config/a;)V", "screenshot-capture"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScreenshotUploadWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.kit.n f63278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.config.a f63279h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.screenshotcapture.kit.n nVar, @NotNull in.swiggy.android.screenshotcapture.internal.config.a aVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        nVar.getClass();
        aVar.getClass();
        this.f63278g = nVar;
        this.f63279h = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(kotlin.coroutines.d dVar) {
        ScreenshotUploadWorker$doWork$1 screenshotUploadWorker$doWork$1;
        if (dVar instanceof ScreenshotUploadWorker$doWork$1) {
            screenshotUploadWorker$doWork$1 = (ScreenshotUploadWorker$doWork$1) dVar;
            int i2 = screenshotUploadWorker$doWork$1.f63281c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotUploadWorker$doWork$1.f63281c = i2 - Integer.MIN_VALUE;
            } else {
                screenshotUploadWorker$doWork$1 = new ScreenshotUploadWorker$doWork$1(this, (ContinuationImpl) dVar);
            }
        } else {
            screenshotUploadWorker$doWork$1 = new ScreenshotUploadWorker$doWork$1(this, (ContinuationImpl) dVar);
        }
        Object objD = screenshotUploadWorker$doWork$1.f63280a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotUploadWorker$doWork$1.f63281c;
        try {
            if (i3 == 0) {
                kotlin.l.b(objD);
                screenshotUploadWorker$doWork$1.f63281c = 1;
                objD = d(screenshotUploadWorker$doWork$1);
                if (objD == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objD);
            }
            return (androidx.work.p) objD;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            return new androidx.work.n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0067 -> B:27:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker$drainQueue$1
            if (r0 == 0) goto L13
            r0 = r9
            in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker$drainQueue$1 r0 = (in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker$drainQueue$1) r0
            int r1 = r0.f63285e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f63285e = r1
            goto L18
        L13:
            in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker$drainQueue$1 r0 = new in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker$drainQueue$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f63283c
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f63285e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            int r2 = r0.b
            int r5 = r0.f63282a
            kotlin.l.b(r9)
            goto L6a
        L2c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            return r3
        L32:
            kotlin.l.b(r9)
            in.swiggy.android.screenshotcapture.internal.config.a r9 = r8.f63279h
            in.swiggy.android.screenshotcapture.kit.a r9 = r9.a()
            boolean r9 = r9.f63315a
            if (r9 != 0) goto L44
            androidx.work.o r8 = androidx.work.p.b()
            return r8
        L44:
            int r9 = r8.getRunAttemptCount()
            r2 = 2
            if (r9 < r2) goto L50
            androidx.work.o r8 = androidx.work.p.b()
            return r8
        L50:
            r9 = 0
            r2 = 10
            r5 = r2
            r2 = r9
        L55:
            if (r2 >= r5) goto L9c
            in.swiggy.android.screenshotcapture.kit.FlushReason r9 = in.swiggy.android.screenshotcapture.kit.FlushReason.BACKGROUND_WORK
            r0.f63282a = r5
            r0.b = r2
            r0.f63285e = r4
            in.swiggy.android.screenshotcapture.kit.n r6 = r8.f63278g
            in.swiggy.android.screenshotcapture.internal.upload.n r6 = (in.swiggy.android.screenshotcapture.internal.upload.n) r6
            java.lang.Object r9 = r6.c(r9, r0)
            if (r9 != r1) goto L6a
            return r1
        L6a:
            in.swiggy.android.screenshotcapture.kit.h r9 = (in.swiggy.android.screenshotcapture.kit.h) r9
            in.swiggy.android.screenshotcapture.kit.FlushOutcome r6 = r9.a()
            int[] r7 = in.swiggy.android.screenshotcapture.internal.upload.r.f63313a
            int r6 = r6.ordinal()
            r6 = r7[r6]
            switch(r6) {
                case 1: goto L8a;
                case 2: goto L85;
                case 3: goto L85;
                case 4: goto L7f;
                case 5: goto L7f;
                case 6: goto L7f;
                default: goto L7b;
            }
        L7b:
            androidx.work.impl.model.p.j()
            return r3
        L7f:
            androidx.work.n r9 = new androidx.work.n
            r9.<init>()
            goto L97
        L85:
            androidx.work.o r9 = androidx.work.p.b()
            goto L97
        L8a:
            int r9 = r9.b()
            if (r9 <= 0) goto L92
            r9 = r3
            goto L97
        L92:
            androidx.work.n r9 = new androidx.work.n
            r9.<init>()
        L97:
            if (r9 == 0) goto L9a
            return r9
        L9a:
            int r2 = r2 + r4
            goto L55
        L9c:
            androidx.work.n r8 = new androidx.work.n
            r8.<init>()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker.d(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
