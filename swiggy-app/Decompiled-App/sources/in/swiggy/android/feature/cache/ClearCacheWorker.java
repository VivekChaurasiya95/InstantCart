package in.swiggy.android.feature.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.StatFs;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.io.m;
import kotlinx.serialization.json.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lin/swiggy/android/feature/cache/ClearCacheWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/analytics/newrelic/b;", "newrelic", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Landroid/content/SharedPreferences;Lin/swiggy/android/analytics/newrelic/b;)V", "in/swiggy/android/commonapp/navigator/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClearCacheWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f47803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f47804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f47805g;

    static {
        new in.swiggy.android.commonapp.navigator.a(12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearCacheWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.analytics.newrelic.b bVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        this.f47803e = context;
        this.f47804f = sharedPreferences;
        this.f47805g = bVar;
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        String str;
        SharedPreferences sharedPreferences = this.f47804f;
        boolean z = sharedPreferences.getBoolean("app_data_cleared", false);
        in.swiggy.android.analytics.newrelic.b bVar = this.f47805g;
        Context context = this.f47803e;
        if (!z) {
            File filesDir = context.getFilesDir();
            long blockSizeLong = Build.VERSION.SDK_INT >= 26 ? new StatFs(filesDir.getPath()).getBlockSizeLong() : 1L;
            File file = new File(filesDir, ".Fabric");
            long jG = file.exists() ? in.swiggy.android.commonapp.navigator.a.g(blockSizeLong, file) : 0L;
            File file2 = new File(filesDir, ".com.google.firebase.crashlytics");
            long jG2 = file2.exists() ? in.swiggy.android.commonapp.navigator.a.g(blockSizeLong, file2) : 0L;
            e.P(sharedPreferences, "app_data_cleared", Boolean.TRUE);
            boolean zD = m.d(file);
            w.e("ClearCacheWorker", "Fabric folder deleted : " + zD);
            bVar.a("android_data_growth", p0.i(new Pair("fabric_size", Long.valueOf(jG)), new Pair("fabric_folder_deleted", Boolean.valueOf(zD)), new Pair("crashlytics_size", Long.valueOf(jG2))));
        }
        if (sharedPreferences.getBoolean("app_cache_clear", true)) {
            File cacheDir = context.getCacheDir();
            cacheDir.getClass();
            in.swiggy.android.commonapp.navigator.a.f(cacheDir);
            e.P(sharedPreferences, "app_cache_clear", Boolean.FALSE);
        }
        int i2 = sharedPreferences.getInt("newrelic_random_number", 0);
        w.e("ClearCacheWorker", "Allotted number : " + i2);
        String string = sharedPreferences.getString("android_cache_config", "{\"new_experiment\":10,\"old_experiment\":90}");
        String str2 = "";
        if (string == null) {
            string = "";
        }
        try {
            r rVar = t.f32023a;
            rVar.getClass();
            c cVar = (c) rVar.b(string, c.Companion.serializer());
            int iA = cVar.a();
            int iB = cVar.b();
            if (i2 <= iA) {
                str = "new_experiment";
            } else {
                str = i2 > iB ? "old_experiment" : "";
            }
            w.e("ClearCacheWorker", "New allotment : ".concat(str));
            String string2 = sharedPreferences.getString("cached_current_allotment", null);
            if (string2 != null) {
                str2 = string2;
            }
            w.e("ClearCacheWorker", "Current allotment : ".concat(str2));
            if (!str.equals(str2)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                File cacheDir2 = context.getCacheDir();
                cacheDir2.getClass();
                in.swiggy.android.commonapp.navigator.a.f(cacheDir2);
                w.e("ClearCacheWorker", "Time to drop cache : " + (System.currentTimeMillis() - jCurrentTimeMillis));
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("cached_current_allotment", str);
                editorEdit.putLong("cache_drop_time", System.currentTimeMillis());
                editorEdit.putLong("no_of_launches", 0L);
                editorEdit.apply();
                in.swiggy.android.commonsui.glide.b.x = str;
            } else if (str.length() > 0) {
                long jLongValue = Long.valueOf(sharedPreferences.getLong("no_of_launches", 0L)).longValue() + 1;
                e.P(sharedPreferences, "no_of_launches", Long.valueOf(jLongValue));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - Long.valueOf(sharedPreferences.getLong("cache_drop_time", System.currentTimeMillis())).longValue();
                long j2 = jCurrentTimeMillis2 > 0 ? jCurrentTimeMillis2 / 86400000 : 0L;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                File cacheDir3 = context.getCacheDir();
                cacheDir3.getClass();
                long jB = in.swiggy.android.commonapp.navigator.a.b(cacheDir3);
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                w.e("ClearCacheWorker", "Time to calculate cache size : " + jCurrentTimeMillis4);
                LinkedHashMap linkedHashMapI = p0.i(new Pair("days_elapsed", Long.valueOf(j2)), new Pair("no_of_launches", Long.valueOf(jLongValue)), new Pair("experiment", str), new Pair("cache_size", Long.valueOf(jB)), new Pair("time_calculate_cache_size", Long.valueOf(jCurrentTimeMillis4)));
                w.e("ClearCacheWorker", "Attributes : " + linkedHashMapI);
                bVar.a("android_cache_growth", linkedHashMapI);
            }
        } catch (Exception e2) {
            w.l("ClearCacheWorker", e2);
        }
        return p.b();
    }
}
