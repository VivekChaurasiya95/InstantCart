package in.swiggy.swiggylytics.core.metadata;

import androidx.room.u;
import in.swiggy.android.widget.rig.compose.q0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/EventMetaDao_NonConfigAppDatabase_Impl;", "Lin/swiggy/swiggylytics/core/metadata/EventMetaDao;", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventMetaDao_NonConfigAppDatabase_Impl implements EventMetaDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f85581a;
    public final AnonymousClass1 b = new androidx.room.b() { // from class: in.swiggy.swiggylytics.core.metadata.EventMetaDao_NonConfigAppDatabase_Impl.1
        @Override // androidx.room.b
        public final void a(androidx.sqlite.c cVar, Object obj) {
            cVar.getClass();
            cVar.y(1, ((EventMetaTable) obj).f85582a);
            cVar.i(2);
            cVar.i(3);
            cVar.b(4, 0L);
            cVar.b(5, 0L);
            cVar.b(6, 0L);
            cVar.b(7, 0L);
            cVar.b(8, 0L);
            cVar.b(9, 0L);
            cVar.b(10, 0L);
            cVar.b(11, 0L);
            cVar.b(12, 0L);
        }

        @Override // androidx.room.b
        public final String c() {
            return "INSERT OR IGNORE INTO `event_meta` (`event_id`,`first_reason`,`last_reason`,`persist_count`,`db_read_count`,`network_attempt_count`,`network_failure_count`,`http_attempt_count`,`first_persisted_at`,`last_persisted_at`,`last_db_read_at`,`last_network_attempt_at`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    };

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/EventMetaDao_NonConfigAppDatabase_Impl$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [in.swiggy.swiggylytics.core.metadata.EventMetaDao_NonConfigAppDatabase_Impl$1] */
    public EventMetaDao_NonConfigAppDatabase_Impl(u uVar) {
        this.f85581a = uVar;
    }

    @Override // in.swiggy.swiggylytics.core.metadata.EventMetaDao
    public final void a(ArrayList arrayList) {
        androidx.room.util.a.e(this.f85581a, false, true, new q0(20, this, arrayList));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.EventMetaDao
    public final void b(int i2, int i3, long j2, List list) {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE event_meta SET network_attempt_count = network_attempt_count + 1, network_failure_count = network_failure_count + ?, http_attempt_count = http_attempt_count + ?, last_network_attempt_at = ? WHERE event_id IN (");
        coil3.svg.internal.a.f(list.size(), sb);
        sb.append(")");
        androidx.room.util.a.e(this.f85581a, false, true, new b(sb.toString(), i2, i3, j2, list, 2));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.EventMetaDao
    public final void c(long j2, List list) {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE event_meta SET db_read_count = db_read_count + 1, last_db_read_at = ? WHERE event_id IN (");
        coil3.svg.internal.a.f(list.size(), sb);
        sb.append(")");
        androidx.room.util.a.e(this.f85581a, false, true, new a(2, j2, sb.toString(), list));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.EventMetaDao
    public final void d(int i2, int i3, int i4, long j2, String str, String str2) {
        str.getClass();
        str2.getClass();
        androidx.room.util.a.e(this.f85581a, false, true, new c(str2, j2, i2, i3, i4, str, 2));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.EventMetaDao
    public final int e(List list) {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM event_meta WHERE event_id IN (");
        coil3.svg.internal.a.f(list.size(), sb);
        sb.append(")");
        return ((Number) androidx.room.util.a.e(this.f85581a, false, true, new in.swiggy.android.screenshotcapture.internal.store.db.b(sb.toString(), list, 3))).intValue();
    }
}
