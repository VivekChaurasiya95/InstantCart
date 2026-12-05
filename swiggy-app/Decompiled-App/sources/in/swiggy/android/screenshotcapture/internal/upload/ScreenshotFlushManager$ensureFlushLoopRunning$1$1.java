package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager$ensureFlushLoopRunning$1$1", f = "ScreenshotFlushManager.kt", l = {138, 139}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ScreenshotFlushManager$ensureFlushLoopRunning$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63229a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f63230c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$ensureFlushLoopRunning$1$1(n nVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63230c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScreenshotFlushManager$ensureFlushLoopRunning$1$1 screenshotFlushManager$ensureFlushLoopRunning$1$1 = new ScreenshotFlushManager$ensureFlushLoopRunning$1$1(this.f63230c, dVar);
        screenshotFlushManager$ensureFlushLoopRunning$1$1.b = obj;
        return screenshotFlushManager$ensureFlushLoopRunning$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotFlushManager$ensureFlushLoopRunning$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0042 -> B:11:0x0021). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.b
            kotlinx.coroutines.d0 r0 = (kotlinx.coroutines.d0) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.f63229a
            in.swiggy.android.screenshotcapture.internal.upload.n r3 = r8.f63230c
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1e
            if (r2 == r5) goto L1a
            if (r2 != r4) goto L13
            goto L1e
        L13:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L1a:
            kotlin.l.b(r9)
            goto L3a
        L1e:
            kotlin.l.b(r9)
        L21:
            boolean r9 = kotlinx.coroutines.n.u(r0)
            if (r9 == 0) goto L45
            in.swiggy.android.screenshotcapture.internal.config.a r9 = r3.f63301c
            in.swiggy.android.screenshotcapture.kit.a r9 = r9.a()
            long r6 = r9.s
            r8.b = r0
            r8.f63229a = r5
            java.lang.Object r9 = kotlinx.coroutines.n.l(r6, r8)
            if (r9 != r1) goto L3a
            goto L44
        L3a:
            r8.b = r0
            r8.f63229a = r4
            java.lang.Object r9 = in.swiggy.android.screenshotcapture.internal.upload.n.a(r3, r8)
            if (r9 != r1) goto L21
        L44:
            return r1
        L45:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager$ensureFlushLoopRunning$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
