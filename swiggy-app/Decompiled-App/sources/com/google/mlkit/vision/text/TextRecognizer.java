package com.google.mlkit.vision.text;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.o;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.interfaces.Detector;

/* JADX INFO: loaded from: classes4.dex */
public interface TextRecognizer extends Detector<Text>, o {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();

    @Override // com.google.android.gms.common.api.o
    @NonNull
    /* synthetic */ Feature[] getOptionalFeatures();

    @NonNull
    Task<Text> process(@NonNull MlImage mlImage);

    @NonNull
    Task<Text> process(@NonNull InputImage inputImage);
}
