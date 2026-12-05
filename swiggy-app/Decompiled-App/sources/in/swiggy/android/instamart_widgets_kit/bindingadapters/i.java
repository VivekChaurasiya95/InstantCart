package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.listingkit.interfaces.w;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54997a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f54998c;

    public /* synthetic */ i(RecyclerView recyclerView, boolean z) {
        this.f54998c = recyclerView;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List observableArrayList;
        int size;
        v0 adapter;
        int i2 = this.f54997a;
        RecyclerView recyclerView = this.f54998c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    int iB1 = linearLayoutManager.b1();
                    int iD1 = linearLayoutManager.d1();
                    if (iB1 != -1 && iD1 != -1 && iD1 >= iB1) {
                        if (z) {
                            Object tag = recyclerView.getTag(-211);
                            in.swiggy.android.commonsui.view.a aVar = tag instanceof in.swiggy.android.commonsui.view.a ? (in.swiggy.android.commonsui.view.a) tag : null;
                            if (aVar != null) {
                                aVar.e();
                                if (iB1 <= iD1) {
                                    while (true) {
                                        aVar.f(iB1);
                                        if (iB1 != iD1) {
                                            iB1++;
                                        }
                                    }
                                }
                            }
                            break;
                        } else {
                            v0 adapter2 = recyclerView.getAdapter();
                            if (adapter2 instanceof in.swiggy.android.mxn_common.bindingadapters.e) {
                                observableArrayList = ((in.swiggy.android.mxn_common.bindingadapters.e) adapter2).n;
                                if (observableArrayList == null) {
                                    observableArrayList = new ObservableArrayList();
                                }
                            } else {
                                observableArrayList = adapter2 instanceof in.swiggy.android.mvvm.recyclerview.adapter.c ? ((in.swiggy.android.mvvm.recyclerview.adapter.c) adapter2).f57895f : null;
                            }
                            if (observableArrayList != null && (size = observableArrayList.size()) > 0) {
                                i = iB1 >= 0 ? iB1 : 0;
                                int i3 = size - 1;
                                if (iD1 > i3) {
                                    iD1 = i3;
                                }
                                if (i <= iD1) {
                                    for (Object obj : CollectionsKt.E0(observableArrayList.subList(i, iD1 + 1))) {
                                        w wVar = obj instanceof w ? (w) obj : null;
                                        if (wVar != null) {
                                            wVar.w1();
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (z && (adapter = recyclerView.getAdapter()) != null) {
                    int iE = adapter.e();
                    for (int i4 = 0; i4 < iE; i4++) {
                        w1 w1VarL = recyclerView.L(i4);
                        if (w1VarL != null) {
                            View view = w1VarL.f11577a;
                            view.getClass();
                            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                            long j2 = iE;
                            valueAnimatorOfFloat.setDuration(300 / j2);
                            valueAnimatorOfFloat.setStartDelay((((long) i4) * 300) / j2);
                            valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 16));
                            valueAnimatorOfFloat.start();
                        }
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ i(boolean z, RecyclerView recyclerView) {
        this.b = z;
        this.f54998c = recyclerView;
    }
}
