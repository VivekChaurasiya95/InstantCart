package in.swiggy.swiggylytics.core.store;

import android.content.Context;
import androidx.room.t;
import androidx.room.u;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NonConfigAppDatabase extends u {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static NonConfigAppDatabase f85671l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.room.migration.a f85672m = new AnonymousClass1(1, 2);
    public static final androidx.room.migration.a n = new AnonymousClass2(2, 3);
    public static final androidx.room.migration.a o = new AnonymousClass3(3, 4);

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.store.NonConfigAppDatabase$1, reason: invalid class name */
    @Instrumented
    public class AnonymousClass1 extends androidx.room.migration.a {
        @Override // androidx.room.migration.a
        public final void a(androidx.sqlite.db.framework.b bVar) {
            bVar.q("ALTER TABLE event ADD COLUMN uuid TEXT");
        }
    }

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.store.NonConfigAppDatabase$2, reason: invalid class name */
    @Instrumented
    public class AnonymousClass2 extends androidx.room.migration.a {
        @Override // androidx.room.migration.a
        public final void a(androidx.sqlite.db.framework.b bVar) {
            bVar.q("ALTER TABLE event ADD COLUMN event_id TEXT");
            bVar.q("CREATE UNIQUE INDEX IF NOT EXISTS index_event_event_id ON event (event_id)");
            bVar.q("UPDATE event SET event_id = CAST(uid AS TEXT) WHERE event_id IS NULL");
        }
    }

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.store.NonConfigAppDatabase$3, reason: invalid class name */
    @Instrumented
    public class AnonymousClass3 extends androidx.room.migration.a {
        @Override // androidx.room.migration.a
        public final void a(androidx.sqlite.db.framework.b bVar) {
            bVar.q("CREATE TABLE IF NOT EXISTS `event_meta` (`event_id` TEXT NOT NULL, `first_reason` TEXT, `last_reason` TEXT, `persist_count` INTEGER NOT NULL, `db_read_count` INTEGER NOT NULL, `network_attempt_count` INTEGER NOT NULL, `network_failure_count` INTEGER NOT NULL, `http_attempt_count` INTEGER NOT NULL, `first_persisted_at` INTEGER NOT NULL, `last_persisted_at` INTEGER NOT NULL, `last_db_read_at` INTEGER NOT NULL, `last_network_attempt_at` INTEGER NOT NULL, PRIMARY KEY(`event_id`))");
        }
    }

    public static NonConfigAppDatabase z(Context context) {
        if (f85671l == null) {
            t tVarD = androidx.room.b.d(context.getApplicationContext(), NonConfigAppDatabase.class, "swiggylytics-database");
            tVarD.a(f85672m, n, o);
            f85671l = (NonConfigAppDatabase) tVarD.b();
        }
        return f85671l;
    }

    public abstract EventDao x();

    public abstract EventMetaDao y();
}
