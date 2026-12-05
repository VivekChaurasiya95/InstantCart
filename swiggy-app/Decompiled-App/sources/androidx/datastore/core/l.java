package androidx.datastore.core;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public class l implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f10317a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public l(File file) {
        this.f10317a = file;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.datastore.core.l] */
    public static Object f(l lVar, ContinuationImpl continuationImpl) {
        FileReadScope$readData$1 fileReadScope$readData$1;
        Throwable th;
        Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th2;
        if (continuationImpl instanceof FileReadScope$readData$1) {
            fileReadScope$readData$1 = (FileReadScope$readData$1) continuationImpl;
            int i2 = fileReadScope$readData$1.f10263e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileReadScope$readData$1.f10263e = i2 - Integer.MIN_VALUE;
            } else {
                fileReadScope$readData$1 = new FileReadScope$readData$1(lVar, continuationImpl);
            }
        } else {
            fileReadScope$readData$1 = new FileReadScope$readData$1(lVar, continuationImpl);
        }
        Object obj = fileReadScope$readData$1.f10261c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r2 = fileReadScope$readData$1.f10263e;
        androidx.datastore.preferences.core.i iVar = androidx.datastore.preferences.core.i.f10384a;
        boolean z = true;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    fileInputStream = fileReadScope$readData$1.b;
                    r2 = (l) fileReadScope$readData$1.f10260a;
                    try {
                        kotlin.l.b(obj);
                        com.facebook.appevents.c.j(fileInputStream, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            com.facebook.appevents.c.j(fileInputStream, th2);
                            throw th4;
                        }
                    }
                }
                if (r2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (Closeable) fileReadScope$readData$1.f10260a;
                try {
                    kotlin.l.b(obj);
                    com.facebook.appevents.c.j(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        com.facebook.appevents.c.j(closeable, th);
                        throw th6;
                    }
                }
            }
            kotlin.l.b(obj);
            if (lVar.b.get()) {
                defpackage.e.f("This scope has already been closed.");
                return null;
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(lVar.f10317a);
                try {
                    fileReadScope$readData$1.f10260a = lVar;
                    fileReadScope$readData$1.b = fileInputStream2;
                    fileReadScope$readData$1.f10263e = 1;
                    Object objA = iVar.a(fileInputStream2);
                    if (objA != coroutineSingletons) {
                        fileInputStream = fileInputStream2;
                        obj = objA;
                        com.facebook.appevents.c.j(fileInputStream, null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    r2 = lVar;
                    fileInputStream = fileInputStream2;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!lVar.f10317a.exists()) {
                    return new androidx.datastore.preferences.core.b(z);
                }
                FileInputStream fileInputStream3 = new FileInputStream(lVar.f10317a);
                try {
                    fileReadScope$readData$1.f10260a = fileInputStream3;
                    fileReadScope$readData$1.b = null;
                    fileReadScope$readData$1.f10263e = 2;
                    Object objA2 = iVar.a(fileInputStream3);
                    if (objA2 != coroutineSingletons) {
                        obj = objA2;
                        closeable = fileInputStream3;
                        com.facebook.appevents.c.j(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream3;
                    throw th;
                }
            }
            return coroutineSingletons;
        } catch (FileNotFoundException unused2) {
            lVar = r2;
        }
    }

    @Override // androidx.datastore.core.s
    public final Object a(kotlin.coroutines.d dVar) {
        return f(this, (ContinuationImpl) dVar);
    }

    @Override // androidx.datastore.core.b
    public final void close() {
        this.b.set(true);
    }
}
