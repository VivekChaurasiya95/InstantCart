package com.google.mlkit.common.sdkinternal.model;

import android.content.Context;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public abstract class LegacyModelMigrator {

    @NonNull
    protected final ModelFileHelper modelFileHelper;
    private final Context zzb;
    private final i zza = new i();
    private final Executor zzc = MLTaskExecutor.workerThreadExecutor();

    public LegacyModelMigrator(@NonNull Context context, @NonNull ModelFileHelper modelFileHelper) {
        this.zzb = context;
        this.modelFileHelper = modelFileHelper;
    }

    public static void deleteIfEmpty(@NonNull File file) {
        File[] fileArrListFiles = file.listFiles();
        if ((fileArrListFiles == null || fileArrListFiles.length == 0) && !file.delete()) {
            LogInstrumentation.e("MlKitLegacyMigration", "Error deleting model directory ".concat(String.valueOf(file)));
        }
    }

    public static boolean isValidFirebasePersistenceKey(@NonNull String str) {
        String[] strArrSplit = str.split("\\+", -1);
        if (strArrSplit.length == 2) {
            try {
                String str2 = strArrSplit[0];
                if (str2 != null) {
                    Base64.decode(str2, 11);
                }
                String str3 = strArrSplit[1];
                if (str3 == null) {
                    return true;
                }
                Base64.decode(str3, 11);
                return true;
            } catch (IllegalArgumentException unused) {
            }
        }
        return false;
    }

    public static void migrateFile(@NonNull File file, @NonNull File file2) {
        if (file.exists()) {
            if (!file2.exists() && !file.renameTo(file2)) {
                LogInstrumentation.e("MlKitLegacyMigration", "Error moving model file " + String.valueOf(file) + " to " + String.valueOf(file2));
            }
            if (!file.exists() || file.delete()) {
                return;
            }
            LogInstrumentation.e("MlKitLegacyMigration", "Error deleting model file ".concat(String.valueOf(file)));
        }
    }

    @NonNull
    public abstract String getLegacyModelDirName();

    @NonNull
    public File getLegacyRootDir() {
        Context context = this.zzb;
        return new File(context.getNoBackupFilesDir(), getLegacyModelDirName());
    }

    @NonNull
    public Task<Void> getMigrationTask() {
        return this.zza.f21802a;
    }

    public abstract void migrateAllModelDirs(@NonNull File file);

    public void start() {
        this.zzc.execute(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.model.zza
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza();
            }
        });
    }

    public final /* synthetic */ void zza() {
        File legacyRootDir = getLegacyRootDir();
        File[] fileArrListFiles = legacyRootDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                migrateAllModelDirs(file);
            }
            deleteIfEmpty(legacyRootDir);
        }
        this.zza.b(null);
    }
}
