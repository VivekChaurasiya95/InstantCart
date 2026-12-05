package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.c0;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcp extends zzbu {
    private volatile String zza;
    private Future zzb;

    public zzcp(zzbx zzbxVar) {
        super(zzbxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x004c A[EXC_TOP_SPLITTER, PHI: r4
  0x004c: PHI (r4v3 java.io.FileOutputStream) = (r4v2 java.io.FileOutputStream), (r4v4 java.io.FileOutputStream) binds: [B:20:0x004a, B:27:0x005a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final String zzf() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            Context context = zzq().f20310a;
            c0.f(lowerCase);
            c0.h("ClientId should be saved from worker thread");
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    zzO("Storing clientId", lowerCase);
                    fileOutputStreamOpenFileOutput = context.openFileOutput("gaClientId", 0);
                    fileOutputStreamOpenFileOutput.write(lowerCase.getBytes());
                    try {
                        fileOutputStreamOpenFileOutput.close();
                        return lowerCase;
                    } catch (IOException e2) {
                        zzJ("Failed to close clientId writing stream", e2);
                        return lowerCase;
                    }
                } catch (FileNotFoundException e3) {
                    zzJ("Error creating clientId file", e3);
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e4) {
                            zzJ("Failed to close clientId writing stream", e4);
                        }
                    }
                    return "0";
                } catch (IOException e5) {
                    zzJ("Error writing to clientId file", e5);
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    return "0";
                }
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e6) {
                        zzJ("Failed to close clientId writing stream", e6);
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            zzJ("Error saving clientId file", e7);
            return "0";
        }
    }

    public final String zzb() {
        String str;
        zzV();
        synchronized (this) {
            try {
                if (this.zza == null) {
                    this.zzb = zzq().a(new zzcn(this));
                }
                Future future = this.zzb;
                if (future != null) {
                    try {
                        this.zza = (String) future.get();
                    } catch (InterruptedException e2) {
                        zzR("ClientId loading or generation was interrupted", e2);
                        this.zza = "0";
                    } catch (ExecutionException e3) {
                        zzJ("Failed to load or generate client id", e3);
                        this.zza = "0";
                    }
                    if (this.zza == null) {
                        this.zza = "0";
                    }
                    zzO("Loaded clientId", this.zza);
                    this.zzb = null;
                }
                str = this.zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0062: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:99), block:B:25:0x0062 */
    public final String zzc() throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        FileInputStream fileInputStream;
        Context context = zzq().f20310a;
        c0.h("ClientId should be loaded from worker thread");
        FileInputStream fileInputStream2 = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        try {
            try {
                try {
                    fileInputStreamOpenFileInput = context.openFileInput("gaClientId");
                    try {
                        byte[] bArr = new byte[36];
                        int i2 = fileInputStreamOpenFileInput.read(bArr, 0, 36);
                        if (fileInputStreamOpenFileInput.available() <= 0) {
                            if (i2 < 14) {
                                zzQ("clientId file is empty, deleting it.");
                                fileInputStreamOpenFileInput.close();
                                context.deleteFile("gaClientId");
                            } else {
                                fileInputStreamOpenFileInput.close();
                                String str2 = new String(bArr, 0, i2);
                                zzO("Read client id from disk", str2);
                                try {
                                    fileInputStreamOpenFileInput.close();
                                } catch (IOException e2) {
                                    zzJ("Failed to close client id reading stream", e2);
                                }
                                str = str2;
                            }
                            if (str == null) {
                                return zzf();
                            }
                            return str;
                        }
                        zzQ("clientId file seems corrupted, deleting it.");
                        fileInputStreamOpenFileInput.close();
                        context.deleteFile("gaClientId");
                    } catch (FileNotFoundException unused) {
                        if (fileInputStreamOpenFileInput != null) {
                        }
                        if (str == null) {
                            return zzf();
                        }
                        return str;
                    } catch (IOException e3) {
                        e = e3;
                        zzJ("Error reading client id file, deleting it", e);
                        context.deleteFile("gaClientId");
                        if (fileInputStreamOpenFileInput != null) {
                        }
                        if (str == null) {
                            return zzf();
                        }
                        return str;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e4) {
                            zzJ("Failed to close client id reading stream", e4);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused2) {
                fileInputStreamOpenFileInput = null;
            } catch (IOException e5) {
                e = e5;
                fileInputStreamOpenFileInput = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                throw th;
            }
            fileInputStreamOpenFileInput.close();
        } catch (IOException e6) {
            zzJ("Failed to close client id reading stream", e6);
        }
        if (str == null) {
            return zzf();
        }
        return str;
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
    }

    public final String zze() {
        synchronized (this) {
            this.zza = null;
            this.zzb = zzq().a(new zzco(this));
        }
        return zzb();
    }
}
