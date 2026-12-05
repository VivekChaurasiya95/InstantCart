package com.google.mlkit.vision.common.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;
import com.google.mlkit.common.internal.model.ModelUtils;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.Constants;
import defpackage.e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public class AutoMLModelUtils {
    private AutoMLModelUtils() {
    }

    @NonNull
    public static String[] getModelAndLabelFilePaths(@NonNull Context context, @NonNull LocalModel localModel, boolean z) throws IOException {
        String absoluteFilePath;
        String string;
        if (z) {
            absoluteFilePath = localModel.getAssetFilePath();
            c0.i(absoluteFilePath);
        } else {
            absoluteFilePath = localModel.getAbsoluteFilePath();
            c0.i(absoluteFilePath);
        }
        if (localModel.isManifestFile()) {
            ModelUtils.AutoMLManifest manifestFile = ModelUtils.parseManifestFile(absoluteFilePath, z, context);
            if (manifestFile == null) {
                a.B("Failed to parse manifest file.");
                return null;
            }
            if (!Constants.AUTOML_IMAGE_LABELING_MODEL_TYPE.equals(manifestFile.getModelType())) {
                e.f("Model type should be: IMAGE_LABELING.");
                return null;
            }
            absoluteFilePath = new File(new File(absoluteFilePath).getParent(), manifestFile.getModelFile()).toString();
            string = new File(new File(absoluteFilePath).getParent(), manifestFile.getLabelsFile()).toString();
        } else {
            string = "";
        }
        return new String[]{absoluteFilePath, string};
    }

    @NonNull
    public static List<String> readLabelsFile(@NonNull Context context, @NonNull String str, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        InputStream inputStreamOpen = z ? context.getAssets().open(str) : new FileInputStream(new File(str));
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, "UTF-8"));
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                arrayList.add(line);
            }
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
            }
            throw th;
        }
    }
}
