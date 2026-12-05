package in.swiggy.android.cappingsdk.data.dao;

import androidx.compose.animation.c0;
import androidx.compose.animation.l;
import androidx.compose.animation.v;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.unit.k;
import androidx.recyclerview.widget.v0;
import com.facebook.appevents.internal.e;
import in.swiggy.android.discovery.pageviewmodels.j0;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroScopeMetadata;
import in.swiggy.android.tejas.r;
import in.swiggy.swiggylytics.core.store.EventTable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30871a;
    public final /* synthetic */ int b;

    public /* synthetic */ b(int i2, int i3) {
        this.f30871a = i3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f30871a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("SELECT * FROM capped_data WHERE isSynced=0 AND isDiscarded=0 ORDER BY timestamp ASC LIMIT ?");
                try {
                    cVarU1.b(1, i3);
                    int iS = e.s(cVarU1, "widgetId");
                    int iS2 = e.s(cVarU1, "entityType");
                    int iS3 = e.s(cVarU1, "journeyId");
                    int iS4 = e.s(cVarU1, "currentCount");
                    int iS5 = e.s(cVarU1, "cappingMode");
                    int iS6 = e.s(cVarU1, "isRealtime");
                    int iS7 = e.s(cVarU1, "timestamp");
                    int iS8 = e.s(cVarU1, "isSynced");
                    int iS9 = e.s(cVarU1, "isDiscarded");
                    int iS10 = e.s(cVarU1, "anyData");
                    int iS11 = e.s(cVarU1, "extraCol1");
                    int iS12 = e.s(cVarU1, "extraCol2");
                    int iS13 = e.s(cVarU1, "extraCol3");
                    ArrayList arrayList = new ArrayList();
                    while (cVarU1.s1()) {
                        int i4 = iS2;
                        arrayList.add(new in.swiggy.android.cappingsdk.data.entity.a(cVarU1.R0(iS), cVarU1.R0(iS2), cVarU1.isNull(iS3) ? null : cVarU1.R0(iS3), (int) cVarU1.getLong(iS4), cVarU1.R0(iS5), ((int) cVarU1.getLong(iS6)) != 0, cVarU1.getLong(iS7), ((int) cVarU1.getLong(iS8)) != 0, ((int) cVarU1.getLong(iS9)) != 0, cVarU1.isNull(iS10) ? null : cVarU1.R0(iS10), cVarU1.isNull(iS11) ? null : cVarU1.R0(iS11), cVarU1.isNull(iS12) ? null : cVarU1.R0(iS12), cVarU1.isNull(iS13) ? null : cVarU1.R0(iS13)));
                        iS2 = i4;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarU1.close();
                }
            case 1:
                v0 v0Var = (v0) obj;
                v0Var.getClass();
                v0Var.f11568a.c(i3, 0);
                return Unit.f87273a;
            case 2:
                ((Integer) obj).intValue();
                return Integer.valueOf(i3);
            case 3:
                j0 j0Var = (j0) obj;
                j0Var.getClass();
                return Boolean.valueOf(j0Var.f42240a == i3);
            case 4:
                return Integer.valueOf(((Integer) obj).intValue() + i3);
            case 5:
                in.swiggy.android.menupage.c cVar = (in.swiggy.android.menupage.c) obj;
                cVar.getClass();
                cVar.f11568a.c(i3, 0);
                return Unit.f87273a;
            case 6:
                return MroCartService.retainSubscriptionPlanIdMetadata$lambda$0$0(i3, (MroScopeMetadata) obj);
            case 7:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("SELECT * FROM screenshot_queue WHERE state = ? ORDER BY createdAtMs ASC LIMIT ?");
                try {
                    cVarU2.y(1, "PENDING");
                    cVarU2.b(2, i3);
                    int iS14 = e.s(cVarU2, "id");
                    int iS15 = e.s(cVarU2, "filePath");
                    int iS16 = e.s(cVarU2, "fileSizeBytes");
                    int iS17 = e.s(cVarU2, "mimeType");
                    int iS18 = e.s(cVarU2, "state");
                    int iS19 = e.s(cVarU2, "attemptCount");
                    int iS20 = e.s(cVarU2, "createdAtMs");
                    int iS21 = e.s(cVarU2, "updatedAtMs");
                    int iS22 = e.s(cVarU2, "expiresAtMs");
                    int iS23 = e.s(cVarU2, "sessionId");
                    int iS24 = e.s(cVarU2, "metadataJson");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarU2.s1()) {
                        arrayList2.add(new in.swiggy.android.screenshotcapture.internal.store.db.d(cVarU2.R0(iS14), cVarU2.R0(iS15), cVarU2.getLong(iS16), cVarU2.R0(iS17), cVarU2.R0(iS18), (int) cVarU2.getLong(iS19), cVarU2.getLong(iS20), cVarU2.getLong(iS21), cVarU2.getLong(iS22), cVarU2.R0(iS23), cVarU2.R0(iS24)));
                    }
                    cVarU2.close();
                    return arrayList2;
                } catch (Throwable th) {
                    cVarU2.close();
                    throw th;
                }
            case 8:
                ((l) obj).getClass();
                return new v(c0.e(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 2).a(c0.p(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 0, null, 6), new b(i3, 2))), c0.f(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 2).a(c0.s(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 0, null, 6), new b(i3, 9))));
            case 9:
                ((Integer) obj).intValue();
                return Integer.valueOf(-i3);
            case 10:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new k(((long) i3) & 4294967295L);
            case 11:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new k(((long) i3) & 4294967295L);
            case 12:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.g(b0Var, new androidx.compose.ui.semantics.d(1, i3));
                return Unit.f87273a;
            case 13:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.g(b0Var2, new androidx.compose.ui.semantics.d(1, i3));
                return Unit.f87273a;
            case 14:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                y.g(b0Var3, new androidx.compose.ui.semantics.d(1, i3));
                return Unit.f87273a;
            case 15:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.g(b0Var4, new androidx.compose.ui.semantics.d(1, i3));
                return Unit.f87273a;
            case 16:
                androidx.sqlite.a aVar3 = (androidx.sqlite.a) obj;
                aVar3.getClass();
                androidx.sqlite.c cVarU3 = aVar3.u1("DELETE FROM common_event WHERE uid=?");
                try {
                    cVarU3.b(1, i3);
                    cVarU3.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU3.close();
                }
            case 17:
                androidx.sqlite.a aVar4 = (androidx.sqlite.a) obj;
                aVar4.getClass();
                androidx.sqlite.c cVarU4 = aVar4.u1("SELECT * FROM event WHERE is_in_memory=0 LIMIT?");
                try {
                    cVarU4.b(1, i3);
                    int iS25 = e.s(cVarU4, "uid");
                    int iS26 = e.s(cVarU4, "event_id");
                    int iS27 = e.s(cVarU4, "uuid");
                    int iS28 = e.s(cVarU4, "postable_data");
                    int iS29 = e.s(cVarU4, "event_type");
                    int iS30 = e.s(cVarU4, "screen_name");
                    int iS31 = e.s(cVarU4, "object_name");
                    int iS32 = e.s(cVarU4, "is_real_time");
                    int iS33 = e.s(cVarU4, "time_stamp");
                    int iS34 = e.s(cVarU4, "is_orphan");
                    int iS35 = e.s(cVarU4, "is_in_memory");
                    ArrayList arrayList3 = new ArrayList();
                    while (cVarU4.s1()) {
                        EventTable eventTable = new EventTable();
                        eventTable.f85661a = (int) cVarU4.getLong(iS25);
                        eventTable.b = cVarU4.isNull(iS26) ? null : cVarU4.R0(iS26);
                        eventTable.f85662c = cVarU4.isNull(iS27) ? null : cVarU4.R0(iS27);
                        eventTable.f85663d = cVarU4.isNull(iS28) ? null : cVarU4.R0(iS28);
                        eventTable.f85664e = cVarU4.isNull(iS29) ? null : cVarU4.R0(iS29);
                        eventTable.f85665f = cVarU4.isNull(iS30) ? null : cVarU4.R0(iS30);
                        eventTable.f85666g = cVarU4.isNull(iS31) ? null : cVarU4.R0(iS31);
                        eventTable.f85667h = ((int) cVarU4.getLong(iS32)) != 0;
                        eventTable.f85668i = cVarU4.getLong(iS33);
                        eventTable.f85669j = ((int) cVarU4.getLong(iS34)) != 0;
                        eventTable.f85670k = ((int) cVarU4.getLong(iS35)) != 0;
                        arrayList3.add(eventTable);
                        break;
                    }
                    return arrayList3;
                } finally {
                    cVarU4.close();
                }
            case 18:
                androidx.sqlite.a aVar5 = (androidx.sqlite.a) obj;
                aVar5.getClass();
                androidx.sqlite.c cVarU5 = aVar5.u1("SELECT * FROM event WHERE is_in_memory=0 LIMIT ?");
                try {
                    cVarU5.b(1, i3);
                    int iS36 = e.s(cVarU5, "uid");
                    int iS37 = e.s(cVarU5, "event_id");
                    int iS38 = e.s(cVarU5, "uuid");
                    int iS39 = e.s(cVarU5, "postable_data");
                    int iS40 = e.s(cVarU5, "event_type");
                    int iS41 = e.s(cVarU5, "screen_name");
                    int iS42 = e.s(cVarU5, "object_name");
                    int iS43 = e.s(cVarU5, "is_real_time");
                    int iS44 = e.s(cVarU5, "time_stamp");
                    int iS45 = e.s(cVarU5, "is_orphan");
                    int iS46 = e.s(cVarU5, "is_in_memory");
                    ArrayList arrayList4 = new ArrayList();
                    while (cVarU5.s1()) {
                        EventTable eventTable2 = new EventTable();
                        eventTable2.f85661a = (int) cVarU5.getLong(iS36);
                        eventTable2.b = cVarU5.isNull(iS37) ? null : cVarU5.R0(iS37);
                        eventTable2.f85662c = cVarU5.isNull(iS38) ? null : cVarU5.R0(iS38);
                        eventTable2.f85663d = cVarU5.isNull(iS39) ? null : cVarU5.R0(iS39);
                        eventTable2.f85664e = cVarU5.isNull(iS40) ? null : cVarU5.R0(iS40);
                        eventTable2.f85665f = cVarU5.isNull(iS41) ? null : cVarU5.R0(iS41);
                        eventTable2.f85666g = cVarU5.isNull(iS42) ? null : cVarU5.R0(iS42);
                        eventTable2.f85667h = ((int) cVarU5.getLong(iS43)) != 0;
                        eventTable2.f85668i = cVarU5.getLong(iS44);
                        eventTable2.f85669j = ((int) cVarU5.getLong(iS45)) != 0;
                        eventTable2.f85670k = ((int) cVarU5.getLong(iS46)) != 0;
                        arrayList4.add(eventTable2);
                        break;
                    }
                    return arrayList4;
                } finally {
                    cVarU5.close();
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.sqlite.a aVar6 = (androidx.sqlite.a) obj;
                aVar6.getClass();
                androidx.sqlite.c cVarU6 = aVar6.u1("DELETE FROM event WHERE uid=?");
                try {
                    cVarU6.b(1, i3);
                    cVarU6.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU6.close();
                }
            case 20:
                androidx.sqlite.a aVar7 = (androidx.sqlite.a) obj;
                aVar7.getClass();
                androidx.sqlite.c cVarU7 = aVar7.u1("DELETE FROM event WHERE event.uid IN (SELECT uid FROM event LIMIT?)");
                try {
                    cVarU7.b(1, i3);
                    cVarU7.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar7));
                } finally {
                    cVarU7.close();
                }
            case 21:
                androidx.sqlite.a aVar8 = (androidx.sqlite.a) obj;
                aVar8.getClass();
                androidx.sqlite.c cVarU8 = aVar8.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=1 LIMIT?");
                try {
                    cVarU8.b(1, i3);
                    int iS47 = e.s(cVarU8, "uid");
                    int iS48 = e.s(cVarU8, "event_id");
                    int iS49 = e.s(cVarU8, "uuid");
                    int iS50 = e.s(cVarU8, "postable_data");
                    int iS51 = e.s(cVarU8, "event_type");
                    int iS52 = e.s(cVarU8, "screen_name");
                    int iS53 = e.s(cVarU8, "object_name");
                    int iS54 = e.s(cVarU8, "is_real_time");
                    int iS55 = e.s(cVarU8, "time_stamp");
                    int iS56 = e.s(cVarU8, "is_orphan");
                    int iS57 = e.s(cVarU8, "is_in_memory");
                    ArrayList arrayList5 = new ArrayList();
                    while (cVarU8.s1()) {
                        EventTable eventTable3 = new EventTable();
                        eventTable3.f85661a = (int) cVarU8.getLong(iS47);
                        eventTable3.b = cVarU8.isNull(iS48) ? null : cVarU8.R0(iS48);
                        eventTable3.f85662c = cVarU8.isNull(iS49) ? null : cVarU8.R0(iS49);
                        eventTable3.f85663d = cVarU8.isNull(iS50) ? null : cVarU8.R0(iS50);
                        eventTable3.f85664e = cVarU8.isNull(iS51) ? null : cVarU8.R0(iS51);
                        eventTable3.f85665f = cVarU8.isNull(iS52) ? null : cVarU8.R0(iS52);
                        eventTable3.f85666g = cVarU8.isNull(iS53) ? null : cVarU8.R0(iS53);
                        eventTable3.f85667h = ((int) cVarU8.getLong(iS54)) != 0;
                        eventTable3.f85668i = cVarU8.getLong(iS55);
                        eventTable3.f85669j = ((int) cVarU8.getLong(iS56)) != 0;
                        eventTable3.f85670k = ((int) cVarU8.getLong(iS57)) != 0;
                        arrayList5.add(eventTable3);
                        break;
                    }
                    return arrayList5;
                } finally {
                    cVarU8.close();
                }
            case 22:
                androidx.sqlite.a aVar9 = (androidx.sqlite.a) obj;
                aVar9.getClass();
                androidx.sqlite.c cVarU9 = aVar9.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=0 LIMIT?");
                try {
                    cVarU9.b(1, i3);
                    int iS58 = e.s(cVarU9, "uid");
                    int iS59 = e.s(cVarU9, "event_id");
                    int iS60 = e.s(cVarU9, "uuid");
                    int iS61 = e.s(cVarU9, "postable_data");
                    int iS62 = e.s(cVarU9, "event_type");
                    int iS63 = e.s(cVarU9, "screen_name");
                    int iS64 = e.s(cVarU9, "object_name");
                    int iS65 = e.s(cVarU9, "is_real_time");
                    int iS66 = e.s(cVarU9, "time_stamp");
                    int iS67 = e.s(cVarU9, "is_orphan");
                    int iS68 = e.s(cVarU9, "is_in_memory");
                    ArrayList arrayList6 = new ArrayList();
                    while (cVarU9.s1()) {
                        EventTable eventTable4 = new EventTable();
                        int i5 = iS60;
                        eventTable4.f85661a = (int) cVarU9.getLong(iS58);
                        eventTable4.b = cVarU9.isNull(iS59) ? null : cVarU9.R0(iS59);
                        eventTable4.f85662c = cVarU9.isNull(i5) ? null : cVarU9.R0(i5);
                        eventTable4.f85663d = cVarU9.isNull(iS61) ? null : cVarU9.R0(iS61);
                        eventTable4.f85664e = cVarU9.isNull(iS62) ? null : cVarU9.R0(iS62);
                        eventTable4.f85665f = cVarU9.isNull(iS63) ? null : cVarU9.R0(iS63);
                        eventTable4.f85666g = cVarU9.isNull(iS64) ? null : cVarU9.R0(iS64);
                        int i6 = iS59;
                        iS60 = i5;
                        eventTable4.f85667h = ((int) cVarU9.getLong(iS65)) != 0;
                        eventTable4.f85668i = cVarU9.getLong(iS66);
                        eventTable4.f85669j = ((int) cVarU9.getLong(iS67)) != 0;
                        eventTable4.f85670k = ((int) cVarU9.getLong(iS68)) != 0;
                        arrayList6.add(eventTable4);
                        iS59 = i6;
                        break;
                    }
                    return arrayList6;
                } finally {
                    cVarU9.close();
                }
            case 23:
                androidx.sqlite.a aVar10 = (androidx.sqlite.a) obj;
                aVar10.getClass();
                androidx.sqlite.c cVarU10 = aVar10.u1("DELETE FROM event WHERE event.uid IN (SELECT uid FROM event LIMIT?)");
                try {
                    cVarU10.b(1, i3);
                    cVarU10.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar10));
                } finally {
                    cVarU10.close();
                }
            default:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i3 + FilenameUtils.EXTENSION_SEPARATOR);
        }
    }
}
