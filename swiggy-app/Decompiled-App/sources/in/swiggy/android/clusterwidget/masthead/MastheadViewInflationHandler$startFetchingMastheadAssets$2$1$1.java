package in.swiggy.android.clusterwidget.masthead;

import android.content.Context;
import com.bumptech.glide.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.masthead.MastheadViewInflationHandler$startFetchingMastheadAssets$2$1$1", f = "MastheadViewInflationHandler.kt", l = {153}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/clusterwidget/masthead/f;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/clusterwidget/masthead/f;"}, k = 3, mv = {2, 2, 0})
final class MastheadViewInflationHandler$startFetchingMastheadAssets$2$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31227a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mndutils.datamodel.e f31228c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MastheadViewInflationHandler$startFetchingMastheadAssets$2$1$1(Context context, in.swiggy.android.mndutils.datamodel.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = context;
        this.f31228c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MastheadViewInflationHandler$startFetchingMastheadAssets$2$1$1(this.b, this.f31228c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MastheadViewInflationHandler$startFetchingMastheadAssets$2$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31227a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        this.f31227a = 1;
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
        mVar.t();
        o oVarD = com.bumptech.glide.c.d(this.b);
        in.swiggy.android.mndutils.datamodel.e eVar = this.f31228c;
        ((com.bumptech.glide.l) oVarD.t(eVar.f57119a).C(new com.bumptech.glide.load.engine.d(eVar.b))).a(new in.swiggy.android.commonsui.glide.b()).K(new in.swiggy.android.splashrevamped.helper.b(1, mVar, eVar)).a0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
        Object objS = mVar.s();
        return objS == coroutineSingletons ? coroutineSingletons : objS;
    }
}
