package androidx.sqlite.db;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11990a;

    public a(int i2) {
        this.f11990a = i2;
    }

    public static void a(String str) {
        if (x.q(str, ":memory:", true)) {
            return;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = Intrinsics.f(str.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i2, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e2) {
            Log.w("SupportSQLite", "delete failed: ", e2);
        }
    }

    public abstract void c(androidx.sqlite.db.framework.b bVar);

    public abstract void d(androidx.sqlite.db.framework.b bVar, int i2, int i3);

    public abstract void e(androidx.sqlite.db.framework.b bVar);

    public abstract void f(androidx.sqlite.db.framework.b bVar, int i2, int i3);

    public void b(androidx.sqlite.db.framework.b bVar) {
    }
}
