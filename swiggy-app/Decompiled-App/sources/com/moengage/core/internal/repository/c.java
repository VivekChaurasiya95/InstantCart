package com.moengage.core.internal.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.compose.ui.node.c1;
import androidx.work.impl.model.p;
import com.google.android.gms.common.api.internal.e0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.exception.NetworkRequestDisabledException;
import com.moengage.core.internal.lifecycle.j;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.ComplianceType;
import com.moengage.core.internal.model.DataTypes;
import com.moengage.core.internal.model.data.DeviceAttributeType;
import com.moengage.core.internal.model.data.a0;
import com.moengage.core.internal.model.data.v;
import com.moengage.core.internal.model.data.x;
import com.moengage.core.internal.model.database.entity.h;
import com.moengage.core.internal.model.network.data.k;
import com.moengage.core.internal.model.network.data.n;
import com.moengage.core.internal.model.q;
import com.moengage.core.internal.model.s;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.repository.local.f;
import com.moengage.core.internal.rest.RequestType;
import com.moengage.core.internal.rest.i;
import com.moengage.core.internal.rest.l;
import com.moengage.core.internal.rest.o;
import com.newrelic.agent.android.api.common.CarrierType;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.z;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.moengage.core.internal.repository.local.a, com.moengage.core.internal.repository.local.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.model.c f24511a;
    public final c1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f24512c;

    public c(androidx.work.impl.model.c cVar, c1 c1Var, t tVar) {
        tVar.getClass();
        this.f24511a = cVar;
        this.b = c1Var;
        this.f24512c = tVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7 A[SYNTHETIC] */
    public final ArrayList A() {
        Object jSONArray;
        g.a(this.f24512c.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(this, 23), 7);
        List<com.moengage.core.internal.model.database.entity.e> listA = ((com.moengage.core.internal.repository.local.c) this.b.f7779c).a();
        ArrayList arrayList = new ArrayList(b0.q(listA, 10));
        for (com.moengage.core.internal.model.database.entity.e eVar : listA) {
            eVar.getClass();
            String strB = eVar.b();
            String strC = eVar.c();
            DataTypes dataTypesValueOf = DataTypes.valueOf(eVar.a());
            strC.getClass();
            dataTypesValueOf.getClass();
            DeviceAttributeType deviceAttributeType = null;
            Object objValueOf = strC;
            switch (com.moengage.core.internal.data.e.f24022a[dataTypesValueOf.ordinal()]) {
                case 1:
                    objValueOf = Integer.valueOf(Integer.parseInt(strC));
                    jSONArray = objValueOf;
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 2:
                    objValueOf = Double.valueOf(Double.parseDouble(strC));
                    jSONArray = objValueOf;
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 3:
                    objValueOf = Long.valueOf(Long.parseLong(strC));
                    jSONArray = objValueOf;
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 4:
                    objValueOf = Boolean.valueOf(Boolean.parseBoolean(strC));
                    jSONArray = objValueOf;
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 5:
                    objValueOf = Float.valueOf(Float.parseFloat(strC));
                    jSONArray = objValueOf;
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 6:
                    jSONArray = new JSONArray(strC);
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 7:
                    jSONArray = new JSONObject(strC);
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 8:
                    jSONArray = new JSONArray(strC);
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                case 9:
                case 10:
                    jSONArray = objValueOf;
                    if (Intrinsics.e(eVar.a(), DataTypes.ISO_STRING.toString())) {
                        deviceAttributeType = DeviceAttributeType.DATE_TIME;
                    }
                    arrayList.add(new v(strB, jSONArray, deviceAttributeType, DataTypes.valueOf(eVar.a()), eVar.e()));
                    break;
                default:
                    p.j();
                    return null;
            }
        }
        return arrayList;
    }

    public final void B() {
        c1 c1Var = this.b;
        t tVar = (t) c1Var.f7782f;
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) c1Var.f7786j;
        try {
            g.a(tVar.a(), 0, null, null, new f(c1Var, 23), 7);
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String[] strArr = {String.valueOf(System.currentTimeMillis() / 1000), "expired"};
            gVar.getClass();
            androidx.appcompat.app.v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                if (writableDatabase == null) {
                    writableDatabase.delete("INAPPMSG", "ttl < ? AND status = ?", strArr);
                } else {
                    SQLiteInstrumentation.delete(writableDatabase, "INAPPMSG", "ttl < ? AND status = ?", strArr);
                }
            } catch (Throwable th) {
                Lazy lazy = g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
            }
            String[] strArr2 = {strValueOf};
            androidx.appcompat.app.v vVar2 = gVar.f24592a;
            vVar2.getClass();
            try {
                SQLiteDatabase writableDatabase2 = ((com.moengage.core.internal.storage.database.f) vVar2.b).getWritableDatabase();
                if (writableDatabase2 == null) {
                    writableDatabase2.delete("MESSAGES", "msgttl < ?", strArr2);
                } else {
                    SQLiteInstrumentation.delete(writableDatabase2, "MESSAGES", "msgttl < ?", strArr2);
                }
            } catch (Throwable th2) {
                Lazy lazy2 = g.f24176c;
                com.moengage.firebase.a.q(1, th2, null, new com.moengage.core.internal.storage.database.a(vVar2, 2), 4);
            }
            String[] strArr3 = {strValueOf};
            androidx.appcompat.app.v vVar3 = gVar.f24592a;
            vVar3.getClass();
            try {
                SQLiteDatabase writableDatabase3 = ((com.moengage.core.internal.storage.database.f) vVar3.b).getWritableDatabase();
                if (writableDatabase3 == null) {
                    writableDatabase3.delete("CAMPAIGNLIST", "ttl < ?", strArr3);
                } else {
                    SQLiteInstrumentation.delete(writableDatabase3, "CAMPAIGNLIST", "ttl < ?", strArr3);
                }
            } catch (Throwable th3) {
                Lazy lazy3 = g.f24176c;
                com.moengage.firebase.a.q(1, th3, null, new com.moengage.core.internal.storage.database.a(vVar3, 2), 4);
            }
            String[] strArr4 = {strValueOf};
            androidx.appcompat.app.v vVar4 = gVar.f24592a;
            vVar4.getClass();
            try {
                SQLiteDatabase writableDatabase4 = ((com.moengage.core.internal.storage.database.f) vVar4.b).getWritableDatabase();
                if (writableDatabase4 == null) {
                    writableDatabase4.delete("PUSH_REPOST_CAMPAIGNS", "expiry_time < ?", strArr4);
                } else {
                    SQLiteInstrumentation.delete(writableDatabase4, "PUSH_REPOST_CAMPAIGNS", "expiry_time < ?", strArr4);
                }
            } catch (Throwable th4) {
                Lazy lazy4 = g.f24176c;
                com.moengage.firebase.a.q(1, th4, null, new com.moengage.core.internal.storage.database.a(vVar4, 2), 4);
            }
            c1Var.o(System.currentTimeMillis() / 1000);
            c1Var.h(System.currentTimeMillis());
        } catch (Throwable th5) {
            g.a(tVar.a(), 1, th5, null, new f(c1Var, 24), 4);
        }
    }

    public final void C(Throwable th) {
        t tVar = this.f24512c;
        th.getClass();
        try {
            g.a(tVar.a(), 0, null, null, new j(this, 22), 7);
            String strB = kotlin.e.b(th);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String string = UUID.randomUUID().toString();
            string.getClass();
            ((com.moengage.core.internal.repository.local.a) this.b.b).n(new com.moengage.core.internal.model.database.entity.c(strB, string, -1, jCurrentTimeMillis));
        } catch (Throwable th2) {
            g.a(tVar.a(), 1, th2, null, new j(25), 4);
        }
    }

    public final void D(List list) {
        t tVar = this.f24512c;
        try {
            g.a(tVar.a(), 0, null, null, new j(this, 28), 7);
            List<com.moengage.core.internal.model.crashtracker.a> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (com.moengage.core.internal.model.crashtracker.a aVar : list2) {
                int iB = aVar.b();
                arrayList.add(new com.moengage.core.internal.model.database.entity.c(aVar.d(), aVar.a(), iB, aVar.c()));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.moengage.core.internal.repository.local.a) this.b.b).c(new h(-1, com.moengage.core.internal.utils.d.m(((com.moengage.core.internal.model.database.entity.c) it.next()).d()), System.currentTimeMillis() / 1000));
            }
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new j(29), 4);
        }
    }

    public final void E(long j2) {
        c1 c1Var = this.b;
        try {
            ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.p(j2, "events_batch_number");
        } catch (Throwable th) {
            g.a(((t) c1Var.f7782f).a(), 1, th, null, new f(c1Var, 8), 4);
        }
    }

    public final void F(long j2) {
        ((com.moengage.core.internal.model.database.a) this.b.f7781e).f24296a.p(j2, "last_config_sync_time");
    }

    public final void G(boolean z) {
        ((com.moengage.core.internal.model.database.a) this.b.f7781e).f24296a.putBoolean("is_device_registered", z);
    }

    public final long H(com.moengage.core.internal.model.database.entity.f fVar) {
        c1 c1Var = this.b;
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) c1Var.f7786j;
        com.moengage.core.internal.repository.local.j jVar = (com.moengage.core.internal.repository.local.j) c1Var.f7785i;
        jVar.getClass();
        ContentValues contentValues = new ContentValues();
        Context context = jVar.f24523a;
        t tVar = jVar.b;
        String strC = fVar.c();
        com.facebook.appevents.cloudbridge.c.l(context, tVar, strC);
        contentValues.put(APIConstants.BIN_INFO_ERROR_MESSAGE, strC);
        contentValues.put("gtime", Long.valueOf(fVar.d()));
        contentValues.put("msgclicked", (Integer) 0);
        contentValues.put("msgttl", Long.valueOf(fVar.b()));
        contentValues.put("msg_tag", fVar.e());
        contentValues.put(FirebaseAnalytics.Param.CAMPAIGN_ID, fVar.a());
        return gVar.a("MESSAGES", contentValues);
    }

    public final boolean I() {
        com.moengage.core.internal.rest.g lVar;
        q rVar;
        t tVar = this.f24512c;
        if (!com.bumptech.glide.e.L(tVar)) {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(this, 26), 7);
            return false;
        }
        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(this, 27), 7);
        c1 c1Var = this.b;
        e0 e0VarH = c1Var.H();
        z zVarB = z(c1Var.N(), c1Var.S(), tVar).b();
        ArrayList arrayList = com.moengage.core.internal.h.b(tVar).f24570a;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        com.moengage.core.internal.model.network.config.a aVar = new com.moengage.core.internal.model.network.config.a(e0VarH, new com.moengage.core.internal.model.network.config.h(zVarB, arrayList != null ? new com.moengage.core.internal.model.network.config.e(arrayList) : null));
        androidx.work.impl.model.c cVar = this.f24511a;
        e eVar = (e) cVar.b;
        com.moengage.campaigns.core.internal.repository.remote.a aVar2 = (com.moengage.campaigns.core.internal.repository.remote.a) cVar.f12620a;
        t tVar2 = aVar2.f23906a;
        try {
            Uri uriBuild = com.google.android.play.core.appupdate.b.a0(tVar2).appendEncodedPath("v3/sdkconfig/android/").appendEncodedPath((String) aVar.b).build();
            uriBuild.getClass();
            i iVarZ = com.google.android.play.core.appupdate.b.Z(uriBuild, RequestType.POST, aVar2.f23906a, (com.bumptech.glide.manager.q) aVar.f20623f, aVar2.b, false);
            com.moengage.core.internal.model.network.config.h hVar = (com.moengage.core.internal.model.network.config.h) aVar.f24363g;
            r rVar2 = com.moengage.core.internal.utils.g.f24609a;
            rVar2.getClass();
            iVarZ.f24540d = (z) rVar2.c(com.moengage.core.internal.model.network.config.h.Companion.serializer(), hVar);
            lVar = new androidx.work.impl.model.z(iVarZ.a(), tVar2).g();
        } catch (Throwable th) {
            g.a(tVar2.a(), 1, th, null, new d(aVar2, 15), 4);
            lVar = new l(-100, "", p0.c(), null);
        }
        try {
            if (lVar instanceof o) {
                String str = ((o) lVar).b;
                str.getClass();
                rVar = new s(new com.moengage.core.internal.model.network.config.b(str));
            } else {
                if (!(lVar instanceof l)) {
                    throw new NoWhenBranchMatchedException();
                }
                rVar = new com.moengage.core.internal.model.r();
            }
        } catch (Throwable th2) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new d(eVar, 0), 4);
            rVar = new com.moengage.core.internal.model.r();
        }
        if (!(rVar instanceof s)) {
            if (rVar instanceof com.moengage.core.internal.model.r) {
                return false;
            }
            p.j();
            return false;
        }
        String str2 = ((com.moengage.core.internal.model.network.config.b) ((s) rVar).f24460a).f24364a;
        str2.getClass();
        com.facebook.applinks.c cVar2 = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24297c;
        try {
            com.moengage.core.internal.model.database.entity.g gVarD = cVar2.d();
            if (gVarD != null) {
                cVar2.n(new com.moengage.core.internal.model.database.entity.g(gVarD.f24332a, System.currentTimeMillis(), "remote_configuration", str2.toString()));
            } else {
                cVar2.g(str2);
            }
        } catch (Throwable th3) {
            g.a(((t) cVar2.f16241c).a(), 1, th3, null, new d(cVar2, 11), 4);
        }
        F(System.currentTimeMillis());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:103:0x02af  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0187  */
    /* JADX WARN: Code duplicated, block: B:56:0x0199  */
    /* JADX WARN: Code duplicated, block: B:57:0x019e  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x01af  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0200  */
    /* JADX WARN: Code duplicated, block: B:90:0x0205  */
    /* JADX WARN: Code duplicated, block: B:92:0x0209  */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    public final com.moengage.core.internal.model.network.data.b J() throws NetworkRequestDisabledException {
        DisplayMetrics displayMetrics;
        String simOperatorName;
        String str;
        x xVar;
        ArrayList arrayList;
        String str2;
        Integer numValueOf;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num;
        Integer num2;
        Integer num3;
        String str8;
        Integer num4;
        String str9;
        com.moengage.campaigns.core.internal.repository.remote.a aVar;
        t tVar;
        com.moengage.core.internal.rest.g lVar;
        boolean z;
        t tVar2 = this.f24512c;
        if (!com.bumptech.glide.e.G(tVar2)) {
            throw new NetworkRequestDisabledException("Account/SDK disabled.");
        }
        g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(this, 28), 7);
        String strK = com.moengage.core.internal.utils.d.k();
        String strG = in.swiggy.android.feature.logout.a.G(System.currentTimeMillis());
        c1 c1Var = this.b;
        androidx.work.impl.model.c cVarS = c1Var.S();
        com.moengage.core.internal.model.f fVarN = c1Var.N();
        e0 e0VarH = c1Var.H();
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(strK, strG);
        sbZ.append(c1Var.I());
        String strM = com.moengage.core.internal.utils.d.m(sbZ.toString());
        tVar2.getClass();
        Context context = (Context) c1Var.f7780d;
        context.getClass();
        g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(9), 7);
        com.moengage.core.internal.initialisation.d dVar = tVar2.b;
        try {
            if (dVar.h().b) {
                c1 c1Var2 = com.moengage.core.internal.h.f(context, tVar2).b;
                if (c1Var2.N().f24338a) {
                    g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(11), 7);
                } else {
                    com.moengage.core.internal.model.e eVarM = c1Var2.M();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        displayMetrics = new DisplayMetrics();
                        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                    } else {
                        displayMetrics = null;
                    }
                    com.moengage.core.internal.ads.b bVarA = eVarM.b ? com.moengage.core.internal.ads.a.a(context) : null;
                    Build.VERSION.RELEASE.getClass();
                    int i2 = Build.VERSION.SDK_INT;
                    Build.DEVICE.getClass();
                    Build.MODEL.getClass();
                    Build.PRODUCT.getClass();
                    com.facebook.appevents.internal.e.n();
                    String str10 = Build.MANUFACTURER;
                    if (dVar.h().f23942a) {
                        try {
                            simOperatorName = (context.getPackageManager().hasSystemFeature("android.hardware.telephony") && com.moengage.core.internal.utils.d.o(context, "android.permission.READ_PHONE_STATE")) ? ((TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)).getSimOperatorName() : null;
                        } catch (Throwable unused) {
                        }
                        str = simOperatorName;
                    } else {
                        str = null;
                    }
                    xVar = new x(i2, str, displayMetrics != null ? Integer.valueOf(displayMetrics.densityDpi) : null, displayMetrics != null ? Integer.valueOf(displayMetrics.widthPixels) : null, displayMetrics != null ? Integer.valueOf(displayMetrics.heightPixels) : null, bVarA != null ? bVarA.g() : null, bVarA != null ? Integer.valueOf(bVarA.h()) : null, eVarM.f24337a ? in.swiggy.android.widget.list.expandable.cta.di.a.y(context) : null);
                }
                k kVar = new k(!fVarN.f24338a);
                arrayList = com.moengage.core.internal.h.b(tVar2).f24570a;
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                com.moengage.core.internal.model.network.data.h hVar = new com.moengage.core.internal.model.network.data.h(strK, strG, kVar, arrayList);
                z zVarB = z(fVarN, cVarS, tVar2).b();
                if (xVar != null) {
                    str2 = Build.VERSION.RELEASE;
                } else {
                    str2 = null;
                }
                if (xVar != null) {
                    numValueOf = Integer.valueOf(xVar.f24288a);
                } else {
                    numValueOf = null;
                }
                if (xVar != null) {
                    str3 = Build.DEVICE;
                } else {
                    str3 = null;
                }
                if (xVar != null) {
                    str4 = Build.MODEL;
                } else {
                    str4 = null;
                }
                if (xVar != null) {
                    str5 = Build.PRODUCT;
                } else {
                    str5 = null;
                }
                if (xVar != null) {
                    str6 = Build.MANUFACTURER;
                } else {
                    str6 = null;
                }
                if (xVar != null) {
                    str7 = xVar.b;
                } else {
                    str7 = null;
                }
                if (xVar != null) {
                    num = xVar.f24289c;
                } else {
                    num = null;
                }
                if (xVar != null) {
                    num2 = xVar.f24290d;
                } else {
                    num2 = null;
                }
                if (xVar != null) {
                    num3 = xVar.f24291e;
                } else {
                    num3 = null;
                }
                if (xVar != null) {
                    str8 = xVar.f24292f;
                } else {
                    str8 = null;
                }
                if (xVar != null) {
                    num4 = xVar.f24293g;
                } else {
                    num4 = null;
                }
                if (xVar != null) {
                    str9 = xVar.f24294h;
                } else {
                    str9 = null;
                }
                com.moengage.core.internal.model.network.data.a aVar2 = new com.moengage.core.internal.model.network.data.a(e0VarH, strM, new com.moengage.core.internal.model.network.data.e(str2, numValueOf, str3, str4, str5, str6, str7, num, num2, num3, str8, num4, str9, hVar, zVarB));
                aVar = (com.moengage.campaigns.core.internal.repository.remote.a) this.f24511a.f12620a;
                tVar = aVar.f23906a;
                Uri uriBuild = com.google.android.play.core.appupdate.b.a0(tVar).appendEncodedPath("v2/sdk/device").appendPath((String) aVar2.b).build();
                uriBuild.getClass();
                i iVarZ = com.google.android.play.core.appupdate.b.Z(uriBuild, RequestType.POST, aVar.f23906a, (com.bumptech.glide.manager.q) aVar2.f20623f, aVar.b, false);
                com.moengage.core.internal.model.network.data.e eVar = aVar2.f24383h;
                r rVar = com.moengage.core.internal.utils.g.f24609a;
                rVar.getClass();
                iVarZ.f24540d = (z) rVar.c(com.moengage.core.internal.model.network.data.e.Companion.serializer(), eVar);
                String str11 = aVar2.f24382g;
                str11.getClass();
                iVarZ.f24539c.put("MOE-REQUEST-ID", str11);
                lVar = new androidx.work.impl.model.z(iVarZ.a(), tVar).g();
                if (lVar instanceof o) {
                    z = true;
                } else {
                    z = false;
                    if (!(lVar instanceof l)) {
                        p.j();
                    }
                }
                return new com.moengage.core.internal.model.network.data.b(z, new com.moengage.core.internal.model.x(!StringsKt.T((String) cVarS.f12620a), !StringsKt.T((String) cVarS.b)));
            }
            g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(10), 7);
            Uri uriBuild2 = com.google.android.play.core.appupdate.b.a0(tVar).appendEncodedPath("v2/sdk/device").appendPath((String) aVar2.b).build();
            uriBuild2.getClass();
            i iVarZ2 = com.google.android.play.core.appupdate.b.Z(uriBuild2, RequestType.POST, aVar.f23906a, (com.bumptech.glide.manager.q) aVar2.f20623f, aVar.b, false);
            com.moengage.core.internal.model.network.data.e eVar2 = aVar2.f24383h;
            r rVar2 = com.moengage.core.internal.utils.g.f24609a;
            rVar2.getClass();
            iVarZ2.f24540d = (z) rVar2.c(com.moengage.core.internal.model.network.data.e.Companion.serializer(), eVar2);
            String str12 = aVar2.f24382g;
            str12.getClass();
            iVarZ2.f24539c.put("MOE-REQUEST-ID", str12);
            lVar = new androidx.work.impl.model.z(iVarZ2.a(), tVar).g();
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new d(aVar, 13), 4);
            lVar = new l(-100, "", p0.c(), null);
        }
        xVar = null;
        k kVar2 = new k(!fVarN.f24338a);
        arrayList = com.moengage.core.internal.h.b(tVar2).f24570a;
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        com.moengage.core.internal.model.network.data.h hVar2 = new com.moengage.core.internal.model.network.data.h(strK, strG, kVar2, arrayList);
        z zVarB2 = z(fVarN, cVarS, tVar2).b();
        if (xVar != null) {
            str2 = Build.VERSION.RELEASE;
        } else {
            str2 = null;
        }
        if (xVar != null) {
            numValueOf = Integer.valueOf(xVar.f24288a);
        } else {
            numValueOf = null;
        }
        if (xVar != null) {
            str3 = Build.DEVICE;
        } else {
            str3 = null;
        }
        if (xVar != null) {
            str4 = Build.MODEL;
        } else {
            str4 = null;
        }
        if (xVar != null) {
            str5 = Build.PRODUCT;
        } else {
            str5 = null;
        }
        if (xVar != null) {
            str6 = Build.MANUFACTURER;
        } else {
            str6 = null;
        }
        if (xVar != null) {
            str7 = xVar.b;
        } else {
            str7 = null;
        }
        if (xVar != null) {
            num = xVar.f24289c;
        } else {
            num = null;
        }
        if (xVar != null) {
            num2 = xVar.f24290d;
        } else {
            num2 = null;
        }
        if (xVar != null) {
            num3 = xVar.f24291e;
        } else {
            num3 = null;
        }
        if (xVar != null) {
            str8 = xVar.f24292f;
        } else {
            str8 = null;
        }
        if (xVar != null) {
            num4 = xVar.f24293g;
        } else {
            num4 = null;
        }
        if (xVar != null) {
            str9 = xVar.f24294h;
        } else {
            str9 = null;
        }
        com.moengage.core.internal.model.network.data.a aVar3 = new com.moengage.core.internal.model.network.data.a(e0VarH, strM, new com.moengage.core.internal.model.network.data.e(str2, numValueOf, str3, str4, str5, str6, str7, num, num2, num3, str8, num4, str9, hVar2, zVarB2));
        aVar = (com.moengage.campaigns.core.internal.repository.remote.a) this.f24511a.f12620a;
        tVar = aVar.f23906a;
        if (lVar instanceof o) {
            z = true;
        } else {
            z = false;
            if (!(lVar instanceof l)) {
                p.j();
            }
        }
        return new com.moengage.core.internal.model.network.data.b(z, new com.moengage.core.internal.model.x(!StringsKt.T((String) cVarS.f12620a), !StringsKt.T((String) cVarS.b)));
    }

    public final boolean K(List list) {
        c1 c1Var = this.b;
        t tVar = this.f24512c;
        try {
            if (!com.bumptech.glide.e.G(tVar)) {
                throw new NetworkRequestDisabledException("Account/SDK disabled.");
            }
            g.a(tVar.a(), 0, null, null, new j(this, 23), 7);
            return this.f24511a.m(new com.moengage.core.internal.model.network.logger.a(c1Var.H(), u.q(list, ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.getString("sdk_debugger_session_id", null), com.google.android.play.core.appupdate.b.j0((Context) c1Var.f7780d, (t) c1Var.f7782f))));
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new j(this, 24), 4);
            return false;
        }
    }

    public final com.moengage.core.internal.model.network.a L(String str, a0 a0Var, com.moengage.core.internal.model.reports.b bVar) {
        com.moengage.core.internal.rest.g lVar;
        str.getClass();
        a0Var.getClass();
        t tVar = this.f24512c;
        if (!com.bumptech.glide.e.G(tVar)) {
            return new com.moengage.core.internal.model.network.a(false, 8);
        }
        g.a(tVar.a(), 0, null, null, new androidx.navigation.internal.i(str, 9, this), 7);
        g.a(tVar.a(), 4, null, new com.moengage.core.internal.data.reports.l(a0Var, 10), new com.moengage.core.internal.notifier.action.b(this, 29), 2);
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("MOE-REQUEST-ID", str);
        if (tVar.b.d().b.f23983a) {
            mapBuilder.put("MOENGAGE-AUTH-VERSION", "v2");
        }
        MapBuilder mapBuilderB = mapBuilder.b();
        c1 c1Var = this.b;
        e0 e0VarH = c1Var.H();
        androidx.work.impl.l lVarZ = z(c1Var.N(), c1Var.S(), tVar);
        com.moengage.core.internal.model.network.a aVar = null;
        str = null;
        String str2 = null;
        aVar = null;
        aVar = null;
        aVar = null;
        com.moengage.core.internal.model.network.authentication.a aVar2 = null;
        if (a0Var.f24225c == null) {
            defpackage.e.f("Batch meta data cannot be null");
            return null;
        }
        com.moengage.core.internal.model.network.data.o oVar = new com.moengage.core.internal.model.network.data.o(e0VarH, mapBuilderB, new n(a0Var.f24224a, a0Var.b, a0Var.f24225c, a0Var.f24226d, lVarZ.b()), ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.getBoolean("has_registered_for_verification", false) && c1Var.W() + 3600000 > System.currentTimeMillis(), bVar);
        com.moengage.campaigns.core.internal.repository.remote.a aVar3 = (com.moengage.campaigns.core.internal.repository.remote.a) this.f24511a.f12620a;
        t tVar2 = aVar3.f23906a;
        try {
            Uri.Builder builderA0 = com.google.android.play.core.appupdate.b.a0(tVar2);
            if (oVar.f24414j) {
                builderA0.appendEncodedPath("integration/send_report_add_call");
            } else {
                builderA0.appendEncodedPath("v2/sdk/report").appendEncodedPath((String) oVar.b);
            }
            Uri uriBuild = builderA0.build();
            uriBuild.getClass();
            i iVarZ = com.google.android.play.core.appupdate.b.Z(uriBuild, RequestType.POST, aVar3.f23906a, (com.bumptech.glide.manager.q) oVar.f20623f, aVar3.b, oVar.f24415k.b);
            MapBuilder mapBuilder2 = oVar.f24412h;
            mapBuilder2.getClass();
            iVarZ.f24539c.putAll(mapBuilder2);
            n nVar = oVar.f24413i;
            kotlinx.serialization.json.b bVarA = com.moengage.core.internal.data.reports.e.a();
            bVarA.getClass();
            iVarZ.f24540d = (z) bVarA.c(n.Companion.serializer(), nVar);
            iVarZ.f24546j = oVar.f20619a;
            lVar = new androidx.work.impl.model.z(iVarZ.a(), tVar2).g();
        } catch (Throwable th) {
            g.a(tVar2.a(), 1, th, null, new d(aVar3, 14), 4);
            lVar = new l(-100, "", p0.c(), null);
        }
        if (lVar instanceof o) {
            aVar = new com.moengage.core.internal.model.network.a(true, 14);
        } else if (lVar instanceof l) {
            l lVar2 = (l) lVar;
            int i2 = lVar2.b;
            String str3 = lVar2.f24556c;
            Map map = lVar2.f24557d;
            if (!map.isEmpty()) {
                List list = (List) map.get("MOENGAGE-AUTH-ERROR-CODE");
                com.moengage.core.internal.rest.e eVar = lVar2.f24558e;
                com.moengage.core.internal.rest.d dVar = eVar instanceof com.moengage.core.internal.rest.d ? (com.moengage.core.internal.rest.d) eVar : null;
                List list2 = list;
                if (list2 != null && !list2.isEmpty() && dVar != null) {
                    List list3 = (List) map.get("MOENGAGE-AUTH-ERROR-MESSAGE");
                    if (list3 != null && !list3.isEmpty()) {
                        str2 = (String) list3.get(0);
                    }
                    aVar2 = new com.moengage.core.internal.model.network.authentication.a((String) list.get(0), dVar.b, dVar.f24525c, str2);
                }
            }
            aVar = new com.moengage.core.internal.model.network.a(false, i2, str3, aVar2);
        } else {
            p.j();
        }
        return !aVar.f24357a ? new com.moengage.core.internal.model.network.a(false, aVar.b, "Report could not be synced.", aVar.f24359d) : new com.moengage.core.internal.model.network.a(true, 14);
    }

    public final void M(com.moengage.core.internal.model.data.a aVar) {
        this.f24512c.getClass();
        long j2 = aVar.f24220a;
        a0 a0Var = aVar.b;
        kotlinx.serialization.json.b bVarA = com.moengage.core.internal.data.reports.e.a();
        bVarA.getClass();
        com.moengage.core.internal.model.database.entity.b bVar = new com.moengage.core.internal.model.database.entity.b(bVarA.d(a0.Companion.serializer(), a0Var), aVar.f24222d, aVar.f24221c, j2);
        c1 c1Var = this.b;
        t tVar = (t) c1Var.f7782f;
        try {
            g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(20, c1Var, bVar), 7);
            long j3 = bVar.f24316a;
            if (j3 == -1) {
                return;
            }
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) c1Var.f7786j;
            ContentValues contentValuesD = ((com.moengage.core.internal.repository.local.j) c1Var.f7785i).d(bVar);
            String[] strArr = {String.valueOf(j3)};
            gVar.getClass();
            androidx.appcompat.app.v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                if (writableDatabase == null) {
                    writableDatabase.update("BATCH_DATA", contentValuesD, "_id = ? ", strArr);
                } else {
                    SQLiteInstrumentation.update(writableDatabase, "BATCH_DATA", contentValuesD, "_id = ? ", strArr);
                }
            } catch (Throwable th) {
                Lazy lazy = g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, 14), 4);
            }
        } catch (Throwable th2) {
            g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.local.e(c1Var, 1), 4);
        }
    }

    public final void N(List list) {
        t tVar = this.f24512c;
        list.getClass();
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(this, 24), 7);
            List<v> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (v vVar : list2) {
                vVar.getClass();
                arrayList.add(new com.moengage.core.internal.model.database.entity.e(1, vVar.d(), vVar.b(), vVar.c().toString(), vVar.a().toString()));
            }
            this.b.w(arrayList);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.notifier.action.b(25), 4);
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final List a() {
        return ((com.moengage.core.internal.repository.local.c) this.b.f7779c).a();
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final boolean b(String str) {
        str.getClass();
        return ((com.moengage.core.internal.repository.local.a) this.b.b).b(str);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final boolean c(h hVar) {
        return ((com.moengage.core.internal.repository.local.a) this.b.b).c(hVar);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final boolean d() {
        return ((com.moengage.core.internal.repository.local.a) this.b.b).d();
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final boolean e(String str) {
        str.getClass();
        return ((com.moengage.core.internal.repository.local.a) this.b.b).e(str);
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final int f() {
        return ((com.moengage.core.internal.repository.local.c) this.b.f7779c).f();
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final Map g() {
        return ((com.moengage.core.internal.repository.local.c) this.b.f7779c).g();
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final int h(long j2) {
        return ((com.moengage.core.internal.repository.local.c) this.b.f7779c).h(j2);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final boolean i() {
        return ((com.moengage.core.internal.repository.local.a) this.b.b).i();
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final int j(ArrayList arrayList) {
        return ((com.moengage.core.internal.repository.local.a) this.b.b).j(arrayList);
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final void k(int i2) {
        this.b.k(i2);
    }

    public final void l(ComplianceType complianceType) {
        complianceType.getClass();
        c1 c1Var = this.b;
        t tVar = (t) c1Var.f7782f;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.e(c1Var, 6), 7);
            c1Var.C();
            c1Var.A();
            c1Var.D();
            c1Var.E();
            if (complianceType != ComplianceType.GDPR) {
                c1Var.i();
                c1Var.d();
            }
            c1Var.f();
            com.moengage.core.internal.storage.preference.c cVar = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a;
            cVar.e("user_attribute_unique_id");
            cVar.e("user_session");
            cVar.e("core_user_identifiers");
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.e(c1Var, 7), 4);
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final int m() {
        return ((com.moengage.core.internal.repository.local.c) this.b.f7779c).m();
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final boolean n(com.moengage.core.internal.model.database.entity.c cVar) {
        return ((com.moengage.core.internal.repository.local.a) this.b.b).n(cVar);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final boolean o(long j2) {
        return ((com.moengage.core.internal.repository.local.a) this.b.b).o(j2);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public final List p() {
        return ((com.moengage.core.internal.repository.local.a) this.b.b).p();
    }

    public final void q() {
        c1 c1Var = this.b;
        t tVar = (t) c1Var.f7782f;
        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.e(c1Var, 4), 7);
        c1Var.C();
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) c1Var.f7786j;
        gVar.getClass();
        androidx.appcompat.app.v vVar = gVar.f24592a;
        vVar.i("MESSAGES");
        vVar.i("USERATTRIBUTES");
        vVar.i("CAMPAIGNLIST");
        c1Var.A();
        c1Var.E();
        vVar.i("INAPPMSG");
        vVar.i("PUSH_REPOST_CAMPAIGNS");
        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.e(c1Var, 5), 7);
        com.moengage.core.internal.storage.preference.c cVar = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a;
        cVar.e("MOE_LAST_IN_APP_SHOWN_TIME");
        cVar.e("user_attribute_unique_id");
        cVar.e("segment_anonymous_id");
        cVar.e("last_config_sync_time");
        cVar.e("is_device_registered");
        cVar.e("APP_UUID");
        cVar.e("user_session");
        cVar.e("core_partner_integration_unique_id");
        cVar.e("core_user_identifiers");
        c1Var.f();
    }

    public final long r(List list) {
        list.getClass();
        c1 c1Var = this.b;
        t tVar = (t) c1Var.f7782f;
        try {
            g.a(tVar.a(), 0, null, null, new f(c1Var, 20), 7);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (c1Var.B((com.moengage.core.internal.model.database.entity.d) it.next()) == -1) {
                    return -1L;
                }
            }
            return 1L;
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new f(c1Var, 21), 4);
            return -1L;
        }
    }

    public final void s() {
        c1 c1Var = this.b;
        try {
            ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.e("last_failed_batch_data");
        } catch (Throwable th) {
            g.a(((t) c1Var.f7782f).a(), 1, th, null, new com.moengage.core.internal.repository.local.e(c1Var, 0), 4);
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final boolean t() {
        return ((com.moengage.core.internal.repository.local.c) this.b.f7779c).t();
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final void u(Map map) {
        map.getClass();
        ((com.moengage.core.internal.repository.local.c) this.b.f7779c).u(map);
    }

    public final void v(List list) {
        t tVar = this.f24512c;
        try {
            g.a(tVar.a(), 0, null, null, new j(this, 26), 7);
            List<com.moengage.core.internal.model.crashtracker.a> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (com.moengage.core.internal.model.crashtracker.a aVar : list2) {
                int iB = aVar.b();
                arrayList.add(new com.moengage.core.internal.model.database.entity.c(aVar.d(), aVar.a(), iB, aVar.c()));
            }
            this.b.j(arrayList);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new j(27), 4);
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public final int w(ArrayList arrayList) {
        return ((com.moengage.core.internal.repository.local.c) this.b.f7779c).w(arrayList);
    }

    public final void x() {
        ((com.moengage.core.internal.model.database.a) this.b.f7781e).f24296a.e("user_session");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[LOOP:0: B:31:0x00ab->B:33:0x00b1, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v7, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    public final ArrayList y() {
        ?? r3;
        ArrayList arrayList;
        ?? arrayList2;
        this.f24512c.getClass();
        c1 c1Var = this.b;
        t tVar = (t) c1Var.f7782f;
        Cursor cursorB = null;
        try {
            g.a(tVar.a(), 0, null, null, new f(c1Var, 1), 7);
            cursorB = ((com.moengage.core.internal.storage.database.g) c1Var.f7786j).b("BATCH_DATA", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.b.f24584a, null, null, 100, 28));
            if (cursorB == null || cursorB.getCount() == 0) {
                if (cursorB != null) {
                    cursorB.close();
                }
                arrayList2 = EmptyList.f87280a;
                r3 = arrayList2;
                if (cursorB != null) {
                }
                Iterable<com.moengage.core.internal.model.database.entity.b> iterable = (Iterable) r3;
                arrayList = new ArrayList(b0.q(iterable, 10));
                for (com.moengage.core.internal.model.database.entity.b bVar : iterable) {
                    bVar.getClass();
                    long j2 = bVar.f24316a;
                    String str = bVar.b;
                    kotlinx.serialization.json.b bVarA = com.moengage.core.internal.data.reports.e.a();
                    bVarA.getClass();
                    arrayList.add(new com.moengage.core.internal.model.data.a(j2, (a0) bVarA.b(str, a0.Companion.serializer()), bVar.f24317c, bVar.f24318d));
                }
                return arrayList;
            }
            arrayList2 = new ArrayList(cursorB.getCount());
            if (cursorB.moveToFirst()) {
                do {
                    try {
                        arrayList2.add(((com.moengage.core.internal.repository.local.j) c1Var.f7785i).a(cursorB));
                    } catch (Throwable th) {
                        g.a(tVar.a(), 1, th, null, new f(c1Var, 2), 4);
                    }
                } while (cursorB.moveToNext());
            }
            cursorB.close();
            r3 = arrayList2;
        } catch (Throwable th2) {
            try {
                g.a(tVar.a(), 1, th2, null, new f(c1Var, 3), 4);
                if (cursorB != null) {
                    cursorB.close();
                }
                r3 = EmptyList.f87280a;
            } catch (Throwable th3) {
                if (cursorB == null) {
                    throw th3;
                }
                cursorB.close();
                throw th3;
            }
        }
        Iterable<com.moengage.core.internal.model.database.entity.b> iterable2 = (Iterable) r3;
        arrayList = new ArrayList(b0.q(iterable2, 10));
        while (r0.hasNext()) {
            bVar.getClass();
            long j3 = bVar.f24316a;
            String str2 = bVar.b;
            kotlinx.serialization.json.b bVarA2 = com.moengage.core.internal.data.reports.e.a();
            bVarA2.getClass();
            arrayList.add(new com.moengage.core.internal.model.data.a(j3, (a0) bVarA2.b(str2, a0.Companion.serializer()), bVar.f24317c, bVar.f24318d));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.moengage.core.internal.data.userattributes.j] */
    public final androidx.work.impl.l z(com.moengage.core.internal.model.f fVar, androidx.work.impl.model.c cVar, t tVar) {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        TelephonyManager telephonyManager;
        com.moengage.core.internal.ads.b bVarA;
        String strY;
        fVar.getClass();
        cVar.getClass();
        tVar.getClass();
        Context context = (Context) this.b.f7780d;
        context.getClass();
        androidx.work.impl.l lVarJ0 = com.google.android.play.core.appupdate.b.j0(context, tVar);
        c1 c1Var = com.moengage.core.internal.h.f(context, tVar).b;
        String id = TimeZone.getDefault().getID();
        id.getClass();
        lVarJ0.d("device_tz", id);
        String str = (String) cVar.f12620a;
        String str2 = (String) cVar.b;
        if (!StringsKt.T(str)) {
            lVarJ0.d("push_id", str);
        }
        if (!StringsKt.T(str2)) {
            lVarJ0.d("mi_push_id", str2);
        }
        com.moengage.core.internal.model.e eVarM = c1Var.M();
        if (!fVar.f24338a) {
            if (eVarM.f24337a && (strY = in.swiggy.android.widget.list.expandable.cta.di.a.y(context)) != null && !StringsKt.T(strY)) {
                lVarJ0.d("android_id", strY);
            }
            if (eVarM.b) {
                String strP = c1Var.P();
                if (StringsKt.T(strP) && ((bVarA = com.moengage.core.internal.ads.a.a(context)) == null || (strP = bVarA.g()) == null)) {
                    strP = "";
                }
                if (!StringsKt.T(strP)) {
                    lVarJ0.d("moe_gaid", strP);
                }
            }
        }
        lVarJ0.d("os_ver", String.valueOf(Build.VERSION.SDK_INT));
        String str3 = Build.MODEL;
        str3.getClass();
        lVarJ0.d("model", str3);
        lVarJ0.d("app_version_name", (String) com.moengage.core.internal.global.a.a(context).b);
        String str4 = 0;
        str4 = 0;
        str4 = 0;
        str4 = 0;
        str4 = 0;
        str4 = 0;
        str4 = 0;
        try {
            if (com.moengage.core.internal.utils.d.o(context, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                if (networkCapabilities.hasTransport(1)) {
                    str4 = "wifi";
                } else if (networkCapabilities.hasTransport(0)) {
                    if (com.moengage.core.internal.utils.d.o(context, "android.permission.READ_PHONE_STATE") && context.getPackageManager().hasSystemFeature("android.hardware.telephony") && (telephonyManager = (TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)) != null) {
                        int networkType = telephonyManager.getNetworkType();
                        if (networkType != 20) {
                            switch (networkType) {
                                case 1:
                                case 2:
                                case 4:
                                case 7:
                                case 11:
                                    str4 = "2G";
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                case 12:
                                case 14:
                                case 15:
                                    str4 = "3G";
                                    break;
                                case 13:
                                    str4 = "4G";
                                    break;
                                default:
                                    str4 = "Cellular";
                                    break;
                            }
                        } else {
                            str4 = "5G";
                        }
                    }
                } else if (networkCapabilities.hasTransport(3)) {
                    str4 = CarrierType.ETHERNET;
                } else if (networkCapabilities.hasTransport(2)) {
                    str4 = CarrierType.BLUETOOTH;
                } else if (networkCapabilities.hasTransport(8)) {
                    str4 = "usb";
                } else {
                    str4 = networkCapabilities.hasTransport(4) ? "vpn" : "CouldNotDetermine";
                }
            }
        } catch (Throwable th) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, th, str4, new com.moengage.core.internal.storage.c(17), 4);
        }
        if (str4 != 0 && !StringsKt.T(str4)) {
            lVarJ0.d("networkType", str4);
        }
        com.facebook.appevents.internal.e.n();
        lVarJ0.d("manufacturer", Build.MANUFACTURER);
        lVarJ0.d("device_unique_id", c1Var.O());
        lVarJ0.d("moe_push_opted", String.valueOf(com.moengage.core.internal.utils.d.r(context)));
        return lVarJ0;
    }
}
