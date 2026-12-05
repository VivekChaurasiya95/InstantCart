package in.swiggy.android.instamart.utils;

import in.swiggy.android.instamart.store.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.utils.InstamartNavigationCacheHandler$setListingResponseJob$2", f = "InstamartNavigationCacheHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartNavigationCacheHandler$setListingResponseJob$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f54174a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f54175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.models.f f54176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f54177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.repository.e f54178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f54179g;

    /* JADX INFO: renamed from: in.swiggy.android.instamart.utils.InstamartNavigationCacheHandler$setListingResponseJob$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.utils.InstamartNavigationCacheHandler$setListingResponseJob$2$1", f = "InstamartNavigationCacheHandler.kt", l = {39}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54180a;
        public final /* synthetic */ f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.instamart.repository.e f54181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ j0 f54182d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, in.swiggy.android.instamart.repository.e eVar, j0 j0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = fVar;
            this.f54181c = eVar;
            this.f54182d = j0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f54181c, this.f54182d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f54180a;
            if (i2 == 0) {
                l.b(obj);
                this.f54180a = 1;
                Object objA = f.a(this.b, this.f54181c, this.f54182d, this);
                return objA == coroutineSingletons ? coroutineSingletons : objA;
            }
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartNavigationCacheHandler$setListingResponseJob$2(f fVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.instamart.models.f fVar2, m mVar, in.swiggy.android.instamart.repository.e eVar2, j0 j0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f54175c = eVar;
        this.f54176d = fVar2;
        this.f54177e = mVar;
        this.f54178f = eVar2;
        this.f54179g = j0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartNavigationCacheHandler$setListingResponseJob$2 instamartNavigationCacheHandler$setListingResponseJob$2 = new InstamartNavigationCacheHandler$setListingResponseJob$2(this.b, this.f54175c, this.f54176d, this.f54177e, this.f54178f, this.f54179g, dVar);
        instamartNavigationCacheHandler$setListingResponseJob$2.f54174a = obj;
        return instamartNavigationCacheHandler$setListingResponseJob$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartNavigationCacheHandler$setListingResponseJob$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f54174a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        in.swiggy.android.instamart.repository.e eVar2 = this.f54178f;
        j0 j0Var = this.f54179g;
        f fVar = this.b;
        fVar.f54191a = n.e(d0Var, dVar, null, new AnonymousClass1(fVar, eVar2, j0Var, null), 2);
        fVar.b = this.f54175c;
        fVar.f54192c = this.f54176d;
        fVar.f54193d = this.f54177e;
        fVar.f54194e = System.currentTimeMillis();
        return Unit.f87273a;
    }
}
