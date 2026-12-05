package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileOutputStream;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgh {
    private final zzki zza;
    private final Executor zzb;

    public zzgh(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, Executor executor) {
        this.zza = zzki.zzm(Pair.create(parcelFileDescriptor, parcelFileDescriptor2));
        this.zzb = executor;
    }

    public final void zzb(final zzoc zzocVar) {
        this.zza.forEach(new Consumer() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzgf
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                zzgh zzghVar = this.zza;
                zzghVar.zzb.execute(new Runnable(zzghVar, (Pair) obj, zzocVar) { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzgg
                    public final /* synthetic */ Pair zza;
                    public final /* synthetic */ zzoc zzb;

                    {
                        this.zza = pair;
                        this.zzb = zzocVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Pair pair = this.zza;
                        try {
                            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) pair.first;
                            FileOutputStream fileOutputStream = new FileOutputStream(((ParcelFileDescriptor) pair.second).getFileDescriptor());
                            try {
                                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
                                try {
                                    int i2 = zzls.zza;
                                    byte[] bArr = new byte[8192];
                                    while (true) {
                                        int i3 = autoCloseInputStream.read(bArr);
                                        if (i3 == -1) {
                                            break;
                                        } else {
                                            fileOutputStream.write(bArr, 0, i3);
                                        }
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th) {
                                            th.addSuppressed(th);
                                        }
                                        throw th;
                                    }
                                    autoCloseInputStream.close();
                                    fileOutputStream.close();
                                    zzoc zzocVar2 = this.zzb;
                                    if (zzocVar2 != null) {
                                        zzocVar2.zza(true);
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        autoCloseInputStream.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th4) {
                                fileOutputStream.close();
                                throw th4;
                            }
                        } catch (Exception e2) {
                            LogInstrumentation.e("DataTransporter", "Failed to transport the file", e2);
                        }
                    }
                });
            }
        });
    }
}
