package in.swiggy.swiggylytics.core.metadata;

import android.content.Context;
import android.database.Cursor;
import androidx.room.u;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataReporter;", "", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class DbEventMetadataReporter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f85574a;
    public final ILogger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f85575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f85576d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataReporter$Companion;", "", "", "METRIC_NAME", "Ljava/lang/String;", "ATTR_PROCESS_START_MS", "ATTR_IS_FOREGROUND", "ATTR_TIMESTAMP_MS", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    public DbEventMetadataReporter(Context context, ILogger iLogger, long j2) {
        iLogger.getClass();
        this.f85574a = context;
        this.b = iLogger;
        this.f85575c = j2;
        this.f85576d = new AtomicBoolean(false);
    }

    public static MetaSnapshotRow b(Cursor cursor) {
        boolean z = !cursor.isNull(cursor.getColumnIndexOrThrow("meta_event_id"));
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("last_reason");
        String string = cursor.isNull(columnIndexOrThrow) ? null : cursor.getString(columnIndexOrThrow);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("db_read_count");
        int i2 = cursor.isNull(columnIndexOrThrow2) ? 0 : cursor.getInt(columnIndexOrThrow2);
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("network_attempt_count");
        int i3 = cursor.isNull(columnIndexOrThrow3) ? 0 : cursor.getInt(columnIndexOrThrow3);
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("network_failure_count");
        return new MetaSnapshotRow(i2, i3, cursor.isNull(columnIndexOrThrow4) ? 0 : cursor.getInt(columnIndexOrThrow4), string, z);
    }

    public final LinkedHashMap a(long j2, boolean z) {
        if (this.f85576d.compareAndSet(false, true)) {
            DbEventMetadataAggregator dbEventMetadataAggregator = new DbEventMetadataAggregator();
            boolean z2 = false;
            for (MetaStore metaStore : MetaStore.values()) {
                try {
                    u uVarDatabase = metaStore.database(this.f85574a);
                    uVarDatabase.k().I0().q(metaStore.getSqlReconcile());
                    String sqlSnapshotRows = metaStore.getSqlSnapshotRows();
                    sqlSnapshotRows.getClass();
                    uVarDatabase.a();
                    uVarDatabase.b();
                    Cursor cursorU = uVarDatabase.k().I0().u(new androidx.work.impl.model.c(sqlSnapshotRows, null));
                    while (cursorU.moveToNext()) {
                        try {
                            dbEventMetadataAggregator.a(metaStore, b(cursorU));
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                com.facebook.appevents.c.j(cursorU, th);
                                throw th2;
                            }
                        }
                    }
                    cursorU.close();
                    z2 = true;
                } catch (Exception e2) {
                    this.b.e("DbEventMetadata", w.n("Failed snapshot for ", metaStore.getKey(), ComposeSessionReplayConstants.Formats.COLON_SPACE, e2.getMessage()));
                }
            }
            if (z2) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = dbEventMetadataAggregator.f85573a;
                Long l2 = (Long) linkedHashMap2.get("total_events_in_db");
                linkedHashMap.put("total_events_in_db", Long.valueOf(l2 != null ? l2.longValue() : 0L));
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    linkedHashMap.put((String) entry.getKey(), Long.valueOf(((Number) entry.getValue()).longValue()));
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
                linkedHashMap3.put("process_start_ms", Long.valueOf(this.f85575c));
                linkedHashMap3.put("is_foreground", Boolean.valueOf(z));
                linkedHashMap3.put("timestamp_ms", Long.valueOf(j2));
                return linkedHashMap3;
            }
        }
        return null;
    }
}
