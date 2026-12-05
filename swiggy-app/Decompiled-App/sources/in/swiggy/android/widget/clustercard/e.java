package in.swiggy.android.widget.clustercard;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69297a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f69298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f69299d;

    public /* synthetic */ e(int i2, RecyclerView recyclerView, i iVar) {
        this.f69299d = recyclerView;
        this.b = i2;
        this.f69298c = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        int i2 = this.f69297a;
        i iVar = this.f69298c;
        int i3 = this.b;
        Object obj = this.f69299d;
        switch (i2) {
            case 0:
                Lazy lazy = iVar.I;
                Lazy lazy2 = iVar.S;
                ObservableArrayList observableArrayList = iVar.z;
                String str = (String) obj;
                boolean z = iVar.K;
                if (!z && !iVar.L) {
                    if (!z) {
                        iVar.K = true;
                        iVar.L = false;
                        for (int i4 = a0.i(observableArrayList); -1 < i4; i4--) {
                            if (observableArrayList.get(i4) instanceof r) {
                                observableArrayList.remove(i4);
                            }
                        }
                        iVar.p1();
                        observableArrayList.addAll(a0.j(new r(((Number) ((Pair) lazy2.getF87262a()).b).intValue(), iVar.U0(), ((Boolean) lazy.getF87262a()).booleanValue()), new r(((Number) ((Pair) lazy2.getF87262a()).b).intValue(), iVar.U0(), ((Boolean) lazy.getF87262a()).booleanValue())));
                    }
                    WeakReference<LifecycleOwner> lifecycleOwner2 = iVar.getLifecycleOwner();
                    if (lifecycleOwner2 != null && (lifecycleOwner = lifecycleOwner2.get()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                        kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new ClusterCardContainerViewModel$fetchMoreCards$1(i3, iVar, str, null), 2);
                        break;
                    }
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.t1(i3, 0);
                    recyclerView.post(new in.swiggy.android.feature.collection.i(recyclerView, linearLayoutManager, iVar, i3));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e(i iVar, int i2, String str) {
        this.f69298c = iVar;
        this.b = i2;
        this.f69299d = str;
    }
}
