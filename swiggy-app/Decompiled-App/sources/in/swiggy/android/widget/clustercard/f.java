package in.swiggy.android.widget.clustercard;

import android.os.Handler;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69300a;
    public final /* synthetic */ in.swiggy.android.listingkit.widgets.d b;

    public /* synthetic */ f(in.swiggy.android.listingkit.widgets.d dVar, int i2) {
        this.f69300a = i2;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        int i2 = this.f69300a;
        in.swiggy.android.listingkit.widgets.d dVar = this.b;
        switch (i2) {
            case 0:
                i iVar = (i) dVar;
                Handler handler = iVar.Z;
                f fVar = iVar.A0;
                ObservableArrayList observableArrayList = iVar.z;
                if (iVar.p0 == ClusterCardContainerViewModel$AutoScrollState.RUNNING) {
                    WeakReference weakReference = iVar.c0;
                    if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
                        iVar.x1(true);
                    } else {
                        d1 layoutManager = recyclerView.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (linearLayoutManager == null) {
                            iVar.x1(true);
                        } else if (observableArrayList.isEmpty()) {
                            iVar.x1(true);
                        } else if (!iVar.i1()) {
                            int iY0 = linearLayoutManager.Y0();
                            if (iY0 == -1) {
                                iY0 = linearLayoutManager.b1();
                            }
                            if (iY0 != -1) {
                                int i3 = iY0 + 1;
                                if (i3 < observableArrayList.size()) {
                                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i3);
                                    if ((aVar instanceof r) || (aVar instanceof l)) {
                                        iVar.x1(true);
                                    } else {
                                        recyclerView.y0(i3);
                                        handler.postDelayed(fVar, iVar.R0());
                                    }
                                } else {
                                    iVar.x1(true);
                                }
                            } else {
                                handler.postDelayed(fVar, iVar.R0());
                            }
                        } else {
                            int i4 = recyclerView.getLayoutDirection() == 1 ? -1 : 1;
                            if (!recyclerView.canScrollHorizontally(i4)) {
                                iVar.x1(true);
                            } else {
                                int iD1 = linearLayoutManager.d1();
                                if (iD1 != -1) {
                                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iD1 + 1, observableArrayList);
                                    if ((aVar2 instanceof r) || (aVar2 instanceof l)) {
                                        iVar.x1(true);
                                    } else {
                                        int iU0 = iVar.U0();
                                        GridLayout gridLayoutX0 = iVar.X0();
                                        recyclerView.x0((iVar.M0(gridLayoutX0 != null ? gridLayoutX0.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + iU0) * i4, 0, null);
                                        handler.postDelayed(fVar, iVar.R0());
                                    }
                                } else {
                                    handler.postDelayed(fVar, iVar.R0());
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar = (in.swiggy.android.mxn.feature.dynamicwidget.e) dVar;
                eVar.Y0(true);
                eVar.C1(true);
                break;
        }
    }
}
