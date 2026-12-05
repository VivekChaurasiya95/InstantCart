package f;

import android.content.Context;
import android.database.Cursor;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import com.amazon.identity.auth.device.token.AccessAtzToken;
import com.amazon.identity.auth.device.token.RefreshAtzToken;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d f27422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f27423d;

    public static synchronized d J(Context context) {
        try {
            if (f27422c == null) {
                f27422c = new d(k.a.y(context));
                f27423d = new a(context, "AuthTokenDataSource");
            }
            f27423d.a(f27422c);
        } catch (Throwable th) {
            throw th;
        }
        return f27422c;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final AbstractDataObject h(Cursor cursor) {
        AuthorizationToken accessAtzToken;
        String str;
        if (cursor.getCount() == 0) {
            return null;
        }
        try {
            int[] iArr = new int[2];
            System.arraycopy(c.b.f12950a, 0, iArr, 0, 2);
            int i2 = iArr[cursor.getInt(d(cursor, 6))];
            if (i2 == 0) {
                throw null;
            }
            int i3 = i2 - 1;
            if (i3 == 0) {
                accessAtzToken = new AccessAtzToken();
            } else {
                if (i3 != 1) {
                    if (i2 != 1) {
                        str = i2 == 2 ? "REFRESH" : "null";
                    } else {
                        str = "ACCESS";
                    }
                    throw new IllegalArgumentException("Unknown token type for factory ".concat(str));
                }
                accessAtzToken = new RefreshAtzToken();
            }
            accessAtzToken.f14793a = cursor.getLong(d(cursor, 0));
            accessAtzToken.b = cursor.getString(d(cursor, 1));
            a aVar = f27423d;
            String string = cursor.getString(d(cursor, 2));
            aVar.getClass();
            if (string.startsWith("AES_00|")) {
                int i4 = a.f27418d;
                try {
                    string = b.z(aVar.f27419a).f(string);
                } catch (Exception unused) {
                    string = null;
                }
            }
            accessAtzToken.f14804c = string;
            accessAtzToken.f14805d = f.d(f.a(cursor.getString(d(cursor, 3))));
            accessAtzToken.f14806e = f.d(f.a(cursor.getString(d(cursor, 4))));
            accessAtzToken.f14807f = cursor.getBlob(d(cursor, 5));
            accessAtzToken.f14809h = cursor.getString(d(cursor, 7));
            return accessAtzToken;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String[] p() {
        return AuthorizationToken.f14803i;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String x() {
        return "AuthorizationToken";
    }
}
