package in.swiggy.swiggylytics.core.store;

import androidx.compose.foundation.y;
import androidx.room.u;
import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/store/CommonEventsDao_Impl;", "Lin/swiggy/swiggylytics/core/store/CommonEventsDao;", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CommonEventsDao_Impl implements CommonEventsDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f85655a;
    public final AnonymousClass1 b = new AnonymousClass1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnonymousClass2 f85656c = new AnonymousClass2();

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.store.CommonEventsDao_Impl$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"in/swiggy/swiggylytics/core/store/CommonEventsDao_Impl$1", "Landroidx/room/b;", "Lin/swiggy/swiggylytics/core/eventHandler/CommonEventTable;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class AnonymousClass1 extends androidx.room.b {
        @Override // androidx.room.b
        public final void a(androidx.sqlite.c cVar, Object obj) {
            CommonEventTable commonEventTable = (CommonEventTable) obj;
            cVar.getClass();
            cVar.b(1, commonEventTable.f85404a);
            String str = commonEventTable.b;
            if (str == null) {
                cVar.i(2);
            } else {
                cVar.y(2, str);
            }
            String str2 = commonEventTable.f85405c;
            if (str2 == null) {
                cVar.i(3);
            } else {
                cVar.y(3, str2);
            }
            String str3 = commonEventTable.f85406d;
            if (str3 == null) {
                cVar.i(4);
            } else {
                cVar.y(4, str3);
            }
            CustomEventType customEventType = commonEventTable.f85407e;
            String strName = customEventType == null ? null : customEventType.name();
            if (strName == null) {
                cVar.i(5);
            } else {
                cVar.y(5, strName);
            }
            String str4 = commonEventTable.f85408f;
            if (str4 == null) {
                cVar.i(6);
            } else {
                cVar.y(6, str4);
            }
            String str5 = commonEventTable.f85409g;
            if (str5 == null) {
                cVar.i(7);
            } else {
                cVar.y(7, str5);
            }
            cVar.b(8, commonEventTable.f85410h);
            cVar.b(9, commonEventTable.f85411i ? 1L : 0L);
            cVar.b(10, commonEventTable.f85412j ? 1L : 0L);
            String str6 = commonEventTable.f85413k;
            if (str6 == null) {
                cVar.i(11);
            } else {
                cVar.y(11, str6);
            }
            String str7 = commonEventTable.f85414l;
            if (str7 == null) {
                cVar.i(12);
            } else {
                cVar.y(12, str7);
            }
        }

        @Override // androidx.room.b
        public final String c() {
            return "INSERT OR REPLACE INTO `common_event` (`uid`,`event_id`,`uuid`,`postable_data`,`event_type`,`screen_name`,`object_name`,`time_stamp`,`is_orphan`,`is_in_memory`,`param_1`,`param_2`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.store.CommonEventsDao_Impl$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"in/swiggy/swiggylytics/core/store/CommonEventsDao_Impl$2", "Lcom/bumptech/glide/d;", "Lin/swiggy/swiggylytics/core/eventHandler/CommonEventTable;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class AnonymousClass2 extends com.bumptech.glide.d {
        @Override // com.bumptech.glide.d
        public final String D() {
            return "UPDATE OR ABORT `common_event` SET `uid` = ?,`event_id` = ?,`uuid` = ?,`postable_data` = ?,`event_type` = ?,`screen_name` = ?,`object_name` = ?,`time_stamp` = ?,`is_orphan` = ?,`is_in_memory` = ?,`param_1` = ?,`param_2` = ? WHERE `uid` = ?";
        }

        @Override // com.bumptech.glide.d
        public final void x(androidx.sqlite.c cVar, Object obj) {
            CommonEventTable commonEventTable = (CommonEventTable) obj;
            cVar.getClass();
            long j2 = commonEventTable.f85404a;
            cVar.b(1, j2);
            String str = commonEventTable.b;
            if (str == null) {
                cVar.i(2);
            } else {
                cVar.y(2, str);
            }
            String str2 = commonEventTable.f85405c;
            if (str2 == null) {
                cVar.i(3);
            } else {
                cVar.y(3, str2);
            }
            String str3 = commonEventTable.f85406d;
            if (str3 == null) {
                cVar.i(4);
            } else {
                cVar.y(4, str3);
            }
            CustomEventType customEventType = commonEventTable.f85407e;
            String strName = customEventType == null ? null : customEventType.name();
            if (strName == null) {
                cVar.i(5);
            } else {
                cVar.y(5, strName);
            }
            String str4 = commonEventTable.f85408f;
            if (str4 == null) {
                cVar.i(6);
            } else {
                cVar.y(6, str4);
            }
            String str5 = commonEventTable.f85409g;
            if (str5 == null) {
                cVar.i(7);
            } else {
                cVar.y(7, str5);
            }
            cVar.b(8, commonEventTable.f85410h);
            cVar.b(9, commonEventTable.f85411i ? 1L : 0L);
            cVar.b(10, commonEventTable.f85412j ? 1L : 0L);
            String str6 = commonEventTable.f85413k;
            if (str6 == null) {
                cVar.i(11);
            } else {
                cVar.y(11, str6);
            }
            String str7 = commonEventTable.f85414l;
            if (str7 == null) {
                cVar.i(12);
            } else {
                cVar.y(12, str7);
            }
            cVar.b(13, j2);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/store/CommonEventsDao_Impl$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    public CommonEventsDao_Impl(u uVar) {
        this.f85655a = uVar;
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final int a() {
        return ((Number) androidx.room.util.a.e(this.f85655a, false, true, new t(20))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final void b() {
        androidx.room.util.a.e(this.f85655a, false, true, new t(21));
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final void c(int i2) {
        androidx.room.util.a.e(this.f85655a, false, true, new in.swiggy.android.cappingsdk.data.dao.b(i2, 16));
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final int f() {
        return ((Number) androidx.room.util.a.e(this.f85655a, true, false, new t(19))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final int g(List list) {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM common_event WHERE uid IN (");
        coil3.svg.internal.a.f(list.size(), sb);
        sb.append(")");
        return ((Number) androidx.room.util.a.e(this.f85655a, false, true, new in.swiggy.android.screenshotcapture.internal.store.db.b(sb.toString(), list, 4))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final void h(CommonEventTable[] commonEventTableArr) {
        commonEventTableArr.getClass();
        androidx.room.util.a.e(this.f85655a, false, true, new y(13, this, commonEventTableArr));
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final int i(CustomEventType customEventType) {
        customEventType.getClass();
        return ((Number) androidx.room.util.a.e(this.f85655a, true, false, new b(this, customEventType, 1))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final void j(CommonEventTable[] commonEventTableArr) {
        commonEventTableArr.getClass();
        androidx.room.util.a.e(this.f85655a, false, true, new q0(21, this, commonEventTableArr));
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final List k(CustomEventType customEventType) {
        customEventType.getClass();
        return (List) androidx.room.util.a.e(this.f85655a, true, false, new in.swiggy.dls.componentkit.orderitemcard.ui.c(9, this, customEventType));
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final int l(CustomEventType customEventType) {
        customEventType.getClass();
        return ((Number) androidx.room.util.a.e(this.f85655a, true, false, new b(this, customEventType, 0))).intValue();
    }

    @Override // in.swiggy.swiggylytics.core.store.CommonEventsDao
    public final List m(int i2, CustomEventType customEventType) {
        customEventType.getClass();
        return (List) androidx.room.util.a.e(this.f85655a, true, false, new in.swiggy.android.commonsui.rv.f(this, customEventType, i2));
    }
}
