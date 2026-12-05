package in.swiggy.android.clusterwidget.masthead;

import android.content.Context;
import androidx.work.impl.model.p;
import in.swiggy.android.clusterwidget.datamodel.AssetCacheStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.masthead.MastheadViewInflationHandler$startFetchingMastheadAssets$2", f = "MastheadViewInflationHandler.kt", l = {136}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MastheadViewInflationHandler$startFetchingMastheadAssets$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31223a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f31224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f31225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f31226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MastheadViewInflationHandler$startFetchingMastheadAssets$2(List list, Ref$ObjectRef ref$ObjectRef, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f31224c = list;
        this.f31225d = ref$ObjectRef;
        this.f31226e = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MastheadViewInflationHandler$startFetchingMastheadAssets$2 mastheadViewInflationHandler$startFetchingMastheadAssets$2 = new MastheadViewInflationHandler$startFetchingMastheadAssets$2(this.f31224c, this.f31225d, this.f31226e, dVar);
        mastheadViewInflationHandler$startFetchingMastheadAssets$2.b = obj;
        return mastheadViewInflationHandler$startFetchingMastheadAssets$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MastheadViewInflationHandler$startFetchingMastheadAssets$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zAdd;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31223a;
        if (i2 == 0) {
            l.b(obj);
            ArrayList arrayList = new ArrayList();
            List<in.swiggy.android.mndutils.datamodel.g> list = this.f31224c;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            for (in.swiggy.android.mndutils.datamodel.g gVar : list) {
                boolean z = gVar instanceof in.swiggy.android.mndutils.datamodel.e;
                Context context = this.f31226e;
                if (z) {
                    zAdd = arrayList.add(n.e(d0Var, null, null, new MastheadViewInflationHandler$startFetchingMastheadAssets$2$1$1(context, (in.swiggy.android.mndutils.datamodel.e) gVar, null), 3));
                } else {
                    if (!(gVar instanceof in.swiggy.android.mndutils.datamodel.f)) {
                        p.j();
                        return null;
                    }
                    zAdd = arrayList.add(n.e(d0Var, null, null, new MastheadViewInflationHandler$startFetchingMastheadAssets$2$1$2(context, (in.swiggy.android.mndutils.datamodel.f) gVar, null), 3));
                }
                arrayList2.add(Boolean.valueOf(zAdd));
            }
            this.b = null;
            this.f31223a = 1;
            obj = kotlinx.coroutines.f.b(arrayList, this);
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
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : (List) obj) {
            if (!((f) obj2).f31250a) {
                arrayList3.add(obj2);
            }
        }
        this.f31225d.f87429a = arrayList3.isEmpty() ? AssetCacheStatus.SUCCESS : AssetCacheStatus.FAILED;
        return Unit.f87273a;
    }
}
