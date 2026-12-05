package in.swiggy.android.track.v4.service;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67257a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f67258c;

    public /* synthetic */ g(ViewPager2 viewPager2, in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar, l lVar) {
        this.b = viewPager2;
        this.f67258c = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        Integer num;
        int i3 = this.f67257a;
        Object obj = this.f67258c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                l lVar = (l) obj2;
                in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) obj;
                if (lVar.p()) {
                    View view = hVar.R.f10142e;
                    view.getClass();
                    in.swiggy.android.instamart_widgets.di.b.X(view, lVar.p() ? lVar.e(((Number) ((q0) lVar.g()).getValue()).intValue()) : 0);
                    break;
                }
                break;
            default:
                ViewPager2 viewPager2 = (ViewPager2) obj2;
                in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) obj;
                int currentItem = viewPager2.getCurrentItem();
                if (currentItem == 0) {
                    i2 = kotlin.collections.a0.i(hVar2.z);
                } else {
                    i2 = currentItem == hVar2.z.size() + 1 ? 0 : currentItem - 1;
                }
                if (i2 >= 0 && i2 < hVar2.z.size() && ((num = (Integer) hVar2.H.b) == null || num.intValue() != i2)) {
                    hVar2.W.invoke(Integer.valueOf(i2));
                }
                View childAt = viewPager2.getChildAt(0);
                RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                if (!l.q(recyclerView, currentItem, viewPager2) && recyclerView != null) {
                    recyclerView.addOnLayoutChangeListener(new k(recyclerView, currentItem, viewPager2));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ g(l lVar, in.swiggy.android.track.databinding.h hVar) {
        this.b = lVar;
        this.f67258c = hVar;
    }
}
