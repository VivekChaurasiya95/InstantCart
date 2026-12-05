package in.swiggy.android.dorestaurantdetail.viewmodels;

import coil.f;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1", f = "DineoutRestaurantDetailViewModel.kt", l = {664}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47249a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f47250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f47251d;

    /* JADX INFO: renamed from: in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1", f = "DineoutRestaurantDetailViewModel.kt", l = {689}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b0 f47252a;
        public c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f47253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f47255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f47256f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f47257g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f47258h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ f f47259i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ c f47260j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i2, f fVar, c cVar, d dVar) {
            super(2, dVar);
            this.f47258h = i2;
            this.f47259i = fVar;
            this.f47260j = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f47258h, this.f47259i, this.f47260j, dVar);
            anonymousClass1.f47257g = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0034  */
        /* JADX WARN: Code duplicated, block: B:12:0x0051 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004f -> B:13:0x0052). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = r11.f47257g
                kotlinx.coroutines.d0 r0 = (kotlinx.coroutines.d0) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r11.f47256f
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L22
                if (r2 != r4) goto L1c
                int r2 = r11.f47254d
                long r5 = r11.f47255e
                int r7 = r11.f47253c
                in.swiggy.android.dorestaurantdetail.viewmodels.c r8 = r11.b
                kotlinx.coroutines.b0 r9 = r11.f47252a
                kotlin.l.b(r12)
                goto L52
            L1c:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r11)
                return r3
            L22:
                kotlin.l.b(r12)
                r12 = 0
                int r2 = r11.f47258h
                coil.f r5 = r11.f47259i
                r6 = 1000(0x3e8, double:4.94E-321)
                in.swiggy.android.dorestaurantdetail.viewmodels.c r8 = r11.f47260j
                r9 = r5
                r5 = r6
                r7 = r2
                r2 = r12
            L32:
                if (r2 >= r7) goto L54
                in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1 r12 = new in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1
                r12.<init>(r8, r3)
                r10 = 2
                kotlinx.coroutines.n.w(r0, r9, r3, r12, r10)
                r11.f47257g = r0
                r11.f47252a = r9
                r11.b = r8
                r11.f47253c = r7
                r11.f47255e = r5
                r11.f47254d = r2
                r11.f47256f = r4
                java.lang.Object r12 = kotlinx.coroutines.n.l(r5, r11)
                if (r12 != r1) goto L52
                return r1
            L52:
                int r2 = r2 + r4
                goto L32
            L54:
                kotlin.Unit r11 = kotlin.Unit.f87273a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1(int i2, f fVar, c cVar, d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f47250c = fVar;
        this.f47251d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1(this.b, this.f47250c, this.f47251d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47249a;
        if (i2 == 0) {
            l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f47250c, this.f47251d, null);
            this.f47249a = 1;
            if (n.A(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
