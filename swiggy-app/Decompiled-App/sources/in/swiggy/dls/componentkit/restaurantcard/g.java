package in.swiggy.dls.componentkit.restaurantcard;

import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p1;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RestaurantCardItem f81800a;

    public g(RestaurantCardItem restaurantCardItem) {
        this.f81800a = restaurantCardItem;
    }

    @Override // androidx.recyclerview.widget.h1
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 0) {
            int i2 = RestaurantCardItem.s;
            RecyclerView recyclerViewH = this.f81800a.h();
            if (recyclerViewH != null) {
                recyclerViewH.requestDisallowInterceptTouchEvent(true);
                ViewParent parent = recyclerViewH.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        }
        return false;
    }
}
