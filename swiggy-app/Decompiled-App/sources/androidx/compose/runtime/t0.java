package androidx.compose.runtime;

import android.content.Context;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.getkeepsafe.relinker.MissingLibraryException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements com.bumptech.glide.util.g, io.reactivex.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6798a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6800d;

    public t0(int i2, boolean z) {
        switch (i2) {
            case 4:
                com.moengage.firebase.a aVar = new com.moengage.firebase.a(21);
                com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(21);
                this.b = new HashSet();
                this.f6799c = aVar;
                this.f6800d = eVar;
                break;
            default:
                this.b = new Object();
                this.f6799c = new ArrayList();
                this.f6800d = new ArrayList();
                this.f6798a = true;
                break;
        }
    }

    public static void c(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public File a(Context context, String str) {
        ((com.moengage.firebase.a) this.f6799c).getClass();
        return new File(context.getDir("lib", 0), com.moengage.firebase.a.l(str));
    }

    public void b(Context context, String str) throws Throwable {
        coil.disk.f fVar;
        String[] strArrU;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        if (context == null) {
            com.google.gson.internal.c.t("Given context is null");
            return;
        }
        if (str.length() == 0) {
            com.google.gson.internal.c.t("Given library is either null or empty");
            return;
        }
        c("Beginning load of %s...", str);
        com.moengage.firebase.a aVar = (com.moengage.firebase.a) this.f6799c;
        HashSet hashSet = (HashSet) this.b;
        if (hashSet.contains(str)) {
            c("%s already loaded previously!", str);
            return;
        }
        in.swiggy.android.mndutils.m mVar = null;
        try {
            aVar.getClass();
            System.loadLibrary(str);
            hashSet.add(str);
            c("%s (%s) was loaded normally!", str, null);
        } catch (UnsatisfiedLinkError e2) {
            c("Loading the library normally failed: %s", Log.getStackTraceString(e2));
            c("%s (%s) was not loaded normally, re-linking...", str, null);
            File fileA = a(context, str);
            if (!fileA.exists()) {
                File dir = context.getDir("lib", 0);
                File fileA2 = a(context, str);
                aVar.getClass();
                File[] fileArrListFiles = dir.listFiles(new com.getkeepsafe.relinker.a(com.moengage.firebase.a.l(str)));
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (!file.getAbsolutePath().equals(fileA2.getAbsolutePath())) {
                            file.delete();
                        }
                    }
                }
                com.google.android.material.shape.e eVar = (com.google.android.material.shape.e) this.f6800d;
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr.length <= 0) {
                    String str2 = Build.CPU_ABI2;
                    strArr = (str2 == null || str2.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str2};
                }
                String strL = com.moengage.firebase.a.l(str);
                eVar.getClass();
                try {
                    in.swiggy.android.mndutils.m mVarN = com.google.android.material.shape.e.n(context, strL, strArr);
                    try {
                        if (mVarN == null) {
                            try {
                                strArrU = com.google.android.material.shape.e.u(context, strL);
                            } catch (Exception e3) {
                                strArrU = new String[]{e3.toString()};
                            }
                            throw new MissingLibraryException(strL, strArr, strArrU);
                        }
                        ZipFile zipFile = (ZipFile) mVarN.b;
                        int i2 = 0;
                        while (true) {
                            int i3 = i2 + 1;
                            if (i2 >= 5) {
                                break;
                            }
                            c("Found %s! Extracting...", strL);
                            try {
                                if (fileA.exists() || fileA.createNewFile()) {
                                    try {
                                        inputStream2 = zipFile.getInputStream((ZipEntry) mVarN.f57184c);
                                        try {
                                            fileOutputStream = new FileOutputStream(fileA);
                                            try {
                                                byte[] bArr = new byte[4096];
                                                long j2 = 0;
                                                while (true) {
                                                    int i4 = inputStream2.read(bArr);
                                                    if (i4 == -1) {
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr, 0, i4);
                                                    j2 += (long) i4;
                                                    inputStream2 = inputStream2;
                                                }
                                                fileOutputStream.flush();
                                                try {
                                                    fileOutputStream.getFD().sync();
                                                    if (j2 == fileA.length()) {
                                                        com.google.android.material.shape.e.l(inputStream2);
                                                        com.google.android.material.shape.e.l(fileOutputStream);
                                                        fileA.setReadable(true, false);
                                                        fileA.setExecutable(true, false);
                                                        fileA.setWritable(true);
                                                        break;
                                                    }
                                                } catch (FileNotFoundException | IOException unused) {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    inputStream = inputStream2;
                                                    com.google.android.material.shape.e.l(inputStream);
                                                    com.google.android.material.shape.e.l(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused2) {
                                                inputStream2 = inputStream2;
                                            } catch (IOException unused3) {
                                                inputStream2 = inputStream2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = inputStream2;
                                            }
                                        } catch (FileNotFoundException unused4) {
                                            fileOutputStream = null;
                                            com.google.android.material.shape.e.l(inputStream2);
                                            com.google.android.material.shape.e.l(fileOutputStream);
                                            i2 = i3;
                                        } catch (IOException unused5) {
                                            fileOutputStream = null;
                                            com.google.android.material.shape.e.l(inputStream2);
                                            com.google.android.material.shape.e.l(fileOutputStream);
                                            i2 = i3;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            inputStream = inputStream2;
                                            fileOutputStream = null;
                                            com.google.android.material.shape.e.l(inputStream);
                                            com.google.android.material.shape.e.l(fileOutputStream);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException unused6) {
                                        inputStream2 = null;
                                    } catch (IOException unused7) {
                                        inputStream2 = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        inputStream = null;
                                    }
                                    com.google.android.material.shape.e.l(inputStream2);
                                    com.google.android.material.shape.e.l(fileOutputStream);
                                }
                            } catch (IOException unused8) {
                            }
                            i2 = i3;
                        }
                        try {
                            zipFile.close();
                        } catch (IOException unused9) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        mVar = mVarN;
                        if (mVar != null) {
                            try {
                                ((ZipFile) mVar.b).close();
                            } catch (IOException unused10) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            try {
                if (this.f6798a) {
                    try {
                        fVar = new coil.disk.f(fileA);
                        try {
                            List<String> listA = fVar.a();
                            fVar.close();
                            for (String str3 : listA) {
                                aVar.getClass();
                                b(context, str3.substring(3, str3.length() - 3));
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            if (fVar != null) {
                                fVar.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        fVar = null;
                    }
                }
            } catch (IOException unused11) {
            }
            String absolutePath = fileA.getAbsolutePath();
            aVar.getClass();
            System.load(absolutePath);
            hashSet.add(str);
            c("%s (%s) was re-linked!", str, null);
        }
    }

    public boolean d(int[] iArr) {
        iArr.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i2 : iArr) {
                long[] jArr = (long[]) this.f6799c;
                long j2 = jArr[i2];
                jArr[i2] = 1 + j2;
                if (j2 == 0) {
                    z = true;
                    this.f6798a = true;
                }
            }
            reentrantLock.unlock();
            return z;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public boolean e(int[] iArr) {
        iArr.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i2 : iArr) {
                long[] jArr = (long[]) this.f6799c;
                long j2 = jArr[i2];
                jArr[i2] = j2 - 1;
                if (j2 == 1) {
                    z = true;
                    this.f6798a = true;
                }
            }
            reentrantLock.unlock();
            return z;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.bumptech.glide.util.g
    public Object get() {
        if (this.f6798a) {
            defpackage.e.f("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        Trace.beginSection(com.bumptech.glide.d.E0("Glide registry"));
        this.f6798a = true;
        try {
            return in.swiggy.android.network.interceptors.v.h((com.bumptech.glide.c) this.b, (List) this.f6799c, (kotlin.jvm.internal.u) this.f6800d);
        } finally {
            this.f6798a = false;
            Trace.endSection();
        }
    }

    @Override // io.reactivex.n
    public void onComplete() {
        if (this.f6798a) {
            return;
        }
        this.f6798a = true;
        ((io.reactivex.internal.operators.observable.c) this.f6800d).f86706a.subscribe(new com.google.android.play.core.integrity.d(this));
    }

    @Override // io.reactivex.n
    public void onError(Throwable th) {
        if (this.f6798a) {
            com.facebook.appevents.j.G(th);
        } else {
            this.f6798a = true;
            ((io.reactivex.n) this.f6799c).onError(th);
        }
    }

    @Override // io.reactivex.n
    public void onNext(Object obj) {
        onComplete();
    }

    @Override // io.reactivex.n
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.set((SequentialDisposable) this.b, bVar);
    }

    public t0(io.reactivex.internal.operators.observable.c cVar, SequentialDisposable sequentialDisposable, io.reactivex.n nVar) {
        this.f6800d = cVar;
        this.b = sequentialDisposable;
        this.f6799c = nVar;
    }

    public t0(com.bumptech.glide.c cVar, List list, kotlin.jvm.internal.u uVar) {
        this.b = cVar;
        this.f6799c = list;
        this.f6800d = uVar;
    }

    public t0(com.bumptech.glide.load.engine.p pVar, com.bumptech.glide.manager.o oVar) {
        this.f6800d = new androidx.work.impl.constraints.trackers.g(this, 1);
        this.f6799c = pVar;
        this.b = oVar;
    }

    public t0(int i2) {
        this.b = new ReentrantLock();
        this.f6799c = new long[i2];
        this.f6800d = new boolean[i2];
    }
}
