package in.swiggy.android.utils.deviceinfo;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/utils/deviceinfo/DeviceInfoLoggerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/analytics/newrelic/b;", "newRelic", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/analytics/newrelic/b;Landroid/content/SharedPreferences;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeviceInfoLoggerWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f68013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f68015i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfoLoggerWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.analytics.newrelic.b bVar, @NotNull SharedPreferences sharedPreferences) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        this.f68013g = context;
        this.f68014h = bVar;
        this.f68015i = sharedPreferences;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(d dVar) {
        try {
            d(new b(this.f68013g).a());
            SharedPreferences.Editor editorEdit = this.f68015i.edit();
            editorEdit.getClass();
            editorEdit.putBoolean("DeviceInfoLoggerWorker_has_run_before", true);
            editorEdit.apply();
        } catch (Exception e2) {
            w.i("DeviceInfoLoggerWorker", e2.getMessage(), e2);
        }
        return p.b();
    }

    public final void d(a aVar) {
        String strB = aVar.b();
        if (strB == null) {
            strB = "";
        }
        Pair pair = new Pair("soc_manufacturer", strB);
        String strC = aVar.c();
        this.f68014h.a("device_info_log", p0.i(pair, new Pair("soc_model", strC != null ? strC : ""), new Pair("processor_count", Integer.valueOf(aVar.a())), new Pair("total_memory", Long.valueOf(aVar.d()))));
    }
}
