package in.swiggy.android.perfkit.perfprofiling.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.appevents.c;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.list.unserviceable.restaurant.di.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.mxn.feature.floatingwidget.view.a f61971c = new in.swiggy.android.mxn.feature.floatingwidget.view.a(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f61972d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f61973a;
    public final in.swiggy.android.perfkit.perfprofiling.utils.a b;

    public a(Context context, in.swiggy.android.perfkit.perfprofiling.utils.a aVar) {
        this.f61973a = context;
        this.b = aVar;
    }

    public final File a() {
        File file = new File(this.f61973a.getCacheDir(), "perf_data_tmp_v1.db");
        synchronized (this) {
            if (!file.exists()) {
                InputStream inputStreamOpen = this.f61973a.getAssets().open("perf_data.db");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        inputStreamOpen.getClass();
                        b.k(inputStreamOpen, fileOutputStream);
                        fileOutputStream.close();
                        inputStreamOpen.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            c.j(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        c.j(inputStreamOpen, th3);
                        throw th4;
                    }
                }
            }
        }
        return file;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final PerformanceLevel b(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        PerformanceLevel performanceLevel;
        try {
            sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(a().getAbsolutePath(), null, 1);
            try {
                String str3 = "SELECT " + str2 + " FROM device_metrics WHERE device_name = ?";
                String[] strArr = {str};
                Cursor cursorRawQuery = sQLiteDatabaseOpenDatabase == null ? sQLiteDatabaseOpenDatabase.rawQuery(str3, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseOpenDatabase, str3, strArr);
                try {
                    String string = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(0) : null;
                    if (string != null) {
                        switch (string.hashCode()) {
                            case 49:
                                performanceLevel = !string.equals("1") ? null : PerformanceLevel.LOW;
                                break;
                            case 50:
                                if (string.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                    performanceLevel = PerformanceLevel.AVERAGE;
                                }
                                break;
                            case 51:
                                if (string.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                    performanceLevel = PerformanceLevel.HIGH;
                                }
                                break;
                            case 52:
                                if (string.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                    performanceLevel = PerformanceLevel.EXCELLENT;
                                }
                                break;
                            default:
                                break;
                        }
                    }
                    cursorRawQuery.close();
                    if (sQLiteDatabaseOpenDatabase != null) {
                        sQLiteDatabaseOpenDatabase.close();
                    }
                    return performanceLevel;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.j(cursorRawQuery, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    this.b.b(th);
                    return null;
                } finally {
                    if (sQLiteDatabaseOpenDatabase != null) {
                        sQLiteDatabaseOpenDatabase.close();
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabaseOpenDatabase = null;
        }
    }
}
