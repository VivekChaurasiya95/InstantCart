package in.swiggy.android.clusterwidget.themedCluster;

import android.content.Context;
import androidx.work.impl.model.p;
import com.airbnb.lottie.n;
import in.swiggy.android.mndutils.datamodel.e;
import in.swiggy.android.mndutils.datamodel.f;
import in.swiggy.android.mndutils.datamodel.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.clusterwidget.themedCluster.ThemedClusterAssetPrefetchingHandler$initPrefetchingAssets$1", f = "ThemedClusterAssetPrefetchingHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ThemedClusterAssetPrefetchingHandler$initPrefetchingAssets$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f31271a;
    public final /* synthetic */ List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedClusterAssetPrefetchingHandler$initPrefetchingAssets$1(a aVar, List list, d dVar) {
        super(2, dVar);
        this.f31271a = aVar;
        this.b = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ThemedClusterAssetPrefetchingHandler$initPrefetchingAssets$1(this.f31271a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ThemedClusterAssetPrefetchingHandler$initPrefetchingAssets$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Context f30397e = this.f31271a.f31272a.getF30397e();
        if (f30397e == null) {
            return Unit.f87273a;
        }
        List<g> list = this.b;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (g gVar : list) {
            if (gVar instanceof e) {
                e eVar = (e) gVar;
                objK = ((com.bumptech.glide.l) com.bumptech.glide.c.b(f30397e).f(f30397e).t(eVar.f57119a).C(new com.bumptech.glide.load.engine.d(eVar.b))).a(new in.swiggy.android.commonsui.glide.b()).a0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
            } else {
                if (!(gVar instanceof f)) {
                    p.j();
                    return null;
                }
                objK = n.k(f30397e, ((f) gVar).f57120a);
            }
            arrayList.add(objK);
        }
        return Unit.f87273a;
    }
}
