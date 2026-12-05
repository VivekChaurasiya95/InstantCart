package in.swiggy.android.imOverlay.multivariant.viewmodel;

import in.swiggy.android.tejas.im.feature.model.MiniMxNRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$makeAPICall$1", f = "MultivariantMiniMxNUseCase.kt", l = {355, 356}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MultivariantMiniMxNUseCase$makeAPICall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52564a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MiniMxNRequestData f52565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52566d;

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$makeAPICall$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase$makeAPICall$1$1", f = "MultivariantMiniMxNUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m f52567a;
        public final /* synthetic */ in.swiggy.android.tejas.f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f52568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MiniMxNRequestData f52569d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(m mVar, in.swiggy.android.tejas.f fVar, boolean z, MiniMxNRequestData miniMxNRequestData, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f52567a = mVar;
            this.b = fVar;
            this.f52568c = z;
            this.f52569d = miniMxNRequestData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f52567a, this.b, this.f52568c, this.f52569d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            m mVar = this.f52567a;
            mVar.f52632h.f(false);
            in.swiggy.android.tejas.f fVar = this.b;
            if (fVar instanceof in.swiggy.android.tejas.h) {
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                MiniMxNRequestData miniMxNRequestData = this.f52569d;
                mVar.z(lVar, this.f52568c, miniMxNRequestData != null ? miniMxNRequestData.getUniqueTag() : null);
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                mVar.y((in.swiggy.android.tejas.g) fVar);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultivariantMiniMxNUseCase$makeAPICall$1(m mVar, MiniMxNRequestData miniMxNRequestData, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mVar;
        this.f52565c = miniMxNRequestData;
        this.f52566d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MultivariantMiniMxNUseCase$makeAPICall$1(this.b, this.f52565c, this.f52566d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultivariantMiniMxNUseCase$makeAPICall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r2, r9) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52564a;
        m mVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f52564a = 1;
            obj = mVar.m(this.f52565c, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(mVar, fVar, this.f52566d, this.f52565c, null);
        this.f52564a = 2;
    }
}
