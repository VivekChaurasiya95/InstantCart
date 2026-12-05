package in.swiggy.android.feature.dbbpopup.datamanager;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f48285a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue f48286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f48287d;

    public d(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f48285a = sharedPreferences;
        this.b = new LinkedHashMap();
        this.f48286c = new PriorityQueue(1, Collections.reverseOrder(new androidx.camera.core.streamsharing.a(this, 10)));
        this.f48287d = s.a(new in.swiggy.android.dosplitbill.presentation.ui.b(13));
    }

    public final void a() {
        String string;
        LinkedHashMap linkedHashMap = this.b;
        if (!linkedHashMap.isEmpty() || (string = this.f48285a.getString("bottom_bar_popup_last_shown_details", null)) == null) {
            return;
        }
        j.V(t.f87459a);
        Map map = (Map) this.f48287d.b(string, j.d(z1.f88597a, c.Companion.serializer()));
        linkedHashMap.clear();
        PriorityQueue priorityQueue = this.f48286c;
        priorityQueue.clear();
        linkedHashMap.putAll(map);
        priorityQueue.addAll(linkedHashMap.keySet());
    }
}
