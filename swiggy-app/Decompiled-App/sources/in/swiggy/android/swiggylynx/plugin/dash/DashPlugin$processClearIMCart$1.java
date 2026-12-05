package in.swiggy.android.swiggylynx.plugin.dash;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imCart.y;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dash.DashPlugin$processClearIMCart$1", f = "DashPlugin.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DashPlugin$processClearIMCart$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65149a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f65151d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashPlugin$processClearIMCart$1(c cVar, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f65150c = swiggyLynxWebView;
        this.f65151d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DashPlugin$processClearIMCart$1(this.b, this.f65150c, this.f65151d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashPlugin$processClearIMCart$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65149a;
        c cVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.imCart.data.persistance.b bVar = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar.f65172i.f1977c).get();
                this.f65149a = 1;
                if (bVar.a() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            ((y) ((dagger.a) cVar.f65172i.b).get()).w();
            ((y) ((dagger.a) cVar.f65172i.b).get()).C((j) ((in.swiggy.koordinates.compass.impl.c) cVar.f65168e).f85010f.getValue());
        } catch (Exception e2) {
            w.l("DashPlugin", e2);
            b bVar2 = c.Companion;
            cVar.getClass();
            c.F(this.f65150c, this.f65151d, e2);
        }
        return Unit.f87273a;
    }
}
