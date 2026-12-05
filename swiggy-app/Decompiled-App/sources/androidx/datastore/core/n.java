package androidx.datastore.core;

import android.os.Build;
import com.newrelic.agent.android.payload.AbstractFileStore;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class n implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f10321a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f10322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f10323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f10324e;

    public n(File file, t tVar, Function0 function0) {
        tVar.getClass();
        this.f10321a = file;
        this.b = tVar;
        this.f10322c = function0;
        this.f10323d = new AtomicBoolean(false);
        this.f10324e = kotlinx.coroutines.sync.d.a();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008e */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:56:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(kotlin.jvm.functions.c cVar, ContinuationImpl continuationImpl) throws Throwable {
        FileStorageConnection$readScope$1 fileStorageConnection$readScope$1;
        boolean zG;
        Throwable th;
        l lVar;
        n nVar;
        boolean z;
        if (continuationImpl instanceof FileStorageConnection$readScope$1) {
            fileStorageConnection$readScope$1 = (FileStorageConnection$readScope$1) continuationImpl;
            int i2 = fileStorageConnection$readScope$1.f10268f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileStorageConnection$readScope$1.f10268f = i2 - Integer.MIN_VALUE;
            } else {
                fileStorageConnection$readScope$1 = new FileStorageConnection$readScope$1(this, continuationImpl);
            }
        } else {
            fileStorageConnection$readScope$1 = new FileStorageConnection$readScope$1(this, continuationImpl);
        }
        Object obj = fileStorageConnection$readScope$1.f10266d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = fileStorageConnection$readScope$1.f10268f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (this.f10323d.get()) {
                defpackage.e.f("StorageConnection has already been disposed.");
                return null;
            }
            zG = this.f10324e.g();
            l lVar2 = new l(this.f10321a);
            try {
                Boolean boolValueOf = Boolean.valueOf(zG);
                fileStorageConnection$readScope$1.f10264a = this;
                fileStorageConnection$readScope$1.b = lVar2;
                fileStorageConnection$readScope$1.f10265c = zG;
                fileStorageConnection$readScope$1.f10268f = 1;
                Object objInvoke = ((StorageConnectionKt$readData$2) cVar).invoke(lVar2, boolValueOf, fileStorageConnection$readScope$1);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                nVar = this;
                z = zG;
                obj = objInvoke;
                lVar = lVar2;
                lVar.close();
                th = null;
                if (th != null) {
                    throw th;
                }
                if (z) {
                    nVar.f10324e.e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                lVar = lVar2;
                lVar.close();
                throw th;
            }
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = fileStorageConnection$readScope$1.f10265c;
        lVar = fileStorageConnection$readScope$1.b;
        nVar = fileStorageConnection$readScope$1.f10264a;
        try {
            kotlin.l.b(obj);
            try {
                lVar.close();
                th = null;
            } catch (Throwable th3) {
                th = th3;
            }
            if (th != null) {
                if (z) {
                    nVar.f10324e.e(null);
                }
                return obj;
            }
            try {
                throw th;
            } catch (Throwable th4) {
                th = th4;
                zG = z;
                this = nVar;
            }
        } catch (Throwable th5) {
            zG = z;
            this = nVar;
            th = th5;
            try {
                lVar.close();
                throw th;
            } catch (Throwable th6) {
                kotlin.e.a(th, th6);
                throw th;
            }
        }
        if (zG) {
            this.f10324e.e(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[Catch: all -> 0x0104, IOException -> 0x0107, TRY_ENTER, TryCatch #8 {IOException -> 0x0107, all -> 0x0104, blocks: (B:42:0x00c9, B:44:0x00cf, B:46:0x00d7, B:50:0x00e3, B:51:0x0103, B:47:0x00dc, B:58:0x0111, B:65:0x011f, B:64:0x011c), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[Catch: all -> 0x0104, IOException -> 0x0107, TryCatch #8 {IOException -> 0x0107, all -> 0x0104, blocks: (B:42:0x00c9, B:44:0x00cf, B:46:0x00d7, B:50:0x00e3, B:51:0x0103, B:47:0x00dc, B:58:0x0111, B:65:0x011f, B:64:0x011c), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7 A[Catch: all -> 0x0104, IOException -> 0x0107, TryCatch #8 {IOException -> 0x0107, all -> 0x0104, blocks: (B:42:0x00c9, B:44:0x00cf, B:46:0x00d7, B:50:0x00e3, B:51:0x0103, B:47:0x00dc, B:58:0x0111, B:65:0x011f, B:64:0x011c), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc A[Catch: all -> 0x0104, IOException -> 0x0107, TryCatch #8 {IOException -> 0x0107, all -> 0x0104, blocks: (B:42:0x00c9, B:44:0x00cf, B:46:0x00d7, B:50:0x00e3, B:51:0x0103, B:47:0x00dc, B:58:0x0111, B:65:0x011f, B:64:0x011c), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3 A[Catch: all -> 0x0104, IOException -> 0x0107, TryCatch #8 {IOException -> 0x0107, all -> 0x0104, blocks: (B:42:0x00c9, B:44:0x00cf, B:46:0x00d7, B:50:0x00e3, B:51:0x0103, B:47:0x00dc, B:58:0x0111, B:65:0x011f, B:64:0x011c), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111 A[Catch: all -> 0x0104, IOException -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x0107, all -> 0x0104, blocks: (B:42:0x00c9, B:44:0x00cf, B:46:0x00d7, B:50:0x00e3, B:51:0x0103, B:47:0x00dc, B:58:0x0111, B:65:0x011f, B:64:0x011c), top: B:77:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00e3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.File, java.lang.Object] */
    @Override // androidx.datastore.core.w
    public final Object c(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        FileStorageConnection$writeScope$1 fileStorageConnection$writeScope$1;
        ?? file;
        kotlinx.coroutines.sync.a aVar;
        o oVar;
        Throwable th;
        o oVar2;
        n nVar;
        kotlinx.coroutines.sync.a aVar2;
        ?? r9;
        File file2;
        boolean zRenameTo;
        if (continuationImpl instanceof FileStorageConnection$writeScope$1) {
            fileStorageConnection$writeScope$1 = (FileStorageConnection$writeScope$1) continuationImpl;
            int i2 = fileStorageConnection$writeScope$1.f10274g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileStorageConnection$writeScope$1.f10274g = i2 - Integer.MIN_VALUE;
            } else {
                fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, continuationImpl);
            }
        } else {
            fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, continuationImpl);
        }
        ?? r10 = fileStorageConnection$writeScope$1.f10272e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = fileStorageConnection$writeScope$1.f10274g;
        try {
            try {
                try {
                    try {
                        if (i3 == 0) {
                            kotlin.l.b(r10);
                            if (this.f10323d.get()) {
                                defpackage.e.f("StorageConnection has already been disposed.");
                                return null;
                            }
                            File file3 = this.f10321a;
                            File parentFile = file3.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    kotlinx.io.a.A(file3, "Unable to create parent directories of ");
                                    return null;
                                }
                            }
                            fileStorageConnection$writeScope$1.f10269a = this;
                            fileStorageConnection$writeScope$1.b = function2;
                            aVar = this.f10324e;
                            fileStorageConnection$writeScope$1.f10270c = aVar;
                            fileStorageConnection$writeScope$1.f10274g = 1;
                            if (aVar.a(fileStorageConnection$writeScope$1) != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (i3 != 1) {
                            if (i3 != 2) {
                                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            oVar2 = fileStorageConnection$writeScope$1.f10271d;
                            File file4 = (File) fileStorageConnection$writeScope$1.f10270c;
                            aVar2 = (kotlinx.coroutines.sync.a) fileStorageConnection$writeScope$1.b;
                            nVar = fileStorageConnection$writeScope$1.f10269a;
                            try {
                                kotlin.l.b(r10);
                                r9 = file4;
                                try {
                                    oVar2.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (r9.exists()) {
                                    file2 = nVar.f10321a;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        zRenameTo = a.a(r9, file2);
                                    } else {
                                        zRenameTo = r9.renameTo(file2);
                                    }
                                    if (zRenameTo) {
                                        throw new IOException("Unable to rename " + r9 + " to " + nVar.f10321a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                aVar2.e(null);
                                return Unit.f87273a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    oVar2.close();
                                } catch (Throwable th4) {
                                    kotlin.e.a(th, th4);
                                }
                                throw th;
                            }
                        }
                        kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) fileStorageConnection$writeScope$1.f10270c;
                        function2 = (Function2) fileStorageConnection$writeScope$1.b;
                        n nVar2 = fileStorageConnection$writeScope$1.f10269a;
                        kotlin.l.b(r10);
                        aVar = aVar3;
                        this = nVar2;
                        fileStorageConnection$writeScope$1.f10269a = this;
                        fileStorageConnection$writeScope$1.b = aVar;
                        fileStorageConnection$writeScope$1.f10270c = file;
                        fileStorageConnection$writeScope$1.f10271d = oVar;
                        fileStorageConnection$writeScope$1.f10274g = 2;
                        if (function2.invoke(oVar, fileStorageConnection$writeScope$1) != coroutineSingletons) {
                            nVar = this;
                            aVar2 = aVar;
                            r9 = file;
                            oVar2 = oVar;
                            oVar2.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (r9.exists()) {
                                file2 = nVar.f10321a;
                                if (Build.VERSION.SDK_INT >= 26) {
                                    zRenameTo = a.a(r9, file2);
                                } else {
                                    zRenameTo = r9.renameTo(file2);
                                }
                                if (zRenameTo) {
                                    throw new IOException("Unable to rename " + r9 + " to " + nVar.f10321a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                            }
                            aVar2.e(null);
                            return Unit.f87273a;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th5) {
                        th = th5;
                        oVar2 = oVar;
                        oVar2.close();
                        throw th;
                    }
                    oVar = new o(file);
                } catch (IOException e2) {
                    e = e2;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.f10321a.getAbsolutePath() + AbstractFileStore.TMP_SUFFIX);
            } catch (Throwable th6) {
                th = th6;
                r10.e(null);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            file = function2;
        } catch (Throwable th7) {
            th = th7;
            r10 = coroutineSingletons;
            r10.e(null);
            throw th;
        }
    }

    @Override // androidx.datastore.core.b
    public final void close() {
        this.f10323d.set(true);
        ((FileStorage$createConnection$2) this.f10322c).invoke();
    }

    @Override // androidx.datastore.core.w
    public final t e() {
        return this.b;
    }
}
