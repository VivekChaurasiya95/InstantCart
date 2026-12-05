package f;

import android.content.Context;
import android.database.Cursor;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f27421c;

    public static synchronized c J(Context context) {
        try {
            if (f27421c == null) {
                f27421c = new c(k.a.x(context));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f27421c;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final AbstractDataObject h(Cursor cursor) {
        if (cursor.getCount() == 0) {
            return null;
        }
        try {
            AppInfo appInfo = new AppInfo();
            appInfo.f14793a = cursor.getLong(d(cursor, 0));
            appInfo.b = cursor.getString(d(cursor, 1));
            appInfo.f14795c = cursor.getString(d(cursor, 6));
            appInfo.f14796d = cursor.getString(d(cursor, 2));
            String string = cursor.getString(d(cursor, 3));
            appInfo.f14800h = (string == null || string.trim().length() <= 0) ? null : string.trim().split("[,]");
            String string2 = cursor.getString(d(cursor, 4));
            appInfo.f14801i = (string2 == null || string2.trim().length() <= 0) ? null : string2.trim().split("[,]");
            appInfo.f14797e = cursor.getString(d(cursor, 5));
            appInfo.f14798f = cursor.getString(d(cursor, 7));
            appInfo.f14799g = cursor.getString(d(cursor, 8));
            try {
                appInfo.f14802j = new JSONObject(cursor.getString(d(cursor, 9)));
            } catch (JSONException unused) {
            }
            return appInfo;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String[] p() {
        return AppInfo.f14794k;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String x() {
        return "AppInfo";
    }
}
