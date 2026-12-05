package f;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.dataobject.AbstractDataObject;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f27417c = new HashSet(Arrays.asList("AES_00"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f27418d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27419a;
    public final String b;

    public a(Context context, String str) {
        this.f27419a = context;
        this.b = str;
    }

    public final void a(v0 v0Var) {
        v0 v0Var2 = v0Var;
        String str = this.b;
        String strConcat = str.concat("encryptVersion");
        Context context = this.f27419a;
        String string = context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).getString(strConcat, null);
        if ("AES_00".equals(string)) {
            return;
        }
        if (string != null && !f27417c.contains(string)) {
            context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).edit().putString(str.concat("encryptVersion"), "AES_00").commit();
            return;
        }
        try {
            ArrayList arrayListI = v0Var2.i(null, null);
            ContentValues[] contentValuesArr = new ContentValues[arrayListI.size()];
            for (int i2 = 0; i2 < arrayListI.size(); i2++) {
                contentValuesArr[i2] = ((AbstractDataObject) arrayListI.get(i2)).e(context);
            }
            int i3 = 0;
            boolean z = true;
            while (i3 < arrayListI.size()) {
                long j2 = ((AbstractDataObject) arrayListI.get(i3)).f14793a;
                ContentValues contentValues = contentValuesArr[i3];
                if (contentValues != null) {
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) v0Var2.b;
                    String strX = v0Var2.x();
                    String str2 = "rowid = " + j2;
                    boolean z2 = (sQLiteDatabase == null ? sQLiteDatabase.update(strX, contentValues, str2, null) : SQLiteInstrumentation.update(sQLiteDatabase, strX, contentValues, str2, null)) == 1;
                    z &= z2;
                    i3++;
                    v0Var2 = v0Var;
                }
                z &= z2;
                i3++;
                v0Var2 = v0Var;
            }
            if (z) {
                context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).edit().putString(str + "encryptVersion", "AES_00").commit();
            }
        } catch (l unused) {
        }
    }
}
