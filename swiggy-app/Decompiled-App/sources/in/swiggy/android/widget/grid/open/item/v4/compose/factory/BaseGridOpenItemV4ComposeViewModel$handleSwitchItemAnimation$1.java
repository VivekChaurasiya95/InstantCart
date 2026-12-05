package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.os.SystemClock;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.factory.BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1", f = "GridOpenItemV4ComposeViewModel.kt", l = {454, 458, 462}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72479a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f72480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.instamart.item.kit.interfaces.c f72481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f72482e;

    /* JADX INFO: renamed from: in.swiggy.android.widget.grid.open.item.v4.compose.factory.BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.factory.BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1$1", f = "GridOpenItemV4ComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0012\b\u0000\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n"}, d2 = {"Lin/swiggy/android/widget/compose/kit/c2;", "Lin/swiggy/android/widget/grid/open/item/v4/compose/kit/d0;", "T", "it", "", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<c2, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f72483a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, dVar);
            anonymousClass1.f72483a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((c2) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2 = (c2) this.f72483a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(!((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj2).g().f72677f);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.widget.grid.open.item.v4.compose.factory.BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.factory.BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1$2", f = "GridOpenItemV4ComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f72484a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
            anonymousClass2.f72484a = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f72484a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1(i iVar, int i2, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f72480c = i2;
        this.f72481d = cVar;
        this.f72482e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1(this.b, this.f72480c, this.f72481d, this.f72482e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (kotlinx.coroutines.flow.i.l(r4, r7, r17) == r3) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        i iVar = this.b;
        q0 q0Var = iVar.f72529h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f72479a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f72479a = 1;
            if (i.g(iVar, this.f72480c, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else if (i2 == 2) {
            kotlin.l.b(obj);
            q0 q0Var2 = iVar.w;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.f72479a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = iVar.t;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.f72481d;
        if (j2 != Long.MIN_VALUE && jElapsedRealtime - j2 < 3000) {
            cVar.b();
            return Unit.f87273a;
        }
        iVar.t = jElapsedRealtime;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) ((c2) q0Var.getValue());
        c2 c2VarC = d0Var.c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.o.a(d0Var.g(), 0, d0Var.g().f72675d + 1, this.f72482e, false, 79));
        q0Var.getClass();
        q0Var.l(null, c2VarC);
        cVar.b();
        return Unit.f87273a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
        this.f72479a = 2;
        if (kotlinx.coroutines.flow.i.l(q0Var, anonymousClass1, this) != coroutineSingletons) {
            q0 q0Var3 = iVar.w;
            AnonymousClass2 anonymousClass3 = new AnonymousClass2(2, null);
            this.f72479a = 3;
        }
        return coroutineSingletons;
    }
}
