package in.swiggy.android.mvvm.home.viewmodel;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import in.swiggy.android.repositories.cart.services.MroCartService;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57857a;

    public /* synthetic */ t(int i2) {
        this.f57857a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CroutonSource croutonSource;
        String id = null;
        switch (this.f57857a) {
            case 0:
                in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 1:
                ((kotlinx.serialization.json.g) obj).f88615c = true;
                return Unit.f87273a;
            case 2:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 3:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 4:
                String str = (String) obj;
                str.getClass();
                Regex.b.getClass();
                String strQuote = Pattern.quote(str);
                strQuote.getClass();
                return strQuote;
            case 5:
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                id = aVar != null ? aVar.f61463g.getId() : null;
                return id == null ? "" : id;
            case 6:
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar2 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                id = aVar2 != null ? aVar2.f61458a : null;
                return id == null ? "" : id;
            case 7:
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar3 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                id = aVar3 != null ? aVar3.n : null;
                return id == null ? "" : id;
            case 8:
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar4 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                id = aVar4 != null ? aVar4.f61465i : null;
                return id == null ? "" : id;
            case 9:
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar5 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                if (aVar5 != null && (croutonSource = aVar5.f61464h) != null) {
                    id = croutonSource.name();
                }
                return id == null ? "" : id;
            case 10:
                ((in.swiggy.android.perfkit.startup.b) obj).getClass();
                return Unit.f87273a;
            case 11:
                return MroCartService.observeFoodCartEvents$lambda$2((Throwable) obj);
            case 12:
                return MroCartService.observeFoodCartEvents$lambda$6((Throwable) obj);
            case 13:
                androidx.sqlite.a aVar6 = (androidx.sqlite.a) obj;
                aVar6.getClass();
                androidx.sqlite.c cVarU1 = aVar6.u1("SELECT * FROM screenshot_queue ORDER BY createdAtMs ASC");
                try {
                    int iS = com.facebook.appevents.internal.e.s(cVarU1, "id");
                    int iS2 = com.facebook.appevents.internal.e.s(cVarU1, "filePath");
                    int iS3 = com.facebook.appevents.internal.e.s(cVarU1, "fileSizeBytes");
                    int iS4 = com.facebook.appevents.internal.e.s(cVarU1, "mimeType");
                    int iS5 = com.facebook.appevents.internal.e.s(cVarU1, "state");
                    int iS6 = com.facebook.appevents.internal.e.s(cVarU1, "attemptCount");
                    int iS7 = com.facebook.appevents.internal.e.s(cVarU1, "createdAtMs");
                    int iS8 = com.facebook.appevents.internal.e.s(cVarU1, "updatedAtMs");
                    int iS9 = com.facebook.appevents.internal.e.s(cVarU1, "expiresAtMs");
                    int iS10 = com.facebook.appevents.internal.e.s(cVarU1, "sessionId");
                    int iS11 = com.facebook.appevents.internal.e.s(cVarU1, "metadataJson");
                    ArrayList arrayList = new ArrayList();
                    while (cVarU1.s1()) {
                        arrayList.add(new in.swiggy.android.screenshotcapture.internal.store.db.d(cVarU1.R0(iS), cVarU1.R0(iS2), cVarU1.getLong(iS3), cVarU1.R0(iS4), cVarU1.R0(iS5), (int) cVarU1.getLong(iS6), cVarU1.getLong(iS7), cVarU1.getLong(iS8), cVarU1.getLong(iS9), cVarU1.R0(iS10), cVarU1.R0(iS11)));
                    }
                    cVarU1.close();
                    return arrayList;
                } catch (Throwable th) {
                    cVarU1.close();
                    throw th;
                }
            case 14:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 15:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                kotlinx.serialization.json.g gVar3 = (kotlinx.serialization.json.g) obj;
                in.swiggy.android.tejas.network.kotlinxSerialization.a.C0127a c0127a = in.swiggy.android.tejas.network.kotlinxSerialization.a.Companion;
                gVar3.getClass();
                gVar3.f88615c = true;
                return Unit.f87273a;
            case 18:
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar7 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
                aVar7.getClass();
                return aVar7.f61458a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.sqlite.a aVar8 = (androidx.sqlite.a) obj;
                aVar8.getClass();
                androidx.sqlite.c cVarU2 = aVar8.u1("SELECT COALESCE(SUM(cnt - 1), 0) FROM (SELECT COUNT(*) as cnt FROM common_event WHERE uuid IS NOT NULL GROUP BY uuid HAVING COUNT(*) > 1)");
                try {
                    return Integer.valueOf(cVarU2.s1() ? (int) cVarU2.getLong(0) : 0);
                } finally {
                    cVarU2.close();
                }
            case 20:
                androidx.sqlite.a aVar9 = (androidx.sqlite.a) obj;
                aVar9.getClass();
                androidx.sqlite.c cVarU3 = aVar9.u1("UPDATE common_event SET is_in_memory=0 WHERE is_in_memory=1");
                try {
                    cVarU3.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar9));
                } finally {
                    cVarU3.close();
                }
            case 21:
                androidx.sqlite.a aVar10 = (androidx.sqlite.a) obj;
                aVar10.getClass();
                androidx.sqlite.c cVarU4 = aVar10.u1("UPDATE common_event SET is_orphan=0 WHERE is_orphan = 1");
                try {
                    cVarU4.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU4.close();
                }
            case 22:
                androidx.sqlite.a aVar11 = (androidx.sqlite.a) obj;
                aVar11.getClass();
                androidx.sqlite.c cVarU5 = aVar11.u1("SELECT COUNT(*) FROM event WHERE is_in_memory=1");
                try {
                    return Integer.valueOf(cVarU5.s1() ? (int) cVarU5.getLong(0) : 0);
                } finally {
                    cVarU5.close();
                }
            case 23:
                androidx.sqlite.a aVar12 = (androidx.sqlite.a) obj;
                aVar12.getClass();
                androidx.sqlite.c cVarU6 = aVar12.u1("SELECT COALESCE(SUM(cnt - 1), 0) FROM (SELECT COUNT(*) as cnt FROM event WHERE uuid IS NOT NULL GROUP BY uuid HAVING COUNT(*) > 1)");
                try {
                    return Integer.valueOf(cVarU6.s1() ? (int) cVarU6.getLong(0) : 0);
                } finally {
                    cVarU6.close();
                }
            case 24:
                androidx.sqlite.a aVar13 = (androidx.sqlite.a) obj;
                aVar13.getClass();
                androidx.sqlite.c cVarU7 = aVar13.u1("SELECT COUNT(*) FROM event");
                try {
                    return Integer.valueOf(cVarU7.s1() ? (int) cVarU7.getLong(0) : 0);
                } finally {
                    cVarU7.close();
                }
            case 25:
                androidx.sqlite.a aVar14 = (androidx.sqlite.a) obj;
                aVar14.getClass();
                androidx.sqlite.c cVarU8 = aVar14.u1("UPDATE event SET is_orphan=0 WHERE is_orphan = 1");
                try {
                    cVarU8.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU8.close();
                }
            case 26:
                androidx.sqlite.a aVar15 = (androidx.sqlite.a) obj;
                aVar15.getClass();
                androidx.sqlite.c cVarU9 = aVar15.u1("UPDATE event SET is_in_memory=0 WHERE is_in_memory=1");
                try {
                    cVarU9.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar15));
                } finally {
                    cVarU9.close();
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.sqlite.a aVar16 = (androidx.sqlite.a) obj;
                aVar16.getClass();
                androidx.sqlite.c cVarU10 = aVar16.u1("SELECT COUNT(*) FROM event");
                try {
                    return Integer.valueOf(cVarU10.s1() ? (int) cVarU10.getLong(0) : 0);
                } finally {
                    cVarU10.close();
                }
            case 28:
                androidx.sqlite.a aVar17 = (androidx.sqlite.a) obj;
                aVar17.getClass();
                androidx.sqlite.c cVarU11 = aVar17.u1("SELECT COALESCE(SUM(cnt - 1), 0) FROM (SELECT COUNT(*) as cnt FROM event WHERE uuid IS NOT NULL GROUP BY uuid HAVING COUNT(*) > 1)");
                try {
                    return Integer.valueOf(cVarU11.s1() ? (int) cVarU11.getLong(0) : 0);
                } finally {
                    cVarU11.close();
                }
            default:
                androidx.sqlite.a aVar18 = (androidx.sqlite.a) obj;
                aVar18.getClass();
                androidx.sqlite.c cVarU12 = aVar18.u1("SELECT COUNT(*) FROM event WHERE is_in_memory=1");
                try {
                    return Integer.valueOf(cVarU12.s1() ? (int) cVarU12.getLong(0) : 0);
                } finally {
                    cVarU12.close();
                }
        }
    }
}
