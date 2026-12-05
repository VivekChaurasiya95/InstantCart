package androidx.viewpager2.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends w1 {
    public static j Q(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap weakHashMap = x0.f10008a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new j(frameLayout);
    }

    public final FrameLayout R() {
        return (FrameLayout) this.f11577a;
    }
}
