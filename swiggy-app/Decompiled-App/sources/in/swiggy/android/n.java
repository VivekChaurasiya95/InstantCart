package in.swiggy.android;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f60174a = 0;

    static {
        new WeakHashMap();
    }

    public static final void a(AppBarLayout appBarLayout, boolean z) {
        appBarLayout.getClass();
        if (z) {
            appBarLayout.setExpanded(false);
        }
    }

    public static final void b(RecyclerView recyclerView, Integer num) {
        recyclerView.getClass();
        int iIntValue = num.intValue();
        BottomSheetBehavior.y(recyclerView).E = iIntValue != 3;
    }
}
