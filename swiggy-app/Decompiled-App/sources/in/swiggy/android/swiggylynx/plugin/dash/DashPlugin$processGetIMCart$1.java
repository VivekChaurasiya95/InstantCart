package in.swiggy.android.swiggylynx.plugin.dash;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dash.DashPlugin$processGetIMCart$1", f = "DashPlugin.kt", l = {262}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DashPlugin$processGetIMCart$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65152a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f65154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashPlugin$processGetIMCart$1(c cVar, String str, f fVar, SwiggyLynxWebView swiggyLynxWebView, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f65153c = str;
        this.f65154d = fVar;
        this.f65155e = swiggyLynxWebView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DashPlugin$processGetIMCart$1(this.b, this.f65153c, this.f65154d, this.f65155e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashPlugin$processGetIMCart$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65152a;
        SwiggyLynxWebView swiggyLynxWebView = this.f65155e;
        String str = this.f65153c;
        c cVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                g gVar = cVar.f65176m;
                this.f65152a = 1;
                obj = gVar.e(this);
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
            InstamartGetLocalCartPayload instamartGetLocalCartPayload = (InstamartGetLocalCartPayload) obj;
            f fVar = this.f65154d;
            b bVar = c.Companion;
            cVar.E(str, fVar, instamartGetLocalCartPayload);
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, this.f65153c, null, instamartGetLocalCartPayload, InstamartGetLocalCartPayload.INSTANCE.serializer(), 6);
        } catch (Exception e2) {
            w.l("DashPlugin", e2);
            b bVar2 = c.Companion;
            cVar.getClass();
            c.F(swiggyLynxWebView, str, e2);
        }
        return Unit.f87273a;
    }
}
