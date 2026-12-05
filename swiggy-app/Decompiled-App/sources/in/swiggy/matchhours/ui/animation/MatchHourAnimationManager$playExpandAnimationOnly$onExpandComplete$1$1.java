package in.swiggy.matchhours.ui.animation;

import com.payu.threedsui.constants.UIConstant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.ui.animation.MatchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1", f = "MatchHourAnimationManager.kt", l = {163, 171}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MatchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f85160a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f85161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f85163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f85164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f85165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f85166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f85167i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1(String str, j jVar, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f85165g = str;
        this.f85166h = jVar;
        this.f85167i = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MatchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1 matchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1 = new MatchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1(this.f85165g, this.f85166h, this.f85167i, dVar);
        matchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1.f85164f = obj;
        return matchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourAnimationManager$playExpandAnimationOnly$onExpandComplete$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        String str;
        d dVar;
        int i2;
        j jVar;
        d dVar2;
        j jVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f85163e;
        j jVar3 = this.f85166h;
        try {
            if (i3 == 0) {
                l.b(obj);
                str = this.f85165g;
                dVar = this.f85167i;
                k kVar = Result.b;
                this.f85164f = null;
                this.f85160a = str;
                this.b = jVar3;
                this.f85161c = dVar;
                i2 = 0;
                this.f85162d = 0;
                this.f85163e = 1;
                if (n.l(1200L, this) != coroutineSingletons) {
                    jVar = jVar3;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                i2 = this.f85162d;
                d dVar3 = this.f85161c;
                jVar = (j) this.b;
                str = (String) this.f85160a;
                l.b(obj);
                dVar = dVar3;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dVar2 = (d) this.b;
                jVar2 = (j) this.f85160a;
                l.b(obj);
            }
            ((in.swiggy.matchhours.ui.animation.collapse.a) jVar2.f85209i.getF87262a()).c(dVar2);
            failure = Unit.f87273a;
            k kVar2 = Result.b;
            if (Result.a(failure) != null) {
                jVar3.b().b();
            }
            return Unit.f87273a;
            if (com.google.android.play.core.appupdate.b.z0(str)) {
                ((in.swiggy.matchhours.ui.animation.message.a) jVar.f85206f.getF87262a()).c(str);
            }
            this.f85164f = null;
            this.f85160a = jVar;
            this.b = dVar;
            this.f85161c = null;
            this.f85162d = i2;
            this.f85163e = 2;
            if (n.l(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, this) != coroutineSingletons) {
                dVar2 = dVar;
                jVar2 = jVar;
                ((in.swiggy.matchhours.ui.animation.collapse.a) jVar2.f85209i.getF87262a()).c(dVar2);
                failure = Unit.f87273a;
                k kVar3 = Result.b;
                if (Result.a(failure) != null) {
                    jVar3.b().b();
                }
                return Unit.f87273a;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            k kVar4 = Result.b;
            failure = new Result.Failure(th);
        }
    }
}
