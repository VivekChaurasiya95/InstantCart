package in.swiggy.android.utils;

import android.content.SharedPreferences;
import android.os.StatFs;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.e f68087a;
    public final SharedPreferences b;

    public r(in.swiggy.android.commoninterfaces.e eVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences) {
        eVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        this.f68087a = eVar;
        this.b = sharedPreferences;
    }

    public final long a(File[] fileArr) {
        StatFs statFs;
        String path;
        try {
            File file = (File) kotlin.collections.x.y(fileArr);
            statFs = (file == null || (path = file.getPath()) == null) ? null : new StatFs(path);
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("ImageCachingUtil", th);
        }
        long totalBytes = statFs != null ? statFs.getTotalBytes() : 0L;
        in.swiggy.android.commons.utils.w.e("ImageCachingUtil", "Total Storage supported by file system ->" + totalBytes);
        long jB = totalBytes / ((in.swiggy.android.config.c) this.f68087a).b("image_disk_cache_config", 350L);
        SharedPreferences sharedPreferences = this.b;
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("cached_current_allotment", null);
        if (string == null) {
            string = "";
        }
        if (string.equals("new_experiment") && jB > 157286400) {
            jB = 157286400;
        }
        sharedPreferences.edit().putLong("image_cache_config", jB).apply();
        in.swiggy.android.commons.utils.w.e("ImageCachingUtil", "glide caching storage->" + jB);
        return jB;
    }
}
