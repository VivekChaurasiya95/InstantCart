package in.swiggy.swiggylytics.core.metadata;

import android.content.Context;
import androidx.room.u;
import androidx.work.impl.model.p;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventsDatabase;
import in.swiggy.swiggylytics.core.store.AppDatabase;
import in.swiggy.swiggylytics.core.store.NonConfigAppDatabase;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/MetaStore;", "", "", PayU3DS2Constants.KEY, "primaryTable", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/room/u;", "database", "(Landroid/content/Context;)Landroidx/room/u;", "Lin/swiggy/swiggylytics/core/metadata/EventMetaDao;", "metaDao", "(Landroid/content/Context;)Lin/swiggy/swiggylytics/core/metadata/EventMetaDao;", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "getPrimaryTable", "getSqlReconcile", "sqlReconcile", "getSqlSnapshotRows", "sqlSnapshotRows", "ANALYTICS", "NON_CONFIG", "COMMON", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum MetaStore {
    ANALYTICS("analytics_db", LoggingConstants.THREE_DS_EVENT),
    NON_CONFIG("non_config_db", LoggingConstants.THREE_DS_EVENT),
    COMMON("common_db", "common_event");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String key;

    @NotNull
    private final String primaryTable;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85587a;

        static {
            int[] iArr = new int[MetaStore.values().length];
            try {
                iArr[MetaStore.ANALYTICS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MetaStore.NON_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MetaStore.COMMON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f85587a = iArr;
        }
    }

    MetaStore(String str, String str2) {
        this.key = str;
        this.primaryTable = str2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final u database(@NotNull Context context) {
        context.getClass();
        int i2 = WhenMappings.f85587a[ordinal()];
        if (i2 == 1) {
            AppDatabase appDatabaseZ = AppDatabase.z(context);
            appDatabaseZ.getClass();
            return appDatabaseZ;
        }
        if (i2 == 2) {
            NonConfigAppDatabase nonConfigAppDatabaseZ = NonConfigAppDatabase.z(context);
            nonConfigAppDatabaseZ.getClass();
            return nonConfigAppDatabaseZ;
        }
        if (i2 == 3) {
            return CommonEventsDatabase.Companion.a(context);
        }
        p.j();
        return null;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getPrimaryTable() {
        return this.primaryTable;
    }

    @NotNull
    public final String getSqlReconcile() {
        return w.D("DELETE FROM event_meta WHERE event_id NOT IN (SELECT event_id FROM ", this.primaryTable, " WHERE event_id IS NOT NULL)");
    }

    @NotNull
    public final String getSqlSnapshotRows() {
        return w.D("SELECT e.is_in_memory AS is_in_memory, e.time_stamp AS time_stamp, m.event_id AS meta_event_id, m.first_reason, m.last_reason, m.persist_count, m.db_read_count, m.network_attempt_count, m.network_failure_count, m.http_attempt_count, m.last_db_read_at FROM ", this.primaryTable, " e LEFT JOIN event_meta m ON e.event_id = m.event_id");
    }

    @NotNull
    public final EventMetaDao metaDao(@NotNull Context context) {
        context.getClass();
        int i2 = WhenMappings.f85587a[ordinal()];
        if (i2 == 1) {
            EventMetaDao eventMetaDaoY = AppDatabase.z(context).y();
            eventMetaDaoY.getClass();
            return eventMetaDaoY;
        }
        if (i2 == 2) {
            EventMetaDao eventMetaDaoY2 = NonConfigAppDatabase.z(context).y();
            eventMetaDaoY2.getClass();
            return eventMetaDaoY2;
        }
        if (i2 == 3) {
            return CommonEventsDatabase.Companion.a(context).y();
        }
        p.j();
        return null;
    }
}
