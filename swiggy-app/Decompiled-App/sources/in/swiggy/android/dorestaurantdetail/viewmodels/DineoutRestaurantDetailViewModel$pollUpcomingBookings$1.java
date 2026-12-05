package in.swiggy.android.dorestaurantdetail.viewmodels;

import coil.f;
import defpackage.e;
import in.swiggy.android.commons.utils.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1", f = "DineoutRestaurantDetailViewModel.kt", l = {663, 694}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutRestaurantDetailViewModel$pollUpcomingBookings$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47245a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f47246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f47247d;

    /* JADX INFO: renamed from: in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$1", f = "DineoutRestaurantDetailViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f47248a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, d dVar) {
            super(2, dVar);
            this.f47248a = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f47248a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            c cVar = this.f47248a;
            cVar.U1.f(true);
            cVar.G = false;
            p.c(cVar.Y);
            cVar.f4("");
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantDetailViewModel$pollUpcomingBookings$1(int i2, f fVar, c cVar, d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f47246c = fVar;
        this.f47247d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DineoutRestaurantDetailViewModel$pollUpcomingBookings$1(this.b, this.f47246c, this.f47247d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutRestaurantDetailViewModel$pollUpcomingBookings$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (kotlinx.coroutines.n.D(r11, r1, r10) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47245a;
        c cVar = this.f47247d;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        int i3 = this.b;
        DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1 dineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1 = new DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1(i3, this.f47246c, cVar, null);
        this.f47245a = 1;
        obj = f0.h(1000 * ((long) i3), dineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        if (((Unit) obj) == null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar, null);
            this.f47245a = 2;
        }
        return Unit.f87273a;
    }
}
