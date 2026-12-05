package androidx.camera.core.impl.utils.futures;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.appcompat.app.q;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import defpackage.w;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements androidx.concurrent.futures.k, com.google.android.datatransport.runtime.scheduling.persistence.h, com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1587a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f1588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1589d;

    public /* synthetic */ h(long j2, Object obj, Object obj2, int i2) {
        this.f1587a = i2;
        this.f1589d = obj;
        this.b = obj2;
        this.f1588c = j2;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    /* JADX INFO: renamed from: apply */
    public Object mo1apply(Object obj) {
        String str = (String) this.f1589d;
        LogEventDropped$Reason logEventDropped$Reason = (LogEventDropped$Reason) this.b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        String[] strArr = {str, Integer.toString(logEventDropped$Reason.getNumber())};
        Cursor cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr);
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j2 = this.f1588c;
            if (z) {
                String strH = w.h(j2, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?");
                String[] strArr2 = {str, Integer.toString(logEventDropped$Reason.getNumber())};
                if (sQLiteDatabase == null) {
                    sQLiteDatabase.execSQL(strH, strArr2);
                    return null;
                }
                SQLiteInstrumentation.execSQL(sQLiteDatabase, strH, strArr2);
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, Integer.valueOf(logEventDropped$Reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j2));
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                return null;
            }
            SQLiteInstrumentation.insert(sQLiteDatabase, "log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(final androidx.concurrent.futures.j jVar) {
        int i2 = this.f1587a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        final long j2 = this.f1588c;
        Object obj = this.b;
        Object obj2 = this.f1589d;
        final int i3 = 1;
        switch (i2) {
            case 0:
                androidx.concurrent.futures.m mVar = (androidx.concurrent.futures.m) obj2;
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) obj;
                k.e(true, mVar, jVar, in.swiggy.android.dodineoutwidgets.di.a.m());
                if (!mVar.b.isDone()) {
                    final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new q(16, jVar, mVar), j2, timeUnit);
                    mVar.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            ScheduledFuture scheduledFuture = scheduledFutureSchedule;
                            switch (i4) {
                                case 0:
                                    scheduledFuture.cancel(true);
                                    break;
                                default:
                                    scheduledFuture.cancel(true);
                                    break;
                            }
                        }
                    }, in.swiggy.android.dodineoutwidgets.di.a.m());
                }
                return "TimeoutFuture[" + mVar + "]";
            default:
                final com.google.common.util.concurrent.j jVar2 = (com.google.common.util.concurrent.j) obj2;
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) obj;
                k.e(true, jVar2, jVar, in.swiggy.android.dodineoutwidgets.di.a.m());
                if (!jVar2.isDone()) {
                    final ScheduledFuture scheduledFutureSchedule2 = scheduledExecutorService2.schedule(new Callable() { // from class: androidx.camera.core.impl.utils.futures.e
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return Boolean.valueOf(jVar.d(new TimeoutException("Future[" + jVar2 + "] is not done within " + j2 + " ms.")));
                        }
                    }, j2, timeUnit);
                    final int i4 = 0;
                    jVar2.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i4;
                            ScheduledFuture scheduledFuture = scheduledFutureSchedule2;
                            switch (i5) {
                                case 0:
                                    scheduledFuture.cancel(true);
                                    break;
                                default:
                                    scheduledFuture.cancel(true);
                                    break;
                            }
                        }
                    }, in.swiggy.android.dodineoutwidgets.di.a.m());
                }
                return "TimeoutFuture[" + jVar2 + "]";
        }
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        ((com.google.android.exoplayer2.analytics.c) obj).onRenderedFirstFrame((com.google.android.exoplayer2.analytics.a) this.f1589d, this.b, this.f1588c);
    }
}
