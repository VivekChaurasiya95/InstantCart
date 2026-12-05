package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.core.os.i;
import com.facebook.appevents.f;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.dynamite.e;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class zzamo {
    private static zzki zza;
    private static final zzkl zzb = zzkl.zzc("optional-module-barcode", OptionalModuleUtils.BARCODE_MODULE_ID);
    private final String zzc;
    private final String zzd;
    private final zzamh zze;
    private final SharedPrefManager zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;

    public zzamo(Context context, final SharedPrefManager sharedPrefManager, zzamh zzamhVar, String str) {
        new HashMap();
        new HashMap();
        this.zzc = context.getPackageName();
        this.zzd = CommonUtils.getAppVersion(context);
        this.zzf = sharedPrefManager;
        this.zze = zzamhVar;
        zzamy.zza();
        this.zzi = str;
        this.zzg = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzamm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzamo.zza(this.zza);
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        Objects.requireNonNull(sharedPrefManager);
        this.zzh = mLTaskExecutor.scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzamn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sharedPrefManager.getMlSdkInstanceId();
            }
        });
        zzkl zzklVar = zzb;
        this.zzj = zzklVar.containsKey(str) ? e.d(context, (String) zzklVar.get(str), false) : -1;
    }

    public static String zza(zzamo zzamoVar) {
        return p.f20787c.a(zzamoVar.zzi);
    }

    public static /* synthetic */ void zzb(zzamo zzamoVar, zzamg zzamgVar, zzaex zzaexVar, String str) {
        zzamgVar.zza(zzaexVar);
        String strZzc = zzamgVar.zzc();
        zzaki zzakiVar = new zzaki();
        zzakiVar.zzb(zzamoVar.zzc);
        zzakiVar.zzc(zzamoVar.zzd);
        zzakiVar.zzh(zzd());
        zzakiVar.zzg(Boolean.TRUE);
        zzakiVar.zzl(strZzc);
        zzakiVar.zzj(str);
        Task task = zzamoVar.zzh;
        zzakiVar.zzi(task.r() ? (String) task.n() : zzamoVar.zzf.getMlSdkInstanceId());
        zzakiVar.zzd(10);
        zzakiVar.zzk(Integer.valueOf(zzamoVar.zzj));
        zzamgVar.zzb(zzakiVar);
        zzamoVar.zze.zza(zzamgVar);
    }

    @NonNull
    private static synchronized zzki zzd() {
        try {
            zzki zzkiVar = zza;
            if (zzkiVar != null) {
                return zzkiVar;
            }
            i iVarZ = f.z(Resources.getSystem().getConfiguration());
            zzke zzkeVar = new zzke();
            for (int i2 = 0; i2 < iVarZ.c(); i2++) {
                zzkeVar.zzd(CommonUtils.languageTagFromLocale(iVarZ.b(i2)));
            }
            zzki zzkiVarZze = zzkeVar.zze();
            zza = zzkiVarZze;
            return zzkiVarZze;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void zzc(final zzamg zzamgVar, final zzaex zzaexVar) throws Throwable {
        final String strA;
        Task task = this.zzg;
        if (task.r()) {
            strA = (String) task.n();
        } else {
            strA = p.f20787c.a(this.zzi);
        }
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzaml
            @Override // java.lang.Runnable
            public final void run() {
                zzamo.zzb(this.zza, zzamgVar, zzaexVar, strA);
            }
        });
    }
}
