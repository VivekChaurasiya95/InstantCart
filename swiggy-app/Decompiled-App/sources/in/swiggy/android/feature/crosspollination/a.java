package in.swiggy.android.feature.crosspollination;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.swiggy.android.dosplitbill.presentation.ui.b;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f48277a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue f48278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f48279d;

    public a(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f48277a = sharedPreferences;
        this.b = new LinkedHashMap();
        this.f48278c = new PriorityQueue(1, Collections.reverseOrder(new androidx.camera.core.streamsharing.a(this, 9)));
        this.f48279d = s.a(new b(12));
    }

    public final void a() {
        String string;
        LinkedHashMap linkedHashMap = this.b;
        if (!linkedHashMap.isEmpty() || (string = this.f48277a.getString("home_page_takeover_last_shown_details", null)) == null) {
            return;
        }
        j.V(t.f87459a);
        z1 z1Var = z1.f88597a;
        o.f87455a.getClass();
        linkedHashMap.putAll((Map) this.f48279d.b(string, j.d(z1Var, v0.f88578a)));
        this.f48278c.addAll(linkedHashMap.keySet());
    }
}
