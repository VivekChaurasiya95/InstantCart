package in.swiggy.android.utils.crosspollination;

import defpackage.e;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.EngagementStatus;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.utils.crosspollination.EngagementUtilsKt$updateEngagement$1", f = "EngagementUtils.kt", l = {30}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EngagementUtilsKt$updateEngagement$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67998a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.crosspollination.usecase.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f67999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f68000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EngagementStatus f68001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f68002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f68003g;

    /* JADX INFO: renamed from: in.swiggy.android.utils.crosspollination.EngagementUtilsKt$updateEngagement$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.utils.crosspollination.EngagementUtilsKt$updateEngagement$1$1", f = "EngagementUtils.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f68004a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0 function0, d dVar) {
            super(2, dVar);
            this.f68004a = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f68004a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            Function0 function0 = this.f68004a;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngagementUtilsKt$updateEngagement$1(in.swiggy.android.tejas.feature.crosspollination.usecase.c cVar, String str, b bVar, EngagementStatus engagementStatus, long j2, Function0 function0, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f67999c = str;
        this.f68000d = bVar;
        this.f68001e = engagementStatus;
        this.f68002f = j2;
        this.f68003g = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EngagementUtilsKt$updateEngagement$1(this.b, this.f67999c, this.f68000d, this.f68001e, this.f68002f, this.f68003g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngagementUtilsKt$updateEngagement$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67998a;
        if (i2 == 0) {
            l.b(obj);
            n nVarB = this.b.b(new in.swiggy.android.tejas.feature.crosspollination.model.a(this.f67999c, this.f68000d, this.f68001e), this.f68002f);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f68003g, null);
            this.f67998a = 1;
            if (i.h(nVarB, anonymousClass1, this) == coroutineSingletons) {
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
