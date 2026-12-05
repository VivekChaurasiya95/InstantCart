package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.content.Context;
import androidx.compose.animation.c0;
import androidx.compose.animation.l;
import androidx.compose.animation.v;
import androidx.work.d0;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabbedPageV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferTabbedPageV3;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import in.swiggy.swiggylytics.core.store.EventTable;
import io.ktor.client.plugins.f;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.g;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83069a;

    public /* synthetic */ b(int i2) {
        this.f83069a = i2;
    }

    private final Object a(Object obj) throws Exception {
        androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=0");
        try {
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
                eventTable.f85661a = (int) cVarU1.getLong(iS);
                String strR0 = null;
                eventTable.b = cVarU1.isNull(iS2) ? null : cVarU1.R0(iS2);
                eventTable.f85662c = cVarU1.isNull(iS3) ? null : cVarU1.R0(iS3);
                eventTable.f85663d = cVarU1.isNull(iS4) ? null : cVarU1.R0(iS4);
                eventTable.f85664e = cVarU1.isNull(iS5) ? null : cVarU1.R0(iS5);
                eventTable.f85665f = cVarU1.isNull(iS6) ? null : cVarU1.R0(iS6);
                if (!cVarU1.isNull(iS7)) {
                    strR0 = cVarU1.R0(iS7);
                }
                eventTable.f85666g = strR0;
                eventTable.f85667h = ((int) cVarU1.getLong(iS8)) != 0;
                int i2 = iS2;
                int i3 = iS3;
                eventTable.f85668i = cVarU1.getLong(iS9);
                eventTable.f85669j = ((int) cVarU1.getLong(iS10)) != 0;
                eventTable.f85670k = ((int) cVarU1.getLong(iS11)) != 0;
                arrayList.add(eventTable);
                iS2 = i2;
                iS3 = i3;
            }
            return arrayList;
        } finally {
            cVarU1.close();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        switch (this.f83069a) {
            case 0:
                Context context = (Context) obj;
                int i2 = OfferPanelV1.n;
                context.getClass();
                return new OfferTabbedPageV1(context);
            case 1:
                Context context2 = (Context) obj;
                int i3 = OfferPanelV2.q;
                context2.getClass();
                return new OfferTabbedPageV2(context2);
            case 2:
                Context context3 = (Context) obj;
                int i4 = OfferPanelV3.n;
                context3.getClass();
                return new OfferTabbedPageV3(context3);
            case 3:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 4:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 5:
                l lVar = (l) obj;
                lVar.getClass();
                int i5 = 22;
                return ((Number) lVar.a()).intValue() > ((Number) lVar.b()).intValue() ? new v(c0.p(androidx.compose.animation.core.c.i(100, 0, null, 6), new com.mixpanel.android.sessionreplay.models.a(i5)), c0.s(androidx.compose.animation.core.c.i(100, 0, null, 6), new b(3))) : new v(c0.p(androidx.compose.animation.core.c.i(100, 0, null, 6), new b(4)), c0.s(androidx.compose.animation.core.c.i(100, 0, null, 6), new com.mixpanel.android.sessionreplay.models.a(i5)));
            case 6:
                ((MediaPlaybackIntent) obj).getClass();
                return Boolean.TRUE;
            case 7:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 8:
                g gVar = (g) obj;
                gVar.getClass();
                gVar.f88614a = true;
                return Unit.f87273a;
            case 9:
                g gVar2 = (g) obj;
                gVar2.getClass();
                gVar2.f88614a = true;
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 10:
                g gVar3 = (g) obj;
                gVar3.getClass();
                gVar3.f88615c = true;
                return Unit.f87273a;
            case 11:
                return Boolean.TRUE;
            case 12:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return androidx.camera.camera2.internal.l.q("\"", (String) entry.getKey(), "\":\"", (String) entry.getValue(), "\"");
            case 13:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                int iIntValue = 0;
                for (Object obj2 : objArr) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    iIntValue += num != null ? num.intValue() : 0;
                }
                return Integer.valueOf(iIntValue);
            case 14:
                d0 d0Var = (d0) obj;
                d0Var.getClass();
                return Boolean.valueOf(d0Var.b.isFinished());
            case 15:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=1");
                try {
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
                        int i6 = iS11;
                        int i7 = iS10;
                        eventTable.f85661a = (int) cVarU1.getLong(iS);
                        eventTable.b = cVarU1.isNull(iS2) ? null : cVarU1.R0(iS2);
                        eventTable.f85662c = cVarU1.isNull(iS3) ? null : cVarU1.R0(iS3);
                        eventTable.f85663d = cVarU1.isNull(iS4) ? null : cVarU1.R0(iS4);
                        eventTable.f85664e = cVarU1.isNull(iS5) ? null : cVarU1.R0(iS5);
                        eventTable.f85665f = cVarU1.isNull(iS6) ? null : cVarU1.R0(iS6);
                        eventTable.f85666g = cVarU1.isNull(iS7) ? null : cVarU1.R0(iS7);
                        eventTable.f85667h = ((int) cVarU1.getLong(iS8)) != 0;
                        eventTable.f85668i = cVarU1.getLong(iS9);
                        int i8 = iS3;
                        int i9 = iS2;
                        eventTable.f85669j = ((int) cVarU1.getLong(i7)) != 0;
                        int i10 = iS;
                        eventTable.f85670k = ((int) cVarU1.getLong(i6)) != 0;
                        arrayList.add(eventTable);
                        iS11 = i6;
                        iS3 = i8;
                        iS10 = i7;
                        iS2 = i9;
                        iS = i10;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarU1.close();
                }
            case 16:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=0");
                try {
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
                        int i11 = iS22;
                        int i12 = iS21;
                        eventTable2.f85661a = (int) cVarU2.getLong(iS12);
                        eventTable2.b = cVarU2.isNull(iS13) ? null : cVarU2.R0(iS13);
                        eventTable2.f85662c = cVarU2.isNull(iS14) ? null : cVarU2.R0(iS14);
                        eventTable2.f85663d = cVarU2.isNull(iS15) ? null : cVarU2.R0(iS15);
                        eventTable2.f85664e = cVarU2.isNull(iS16) ? null : cVarU2.R0(iS16);
                        eventTable2.f85665f = cVarU2.isNull(iS17) ? null : cVarU2.R0(iS17);
                        eventTable2.f85666g = cVarU2.isNull(iS18) ? null : cVarU2.R0(iS18);
                        eventTable2.f85667h = ((int) cVarU2.getLong(iS19)) != 0;
                        eventTable2.f85668i = cVarU2.getLong(iS20);
                        int i13 = iS14;
                        int i14 = iS13;
                        eventTable2.f85669j = ((int) cVarU2.getLong(i12)) != 0;
                        int i15 = iS12;
                        eventTable2.f85670k = ((int) cVarU2.getLong(i11)) != 0;
                        arrayList2.add(eventTable2);
                        iS13 = i14;
                        iS12 = i15;
                        iS21 = i12;
                        iS22 = i11;
                        iS14 = i13;
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarU2.close();
                }
            case 17:
                androidx.sqlite.a aVar3 = (androidx.sqlite.a) obj;
                aVar3.getClass();
                androidx.sqlite.c cVarU3 = aVar3.u1("DELETE FROM event WHERE is_orphan=1 AND is_real_time=0");
                try {
                    cVarU3.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU3.close();
                }
            case 18:
                androidx.sqlite.a aVar4 = (androidx.sqlite.a) obj;
                aVar4.getClass();
                androidx.sqlite.c cVarU4 = aVar4.u1("DELETE FROM event WHERE is_orphan=1");
                try {
                    cVarU4.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU4.close();
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.sqlite.a aVar5 = (androidx.sqlite.a) obj;
                aVar5.getClass();
                androidx.sqlite.c cVarU5 = aVar5.u1("DELETE FROM event WHERE is_orphan=1 AND is_real_time=1");
                try {
                    cVarU5.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU5.close();
                }
            case 20:
                androidx.sqlite.a aVar6 = (androidx.sqlite.a) obj;
                aVar6.getClass();
                androidx.sqlite.c cVarU6 = aVar6.u1("SELECT * FROM event WHERE is_in_memory=1");
                try {
                    int iS23 = com.facebook.appevents.internal.e.s(cVarU6, "uid");
                    int iS24 = com.facebook.appevents.internal.e.s(cVarU6, "event_id");
                    int iS25 = com.facebook.appevents.internal.e.s(cVarU6, "uuid");
                    int iS26 = com.facebook.appevents.internal.e.s(cVarU6, "postable_data");
                    int iS27 = com.facebook.appevents.internal.e.s(cVarU6, "event_type");
                    int iS28 = com.facebook.appevents.internal.e.s(cVarU6, "screen_name");
                    int iS29 = com.facebook.appevents.internal.e.s(cVarU6, "object_name");
                    int iS30 = com.facebook.appevents.internal.e.s(cVarU6, "is_real_time");
                    int iS31 = com.facebook.appevents.internal.e.s(cVarU6, "time_stamp");
                    int iS32 = com.facebook.appevents.internal.e.s(cVarU6, "is_orphan");
                    int iS33 = com.facebook.appevents.internal.e.s(cVarU6, "is_in_memory");
                    ArrayList arrayList3 = new ArrayList();
                    while (cVarU6.s1()) {
                        EventTable eventTable3 = new EventTable();
                        int i16 = iS33;
                        int i17 = iS32;
                        eventTable3.f85661a = (int) cVarU6.getLong(iS23);
                        eventTable3.b = cVarU6.isNull(iS24) ? null : cVarU6.R0(iS24);
                        eventTable3.f85662c = cVarU6.isNull(iS25) ? null : cVarU6.R0(iS25);
                        eventTable3.f85663d = cVarU6.isNull(iS26) ? null : cVarU6.R0(iS26);
                        eventTable3.f85664e = cVarU6.isNull(iS27) ? null : cVarU6.R0(iS27);
                        eventTable3.f85665f = cVarU6.isNull(iS28) ? null : cVarU6.R0(iS28);
                        eventTable3.f85666g = cVarU6.isNull(iS29) ? null : cVarU6.R0(iS29);
                        eventTable3.f85667h = ((int) cVarU6.getLong(iS30)) != 0;
                        eventTable3.f85668i = cVarU6.getLong(iS31);
                        int i18 = iS25;
                        int i19 = iS24;
                        eventTable3.f85669j = ((int) cVarU6.getLong(i17)) != 0;
                        int i20 = iS23;
                        eventTable3.f85670k = ((int) cVarU6.getLong(i16)) != 0;
                        arrayList3.add(eventTable3);
                        iS24 = i19;
                        iS23 = i20;
                        iS32 = i17;
                        iS33 = i16;
                        iS25 = i18;
                        break;
                    }
                    return arrayList3;
                } finally {
                    cVarU6.close();
                }
            case 21:
                androidx.sqlite.a aVar7 = (androidx.sqlite.a) obj;
                aVar7.getClass();
                androidx.sqlite.c cVarU7 = aVar7.u1("DELETE FROM event");
                try {
                    cVarU7.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU7.close();
                }
            case 22:
                androidx.sqlite.a aVar8 = (androidx.sqlite.a) obj;
                aVar8.getClass();
                androidx.sqlite.c cVarU8 = aVar8.u1("SELECT * FROM event WHERE is_in_memory=0 AND is_real_time=1");
                try {
                    int iS34 = com.facebook.appevents.internal.e.s(cVarU8, "uid");
                    int iS35 = com.facebook.appevents.internal.e.s(cVarU8, "event_id");
                    int iS36 = com.facebook.appevents.internal.e.s(cVarU8, "uuid");
                    int iS37 = com.facebook.appevents.internal.e.s(cVarU8, "postable_data");
                    int iS38 = com.facebook.appevents.internal.e.s(cVarU8, "event_type");
                    int iS39 = com.facebook.appevents.internal.e.s(cVarU8, "screen_name");
                    int iS40 = com.facebook.appevents.internal.e.s(cVarU8, "object_name");
                    int iS41 = com.facebook.appevents.internal.e.s(cVarU8, "is_real_time");
                    int iS42 = com.facebook.appevents.internal.e.s(cVarU8, "time_stamp");
                    int iS43 = com.facebook.appevents.internal.e.s(cVarU8, "is_orphan");
                    int iS44 = com.facebook.appevents.internal.e.s(cVarU8, "is_in_memory");
                    ArrayList arrayList4 = new ArrayList();
                    while (cVarU8.s1()) {
                        EventTable eventTable4 = new EventTable();
                        int i21 = iS44;
                        int i22 = iS43;
                        eventTable4.f85661a = (int) cVarU8.getLong(iS34);
                        eventTable4.b = cVarU8.isNull(iS35) ? null : cVarU8.R0(iS35);
                        eventTable4.f85662c = cVarU8.isNull(iS36) ? null : cVarU8.R0(iS36);
                        eventTable4.f85663d = cVarU8.isNull(iS37) ? null : cVarU8.R0(iS37);
                        eventTable4.f85664e = cVarU8.isNull(iS38) ? null : cVarU8.R0(iS38);
                        eventTable4.f85665f = cVarU8.isNull(iS39) ? null : cVarU8.R0(iS39);
                        eventTable4.f85666g = cVarU8.isNull(iS40) ? null : cVarU8.R0(iS40);
                        eventTable4.f85667h = ((int) cVarU8.getLong(iS41)) != 0;
                        eventTable4.f85668i = cVarU8.getLong(iS42);
                        int i23 = iS36;
                        int i24 = iS35;
                        eventTable4.f85669j = ((int) cVarU8.getLong(i22)) != 0;
                        int i25 = iS34;
                        eventTable4.f85670k = ((int) cVarU8.getLong(i21)) != 0;
                        arrayList4.add(eventTable4);
                        iS35 = i24;
                        iS34 = i25;
                        iS43 = i22;
                        iS44 = i21;
                        iS36 = i23;
                        break;
                    }
                    return arrayList4;
                } finally {
                    cVarU8.close();
                }
            case 23:
                androidx.sqlite.a aVar9 = (androidx.sqlite.a) obj;
                aVar9.getClass();
                androidx.sqlite.c cVarU9 = aVar9.u1("DELETE FROM event WHERE is_orphan=1");
                try {
                    cVarU9.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU9.close();
                }
            case 24:
                androidx.sqlite.a aVar10 = (androidx.sqlite.a) obj;
                aVar10.getClass();
                androidx.sqlite.c cVarU10 = aVar10.u1("DELETE FROM event WHERE is_orphan=1 AND is_real_time=1");
                try {
                    cVarU10.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU10.close();
                }
            case 25:
                androidx.sqlite.a aVar11 = (androidx.sqlite.a) obj;
                aVar11.getClass();
                androidx.sqlite.c cVarU11 = aVar11.u1("SELECT * FROM event WHERE is_in_memory=1");
                try {
                    int iS45 = com.facebook.appevents.internal.e.s(cVarU11, "uid");
                    int iS46 = com.facebook.appevents.internal.e.s(cVarU11, "event_id");
                    int iS47 = com.facebook.appevents.internal.e.s(cVarU11, "uuid");
                    int iS48 = com.facebook.appevents.internal.e.s(cVarU11, "postable_data");
                    int iS49 = com.facebook.appevents.internal.e.s(cVarU11, "event_type");
                    int iS50 = com.facebook.appevents.internal.e.s(cVarU11, "screen_name");
                    int iS51 = com.facebook.appevents.internal.e.s(cVarU11, "object_name");
                    int iS52 = com.facebook.appevents.internal.e.s(cVarU11, "is_real_time");
                    int iS53 = com.facebook.appevents.internal.e.s(cVarU11, "time_stamp");
                    int iS54 = com.facebook.appevents.internal.e.s(cVarU11, "is_orphan");
                    int iS55 = com.facebook.appevents.internal.e.s(cVarU11, "is_in_memory");
                    ArrayList arrayList5 = new ArrayList();
                    while (cVarU11.s1()) {
                        EventTable eventTable5 = new EventTable();
                        int i26 = iS55;
                        int i27 = iS54;
                        eventTable5.f85661a = (int) cVarU11.getLong(iS45);
                        eventTable5.b = cVarU11.isNull(iS46) ? null : cVarU11.R0(iS46);
                        eventTable5.f85662c = cVarU11.isNull(iS47) ? null : cVarU11.R0(iS47);
                        eventTable5.f85663d = cVarU11.isNull(iS48) ? null : cVarU11.R0(iS48);
                        eventTable5.f85664e = cVarU11.isNull(iS49) ? null : cVarU11.R0(iS49);
                        eventTable5.f85665f = cVarU11.isNull(iS50) ? null : cVarU11.R0(iS50);
                        eventTable5.f85666g = cVarU11.isNull(iS51) ? null : cVarU11.R0(iS51);
                        eventTable5.f85667h = ((int) cVarU11.getLong(iS52)) != 0;
                        eventTable5.f85668i = cVarU11.getLong(iS53);
                        int i28 = iS47;
                        int i29 = iS46;
                        eventTable5.f85669j = ((int) cVarU11.getLong(i27)) != 0;
                        int i30 = iS45;
                        eventTable5.f85670k = ((int) cVarU11.getLong(i26)) != 0;
                        arrayList5.add(eventTable5);
                        iS46 = i29;
                        iS45 = i30;
                        iS54 = i27;
                        iS55 = i26;
                        iS47 = i28;
                        break;
                    }
                    return arrayList5;
                } finally {
                    cVarU11.close();
                }
            case 26:
                androidx.sqlite.a aVar12 = (androidx.sqlite.a) obj;
                aVar12.getClass();
                androidx.sqlite.c cVarU12 = aVar12.u1("DELETE FROM event WHERE is_orphan=1 AND is_real_time=0");
                try {
                    cVarU12.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU12.close();
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.sqlite.a aVar13 = (androidx.sqlite.a) obj;
                aVar13.getClass();
                androidx.sqlite.c cVarU13 = aVar13.u1("DELETE FROM event");
                try {
                    cVarU13.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU13.close();
                }
            case 28:
                return a(obj);
            default:
                io.ktor.client.a aVar14 = (io.ktor.client.a) obj;
                aVar14.getClass();
                f.a(aVar14);
                return Unit.f87273a;
        }
    }
}
