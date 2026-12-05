package in.swiggy.android.doeventdetail.ui;

import android.view.View;
import androidx.core.app.i1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends i1 {
    public final /* synthetic */ EventsDetailFragment b;

    public h(EventsDetailFragment eventsDetailFragment) {
        this.b = eventsDetailFragment;
    }

    @Override // androidx.core.app.i1
    public final void a(List list, Map map) {
        View viewD1;
        EventsDetailFragment eventsDetailFragment = this.b;
        View view = eventsDetailFragment.getView();
        if (view == null || (viewD1 = EventsDetailFragment.D1(view)) == null) {
            return;
        }
        eventsDetailFragment.C0 = viewD1;
        if (list != null) {
            list.clear();
        }
        if (list != null) {
            list.add("edp_shared_image");
        }
        if (map != null) {
            map.clear();
        }
        if (map != null) {
        }
    }
}
