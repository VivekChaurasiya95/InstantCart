package f;

import android.content.Context;
import android.database.Cursor;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f27424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f27425d;

    public static synchronized e J(Context context) {
        try {
            if (f27424c == null) {
                f27424c = new e(k.a.y(context));
                f27425d = new a(context, "CodePairDataSource");
            }
            f27425d.a(f27424c);
        } catch (Throwable th) {
            throw th;
        }
        return f27424c;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final AbstractDataObject h(Cursor cursor) {
        String str;
        if (cursor.getCount() == 0) {
            return null;
        }
        try {
            String string = cursor.getString(d(cursor, 1));
            String string2 = cursor.getString(d(cursor, 2));
            a aVar = f27425d;
            String string3 = cursor.getString(d(cursor, 3));
            aVar.getClass();
            if (string3.startsWith("AES_00|")) {
                int i2 = a.f27418d;
                try {
                    string3 = b.z(aVar.f27419a).f(string3);
                    str = string3;
                } catch (Exception unused) {
                    str = null;
                }
            } else {
                str = string3;
            }
            e.a aVar2 = new e.a(string, string2, str, new URI(cursor.getString(d(cursor, 4))), cursor.getInt(d(cursor, 5)), f.a(cursor.getString(d(cursor, 6))), f.a(cursor.getString(d(cursor, 7))), cursor.getString(d(cursor, 8)).split(","));
            aVar2.f14793a = cursor.getLong(d(cursor, 0));
            return aVar2;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String[] p() {
        return e.a.f27404j;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String x() {
        return "CodePair";
    }
}
