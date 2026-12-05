package in.swiggy.android.smart_filters;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.smart_filters.SmartFiltersUseCase$fetchSmartFilters$1", f = "SmartFiltersUseCase.kt", l = {93, 94}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SmartFiltersUseCase$fetchSmartFilters$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64436a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.search.facets.a f64437c;

    /* JADX INFO: renamed from: in.swiggy.android.smart_filters.SmartFiltersUseCase$fetchSmartFilters$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.smart_filters.SmartFiltersUseCase$fetchSmartFilters$1$1", f = "SmartFiltersUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f64438a;
        public final /* synthetic */ in.swiggy.android.tejas.f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.feature.search.facets.a f64439c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(j jVar, in.swiggy.android.tejas.f fVar, in.swiggy.android.feature.search.facets.a aVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f64438a = jVar;
            this.b = fVar;
            this.f64439c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f64438a, this.b, this.f64439c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            in.swiggy.android.tejas.f fVar = this.b;
            if (fVar instanceof in.swiggy.android.tejas.h) {
                Object objC = ((in.swiggy.android.tejas.h) fVar).c();
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = objC instanceof in.swiggy.android.tejas.feature.listing.facets.model.b ? (in.swiggy.android.tejas.feature.listing.facets.model.b) objC : null;
                if (bVar != null) {
                    this.f64439c.invoke(bVar);
                }
            } else if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartFiltersUseCase$fetchSmartFilters$1(j jVar, in.swiggy.android.feature.search.facets.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f64437c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SmartFiltersUseCase$fetchSmartFilters$1(this.b, this.f64437c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmartFiltersUseCase$fetchSmartFilters$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r3, r7) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64436a;
        j jVar = this.b;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            Object objA = j.a(jVar);
            in.swiggy.android.smart_filters.repository.a aVar = jVar.f64465a;
            String str = jVar.s;
            this.f64436a = 1;
            obj = aVar.b(objA, str, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(jVar, (in.swiggy.android.tejas.f) obj, this.f64437c, null);
            this.f64436a = 2;
        } catch (Exception unused) {
        }
    }
}
