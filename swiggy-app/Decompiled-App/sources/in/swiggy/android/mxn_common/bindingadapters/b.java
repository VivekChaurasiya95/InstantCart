package in.swiggy.android.mxn_common.bindingadapters;

import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f60122a = Boolean.FALSE;
    public final /* synthetic */ RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Handler f60123c;

    public b(RecyclerView recyclerView, Handler handler) {
        this.b = recyclerView;
        this.f60123c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f60122a.booleanValue() || this.f60122a.booleanValue()) {
            return;
        }
        this.b.scrollBy(1, 0);
        this.f60123c.postDelayed(this, 16L);
    }
}
