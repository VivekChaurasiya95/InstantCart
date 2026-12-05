package androidx.datastore.core;

import java.io.FileOutputStream;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class o extends l implements b0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.b0
    public final Object d(Object obj, ContinuationImpl continuationImpl) {
        FileWriteScope$writeData$1 fileWriteScope$writeData$1;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (continuationImpl instanceof FileWriteScope$writeData$1) {
            fileWriteScope$writeData$1 = (FileWriteScope$writeData$1) continuationImpl;
            int i2 = fileWriteScope$writeData$1.f10278e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileWriteScope$writeData$1.f10278e = i2 - Integer.MIN_VALUE;
            } else {
                fileWriteScope$writeData$1 = new FileWriteScope$writeData$1(this, continuationImpl);
            }
        } else {
            fileWriteScope$writeData$1 = new FileWriteScope$writeData$1(this, continuationImpl);
        }
        Object obj2 = fileWriteScope$writeData$1.f10276c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = fileWriteScope$writeData$1.f10278e;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            if (this.b.get()) {
                defpackage.e.f("This scope has already been closed.");
                return null;
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f10317a);
            try {
                androidx.datastore.preferences.core.i iVar = androidx.datastore.preferences.core.i.f10384a;
                y yVar = new y(fileOutputStream3);
                fileWriteScope$writeData$1.f10275a = fileOutputStream3;
                fileWriteScope$writeData$1.b = fileOutputStream3;
                fileWriteScope$writeData$1.f10278e = 1;
                if (iVar.b(obj, yVar, fileWriteScope$writeData$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fileOutputStream2 = fileWriteScope$writeData$1.b;
            fileOutputStream = fileWriteScope$writeData$1.f10275a;
            try {
                kotlin.l.b(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    com.facebook.appevents.c.j(fileOutputStream, th);
                    throw th3;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        com.facebook.appevents.c.j(fileOutputStream, null);
        return Unit.f87273a;
    }
}
