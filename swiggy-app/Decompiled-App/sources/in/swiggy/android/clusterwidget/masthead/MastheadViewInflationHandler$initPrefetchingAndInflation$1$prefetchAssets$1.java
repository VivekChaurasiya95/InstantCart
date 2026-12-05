package in.swiggy.android.clusterwidget.masthead;

import android.content.Context;
import in.swiggy.android.clusterwidget.datamodel.AssetCacheStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.masthead.MastheadViewInflationHandler$initPrefetchingAndInflation$1$prefetchAssets$1", f = "MastheadViewInflationHandler.kt", l = {50}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/clusterwidget/datamodel/AssetCacheStatus;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/clusterwidget/datamodel/AssetCacheStatus;"}, k = 3, mv = {2, 2, 0})
final class MastheadViewInflationHandler$initPrefetchingAndInflation$1$prefetchAssets$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super AssetCacheStatus>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31217a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f31218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f31219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MastheadViewInflationHandler$initPrefetchingAndInflation$1$prefetchAssets$1(k kVar, List list, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f31218c = list;
        this.f31219d = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MastheadViewInflationHandler$initPrefetchingAndInflation$1$prefetchAssets$1(this.b, this.f31218c, this.f31219d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MastheadViewInflationHandler$initPrefetchingAndInflation$1$prefetchAssets$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31217a;
        if (i2 == 0) {
            l.b(obj);
            this.f31217a = 1;
            Object objA = k.a(this.b, this.f31218c, this.f31219d, this);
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
