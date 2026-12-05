package f;

import android.content.Context;
import android.database.Cursor;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import com.amazon.identity.auth.device.dataobject.RequestedScope;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i f27429c;

    public static synchronized i J(Context context) {
        try {
            if (f27429c == null) {
                f27429c = new i(k.a.y(context));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f27429c;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final AbstractDataObject h(Cursor cursor) {
        if (cursor.getCount() == 0) {
            return null;
        }
        try {
            RequestedScope requestedScope = new RequestedScope();
            requestedScope.f14793a = cursor.getLong(d(cursor, 0));
            requestedScope.b = cursor.getString(d(cursor, 1));
            requestedScope.f14814c = cursor.getString(d(cursor, 2));
            requestedScope.f14815d = cursor.getString(d(cursor, 3));
            requestedScope.f14816e = cursor.getLong(d(cursor, 4));
            requestedScope.f14817f = cursor.getLong(d(cursor, 5));
            return requestedScope;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String[] p() {
        return RequestedScope.f14813g;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final String x() {
        return "RequestedScope";
    }
}
