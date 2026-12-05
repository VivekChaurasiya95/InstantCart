package in.swiggy.swiggylytics.core.store;

import androidx.camera.camera2.internal.l;
import androidx.room.u;
import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.android.widget.rig.compose.q0;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/store/EventDao_NonConfigAppDatabase_Impl;", "Lin/swiggy/swiggylytics/core/store/EventDao;", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventDao_NonConfigAppDatabase_Impl implements EventDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f85659a;
    public final AnonymousClass1 b = new AnonymousClass1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnonymousClass2 f85660c = new AnonymousClass2();

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.store.EventDao_NonConfigAppDatabase_Impl$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"in/swiggy/swiggylytics/core/store/EventDao_NonConfigAppDatabase_Impl$1", "Landroidx/room/b;", "Lin/swiggy/swiggylytics/core/store/EventTable;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class AnonymousClass1 extends androidx.room.b {
        @Override // androidx.room.b
        public final void a(androidx.sqlite.c cVar, Object obj) {
            EventTable eventTable = (EventTable) obj;
            cVar.getClass();
            cVar.b(1, eventTable.f85661a);
            String str = eventTable.b;
            if (str == null) {
                cVar.i(2);
            } else {
                cVar.y(2, str);
            }
            String str2 = eventTable.f85662c;
            if (str2 == null) {
                cVar.i(3);
            } else {
                cVar.y(3, str2);
            }
            String str3 = eventTable.f85663d;
            if (str3 == null) {
                cVar.i(4);
            } else {
                cVar.y(4, str3);
            }
            String str4 = eventTable.f85664e;
            if (str4 == null) {
                cVar.i(5);
            } else {
                cVar.y(5, str4);
            }
            String str5 = eventTable.f85665f;
            if (str5 == null) {
                cVar.i(6);
            } else {
                cVar.y(6, str5);
            }
            String str6 = eventTable.f85666g;
            if (str6 == null) {
                cVar.i(7);
            } else {
                cVar.y(7, str6);
            }
            cVar.b(8, eventTable.f85667h ? 1L : 0L);
            cVar.b(9, eventTable.f85668i);
            cVar.b(10, eventTable.f85669j ? 1L : 0L);
            cVar.b(11, eventTable.f85670k ? 1L : 0L);
        }

        @Override // androidx.room.b
        public final String c() {
            return "INSERT OR REPLACE INTO `event` (`uid`,`event_id`,`uuid`,`postable_data`,`event_type`,`screen_name`,`object_name`,`is_real_time`,`time_stamp`,`is_orphan`,`is_in_memory`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.store.EventDao_NonConfigAppDatabase_Impl$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"in/swiggy/swiggylytics/core/store/EventDao_NonConfigAppDatabase_Impl$2", "Lcom/bumptech/glide/d;", "Lin/swiggy/swiggylytics/core/store/EventTable;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class AnonymousClass2 extends com.bumptech.glide.d {
        @Override // com.bumptech.glide.d
        public final String D() {
            return "UPDATE OR ABORT `event` SET `uid` = ?,`event_id` = ?,`uuid` = ?,`postable_data` = ?,`event_type` = ?,`screen_name` = ?,`object_name` = ?,`is_real_time` = ?,`time_stamp` = ?,`is_orphan` = ?,`is_in_memory` = ? WHERE `uid` = ?";
        }

        @Override // com.bumptech.glide.d
        public final void x(androidx.sqlite.c cVar, Object obj) {
            EventTable eventTable = (EventTable) obj;
            cVar.getClass();
            cVar.b(1, eventTable.f85661a);
            String str = eventTable.b;
            if (str == null) {
                cVar.i(2);
            } else {
                cVar.y(2, str);
            }
            String str2 = eventTable.f85662c;
            if (str2 == null) {
                cVar.i(3);
            } else {
                cVar.y(3, str2);
            }
            String str3 = eventTable.f85663d;
            if (str3 == null) {
                cVar.i(4);
            } else {
                cVar.y(4, str3);
            }
            String str4 = eventTable.f85664e;
            if (str4 == null) {
                cVar.i(5);
            } else {
                cVar.y(5, str4);
            }
            String str5 = eventTable.f85665f;
            if (str5 == null) {
                cVar.i(6);
            } else {
                cVar.y(6, str5);
            }
            String str6 = eventTable.f85666g;
            if (str6 == null) {
                cVar.i(7);
            } else {
                cVar.y(7, str6);
            }
            cVar.b(8, eventTable.f85667h ? 1L : 0L);
            cVar.b(9, eventTable.f85668i);
            cVar.b(10, eventTable.f85669j ? 1L : 0L);
            cVar.b(11, eventTable.f85670k ? 1L : 0L);
            cVar.b(12, eventTable.f85661a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/store/EventDao_NonConfigAppDatabase_Impl$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    public EventDao_NonConfigAppDatabase_Impl(u uVar) {
        this.f85659a = uVar;
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final int a() {
        return ((Number) androidx.room.util.a.e(this.f85659a, false, true, new e(1))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void b() {
        androidx.room.util.a.e(this.f85659a, false, true, new e(0));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void c(int i2) {
        androidx.room.util.a.e(this.f85659a, false, true, new c(i2, 3));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final int d() {
        return ((Number) androidx.room.util.a.e(this.f85659a, true, false, new t(29))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final List e(int i2) {
        return (List) androidx.room.util.a.e(this.f85659a, true, false, new c(i2, 2));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final int f() {
        return ((Number) androidx.room.util.a.e(this.f85659a, true, false, new t(28))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final int g(List list) {
        StringBuilder sbY = l.y("DELETE FROM event WHERE uid IN (");
        coil3.svg.internal.a.f(list == null ? 1 : list.size(), sbY);
        sbY.append(")");
        return ((Number) androidx.room.util.a.e(this.f85659a, false, true, new in.swiggy.android.screenshotcapture.internal.store.db.b(sbY.toString(), list, 6))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void h(EventTable eventTable) {
        androidx.room.util.a.e(this.f85659a, false, true, new q0(24, this, eventTable));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void i() {
        androidx.room.util.a.e(this.f85659a, false, true, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(24));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void j(EventTable[] eventTableArr) {
        androidx.room.util.a.e(this.f85659a, false, true, new d(this, eventTableArr, 1));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final int k() {
        return ((Number) androidx.room.util.a.e(this.f85659a, true, false, new t(27))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final List l() {
        return (List) androidx.room.util.a.e(this.f85659a, true, false, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(25));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final List m(int i2) {
        return (List) androidx.room.util.a.e(this.f85659a, true, false, new in.swiggy.android.cappingsdk.data.dao.b(i2, 22));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void n() {
        androidx.room.util.a.e(this.f85659a, false, true, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(27));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final List o(int i2) {
        return (List) androidx.room.util.a.e(this.f85659a, true, false, new in.swiggy.android.cappingsdk.data.dao.b(i2, 21));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final List p(int i2) {
        return (List) androidx.room.util.a.e(this.f85659a, true, false, new c(i2, 4));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void q() {
        androidx.room.util.a.e(this.f85659a, false, true, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(23));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final int r(int i2) {
        return ((Number) androidx.room.util.a.e(this.f85659a, false, true, new in.swiggy.android.cappingsdk.data.dao.b(i2, 23))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void s(EventTable[] eventTableArr) {
        androidx.room.util.a.e(this.f85659a, false, true, new d(this, eventTableArr, 0));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final List t() {
        return (List) androidx.room.util.a.e(this.f85659a, true, false, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(22));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final List u() {
        return (List) androidx.room.util.a.e(this.f85659a, true, false, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(28));
    }

    @Override // in.swiggy.swiggylytics.core.store.EventDao
    public final void v() {
        androidx.room.util.a.e(this.f85659a, false, true, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(26));
    }
}
