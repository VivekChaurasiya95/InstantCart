package com.mixpanel.android.sessionreplay;

import androidx.concurrent.futures.q;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static volatile h b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile q f23643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlinx.coroutines.scheduling.d f23644e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f23641a = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.mixpanel.android.sessionreplay.logging.b f23642c = new com.mixpanel.android.sessionreplay.logging.b();

    static {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        f23644e = kotlinx.coroutines.scheduling.d.f88225a;
    }

    public static void a(com.mixpanel.android.sessionreplay.models.d dVar) {
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.b bVar = f23642c;
        ReentrantReadWriteLock reentrantReadWriteLock = com.mixpanel.android.sessionreplay.logging.a.f23647c;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i3 = 0; i3 < readHoldCount; i3++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            com.mixpanel.android.sessionreplay.logging.a.f23646a.remove(bVar);
            for (int i4 = 0; i4 < readHoldCount; i4++) {
                lock.lock();
            }
            writeLock.unlock();
            if (!dVar.f23659f) {
                for (LogLevel logLevel : LogLevel.getEntries()) {
                    ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    logLevel.getClass();
                    ReentrantReadWriteLock reentrantReadWriteLock2 = com.mixpanel.android.sessionreplay.logging.a.f23647c;
                    ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock2.readLock();
                    int readHoldCount2 = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
                    for (int i5 = 0; i5 < readHoldCount2; i5++) {
                        lock2.unlock();
                    }
                    ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
                    writeLock2.lock();
                    try {
                        com.mixpanel.android.sessionreplay.logging.a.b.remove(logLevel);
                        for (int i6 = 0; i6 < readHoldCount2; i6++) {
                            lock2.lock();
                        }
                        writeLock2.unlock();
                    } catch (Throwable th) {
                        while (i2 < readHoldCount2) {
                            lock2.lock();
                            i2++;
                        }
                        writeLock2.unlock();
                        throw th;
                    }
                }
                return;
            }
            ReentrantReadWriteLock reentrantReadWriteLock3 = com.mixpanel.android.sessionreplay.logging.a.f23647c;
            ReentrantReadWriteLock.ReadLock lock3 = reentrantReadWriteLock3.readLock();
            int readHoldCount3 = reentrantReadWriteLock3.getWriteHoldCount() == 0 ? reentrantReadWriteLock3.getReadHoldCount() : 0;
            for (int i7 = 0; i7 < readHoldCount3; i7++) {
                lock3.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock3 = reentrantReadWriteLock3.writeLock();
            writeLock3.lock();
            try {
                com.mixpanel.android.sessionreplay.logging.a.f23646a.add(bVar);
                for (int i8 = 0; i8 < readHoldCount3; i8++) {
                    lock3.lock();
                }
                writeLock3.unlock();
                for (LogLevel logLevel2 : LogLevel.getEntries()) {
                    ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    logLevel2.getClass();
                    ReentrantReadWriteLock reentrantReadWriteLock4 = com.mixpanel.android.sessionreplay.logging.a.f23647c;
                    ReentrantReadWriteLock.ReadLock lock4 = reentrantReadWriteLock4.readLock();
                    int readHoldCount4 = reentrantReadWriteLock4.getWriteHoldCount() == 0 ? reentrantReadWriteLock4.getReadHoldCount() : 0;
                    for (int i9 = 0; i9 < readHoldCount4; i9++) {
                        lock4.unlock();
                    }
                    ReentrantReadWriteLock.WriteLock writeLock4 = reentrantReadWriteLock4.writeLock();
                    writeLock4.lock();
                    try {
                        com.mixpanel.android.sessionreplay.logging.a.b.add(logLevel2);
                        for (int i10 = 0; i10 < readHoldCount4; i10++) {
                            lock4.lock();
                        }
                        writeLock4.unlock();
                    } catch (Throwable th2) {
                        while (i2 < readHoldCount4) {
                            lock4.lock();
                            i2++;
                        }
                        writeLock4.unlock();
                        throw th2;
                    }
                }
                ArrayList arrayList4 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Logging Enabled");
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Initializing Session Replay");
            } catch (Throwable th3) {
                while (i2 < readHoldCount3) {
                    lock3.lock();
                    i2++;
                }
                writeLock3.unlock();
                throw th3;
            }
        } catch (Throwable th4) {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th4;
        }
    }
}
