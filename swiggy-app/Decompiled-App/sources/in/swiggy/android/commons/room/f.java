package in.swiggy.android.commons.room;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.os.Bundle;
import android.preference.PreferenceManager;
import androidx.camera.camera2.internal.l;
import androidx.navigation.p0;
import androidx.room.t;
import com.facebook.internal.x;
import in.swiggy.android.commons.utils.w;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f31913c = l.o(f.class.getSimpleName(), ".lastCLeanedTime");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static f f31914d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TempStorageDatabase f31915a;
    public final SharedPreferences b;

    public f(Context context) {
        this.b = PreferenceManager.getDefaultSharedPreferences(context);
        Context applicationContext = context.getApplicationContext();
        if (TempStorageDatabase.f31906l == null) {
            t tVarD = androidx.room.b.d(applicationContext.getApplicationContext(), TempStorageDatabase.class, "temp_storage");
            tVarD.a(TempStorageDatabase.f31907m);
            tVarD.f11852i = true;
            TempStorageDatabase.f31906l = (TempStorageDatabase) tVarD.b();
        }
        this.f31915a = TempStorageDatabase.f31906l;
        x.F(new com.amazonaws.waf.mobilesdk.j.f(this, 5));
    }

    public static f b(Context context) {
        if (f31914d == null) {
            f31914d = new f(context);
        }
        return f31914d;
    }

    public final Bundle a(Bundle bundle) {
        String str;
        if (bundle == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof Bundle) {
                a((Bundle) obj);
            } else if (com.bumptech.glide.d.d0(str2) && str2.startsWith("uywej_") && str2.endsWith("_kjapd")) {
                try {
                    try {
                        str = (String) androidx.room.util.a.e(this.f31915a.x().f31910a, true, false, new androidx.compose.foundation.text.c(((Long) obj).longValue(), 7));
                    } catch (SQLiteBlobTooBigException e2) {
                        w.l("f", e2);
                        str = "";
                    }
                    map.put(str2, str);
                } catch (Exception e3) {
                    w.l("f", e3);
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            bundle.remove((String) entry.getKey());
            String strF = (String) entry.getKey();
            if (com.bumptech.glide.d.d0(strF) && strF.startsWith("uywej_") && strF.endsWith("_kjapd")) {
                strF = defpackage.w.f(5, 0, defpackage.w.f(1, 6, strF));
            }
            bundle.putString(strF, (String) entry.getValue());
        }
        return bundle;
    }

    public final Bundle c(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof CharSequence) {
                String string = obj.toString();
                a aVar = new a();
                aVar.c(string);
                aVar.d(System.currentTimeMillis());
                c cVarX = this.f31915a.x();
                map.put(str, Long.valueOf(((Number) androidx.room.util.a.e(cVarX.f31910a, false, true, new p0(18, cVarX, aVar))).longValue()));
            } else if (obj instanceof Bundle) {
                c((Bundle) obj);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            bundle.remove((String) entry.getKey());
            String strD = (String) entry.getKey();
            if (com.bumptech.glide.d.d0(strD)) {
                strD = defpackage.w.D("uywej_", strD, "_kjapd");
            }
            bundle.putLong(strD, ((Long) entry.getValue()).longValue());
        }
        return bundle;
    }
}
