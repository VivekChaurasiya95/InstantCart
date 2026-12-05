package f;

import android.content.Context;
import android.database.Cursor;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import com.amazon.identity.auth.device.dataobject.Profile;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h f27427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f27428d;

    public static synchronized h J(Context context) {
        try {
            if (f27427c == null) {
                f27427c = new h(k.a.y(context));
                f27428d = new a(context, "ProfileDataSource");
            }
            f27428d.a(f27427c);
        } catch (Throwable th) {
            throw th;
        }
        return f27427c;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final AbstractDataObject h(Cursor cursor) {
        if (cursor.getCount() == 0) {
            return null;
        }
        try {
            Profile profile = new Profile();
            profile.f14793a = cursor.getLong(d(cursor, 0));
            profile.b = cursor.getString(d(cursor, 2));
            profile.f14812d = f.d(f.a(cursor.getString(d(cursor, 1))));
            a aVar = f27428d;
            String string = cursor.getString(d(cursor, 3));
            aVar.getClass();
            if (string.startsWith("AES_00|")) {
                int i2 = a.f27418d;
                try {
                    string = b.z(aVar.f27419a).f(string);
                } catch (Exception unused) {
                    string = null;
                }
            }
            profile.f14811c = string;
            return profile;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String[] p() {
        return Profile.f14810e;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String x() {
        return "Profile";
    }
}
