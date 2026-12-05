package in.swiggy.swiggylytics.core.store;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85676a;
    public final /* synthetic */ int b;

    public /* synthetic */ c(int i2, int i3) {
        this.f85676a = i3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2 = this.f85676a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=1 LIMIT?");
                try {
                    cVarU1.b(1, i3);
                    int iS = com.facebook.appevents.internal.e.s(cVarU1, "uid");
                    int iS2 = com.facebook.appevents.internal.e.s(cVarU1, "event_id");
                    int iS3 = com.facebook.appevents.internal.e.s(cVarU1, "uuid");
                    int iS4 = com.facebook.appevents.internal.e.s(cVarU1, "postable_data");
                    int iS5 = com.facebook.appevents.internal.e.s(cVarU1, "event_type");
                    int iS6 = com.facebook.appevents.internal.e.s(cVarU1, "screen_name");
                    int iS7 = com.facebook.appevents.internal.e.s(cVarU1, "object_name");
                    int iS8 = com.facebook.appevents.internal.e.s(cVarU1, "is_real_time");
                    int iS9 = com.facebook.appevents.internal.e.s(cVarU1, "time_stamp");
                    int iS10 = com.facebook.appevents.internal.e.s(cVarU1, "is_orphan");
                    int iS11 = com.facebook.appevents.internal.e.s(cVarU1, "is_in_memory");
                    ArrayList arrayList = new ArrayList();
                    while (cVarU1.s1()) {
                        EventTable eventTable = new EventTable();
                        int i4 = iS11;
                        int i5 = iS10;
                        eventTable.f85661a = (int) cVarU1.getLong(iS);
                        eventTable.b = cVarU1.isNull(iS2) ? null : cVarU1.R0(iS2);
                        eventTable.f85662c = cVarU1.isNull(iS3) ? null : cVarU1.R0(iS3);
                        eventTable.f85663d = cVarU1.isNull(iS4) ? null : cVarU1.R0(iS4);
                        eventTable.f85664e = cVarU1.isNull(iS5) ? null : cVarU1.R0(iS5);
                        eventTable.f85665f = cVarU1.isNull(iS6) ? null : cVarU1.R0(iS6);
                        eventTable.f85666g = cVarU1.isNull(iS7) ? null : cVarU1.R0(iS7);
                        eventTable.f85667h = ((int) cVarU1.getLong(iS8)) != 0;
                        eventTable.f85668i = cVarU1.getLong(iS9);
                        int i6 = iS9;
                        eventTable.f85669j = ((int) cVarU1.getLong(i5)) != 0;
                        int i7 = iS8;
                        eventTable.f85670k = ((int) cVarU1.getLong(i4)) != 0;
                        arrayList.add(eventTable);
                        iS10 = i5;
                        iS11 = i4;
                        iS9 = i6;
                        iS8 = i7;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarU1.close();
                }
            case 1:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=0 LIMIT?");
                try {
                    cVarU2.b(1, i3);
                    int iS12 = com.facebook.appevents.internal.e.s(cVarU2, "uid");
                    int iS13 = com.facebook.appevents.internal.e.s(cVarU2, "event_id");
                    int iS14 = com.facebook.appevents.internal.e.s(cVarU2, "uuid");
                    int iS15 = com.facebook.appevents.internal.e.s(cVarU2, "postable_data");
                    int iS16 = com.facebook.appevents.internal.e.s(cVarU2, "event_type");
                    int iS17 = com.facebook.appevents.internal.e.s(cVarU2, "screen_name");
                    int iS18 = com.facebook.appevents.internal.e.s(cVarU2, "object_name");
                    int iS19 = com.facebook.appevents.internal.e.s(cVarU2, "is_real_time");
                    int iS20 = com.facebook.appevents.internal.e.s(cVarU2, "time_stamp");
                    int iS21 = com.facebook.appevents.internal.e.s(cVarU2, "is_orphan");
                    int iS22 = com.facebook.appevents.internal.e.s(cVarU2, "is_in_memory");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarU2.s1()) {
                        EventTable eventTable2 = new EventTable();
                        eventTable2.f85661a = (int) cVarU2.getLong(iS12);
                        eventTable2.b = cVarU2.isNull(iS13) ? null : cVarU2.R0(iS13);
                        eventTable2.f85662c = cVarU2.isNull(iS14) ? null : cVarU2.R0(iS14);
                        eventTable2.f85663d = cVarU2.isNull(iS15) ? null : cVarU2.R0(iS15);
                        eventTable2.f85664e = cVarU2.isNull(iS16) ? null : cVarU2.R0(iS16);
                        eventTable2.f85665f = cVarU2.isNull(iS17) ? null : cVarU2.R0(iS17);
                        eventTable2.f85666g = cVarU2.isNull(iS18) ? null : cVarU2.R0(iS18);
                        eventTable2.f85667h = ((int) cVarU2.getLong(iS19)) != 0;
                        eventTable2.f85668i = cVarU2.getLong(iS20);
                        eventTable2.f85669j = ((int) cVarU2.getLong(iS21)) != 0;
                        eventTable2.f85670k = ((int) cVarU2.getLong(iS22)) != 0;
                        arrayList2.add(eventTable2);
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarU2.close();
                }
            case 2:
                androidx.sqlite.a aVar3 = (androidx.sqlite.a) obj;
                aVar3.getClass();
                androidx.sqlite.c cVarU3 = aVar3.u1("SELECT * FROM event WHERE is_in_memory=0 LIMIT ?");
                try {
                    cVarU3.b(1, i3);
                    int iS23 = com.facebook.appevents.internal.e.s(cVarU3, "uid");
                    int iS24 = com.facebook.appevents.internal.e.s(cVarU3, "event_id");
                    int iS25 = com.facebook.appevents.internal.e.s(cVarU3, "uuid");
                    int iS26 = com.facebook.appevents.internal.e.s(cVarU3, "postable_data");
                    int iS27 = com.facebook.appevents.internal.e.s(cVarU3, "event_type");
                    int iS28 = com.facebook.appevents.internal.e.s(cVarU3, "screen_name");
                    int iS29 = com.facebook.appevents.internal.e.s(cVarU3, "object_name");
                    int iS30 = com.facebook.appevents.internal.e.s(cVarU3, "is_real_time");
                    int iS31 = com.facebook.appevents.internal.e.s(cVarU3, "time_stamp");
                    int iS32 = com.facebook.appevents.internal.e.s(cVarU3, "is_orphan");
                    int iS33 = com.facebook.appevents.internal.e.s(cVarU3, "is_in_memory");
                    ArrayList arrayList3 = new ArrayList();
                    while (cVarU3.s1()) {
                        EventTable eventTable3 = new EventTable();
                        eventTable3.f85661a = (int) cVarU3.getLong(iS23);
                        eventTable3.b = cVarU3.isNull(iS24) ? null : cVarU3.R0(iS24);
                        eventTable3.f85662c = cVarU3.isNull(iS25) ? null : cVarU3.R0(iS25);
                        eventTable3.f85663d = cVarU3.isNull(iS26) ? null : cVarU3.R0(iS26);
                        eventTable3.f85664e = cVarU3.isNull(iS27) ? null : cVarU3.R0(iS27);
                        eventTable3.f85665f = cVarU3.isNull(iS28) ? null : cVarU3.R0(iS28);
                        eventTable3.f85666g = cVarU3.isNull(iS29) ? null : cVarU3.R0(iS29);
                        eventTable3.f85667h = ((int) cVarU3.getLong(iS30)) != 0;
                        eventTable3.f85668i = cVarU3.getLong(iS31);
                        eventTable3.f85669j = ((int) cVarU3.getLong(iS32)) != 0;
                        eventTable3.f85670k = ((int) cVarU3.getLong(iS33)) != 0;
                        arrayList3.add(eventTable3);
                        break;
                    }
                    return arrayList3;
                } finally {
                    cVarU3.close();
                }
            case 3:
                androidx.sqlite.a aVar4 = (androidx.sqlite.a) obj;
                aVar4.getClass();
                androidx.sqlite.c cVarU4 = aVar4.u1("DELETE FROM event WHERE uid=?");
                try {
                    cVarU4.b(1, i3);
                    cVarU4.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU4.close();
                }
            default:
                androidx.sqlite.a aVar5 = (androidx.sqlite.a) obj;
                aVar5.getClass();
                androidx.sqlite.c cVarU5 = aVar5.u1("SELECT * FROM event WHERE is_in_memory=0 LIMIT?");
                try {
                    cVarU5.b(1, i3);
                    int iS34 = com.facebook.appevents.internal.e.s(cVarU5, "uid");
                    int iS35 = com.facebook.appevents.internal.e.s(cVarU5, "event_id");
                    int iS36 = com.facebook.appevents.internal.e.s(cVarU5, "uuid");
                    int iS37 = com.facebook.appevents.internal.e.s(cVarU5, "postable_data");
                    int iS38 = com.facebook.appevents.internal.e.s(cVarU5, "event_type");
                    int iS39 = com.facebook.appevents.internal.e.s(cVarU5, "screen_name");
                    int iS40 = com.facebook.appevents.internal.e.s(cVarU5, "object_name");
                    int iS41 = com.facebook.appevents.internal.e.s(cVarU5, "is_real_time");
                    int iS42 = com.facebook.appevents.internal.e.s(cVarU5, "time_stamp");
                    int iS43 = com.facebook.appevents.internal.e.s(cVarU5, "is_orphan");
                    int iS44 = com.facebook.appevents.internal.e.s(cVarU5, "is_in_memory");
                    ArrayList arrayList4 = new ArrayList();
                    while (cVarU5.s1()) {
                        EventTable eventTable4 = new EventTable();
                        eventTable4.f85661a = (int) cVarU5.getLong(iS34);
                        eventTable4.b = cVarU5.isNull(iS35) ? null : cVarU5.R0(iS35);
                        eventTable4.f85662c = cVarU5.isNull(iS36) ? null : cVarU5.R0(iS36);
                        eventTable4.f85663d = cVarU5.isNull(iS37) ? null : cVarU5.R0(iS37);
                        eventTable4.f85664e = cVarU5.isNull(iS38) ? null : cVarU5.R0(iS38);
                        eventTable4.f85665f = cVarU5.isNull(iS39) ? null : cVarU5.R0(iS39);
                        eventTable4.f85666g = cVarU5.isNull(iS40) ? null : cVarU5.R0(iS40);
                        eventTable4.f85667h = ((int) cVarU5.getLong(iS41)) != 0;
                        eventTable4.f85668i = cVarU5.getLong(iS42);
                        eventTable4.f85669j = ((int) cVarU5.getLong(iS43)) != 0;
                        eventTable4.f85670k = ((int) cVarU5.getLong(iS44)) != 0;
                        arrayList4.add(eventTable4);
                        break;
                    }
                    return arrayList4;
                } finally {
                    cVarU5.close();
                }
        }
    }
}
