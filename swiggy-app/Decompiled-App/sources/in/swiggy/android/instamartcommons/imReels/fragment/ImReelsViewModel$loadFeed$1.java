package in.swiggy.android.instamartcommons.imReels.fragment;

import in.swiggy.android.tejas.r;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsViewModel$loadFeed$1", f = "ImReelsViewModel.kt", l = {r.ERROR_CODE_UNPROCESSABLE_CONTENT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ImReelsViewModel$loadFeed$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55149a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f55150c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelsViewModel$loadFeed$1(k kVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f55150c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImReelsViewModel$loadFeed$1(this.b, this.f55150c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImReelsViewModel$loadFeed$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55149a;
        boolean z = this.f55150c;
        k kVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                dagger.a aVar = kVar.f55169g;
                if (aVar == null) {
                    Intrinsics.l("imReelsUseCase");
                    throw null;
                }
                in.swiggy.android.instamartcommons.imReels.usecase.a aVar2 = (in.swiggy.android.instamartcommons.imReels.usecase.a) aVar.get();
                in.swiggy.android.instamart.models.f fVarR3 = k.R3(kVar);
                this.f55149a = 1;
                obj = aVar2.a(fVarR3, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
            kVar.C.f(false);
            if (fVar instanceof in.swiggy.android.tejas.h) {
                k.T3(kVar, (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c(), z);
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    throw new NoWhenBranchMatchedException();
                }
                k.S3(kVar);
            }
            kVar.O = false;
            if (!kVar.P && z) {
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("instamart-reels", (Map) new HashMap(), false));
                kVar.P = true;
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            kVar.O = false;
            if (!kVar.P && z) {
                in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("instamart-reels", (Map) new HashMap(), false));
                kVar.P = true;
            }
            throw th;
        }
    }
}
