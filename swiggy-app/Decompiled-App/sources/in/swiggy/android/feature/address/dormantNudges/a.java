package in.swiggy.android.feature.address.dormantNudges;

import android.content.SharedPreferences;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f47631a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f47633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f47634e;

    public a(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f47631a = sharedPreferences;
        this.b = iFeatureFlags;
    }

    public static int a(ArrayList arrayList, Instant instant) {
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            Instant instant2 = Instant.f87569c;
            if (m.P(str).compareTo(instant) >= 0) {
                i2++;
            }
        }
        return i2;
    }

    public final ArrayList b(String str) {
        List listSplit$default;
        ArrayList arrayList = new ArrayList();
        String string = this.f47631a.getString(str, null);
        if (string != null && (listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{",,"}, false, 0, 6, null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"---"}, false, 0, 6, null);
                if (listSplit$default2.size() == 2) {
                    arrayList.add(new Pair(listSplit$default2.get(0), listSplit$default2.get(1)));
                }
            }
        }
        return arrayList;
    }

    public final void c(String str, String str2) {
        SharedPreferences sharedPreferences = this.f47631a;
        String string = sharedPreferences.getString(str, null);
        String strM = str2 + "---" + kotlin.time.b.f87575a.a();
        if (string != null) {
            strM = w.m(string, ",,", strM);
        }
        com.facebook.appevents.internal.e.P(sharedPreferences, str, strM);
    }
}
