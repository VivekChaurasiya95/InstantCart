package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.bumptech.glide.d;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.k;
import com.google.android.gms.internal.mlkit_vision_common.zzlx;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.b;
import com.google.android.gms.tasks.e;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MLTask;
import com.google.mlkit.vision.common.InputImage;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, LifecycleObserver {
    public static final /* synthetic */ int zza = 0;
    private static final k zzb = new k("MobileVisionBase", "");
    private final AtomicBoolean zzc = new AtomicBoolean(false);
    private final MLTask zzd;
    private final b zze;
    private final Executor zzf;
    private final Task zzg;

    public MobileVisionBase(@NonNull MLTask<DetectionResultT, InputImage> mLTask, @NonNull Executor executor) {
        this.zzd = mLTask;
        b bVar = new b();
        this.zze = bVar;
        this.zzf = executor;
        mLTask.pin();
        this.zzg = mLTask.callAfterLoad(executor, new Callable() { // from class: com.google.mlkit.vision.common.internal.zzb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = MobileVisionBase.zza;
                return null;
            }
        }, bVar.f21801a).d(new e() { // from class: com.google.mlkit.vision.common.internal.zzc
            @Override // com.google.android.gms.tasks.e
            public final void onFailure(Exception exc) {
                MobileVisionBase.zzb.c("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.google.mlkit.vision.barcode.BarcodeScanner
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public synchronized void close() {
        if (this.zzc.getAndSet(true)) {
            return;
        }
        this.zze.a();
        this.zzd.unpin(this.zzf);
    }

    @NonNull
    public synchronized Task<Void> closeWithTask() {
        if (this.zzc.getAndSet(true)) {
            return d.J(null);
        }
        this.zze.a();
        return this.zzd.unpinWithTask(this.zzf);
    }

    @NonNull
    public synchronized Task<Void> getInitTaskBase() {
        return this.zzg;
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Bitmap bitmap, int i2) {
        return processBase(InputImage.fromBitmap(bitmap, i2));
    }

    @NonNull
    public synchronized Task<DetectionResultT> processBase(@NonNull final MlImage mlImage) {
        c0.j(mlImage, "MlImage can not be null");
        if (this.zzc.get()) {
            return d.I(new MlKitException("This detector is already closed!", 14));
        }
        if (mlImage.f22610c < 32 || mlImage.f22611d < 32) {
            return d.I(new MlKitException("MlImage width and height should be at least 32!", 3));
        }
        synchronized (mlImage) {
            mlImage.f22612e++;
        }
        return this.zzd.callAfterLoad(this.zzf, new Callable() { // from class: com.google.mlkit.vision.common.internal.zzd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzb(mlImage);
            }
        }, this.zze.f21801a).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.mlkit.vision.common.internal.zze
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                MlImage mlImage2 = mlImage;
                int i2 = MobileVisionBase.zza;
                mlImage2.close();
            }
        });
    }

    public final /* synthetic */ Object zza(InputImage inputImage) throws Exception {
        zzlx zzlxVarZze = zzlx.zze("detectorTaskWithResource#run");
        zzlxVarZze.zzb();
        try {
            Object objRun = this.zzd.run(inputImage);
            zzlxVarZze.close();
            return objRun;
        } catch (Throwable th) {
            try {
                zzlxVarZze.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    public final /* synthetic */ Object zzb(MlImage mlImage) throws Exception {
        InputImage inputImageConvertMlImagetoInputImage = CommonConvertUtils.convertMlImagetoInputImage(mlImage);
        if (inputImageConvertMlImagetoInputImage != null) {
            return this.zzd.run(inputImageConvertMlImagetoInputImage);
        }
        throw new MlKitException("Current type of MlImage is not supported.", 13);
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Image image, int i2) {
        return processBase(InputImage.fromMediaImage(image, i2));
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Image image, int i2, @NonNull Matrix matrix) {
        return processBase(InputImage.fromMediaImage(image, i2, matrix));
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull ByteBuffer byteBuffer, int i2, int i3, int i4, int i5) {
        return processBase(InputImage.fromByteBuffer(byteBuffer, i2, i3, i4, i5));
    }

    @NonNull
    public synchronized Task<DetectionResultT> processBase(@NonNull final InputImage inputImage) {
        c0.j(inputImage, "InputImage can not be null");
        if (this.zzc.get()) {
            return d.I(new MlKitException("This detector is already closed!", 14));
        }
        if (inputImage.getWidth() >= 32 && inputImage.getHeight() >= 32) {
            return this.zzd.callAfterLoad(this.zzf, new Callable() { // from class: com.google.mlkit.vision.common.internal.zza
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zza(inputImage);
                }
            }, this.zze.f21801a);
        }
        return d.I(new MlKitException("InputImage width and height should be at least 32!", 3));
    }
}
