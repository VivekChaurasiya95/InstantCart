package in.swiggy.android.widget.grid.rxcards;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f72926a = x.U(new String[]{"filter_state", "filter_applied", "veg_mode_state", "pathway_tab_name"});

    public static final void a(HashMap map, Map map2) {
        if (map2 == null) {
            return;
        }
        for (String str : f72926a) {
            String str2 = (String) map2.get(str);
            if (str2 != null) {
            }
        }
    }
}
