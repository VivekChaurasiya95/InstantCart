package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f55009a;
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.kit.interfaces.b f55010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.moengage.pushbase.activities.d f55011d;

    public l(RecyclerView recyclerView, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar) {
        recyclerView.getClass();
        this.f55009a = recyclerView;
        this.b = cVar;
    }

    public final void a(boolean z) {
        in.swiggy.android.widget.instamart.item.kit.interfaces.b bVar = this.f55010c;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f55010c = null;
        com.moengage.pushbase.activities.d dVar = this.f55011d;
        RecyclerView recyclerView = this.f55009a;
        if (dVar != null) {
            recyclerView.removeCallbacks(dVar);
        }
        this.f55011d = null;
        if (z) {
            this.b.a();
        }
        if (recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_switch_scroll_request) == this) {
            recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_switch_scroll_request, null);
        }
    }
}
