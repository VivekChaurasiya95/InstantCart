package in.swiggy.swiggylytics.core.eventHandler;

import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"in/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_3_4$1", "Landroidx/room/migration/a;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CommonEventsDatabase$Companion$MIGRATION_3_4$1 extends androidx.room.migration.a {
    @Override // androidx.room.migration.a
    public final void a(androidx.sqlite.db.framework.b bVar) {
        bVar.getClass();
        bVar.q("CREATE TABLE IF NOT EXISTS `event_meta` (`event_id` TEXT NOT NULL, `first_reason` TEXT, `last_reason` TEXT, `persist_count` INTEGER NOT NULL, `db_read_count` INTEGER NOT NULL, `network_attempt_count` INTEGER NOT NULL, `network_failure_count` INTEGER NOT NULL, `http_attempt_count` INTEGER NOT NULL, `first_persisted_at` INTEGER NOT NULL, `last_persisted_at` INTEGER NOT NULL, `last_db_read_at` INTEGER NOT NULL, `last_network_attempt_at` INTEGER NOT NULL, PRIMARY KEY(`event_id`))");
    }
}
