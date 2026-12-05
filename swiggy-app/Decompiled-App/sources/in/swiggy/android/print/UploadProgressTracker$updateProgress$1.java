package in.swiggy.android.print;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.UploadProgressTracker$updateProgress$1", f = "UploadProgressTracker.kt", l = {43, 56, 59}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UploadProgressTracker$updateProgress$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62306a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$IntRef f62308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f62309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f62310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f62311g;

    /* JADX INFO: renamed from: in.swiggy.android.print.UploadProgressTracker$updateProgress$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.UploadProgressTracker$updateProgress$1$1", f = "UploadProgressTracker.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f62312a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(x xVar, int i2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f62312a = xVar;
            this.b = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f62312a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            this.f62312a.f62347a.setValue(new Integer(this.b));
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.print.UploadProgressTracker$updateProgress$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.UploadProgressTracker$updateProgress$1$2", f = "UploadProgressTracker.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f62313a;
        public final /* synthetic */ Ref$IntRef b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(x xVar, Ref$IntRef ref$IntRef, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f62313a = xVar;
            this.b = ref$IntRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f62313a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            this.f62313a.f62347a.setValue(new Integer(this.b.f87427a));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadProgressTracker$updateProgress$1(x xVar, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62310f = xVar;
        this.f62311g = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UploadProgressTracker$updateProgress$1(this.f62310f, this.f62311g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UploadProgressTracker$updateProgress$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:8:0x001a, B:32:0x0083, B:34:0x0087, B:38:0x00a9, B:13:0x0031, B:14:0x0036, B:26:0x0075, B:17:0x003d, B:19:0x0048, B:21:0x004e, B:23:0x005f, B:31:0x007c), top: B:45:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (kotlinx.coroutines.n.l(20, r11) == r0) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00b9 -> B:9:0x001d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        int iD;
        Ref$IntRef ref$IntRef;
        Ref$IntRef ref$IntRef2;
        int i2;
        int i3;
        int i4;
        int i5;
        kotlinx.coroutines.android.d dVar;
        AnonymousClass2 anonymousClass2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = this.f62309e;
        x xVar = this.f62310f;
        int i7 = 1;
        try {
            if (i6 == 0) {
                kotlin.l.b(obj);
                Integer num = (Integer) xVar.f62347a.getValue();
                iIntValue = num != null ? num.intValue() : 0;
                iD = kotlin.ranges.r.d(this.f62311g, 0, 100);
                if (Math.abs(iIntValue - iD) > 5) {
                    if (iD <= iIntValue) {
                        i7 = -1;
                    }
                    ref$IntRef = new Ref$IntRef();
                    ref$IntRef.f87427a = iIntValue;
                    i5 = ref$IntRef.f87427a;
                    if (i5 != iD) {
                        ref$IntRef.f87427a = i5 + i7;
                        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                        dVar = kotlinx.coroutines.internal.m.f88127a;
                        anonymousClass2 = new AnonymousClass2(xVar, ref$IntRef, null);
                        this.f62308d = ref$IntRef;
                        this.f62306a = iIntValue;
                        this.b = iD;
                        this.f62307c = i7;
                        this.f62309e = 2;
                        if (kotlinx.coroutines.n.D(dVar, anonymousClass2, this) == coroutineSingletons) {
                            int i8 = i7;
                            i3 = iD;
                            i4 = i8;
                            ref$IntRef2 = ref$IntRef;
                            i2 = iIntValue;
                            this.f62308d = ref$IntRef2;
                            this.f62306a = i2;
                            this.b = i3;
                            this.f62307c = i4;
                            this.f62309e = 3;
                        }
                    }
                    return Unit.f87273a;
                }
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(xVar, iD, null);
                this.f62306a = iIntValue;
                this.b = iD;
                this.f62309e = 1;
                if (kotlinx.coroutines.n.D(dVar2, anonymousClass1, this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i6 != 1) {
                if (i6 == 2) {
                    i4 = this.f62307c;
                    i3 = this.b;
                    i2 = this.f62306a;
                    ref$IntRef2 = this.f62308d;
                    kotlin.l.b(obj);
                    this.f62308d = ref$IntRef2;
                    this.f62306a = i2;
                    this.b = i3;
                    this.f62307c = i4;
                    this.f62309e = 3;
                } else {
                    if (i6 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i4 = this.f62307c;
                    i3 = this.b;
                    i2 = this.f62306a;
                    ref$IntRef2 = this.f62308d;
                    kotlin.l.b(obj);
                }
                int i9 = i3;
                i7 = i4;
                iD = i9;
                iIntValue = i2;
                ref$IntRef = ref$IntRef2;
                i5 = ref$IntRef.f87427a;
                if (i5 != iD) {
                    ref$IntRef.f87427a = i5 + i7;
                    kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                    dVar = kotlinx.coroutines.internal.m.f88127a;
                    anonymousClass2 = new AnonymousClass2(xVar, ref$IntRef, null);
                    this.f62308d = ref$IntRef;
                    this.f62306a = iIntValue;
                    this.b = iD;
                    this.f62307c = i7;
                    this.f62309e = 2;
                    if (kotlinx.coroutines.n.D(dVar, anonymousClass2, this) == coroutineSingletons) {
                        int i10 = i7;
                        i3 = iD;
                        i4 = i10;
                        ref$IntRef2 = ref$IntRef;
                        i2 = iIntValue;
                        this.f62308d = ref$IntRef2;
                        this.f62306a = i2;
                        this.b = i3;
                        this.f62307c = i4;
                        this.f62309e = 3;
                    }
                    return coroutineSingletons;
                }
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            return Unit.f87273a;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("UploadProgressTracker", e2);
        }
    }
}
