package in.swiggy.android.commonsui.ui.binding;

import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends w1 {
    public final z u;
    public final WeakReference v;

    public h(z zVar, RecyclerView recyclerView) {
        super(zVar.f10142e);
        this.u = zVar;
        this.v = recyclerView != null ? new WeakReference(recyclerView) : null;
    }

    public final z Q() {
        return this.u;
    }

    public final WeakReference R() {
        return this.v;
    }
}
