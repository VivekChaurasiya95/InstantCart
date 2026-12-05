package in.swiggy.swiggylytics.core.eventHandler;

import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"in/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase$Companion$MIGRATION_2_3$1", "Landroidx/room/migration/a;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CommonEventsDatabase$Companion$MIGRATION_2_3$1 extends androidx.room.migration.a {
    @Override // androidx.room.migration.a
    public final void a(androidx.sqlite.db.framework.b bVar) {
        bVar.getClass();
        bVar.q("ALTER TABLE common_event ADD COLUMN event_id TEXT");
        bVar.q("CREATE UNIQUE INDEX IF NOT EXISTS index_common_event_event_id ON common_event (event_id)");
        bVar.q("UPDATE common_event SET event_id = CAST(uid AS TEXT) WHERE event_id IS NULL");
    }
}
