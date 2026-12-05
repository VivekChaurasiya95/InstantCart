package in.swiggy.android.clusterwidget.themedCluster;

import androidx.fragment.app.Fragment;
import in.swiggy.android.blpathways.d;
import in.swiggy.android.commons.utils.p;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f31272a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f31273c;

    public a(Fragment fragment) {
        fragment.getClass();
        this.f31272a = fragment;
        this.b = LazyKt.lazy(new d(26));
    }

    public final void a(List list) {
        list.getClass();
        u1 u1Var = this.f31273c;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.f31273c = n.w((d0) this.b.getF87262a(), null, null, new ThemedClusterAssetPrefetchingHandler$initPrefetchingAssets$1(this, list, null), 3);
    }
}
