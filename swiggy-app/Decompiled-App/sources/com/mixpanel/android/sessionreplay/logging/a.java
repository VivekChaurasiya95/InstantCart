package com.mixpanel.android.sessionreplay.logging;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.collections.x;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f23646a = new ArrayList();
    public static final LinkedHashSet b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantReadWriteLock f23647c = new ReentrantReadWriteLock();

    public static void a(LogLevel logLevel, String str) {
        Iterable iterableS;
        String fileName;
        String methodName;
        ReentrantReadWriteLock reentrantReadWriteLock = f23647c;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            boolean zContains = b.contains(logLevel);
            lock.unlock();
            if (zContains) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                stackTrace.getClass();
                stackTrace.getClass();
                int length = stackTrace.length - 2;
                int i2 = 0;
                if (length < 0) {
                    length = 0;
                }
                Object obj = null;
                if (length < 0) {
                    kotlinx.io.a.q(l.j(length, "Requested element count ", " is less than zero."));
                    iterableS = null;
                } else if (length == 0) {
                    iterableS = EmptyList.f87280a;
                } else {
                    int length2 = stackTrace.length;
                    iterableS = length >= length2 ? x.S(stackTrace) : length == 1 ? z.c(stackTrace[length2 - 1]) : u.c(u.k(stackTrace, length2 - length, length2));
                }
                for (Object obj2 : iterableS) {
                    StackTraceElement stackTraceElement = (StackTraceElement) obj2;
                    if (!Intrinsics.e(stackTraceElement.getClassName(), a.class.getName())) {
                        String className = stackTraceElement.getClassName();
                        className.getClass();
                        if (!kotlin.text.x.x(className, "kotlin.coroutines", false)) {
                            String className2 = stackTraceElement.getClassName();
                            className2.getClass();
                            if (!kotlin.text.x.x(className2, "kotlinx.coroutines", false)) {
                                String className3 = stackTraceElement.getClassName();
                                className3.getClass();
                                if (!kotlin.text.x.x(className3, "java.lang.Thread", false)) {
                                    String className4 = stackTraceElement.getClassName();
                                    className4.getClass();
                                    if (!StringsKt.L(className4, '$')) {
                                        obj = obj2;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                StackTraceElement stackTraceElement2 = (StackTraceElement) obj;
                if (stackTraceElement2 == null || (fileName = stackTraceElement2.getFileName()) == null) {
                    fileName = "Unknown File";
                }
                if (stackTraceElement2 == null || (methodName = stackTraceElement2.getMethodName()) == null) {
                    methodName = "Unknown Function";
                }
                str.getClass();
                logLevel.getClass();
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i3 = 0; i3 < readHoldCount; i3++) {
                    lock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    Iterator it = f23646a.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).getClass();
                        LogInstrumentation.d("MixpanelSessionReplay", "[Mixpanel Session Replay - " + fileName + " - func " + methodName + "] (" + logLevel.name() + ") - " + str);
                    }
                    while (i2 < readHoldCount) {
                        lock2.lock();
                        i2++;
                    }
                    writeLock.unlock();
                } catch (Throwable th) {
                    while (i2 < readHoldCount) {
                        lock2.lock();
                        i2++;
                    }
                    writeLock.unlock();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }
}
