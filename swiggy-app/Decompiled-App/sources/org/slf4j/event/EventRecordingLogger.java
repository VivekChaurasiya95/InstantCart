package org.slf4j.event;

import java.util.Queue;
import org.slf4j.helpers.LegacyAbstractLogger;
import org.slf4j.helpers.d;

/* JADX INFO: loaded from: classes8.dex */
public class EventRecordingLogger extends LegacyAbstractLogger {
    private static final long serialVersionUID = -176083308134819629L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f90817a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Queue f90818c;

    @Override // org.slf4j.helpers.AbstractLogger
    public final void g(Level level, Object[] objArr) {
        a aVar = new a();
        System.currentTimeMillis();
        aVar.f90819a = level;
        aVar.b = this.b;
        Thread.currentThread().getName();
        aVar.f90820c = objArr;
        this.f90818c.add(aVar);
    }

    @Override // org.slf4j.b
    public final String getName() {
        return this.f90817a;
    }

    @Override // org.slf4j.b
    public final boolean isDebugEnabled() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean isErrorEnabled() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean isInfoEnabled() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean isTraceEnabled() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean isWarnEnabled() {
        return true;
    }
}
