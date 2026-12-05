package in.swiggy.swiggylytics.core.eventHandler;

import androidx.recyclerview.widget.n0;
import androidx.room.i;
import androidx.room.util.f;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao_CommonEventsDatabase_Impl;
import in.swiggy.swiggylytics.core.store.CommonEventsDao;
import in.swiggy.swiggylytics.core.store.CommonEventsDao_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase_Impl;", "Lin/swiggy/swiggylytics/core/eventHandler/CommonEventsDatabase;", "<init>", "()V", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CommonEventsDatabase_Impl extends CommonEventsDatabase {
    public final Lazy p;
    public final Lazy q;

    public CommonEventsDatabase_Impl() {
        final int i2 = 0;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.swiggylytics.core.eventHandler.d
            public final /* synthetic */ CommonEventsDatabase_Impl b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                CommonEventsDatabase_Impl commonEventsDatabase_Impl = this.b;
                switch (i3) {
                    case 0:
                        return new CommonEventsDao_Impl(commonEventsDatabase_Impl);
                    default:
                        return new EventMetaDao_CommonEventsDatabase_Impl(commonEventsDatabase_Impl);
                }
            }
        });
        final int i3 = 1;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.swiggylytics.core.eventHandler.d
            public final /* synthetic */ CommonEventsDatabase_Impl b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CommonEventsDatabase_Impl commonEventsDatabase_Impl = this.b;
                switch (i4) {
                    case 0:
                        return new CommonEventsDao_Impl(commonEventsDatabase_Impl);
                    default:
                        return new EventMetaDao_CommonEventsDatabase_Impl(commonEventsDatabase_Impl);
                }
            }
        });
    }

    @Override // androidx.room.u
    public final List d(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // androidx.room.u
    public final i e() {
        return new i(this, new LinkedHashMap(), new LinkedHashMap(), "common_event", "event_meta");
    }

    @Override // androidx.room.u
    public final n0 f() {
        return new n0() { // from class: in.swiggy.swiggylytics.core.eventHandler.CommonEventsDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(4, "82a01e4a5c61b17b09c2a55fad6e80a4", "0581a5ed66c969e11d2ab6ce2ae54b84");
            }

            @Override // androidx.recyclerview.widget.n0
            public final void a(androidx.sqlite.a aVar) {
                aVar.getClass();
                v.k(aVar, "CREATE TABLE IF NOT EXISTS `common_event` (`uid` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `event_id` TEXT, `uuid` TEXT, `postable_data` TEXT, `event_type` TEXT, `screen_name` TEXT, `object_name` TEXT, `time_stamp` INTEGER NOT NULL, `is_orphan` INTEGER NOT NULL, `is_in_memory` INTEGER NOT NULL, `param_1` TEXT, `param_2` TEXT)");
                v.k(aVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_common_event_event_id` ON `common_event` (`event_id`)");
                v.k(aVar, "CREATE TABLE IF NOT EXISTS `event_meta` (`event_id` TEXT NOT NULL, `first_reason` TEXT, `last_reason` TEXT, `persist_count` INTEGER NOT NULL, `db_read_count` INTEGER NOT NULL, `network_attempt_count` INTEGER NOT NULL, `network_failure_count` INTEGER NOT NULL, `http_attempt_count` INTEGER NOT NULL, `first_persisted_at` INTEGER NOT NULL, `last_persisted_at` INTEGER NOT NULL, `last_db_read_at` INTEGER NOT NULL, `last_network_attempt_at` INTEGER NOT NULL, PRIMARY KEY(`event_id`))");
                v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '82a01e4a5c61b17b09c2a55fad6e80a4')");
            }

            @Override // androidx.recyclerview.widget.n0
            public final void c(androidx.sqlite.a aVar) {
                aVar.getClass();
                v.k(aVar, "DROP TABLE IF EXISTS `common_event`");
                v.k(aVar, "DROP TABLE IF EXISTS `event_meta`");
            }

            @Override // androidx.recyclerview.widget.n0
            public final void s(androidx.sqlite.a aVar) {
                aVar.getClass();
            }

            @Override // androidx.recyclerview.widget.n0
            public final void t(androidx.sqlite.a aVar) {
                aVar.getClass();
                this.f85417d.s(aVar);
            }

            @Override // androidx.recyclerview.widget.n0
            public final void u(androidx.sqlite.a aVar) {
                aVar.getClass();
            }

            @Override // androidx.recyclerview.widget.n0
            public final void v(androidx.sqlite.a aVar) {
                aVar.getClass();
                androidx.camera.core.c.k(aVar);
            }

            @Override // androidx.recyclerview.widget.n0
            public final androidx.room.v w(androidx.sqlite.a aVar) {
                aVar.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("uid", new androidx.room.util.c(1, 1, "uid", "INTEGER", null, true));
                linkedHashMap.put("event_id", new androidx.room.util.c(0, 1, "event_id", "TEXT", null, false));
                linkedHashMap.put("uuid", new androidx.room.util.c(0, 1, "uuid", "TEXT", null, false));
                linkedHashMap.put("postable_data", new androidx.room.util.c(0, 1, "postable_data", "TEXT", null, false));
                linkedHashMap.put("event_type", new androidx.room.util.c(0, 1, "event_type", "TEXT", null, false));
                linkedHashMap.put("screen_name", new androidx.room.util.c(0, 1, "screen_name", "TEXT", null, false));
                linkedHashMap.put("object_name", new androidx.room.util.c(0, 1, "object_name", "TEXT", null, false));
                linkedHashMap.put("time_stamp", new androidx.room.util.c(0, 1, "time_stamp", "INTEGER", null, true));
                linkedHashMap.put("is_orphan", new androidx.room.util.c(0, 1, "is_orphan", "INTEGER", null, true));
                linkedHashMap.put("is_in_memory", new androidx.room.util.c(0, 1, "is_in_memory", "INTEGER", null, true));
                linkedHashMap.put("param_1", new androidx.room.util.c(0, 1, "param_1", "TEXT", null, false));
                linkedHashMap.put("param_2", new androidx.room.util.c(0, 1, "param_2", "TEXT", null, false));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new androidx.room.util.e("index_common_event_event_id", true, z.c("event_id"), z.c("ASC")));
                f fVar = new f("common_event", linkedHashMap, linkedHashSet, linkedHashSet2);
                f fVarG = com.bumptech.glide.f.G(aVar, "common_event");
                if (!fVar.equals(fVarG)) {
                    return new androidx.room.v(false, "common_event(in.swiggy.swiggylytics.core.eventHandler.CommonEventTable).\n Expected:\n" + fVar + "\n Found:\n" + fVarG, 0);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("event_id", new androidx.room.util.c(1, 1, "event_id", "TEXT", null, true));
                linkedHashMap2.put("first_reason", new androidx.room.util.c(0, 1, "first_reason", "TEXT", null, false));
                linkedHashMap2.put("last_reason", new androidx.room.util.c(0, 1, "last_reason", "TEXT", null, false));
                linkedHashMap2.put("persist_count", new androidx.room.util.c(0, 1, "persist_count", "INTEGER", null, true));
                linkedHashMap2.put("db_read_count", new androidx.room.util.c(0, 1, "db_read_count", "INTEGER", null, true));
                linkedHashMap2.put("network_attempt_count", new androidx.room.util.c(0, 1, "network_attempt_count", "INTEGER", null, true));
                linkedHashMap2.put("network_failure_count", new androidx.room.util.c(0, 1, "network_failure_count", "INTEGER", null, true));
                linkedHashMap2.put("http_attempt_count", new androidx.room.util.c(0, 1, "http_attempt_count", "INTEGER", null, true));
                linkedHashMap2.put("first_persisted_at", new androidx.room.util.c(0, 1, "first_persisted_at", "INTEGER", null, true));
                linkedHashMap2.put("last_persisted_at", new androidx.room.util.c(0, 1, "last_persisted_at", "INTEGER", null, true));
                linkedHashMap2.put("last_db_read_at", new androidx.room.util.c(0, 1, "last_db_read_at", "INTEGER", null, true));
                linkedHashMap2.put("last_network_attempt_at", new androidx.room.util.c(0, 1, "last_network_attempt_at", "INTEGER", null, true));
                f fVar2 = new f("event_meta", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                f fVarG2 = com.bumptech.glide.f.G(aVar, "event_meta");
                if (fVar2.equals(fVarG2)) {
                    return new androidx.room.v(true, null, 0);
                }
                return new androidx.room.v(false, "event_meta(in.swiggy.swiggylytics.core.metadata.EventMetaTable).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarG2, 0);
            }
        };
    }

    @Override // androidx.room.u
    public final Set l() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.u
    public final LinkedHashMap n() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.jvm.internal.f fVarA = q.a(CommonEventsDao.class);
        EmptyList emptyList = EmptyList.f87280a;
        linkedHashMap.put(fVarA, emptyList);
        linkedHashMap.put(q.a(EventMetaDao.class), emptyList);
        return linkedHashMap;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.CommonEventsDatabase
    public final CommonEventsDao x() {
        return (CommonEventsDao) this.p.getF87262a();
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.CommonEventsDatabase
    public final EventMetaDao y() {
        return (EventMetaDao) this.q.getF87262a();
    }
}
