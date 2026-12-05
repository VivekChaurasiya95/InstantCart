package in.swiggy.android.tejas.print.usecase;

import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.tejas.commons.error.n;
import in.swiggy.android.tejas.print.data.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.print.usecase.ValidateDocumentUseCase$execute$1$jobWithTimeout$1", f = "ValidateDocumentUseCase.kt", l = {30}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ValidateDocumentUseCase$execute$1$jobWithTimeout$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {
    final /* synthetic */ h $$this$flow;
    final /* synthetic */ g0 $requestBody;
    final /* synthetic */ Ref$ObjectRef<n> $validationError;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.print.usecase.ValidateDocumentUseCase$execute$1$jobWithTimeout$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.print.usecase.ValidateDocumentUseCase$execute$1$jobWithTimeout$1$1", f = "ValidateDocumentUseCase.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888, 77}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {
        final /* synthetic */ h $$this$flow;
        final /* synthetic */ g0 $requestBody;
        final /* synthetic */ Ref$ObjectRef<n> $validationError;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, g0 g0Var, Ref$ObjectRef ref$ObjectRef, h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.this$0 = eVar;
            this.$requestBody = g0Var;
            this.$validationError = ref$ObjectRef;
            this.$$this$flow = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.this$0, this.$requestBody, this.$validationError, this.$$this$flow, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0030 A[Catch: Exception -> 0x0019, TRY_ENTER, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0015, B:17:0x0030, B:20:0x0057, B:23:0x005c, B:14:0x0029), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:19:0x0056  */
        /* JADX WARN: Code duplicated, block: B:20:0x0057 A[Catch: Exception -> 0x0019, PHI: r1
  0x0057: PHI (r1v1 kotlin.jvm.internal.Ref$BooleanRef) = (r1v3 kotlin.jvm.internal.Ref$BooleanRef), (r1v5 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:18:0x0054, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0015, B:17:0x0030, B:20:0x0057, B:23:0x005c, B:14:0x0029), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x005b  */
        /* JADX WARN: Code duplicated, block: B:23:0x005c A[Catch: Exception -> 0x0019, TRY_LEAVE, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x0015, B:17:0x0030, B:20:0x0057, B:23:0x005c, B:14:0x0029), top: B:32:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0068 -> B:17:0x0030). Please report as a decompilation issue!!! */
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
                int r1 = r7.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.L$1
                kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref$BooleanRef) r1
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.flow.g r1 = (kotlinx.coroutines.flow.g) r1
                kotlin.l.b(r8)     // Catch: java.lang.Exception -> L19
                goto L30
            L19:
                r8 = move-exception
                goto L6b
            L1b:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r7)
                return r4
            L21:
                java.lang.Object r1 = r7.L$1
                kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref$BooleanRef) r1
                java.lang.Object r5 = r7.L$0
                kotlinx.coroutines.flow.g r5 = (kotlinx.coroutines.flow.g) r5
                kotlin.l.b(r8)     // Catch: java.lang.Exception -> L19
                goto L57
            L2d:
                kotlin.l.b(r8)
            L30:
                in.swiggy.android.tejas.print.usecase.e r8 = r7.this$0     // Catch: java.lang.Exception -> L19
                in.swiggy.android.tejas.print.repository.a r8 = in.swiggy.android.tejas.print.usecase.e.c(r8)     // Catch: java.lang.Exception -> L19
                in.swiggy.android.tejas.print.data.g0 r1 = r7.$requestBody     // Catch: java.lang.Exception -> L19
                in.swiggy.android.tejas.print.repository.b r8 = (in.swiggy.android.tejas.print.repository.b) r8     // Catch: java.lang.Exception -> L19
                kotlinx.coroutines.flow.g r8 = r8.d(r1)     // Catch: java.lang.Exception -> L19
                kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch: java.lang.Exception -> L19
                r1.<init>()     // Catch: java.lang.Exception -> L19
                in.swiggy.android.tejas.print.usecase.d r5 = new in.swiggy.android.tejas.print.usecase.d     // Catch: java.lang.Exception -> L19
                kotlinx.coroutines.flow.h r6 = r7.$$this$flow     // Catch: java.lang.Exception -> L19
                r5.<init>(r1, r6)     // Catch: java.lang.Exception -> L19
                r7.L$0 = r4     // Catch: java.lang.Exception -> L19
                r7.L$1 = r1     // Catch: java.lang.Exception -> L19
                r7.label = r3     // Catch: java.lang.Exception -> L19
                java.lang.Object r8 = r8.collect(r5, r7)     // Catch: java.lang.Exception -> L19
                if (r8 != r0) goto L57
                goto L6a
            L57:
                boolean r8 = r1.f87424a     // Catch: java.lang.Exception -> L19
                if (r8 != 0) goto L5c
                goto L7a
            L5c:
                r7.L$0 = r4     // Catch: java.lang.Exception -> L19
                r7.L$1 = r4     // Catch: java.lang.Exception -> L19
                r7.label = r2     // Catch: java.lang.Exception -> L19
                r5 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r8 = kotlinx.coroutines.n.l(r5, r7)     // Catch: java.lang.Exception -> L19
                if (r8 != r0) goto L30
            L6a:
                return r0
            L6b:
                kotlin.jvm.internal.Ref$ObjectRef<in.swiggy.android.tejas.commons.error.n> r7 = r7.$validationError
                in.swiggy.android.tejas.commons.error.n r0 = new in.swiggy.android.tejas.commons.error.n
                boolean r8 = r8 instanceof kotlinx.coroutines.TimeoutCancellationException
                if (r8 == 0) goto L75
                java.lang.String r4 = "timeout"
            L75:
                r0.<init>(r4)
                r7.f87429a = r0
            L7a:
                kotlin.Unit r7 = kotlin.Unit.f87273a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.tejas.print.usecase.ValidateDocumentUseCase$execute$1$jobWithTimeout$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidateDocumentUseCase$execute$1$jobWithTimeout$1(e eVar, g0 g0Var, Ref$ObjectRef ref$ObjectRef, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.this$0 = eVar;
        this.$requestBody = g0Var;
        this.$validationError = ref$ObjectRef;
        this.$$this$flow = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ValidateDocumentUseCase$execute$1$jobWithTimeout$1(this.this$0, this.$requestBody, this.$validationError, this.$$this$flow, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ValidateDocumentUseCase$execute$1$jobWithTimeout$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$requestBody, this.$validationError, this.$$this$flow, null);
            this.label = 1;
            if (kotlinx.coroutines.n.A(anonymousClass1, this) == coroutineSingletons) {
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
