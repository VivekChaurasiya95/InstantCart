package in.swiggy.android.navigation;

import androidx.fragment.app.FragmentActivity;
import com.google.android.play.core.review.b;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.navigation.NavigationImpl$askRating$1", f = "NavigationImpl.kt", l = {909}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NavigationImpl$askRating$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60175a;
    public final /* synthetic */ FragmentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f60176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f60177d;

    /* JADX INFO: renamed from: in.swiggy.android.navigation.NavigationImpl$askRating$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.navigation.NavigationImpl$askRating$1$1", f = "NavigationImpl.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f60178a;
        public final /* synthetic */ FragmentActivity b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f60179c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f60180d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, FragmentActivity fragmentActivity, a aVar, boolean z, d dVar) {
            super(2, dVar);
            this.f60178a = bVar;
            this.b = fragmentActivity;
            this.f60179c = aVar;
            this.f60180d = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f60178a, this.b, this.f60179c, this.f60180d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            a aVar = this.f60179c;
            in.swiggy.android.discovery.utils.b.c(this.f60178a, this.b, aVar.f60185f, aVar.f60186g, aVar.f60190k, aVar.f60187h, aVar.f60188i, this.f60180d, ((in.swiggy.android.dependencyconfig.d) aVar.f60192m).a());
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationImpl$askRating$1(FragmentActivity fragmentActivity, a aVar, boolean z, d dVar) {
        super(2, dVar);
        this.b = fragmentActivity;
        this.f60176c = aVar;
        this.f60177d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new NavigationImpl$askRating$1(this.b, this.f60176c, this.f60177d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NavigationImpl$askRating$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60175a;
        if (i2 == 0) {
            l.b(obj);
            b bVarD = com.payu.otpparser.d.D(this.b);
            z zVarW2 = f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(bVarD, this.b, this.f60176c, this.f60177d, null);
            this.f60175a = 1;
            if (n.D(zVarW2, anonymousClass1, this) == coroutineSingletons) {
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
