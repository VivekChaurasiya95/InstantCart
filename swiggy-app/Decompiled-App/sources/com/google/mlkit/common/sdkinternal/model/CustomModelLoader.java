package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.k;
import com.google.android.gms.internal.mlkit_common.zzry;
import com.google.android.gms.internal.mlkit_common.zzsh;
import com.google.android.gms.internal.mlkit_common.zzsk;
import com.google.android.gms.internal.mlkit_common.zzss;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.Constants;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CustomModelLoader {
    private static final k zza = new k("CustomModelLoader", "");
    private static final Map zzb = new HashMap();
    private final MlKitContext zzc;
    private final LocalModel zzd;
    private final CustomRemoteModel zze;
    private final RemoteModelDownloadManager zzf;
    private final RemoteModelFileManager zzg;
    private final zzsh zzh;
    private boolean zzi;

    public interface CustomModelLoaderHelper {
        void logLoad() throws MlKitException;

        boolean tryLoad(@NonNull LocalModel localModel) throws MlKitException;
    }

    private CustomModelLoader(@NonNull MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        MlKitContext mlKitContext2;
        CustomRemoteModel customRemoteModel2;
        if (customRemoteModel != null) {
            mlKitContext2 = mlKitContext;
            customRemoteModel2 = customRemoteModel;
            RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(mlKitContext2, customRemoteModel2, null, new ModelFileHelper(mlKitContext), new com.google.mlkit.common.internal.model.zza(mlKitContext, customRemoteModel.getUniqueModelNameForPersist()));
            this.zzg = remoteModelFileManager;
            this.zzf = RemoteModelDownloadManager.getInstance(mlKitContext2, customRemoteModel2, new ModelFileHelper(mlKitContext2), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext2.get(ModelInfoRetrieverInterop.class));
            this.zzi = true;
        } else {
            mlKitContext2 = mlKitContext;
            customRemoteModel2 = customRemoteModel;
            this.zzg = null;
            this.zzf = null;
        }
        this.zzc = mlKitContext2;
        this.zzd = localModel;
        this.zze = customRemoteModel2;
        this.zzh = zzss.zzb("common");
    }

    @NonNull
    public static synchronized CustomModelLoader getInstance(@NonNull MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        String uniqueModelNameForPersist;
        Map map;
        try {
            if (customRemoteModel == null) {
                c0.i(localModel);
                uniqueModelNameForPersist = localModel.toString();
            } else {
                uniqueModelNameForPersist = customRemoteModel.getUniqueModelNameForPersist();
            }
            map = zzb;
            if (!map.containsKey(uniqueModelNameForPersist)) {
                map.put(uniqueModelNameForPersist, new CustomModelLoader(mlKitContext, localModel, customRemoteModel));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (CustomModelLoader) map.get(uniqueModelNameForPersist);
    }

    private final File zza() throws MlKitException {
        RemoteModelFileManager remoteModelFileManager = this.zzg;
        c0.i(remoteModelFileManager);
        String strZzb = remoteModelFileManager.zzb();
        if (strZzb == null) {
            zza.a("CustomModelLoader", "No existing model file");
            return null;
        }
        File file = new File(strZzb);
        File[] fileArrListFiles = file.listFiles();
        c0.i(fileArrListFiles);
        return fileArrListFiles.length == 1 ? fileArrListFiles[0] : file;
    }

    private final void zzb() throws MlKitException {
        RemoteModelDownloadManager remoteModelDownloadManager = this.zzf;
        c0.i(remoteModelDownloadManager);
        remoteModelDownloadManager.removeOrCancelDownload();
    }

    private static final LocalModel zzc(File file) {
        if (file.isDirectory()) {
            LocalModel.Builder builder = new LocalModel.Builder();
            builder.setAbsoluteManifestFilePath(new File(file.getAbsolutePath(), Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME).toString());
            return builder.build();
        }
        LocalModel.Builder builder2 = new LocalModel.Builder();
        builder2.setAbsoluteFilePath(file.getAbsolutePath());
        return builder2.build();
    }

    public synchronized LocalModel createLocalModelByLatestExistingModel() throws MlKitException {
        zza.a("CustomModelLoader", "Try to get the latest existing model file.");
        File fileZza = zza();
        if (fileZza == null) {
            return null;
        }
        return zzc(fileZza);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:27:0x0097 A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x002c, blocks: (B:3:0x0001, B:7:0x001f, B:9:0x0027, B:27:0x0097, B:13:0x002e, B:15:0x0045, B:18:0x004e, B:19:0x0067, B:21:0x006f, B:22:0x0088), top: B:32:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0095, please report this as an issue */
    public synchronized LocalModel createLocalModelByNewlyDownloadedModel() throws MlKitException {
        File fileZzi;
        try {
            k kVar = zza;
            kVar.a("CustomModelLoader", "Try to get newly downloaded model file.");
            RemoteModelDownloadManager remoteModelDownloadManager = this.zzf;
            c0.i(remoteModelDownloadManager);
            Long downloadingId = remoteModelDownloadManager.getDownloadingId();
            String downloadingModelHash = this.zzf.getDownloadingModelHash();
            if (downloadingId == null || downloadingModelHash == null) {
                kVar.a("CustomModelLoader", "No new model is downloading.");
                zzb();
            } else {
                Integer downloadingModelStatusCode = this.zzf.getDownloadingModelStatusCode();
                if (downloadingModelStatusCode == null) {
                    zzb();
                } else {
                    kVar.a("CustomModelLoader", "Download Status code: ".concat(downloadingModelStatusCode.toString()));
                    if (downloadingModelStatusCode.intValue() == 8) {
                        fileZzi = this.zzf.zzi(downloadingModelHash);
                        if (fileZzi != null) {
                            kVar.a("CustomModelLoader", "Moved the downloaded model to private folder successfully: ".concat(String.valueOf(fileZzi.getParent())));
                            this.zzf.updateLatestModelHashAndType(downloadingModelHash);
                        }
                        if (fileZzi == null) {
                            return null;
                        }
                        return zzc(fileZzi);
                    }
                    if (downloadingModelStatusCode.intValue() == 16) {
                        zzsh zzshVar = this.zzh;
                        CustomRemoteModel customRemoteModel = this.zze;
                        zzry zzryVarZzg = zzsk.zzg();
                        c0.i(customRemoteModel);
                        zzshVar.zze(zzryVarZzg, customRemoteModel, false, this.zzf.getFailureReason(downloadingId));
                        zzb();
                    }
                }
            }
            fileZzi = null;
            if (fileZzi == null) {
                return null;
            }
            return zzc(fileZzi);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void deleteLatestExistingModel() throws MlKitException {
        File fileZza = zza();
        if (fileZza != null) {
            RemoteModelFileManager remoteModelFileManager = this.zzg;
            c0.i(remoteModelFileManager);
            remoteModelFileManager.zzc(fileZza);
            MlKitContext mlKitContext = this.zzc;
            CustomRemoteModel customRemoteModel = this.zze;
            SharedPrefManager sharedPrefManager = SharedPrefManager.getInstance(mlKitContext);
            c0.i(customRemoteModel);
            sharedPrefManager.clearLatestModelHash(customRemoteModel);
        }
    }

    public void deleteOldModels(@NonNull LocalModel localModel) throws MlKitException {
        String absoluteFilePath = localModel.getAbsoluteFilePath();
        c0.i(absoluteFilePath);
        File parentFile = new File(absoluteFilePath).getParentFile();
        RemoteModelFileManager remoteModelFileManager = this.zzg;
        c0.i(remoteModelFileManager);
        c0.i(parentFile);
        if (!remoteModelFileManager.zzd(parentFile)) {
            zza.b("CustomModelLoader", "Failed to delete old models");
        } else {
            zza.a("CustomModelLoader", "All old models are deleted.");
            this.zzg.zza(parentFile);
        }
    }

    public synchronized void load(@NonNull CustomModelLoaderHelper customModelLoaderHelper) throws MlKitException {
        try {
            LocalModel localModelCreateLocalModelByLatestExistingModel = this.zzd;
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByNewlyDownloadedModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                throw new MlKitException("Model is not available.", 14);
            }
            do {
                boolean zTryLoad = customModelLoaderHelper.tryLoad(localModelCreateLocalModelByLatestExistingModel);
                CustomRemoteModel customRemoteModel = this.zze;
                if (zTryLoad) {
                    if (customRemoteModel != null && this.zzi) {
                        deleteOldModels(localModelCreateLocalModelByLatestExistingModel);
                        this.zzi = false;
                    }
                    customModelLoaderHelper.logLoad();
                    return;
                }
                if (customRemoteModel != null) {
                    deleteLatestExistingModel();
                    localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
                } else {
                    localModelCreateLocalModelByLatestExistingModel = null;
                }
            } while (localModelCreateLocalModelByLatestExistingModel != null);
            customModelLoaderHelper.logLoad();
        } catch (Throwable th) {
            throw th;
        }
    }
}
