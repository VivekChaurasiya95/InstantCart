package in.swiggy.address.formV2.statemanagers.voiceDirections;

import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$launchTimerJobForRecording$2", f = "VoiceDirectionsHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 2, 0})
final class VoiceDirectionsHandler$launchTimerJobForRecording$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super g1>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f28098a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$launchTimerJobForRecording$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$launchTimerJobForRecording$2$1", f = "VoiceDirectionsHandler.kt", l = {302}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    @Instrumented
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ref$IntRef f28099a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f28100c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f28100c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f28100c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x002b A[Catch: Exception -> 0x0012, CancellationException -> 0x006f, TryCatch #2 {CancellationException -> 0x006f, Exception -> 0x0012, blocks: (B:6:0x000e, B:19:0x0038, B:21:0x003c, B:22:0x004c, B:14:0x0025, B:16:0x002b, B:13:0x001d), top: B:29:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: Exception -> 0x0012, CancellationException -> 0x006f, TryCatch #2 {CancellationException -> 0x006f, Exception -> 0x0012, blocks: (B:6:0x000e, B:19:0x0038, B:21:0x003c, B:22:0x004c, B:14:0x0025, B:16:0x002b, B:13:0x001d), top: B:29:0x0008 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0035 -> B:19:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r7.b
                r2 = 0
                in.swiggy.address.formV2.statemanagers.voiceDirections.f r3 = r7.f28100c
                r4 = 1
                if (r1 == 0) goto L1a
                if (r1 != r4) goto L14
                kotlin.jvm.internal.Ref$IntRef r1 = r7.f28099a
                kotlin.l.b(r8)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                goto L38
            L12:
                r7 = move-exception
                goto L52
            L14:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r7)
                return r2
            L1a:
                kotlin.l.b(r8)
                kotlin.jvm.internal.Ref$IntRef r8 = new kotlin.jvm.internal.Ref$IntRef     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r8.<init>()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r8.f87427a = r4     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r1 = r8
            L25:
                int r8 = r1.f87427a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                int r5 = r3.f28123h     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                if (r8 > r5) goto L6c
                r7.f28099a = r1     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r7.b = r4     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.n.l(r5, r7)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                if (r8 != r0) goto L38
                return r0
            L38:
                android.media.MediaRecorder r8 = r3.f28128m     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                if (r8 == 0) goto L4c
                int r8 = r1.f87427a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r3.r = r8     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                kotlinx.coroutines.flow.q0 r5 = r3.v     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                java.lang.String r8 = in.swiggy.address.formV2.statemanagers.voiceDirections.f.e(r8)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r5.getClass()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                r5.l(r2, r8)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
            L4c:
                int r8 = r1.f87427a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                int r8 = r8 + r4
                r1.f87427a = r8     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L6f
                goto L25
            L52:
                java.lang.String r8 = r7.getMessage()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Error: "
                r0.<init>(r1)
                r0.append(r8)
                java.lang.String r8 = r0.toString()
                java.lang.String r0 = "VoiceDirectionsHandler"
                com.newrelic.agent.android.instrumentation.LogInstrumentation.e(r0, r8)
                r3.g(r7)
            L6c:
                kotlin.Unit r7 = kotlin.Unit.f87273a
                return r7
            L6f:
                r7 = move-exception
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$launchTimerJobForRecording$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsHandler$launchTimerJobForRecording$2(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        VoiceDirectionsHandler$launchTimerJobForRecording$2 voiceDirectionsHandler$launchTimerJobForRecording$2 = new VoiceDirectionsHandler$launchTimerJobForRecording$2(this.b, dVar);
        voiceDirectionsHandler$launchTimerJobForRecording$2.f28098a = obj;
        return voiceDirectionsHandler$launchTimerJobForRecording$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceDirectionsHandler$launchTimerJobForRecording$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f28098a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return n.w(d0Var, null, null, new AnonymousClass1(this.b, null), 3);
    }
}
