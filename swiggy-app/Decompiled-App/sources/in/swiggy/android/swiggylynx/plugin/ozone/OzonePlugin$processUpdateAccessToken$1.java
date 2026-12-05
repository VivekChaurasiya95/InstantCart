package in.swiggy.android.swiggylynx.plugin.ozone;

import defpackage.e;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.ozone.OzonePlugin$processUpdateAccessToken$1", f = "OzonePlugin.kt", l = {33}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OzonePlugin$processUpdateAccessToken$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65433a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OzonePlugin$processUpdateAccessToken$1(d dVar, String str, SwiggyLynxWebView swiggyLynxWebView, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f65434c = str;
        this.f65435d = swiggyLynxWebView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OzonePlugin$processUpdateAccessToken$1(this.b, this.f65434c, this.f65435d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OzonePlugin$processUpdateAccessToken$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65433a;
        if (i2 == 0) {
            l.b(obj);
            this.f65433a = 1;
            if (this.b.D(this.f65434c, this.f65435d, this) == coroutineSingletons) {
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
