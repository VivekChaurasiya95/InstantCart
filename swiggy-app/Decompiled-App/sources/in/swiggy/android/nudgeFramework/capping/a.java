package in.swiggy.android.nudgeFramework.capping;

import android.content.SharedPreferences;
import java.util.ArrayList;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Instant;
import kotlin.time.l;
import kotlinx.datetime.e;
import kotlinx.datetime.j;
import kotlinx.datetime.s;
import kotlinx.datetime.t;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f60509a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f60511d;

    public a(SharedPreferences sharedPreferences) throws Exception {
        Iterable iterableSplit$default;
        sharedPreferences.getClass();
        this.f60509a = sharedPreferences;
        this.f60511d = new ArrayList();
        Instant instantA = l.f87583a.a();
        j.Companion.getClass();
        e eVar = j.f88409a;
        t.Companion.getClass();
        Instant instantB = org.jose4j.jwx.a.b(instantA, -1, eVar, s.a());
        String string = sharedPreferences.getString("SMART_NUDGES_HOME_CAPPING", null);
        int i2 = 0;
        for (String str : (string == null || (iterableSplit$default = StringsKt__StringsKt.split$default(string, new String[]{"---"}, false, 0, 6, null)) == null) ? EmptyList.f87280a : iterableSplit$default) {
            Instant instant = Instant.f87569c;
            if (m.P(str).compareTo(instantB) >= 0) {
                i2++;
            }
        }
        this.b = i2;
    }
}
