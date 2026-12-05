package in.swiggy.android.clusterwidget.masthead;

import android.content.Context;
import androidx.fragment.app.Fragment;
import defpackage.w;
import in.swiggy.android.clusterwidget.datamodel.AssetCacheStatus;
import in.swiggy.android.commons.utils.p;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f31268a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f31269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f31270d;

    public k(Fragment fragment) {
        fragment.getClass();
        this.f31268a = fragment;
        this.b = LazyKt.lazy(new in.swiggy.android.blpathways.d(25));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(k kVar, List list, Context context, ContinuationImpl continuationImpl) {
        MastheadViewInflationHandler$startFetchingMastheadAssets$1 mastheadViewInflationHandler$startFetchingMastheadAssets$1;
        Ref$ObjectRef ref$ObjectRef;
        kVar.getClass();
        if (continuationImpl instanceof MastheadViewInflationHandler$startFetchingMastheadAssets$1) {
            mastheadViewInflationHandler$startFetchingMastheadAssets$1 = (MastheadViewInflationHandler$startFetchingMastheadAssets$1) continuationImpl;
            int i2 = mastheadViewInflationHandler$startFetchingMastheadAssets$1.f31222d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mastheadViewInflationHandler$startFetchingMastheadAssets$1.f31222d = i2 - Integer.MIN_VALUE;
            } else {
                mastheadViewInflationHandler$startFetchingMastheadAssets$1 = new MastheadViewInflationHandler$startFetchingMastheadAssets$1(kVar, continuationImpl);
            }
        } else {
            mastheadViewInflationHandler$startFetchingMastheadAssets$1 = new MastheadViewInflationHandler$startFetchingMastheadAssets$1(kVar, continuationImpl);
        }
        Object obj = mastheadViewInflationHandler$startFetchingMastheadAssets$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = mastheadViewInflationHandler$startFetchingMastheadAssets$1.f31222d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
            ref$ObjectRefZ.f87429a = AssetCacheStatus.INVALID;
            u1 u1Var = kVar.f31269c;
            if (u1Var != null) {
                p.c(u1Var);
            }
            u1 u1VarW = n.w((d0) kVar.b.getF87262a(), null, null, new MastheadViewInflationHandler$startFetchingMastheadAssets$2(list, ref$ObjectRefZ, context, null), 3);
            kVar.f31269c = u1VarW;
            mastheadViewInflationHandler$startFetchingMastheadAssets$1.f31220a = ref$ObjectRefZ;
            mastheadViewInflationHandler$startFetchingMastheadAssets$1.f31222d = 1;
            if (u1VarW.M(mastheadViewInflationHandler$startFetchingMastheadAssets$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef = ref$ObjectRefZ;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = mastheadViewInflationHandler$startFetchingMastheadAssets$1.f31220a;
            l.b(obj);
        }
        return ref$ObjectRef.f87429a;
    }

    public final void b(String str, List list) {
        list.getClass();
        str.getClass();
        u1 u1Var = this.f31270d;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.f31270d = n.w((d0) this.b.getF87262a(), null, null, new MastheadViewInflationHandler$initPrefetchingAndInflation$1(this, list, str, null), 3);
    }
}
