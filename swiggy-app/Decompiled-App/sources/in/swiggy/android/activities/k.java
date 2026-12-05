package in.swiggy.android.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import in.swiggy.android.perfmetrics.startup.StartupConfig;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29850a;
    public final /* synthetic */ ForceUpdateActivity b;

    public /* synthetic */ k(ForceUpdateActivity forceUpdateActivity, int i2) {
        this.f29850a = i2;
        this.b = forceUpdateActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        in.swiggy.android.perfkit.e eVar;
        in.swiggy.android.perfkit.crashrecovery.b bVar;
        int i2 = this.f29850a;
        ForceUpdateActivity forceUpdateActivity = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                String str = ForceUpdateActivity.x;
                dagger.a aVar = forceUpdateActivity.f29767l;
                if (aVar == null) {
                    Intrinsics.l("startUpConfig");
                    throw null;
                }
                ((StartupConfig) aVar.get()).setValue("early_crash_stack_trace", "");
                if (in.swiggy.android.perfkit.e.f61853e.get()) {
                    eVar = in.swiggy.android.perfkit.e.f61854f;
                    if (eVar == null) {
                        Intrinsics.l("perfkit");
                        throw null;
                    }
                } else {
                    eVar = null;
                }
                if (eVar != null && (bVar = eVar.f61856c) != null) {
                    bVar.a();
                }
                dagger.a aVar2 = forceUpdateActivity.f29766k;
                if (aVar2 == null) {
                    Intrinsics.l("mSharedPreferences");
                    throw null;
                }
                ((SharedPreferences) aVar2.get()).edit().clear().commit();
                File file = new File(forceUpdateActivity.getFilesDir().getParent(), "shared_prefs");
                if (file.exists() && file.isDirectory()) {
                    kotlin.io.m.d(file);
                }
                String[] strArrDatabaseList = forceUpdateActivity.databaseList();
                strArrDatabaseList.getClass();
                for (String str2 : strArrDatabaseList) {
                    forceUpdateActivity.deleteDatabase(str2);
                }
                File dataDir = forceUpdateActivity.getDataDir();
                dataDir.getClass();
                kotlin.io.m.d(dataDir);
                File filesDir = forceUpdateActivity.getFilesDir();
                filesDir.getClass();
                kotlin.io.m.d(filesDir);
                File cacheDir = forceUpdateActivity.getCacheDir();
                cacheDir.getClass();
                kotlin.io.m.d(cacheDir);
                forceUpdateActivity.runOnUiThread(new k(forceUpdateActivity, i3));
                return;
            default:
                String str3 = ForceUpdateActivity.x;
                int i4 = HomeActivity.r2;
                Intent intent = new Intent(forceUpdateActivity, (Class<?>) HomeActivity.class);
                intent.putExtra("restartHome", true);
                intent.addFlags(67108864);
                forceUpdateActivity.startActivity(intent);
                forceUpdateActivity.finish();
                return;
        }
    }
}
