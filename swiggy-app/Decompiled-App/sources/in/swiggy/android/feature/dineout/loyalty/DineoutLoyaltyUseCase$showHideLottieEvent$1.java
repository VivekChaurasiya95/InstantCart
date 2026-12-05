package in.swiggy.android.feature.dineout.loyalty;

import com.facebook.appevents.j;
import in.swiggy.android.mndutils.navigation.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.loyalty.DineoutLoyaltyUseCase$showHideLottieEvent$1", f = "DineoutLoyaltyUseCase.kt", l = {173, 173}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutLoyaltyUseCase$showHideLottieEvent$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f48524a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f48525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f48526d;

    /* JADX INFO: renamed from: in.swiggy.android.feature.dineout.loyalty.DineoutLoyaltyUseCase$showHideLottieEvent$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.loyalty.DineoutLoyaltyUseCase$showHideLottieEvent$1$2", f = "DineoutLoyaltyUseCase.kt", l = {158}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48527a;
        public final /* synthetic */ d b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(d dVar, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.b = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f48527a;
            if (i2 == 0) {
                l.b(obj);
                long jU = j.U(Long.parseLong("-1"), this.b.f48537h.getValue("thin_strip_timeout"));
                this.f48527a = 1;
                if (n.l(jU, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            this.b.f48539j.setValue(new in.swiggy.android.commons.utils.l(new p(false)));
            d.u = new b(this.b, 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutLoyaltyUseCase$showHideLottieEvent$1(d dVar, boolean z, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f48525c = dVar;
        this.f48526d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutLoyaltyUseCase$showHideLottieEvent$1(this.f48525c, this.f48526d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutLoyaltyUseCase$showHideLottieEvent$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
    
        if (kotlinx.coroutines.n.l(100, r12) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        int i3 = 2;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                this.f48525c.q = false;
                return Unit.f87273a;
            }
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            th = this.f48524a;
            l.b(obj);
            this.f48525c.q = false;
            throw th;
        }
        l.b(obj);
        try {
            if (this.f48525c.b()) {
                d dVar = this.f48525c;
                dVar.r = false;
                d.u = new b(dVar, i3);
                if (this.f48526d) {
                    this.f48525c.f48536g.i(0, 0, null);
                }
                this.f48525c.f48539j.setValue(new in.swiggy.android.commons.utils.l(new p(this.f48526d)));
                if (this.f48526d) {
                    if (j.U(Long.parseLong("-1"), this.f48525c.f48537h.getValue("thin_strip_timeout")) > 0) {
                        d dVar2 = this.f48525c;
                        dVar2.s = n.w(dVar2.b, null, null, new AnonymousClass2(dVar2, null), 3);
                    }
                }
            }
            this.b = 1;
        } catch (Throwable th2) {
            this.f48524a = th2;
            this.b = 2;
            if (n.l(100L, this) != coroutineSingletons) {
                th = th2;
                this.f48525c.q = false;
                throw th;
            }
        }
    }
}
