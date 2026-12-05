package in.swiggy.android.cappingsdk;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f30925a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f30926c;

    public f(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f30925a = sharedPreferences;
        this.b = new LinkedHashMap();
        this.f30926c = s.a(new in.swiggy.android.analytics.thirdparty.moengage.a(14));
    }

    public final boolean a(int i2, String str, long j2, long j3) {
        str.getClass();
        b();
        e eVar = (e) this.b.get(str);
        if (eVar != null) {
            return i2 != 0 && j2 - eVar.f30924a >= j3 / ((long) i2);
        }
        return true;
    }

    public final void b() {
        String string;
        LinkedHashMap linkedHashMap = this.b;
        if (!linkedHashMap.isEmpty() || (string = this.f30925a.getString("pop_up_widget_frequency_details", null)) == null) {
            return;
        }
        j.V(t.f87459a);
        Map map = (Map) this.f30926c.b(string, j.d(z1.f88597a, e.Companion.serializer()));
        linkedHashMap.clear();
        linkedHashMap.putAll(map);
    }
}
