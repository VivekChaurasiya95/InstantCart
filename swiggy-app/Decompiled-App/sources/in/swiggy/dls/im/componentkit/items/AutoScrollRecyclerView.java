package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class AutoScrollRecyclerView extends RecyclerView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoScrollRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setBackgroundResource(in.swiggy.dls.im.componentkit.c.im_ck_rounded_corner_recyclerview_bg_12);
        setClipToOutline(true);
    }

    public final void D0() {
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        setOnFlingListener(null);
        new androidx.recyclerview.widget.p0().b(this);
    }
}
