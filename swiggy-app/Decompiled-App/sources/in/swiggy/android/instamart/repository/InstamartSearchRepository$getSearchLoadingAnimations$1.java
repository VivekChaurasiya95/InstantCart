package in.swiggy.android.instamart.repository;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.repository.InstamartSearchRepository$getSearchLoadingAnimations$1", f = "InstamartSearchRepository.kt", l = {187, 186}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/im/aisearch/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartSearchRepository$getSearchLoadingAnimations$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.flow.h f54055a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f54056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f54057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f54058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f54059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f54060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f54061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f54062i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchRepository$getSearchLoadingAnimations$1(h hVar, String str, String str2, double d2, double d3, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54057d = hVar;
        this.f54058e = str;
        this.f54059f = str2;
        this.f54060g = d2;
        this.f54061h = d3;
        this.f54062i = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartSearchRepository$getSearchLoadingAnimations$1 instamartSearchRepository$getSearchLoadingAnimations$1 = new InstamartSearchRepository$getSearchLoadingAnimations$1(this.f54057d, this.f54058e, this.f54059f, this.f54060g, this.f54061h, this.f54062i, dVar);
        instamartSearchRepository$getSearchLoadingAnimations$1.f54056c = obj;
        return instamartSearchRepository$getSearchLoadingAnimations$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartSearchRepository$getSearchLoadingAnimations$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (r9.emit(r0, r13) == r10) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.f54056c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.instamart.api.a aVar = this.f54057d.b;
            this.f54056c = null;
            this.f54055a = hVar;
            this.b = 1;
            objA = aVar.a(this.f54058e, this.f54059f, this.f54060g, this.f54061h, this.f54062i, this);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            hVar = this.f54055a;
            l.b(obj);
            objA = obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        this.f54056c = null;
        this.f54055a = null;
        this.b = 2;
    }
}
