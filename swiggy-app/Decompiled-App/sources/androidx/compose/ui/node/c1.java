package androidx.compose.ui.node;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.messaging.FirebaseMessaging;
import com.moengage.core.internal.model.DataTypes;
import com.moengage.core.model.IntegrationPartner;
import com.moengage.core.model.data.UserAttributeLevel;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.print.PrintDocumentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements com.moengage.core.internal.repository.local.a, com.moengage.core.internal.repository.local.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7778a = 1;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f7782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f7783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f7784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f7785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f7786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f7787k;

    public c1(Context context, com.moengage.core.internal.model.database.a aVar, com.moengage.core.internal.model.t tVar) {
        androidx.work.impl.model.o oVar = new androidx.work.impl.model.o(context, aVar, tVar);
        tVar.getClass();
        androidx.work.impl.model.j jVar = new androidx.work.impl.model.j();
        jVar.f12629a = aVar;
        jVar.b = tVar;
        jVar.f12630c = aVar.b;
        jVar.f12631d = new com.moengage.core.internal.repository.local.j(context, tVar, 0);
        this.b = oVar;
        this.f7779c = jVar;
        this.f7780d = context;
        this.f7781e = aVar;
        this.f7782f = tVar;
        this.f7783g = "Core_LocalRepositoryImpl";
        this.f7784h = new Object();
        this.f7785i = new com.moengage.core.internal.repository.local.j(context, tVar, 0);
        this.f7786j = aVar.b;
        this.f7787k = new Object();
    }

    public static androidx.compose.ui.p F(androidx.compose.ui.p pVar) {
        boolean z = pVar.n;
        if (z) {
            androidx.collection.h0 h0Var = h1.f7815a;
            if (!z) {
                androidx.compose.ui.internal.a.c("autoInvalidateRemovedNode called on unattached node");
            }
            h1.a(pVar, -1, 2);
            pVar.X0();
            pVar.R0();
        }
        androidx.compose.ui.p pVar2 = pVar.f7915f;
        androidx.compose.ui.p pVar3 = pVar.f7914e;
        if (pVar2 != null) {
            pVar2.f7914e = pVar3;
            pVar.f7915f = null;
        }
        if (pVar3 != null) {
            pVar3.f7915f = pVar2;
            pVar.f7914e = null;
        }
        pVar3.getClass();
        return pVar3;
    }

    public static void a0(AppCompatActivity appCompatActivity, in.swiggy.android.fragments.p004dynamicwidget.i iVar, boolean z) {
        appCompatActivity.getClass();
        if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
            DynamicWidgetFragment.L2.getClass();
            DynamicWidgetFragment dynamicWidgetFragmentZ = in.swiggy.android.commonapp.navigator.d.z(iVar);
            if (!z) {
                in.swiggy.android.dodineoutwidgets.di.a.M(dynamicWidgetFragmentZ, appCompatActivity.getSupportFragmentManager(), "DynamicWidgetFragment", false);
                return;
            }
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.O(dynamicWidgetFragmentZ, supportFragmentManager, "DynamicWidgetFragment");
        }
    }

    public static void j0(androidx.compose.ui.o oVar, androidx.compose.ui.o oVar2, androidx.compose.ui.p pVar) {
        if ((oVar instanceof y0) && (oVar2 instanceof y0)) {
            pVar.getClass();
            ((y0) oVar2).q(pVar);
            if (pVar.n) {
                h1.c(pVar);
                return;
            } else {
                pVar.f7919j = true;
                return;
            }
        }
        if (!(pVar instanceof c)) {
            androidx.compose.ui.internal.a.c("Unknown Modifier.Node type");
            return;
        }
        c cVar = (c) pVar;
        boolean z = cVar.n;
        if (z) {
            if (!z) {
                androidx.compose.ui.internal.a.c("unInitializeModifier called on unattached node");
            }
            if ((cVar.f7912c & 8) != 0) {
                ((androidx.compose.ui.platform.u) k.k(cVar)).B();
            }
        }
        cVar.o = oVar2;
        cVar.f7912c = h1.d(oVar2);
        if (cVar.n) {
            cVar.a1(false);
        }
        if (pVar.n) {
            h1.c(pVar);
        } else {
            pVar.f7919j = true;
        }
    }

    public static final void l(c1 c1Var, androidx.compose.ui.p pVar, g1 g1Var) {
        for (androidx.compose.ui.p pVar2 = pVar.f7914e; pVar2 != null; pVar2 = pVar2.f7914e) {
            if (pVar2 == ((b1) c1Var.f7779c)) {
                f0 f0VarV = ((f0) c1Var.b).v();
                g1Var.t = f0VarV != null ? (t) f0VarV.G.f7780d : null;
                c1Var.f7781e = g1Var;
                return;
            } else {
                if ((pVar2.f7912c & 2) != 0) {
                    return;
                }
                pVar2.Z0(g1Var);
            }
        }
    }

    public static androidx.compose.ui.p y(androidx.compose.ui.o oVar, androidx.compose.ui.p pVar) {
        androidx.compose.ui.p pVarA;
        if (oVar instanceof y0) {
            pVarA = ((y0) oVar).a();
            pVarA.f7912c = h1.f(pVarA);
        } else {
            c cVar = new c();
            cVar.f7912c = h1.d(oVar);
            cVar.o = oVar;
            cVar.p = new HashSet();
            pVarA = cVar;
        }
        if (pVarA.n) {
            androidx.compose.ui.internal.a.c("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        pVarA.f7918i = true;
        androidx.compose.ui.p pVar2 = pVar.f7915f;
        if (pVar2 != null) {
            pVar2.f7914e = pVarA;
            pVarA.f7915f = pVar2;
        }
        pVar.f7915f = pVarA;
        pVarA.f7914e = pVar;
        return pVarA;
    }

    public void A() {
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
        gVar.getClass();
        gVar.f24592a.i("BATCH_DATA");
    }

    public int B(com.moengage.core.internal.model.database.entity.d dVar) {
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f7782f).a(), 0, null, null, new com.moengage.core.internal.repository.local.h(this, dVar, 1), 7);
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
        String[] strArr = {String.valueOf(dVar.f24322a)};
        gVar.getClass();
        androidx.appcompat.app.v vVar = gVar.f24592a;
        vVar.getClass();
        try {
            SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
            return writableDatabase == null ? writableDatabase.delete("DATAPOINTS", "_id = ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, "DATAPOINTS", "_id = ?", strArr);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
            return -1;
        }
    }

    public void C() {
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
        gVar.getClass();
        gVar.f24592a.i("DATAPOINTS");
    }

    public void D() {
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
        String[] strArr = {"APP_UUID"};
        gVar.getClass();
        androidx.appcompat.app.v vVar = gVar.f24592a;
        vVar.getClass();
        try {
            SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
            if (writableDatabase == null) {
                writableDatabase.delete("USERATTRIBUTES", "attribute_name != ?", strArr);
            } else {
                SQLiteInstrumentation.delete(writableDatabase, "USERATTRIBUTES", "attribute_name != ?", strArr);
            }
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
        }
    }

    public void E() {
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
        gVar.getClass();
        gVar.f24592a.i("ATTRIBUTE_CACHE");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d A[DONT_GENERATE] */
    public com.moengage.core.internal.model.database.entity.a G(String str, UserAttributeLevel userAttributeLevel) {
        Throwable th;
        Throwable th2;
        Cursor cursorB;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        str.getClass();
        userAttributeLevel.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.g(this, str, 0), 7);
            try {
                com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
                cursorB = gVar.b("ATTRIBUTE_CACHE", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.a.f24581a, new androidx.work.impl.model.e(12, "name = ? AND attribute_level = ?", new String[]{str, userAttributeLevel.name()}), null, 0, 60));
                if (cursorB != null) {
                    try {
                        if (cursorB.moveToFirst()) {
                            com.moengage.core.internal.model.database.entity.a aVarB = ((com.moengage.core.internal.repository.local.j) this.f7785i).b(cursorB);
                            cursorB.close();
                            return aVarB;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.local.f(this, 4), 4);
                        } finally {
                            if (cursorB != null) {
                                cursorB.close();
                            }
                        }
                    }
                }
                if (cursorB != null) {
                    cursorB.close();
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                cursorB = null;
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.local.f(this, 4), 4);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        return null;
    }

    public com.google.android.gms.common.api.internal.e0 H() {
        return com.google.android.play.core.appupdate.b.Y((Context) this.f7780d, (com.moengage.core.internal.model.t) this.f7782f);
    }

    public String I() {
        synchronized (this.f7787k) {
            String string = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("APP_UUID", null);
            androidx.compose.foundation.text.input.internal.n nVarL = L("APP_UUID");
            String str = nVarL != null ? (String) nVarL.f4810c : null;
            if (string == null && str == null) {
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f7782f).a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 11), 7);
                String string2 = UUID.randomUUID().toString();
                string2.getClass();
                v(new androidx.compose.foundation.text.input.internal.n("APP_UUID", string2));
                ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.putString("APP_UUID", string2);
                return string2;
            }
            if (str != null && !StringsKt.T(str)) {
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f7782f).a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 19), 7);
                ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.putString("APP_UUID", str);
                return str;
            }
            if (string != null && !StringsKt.T(string)) {
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f7782f).a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 25), 7);
                return string;
            }
            com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f7782f).a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 26), 7);
            String string3 = UUID.randomUUID().toString();
            string3.getClass();
            v(new androidx.compose.foundation.text.input.internal.n("APP_UUID", string3));
            ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.putString("APP_UUID", string3);
            return string3;
        }
    }

    public List J() {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        Cursor cursor = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 14), 7);
            Cursor cursorB = ((com.moengage.core.internal.storage.database.g) this.f7786j).b("DATAPOINTS", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.b.b, null, "gtime ASC", 100, 12));
            if (cursorB != null && cursorB.getCount() != 0) {
                ArrayList arrayList = new ArrayList();
                while (cursorB.moveToNext()) {
                    arrayList.add(((com.moengage.core.internal.repository.local.j) this.f7785i).k(cursorB));
                }
                cursorB.close();
                return arrayList;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 15), 7);
            if (cursorB != null) {
                cursorB.close();
            }
            EmptyList emptyList = EmptyList.f87280a;
            if (cursorB != null) {
                cursorB.close();
            }
            return emptyList;
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.f(this, 16), 4);
                return EmptyList.f87280a;
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        }
    }

    public com.moengage.core.internal.model.logging.c K() {
        String string = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("core_debugger_log_config", null);
        if (string != null) {
            return (com.moengage.core.internal.model.logging.c) kotlinx.serialization.json.b.f88604d.b(string, com.moengage.core.internal.model.logging.c.Companion.serializer());
        }
        com.moengage.core.internal.model.logging.c.Companion.getClass();
        return new com.moengage.core.internal.model.logging.c(-1L, 3, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[DONT_GENERATE] */
    public androidx.compose.foundation.text.input.internal.n L(String str) {
        Throwable th;
        Cursor cursorB;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        str.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.g(this, str, 1), 7);
            try {
                cursorB = ((com.moengage.core.internal.storage.database.g) this.f7786j).b("USERATTRIBUTES", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.a.f24582c, new androidx.work.impl.model.e(12, "attribute_name=?", new String[]{str}), null, 0, 60));
                if (cursorB != null) {
                    try {
                        if (cursorB.moveToFirst()) {
                            androidx.compose.foundation.text.input.internal.n nVarM = ((com.moengage.core.internal.repository.local.j) this.f7785i).m(cursorB);
                            cursorB.close();
                            return nVarM;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.f(this, 9), 4);
                        } finally {
                            if (cursorB != null) {
                                cursorB.close();
                            }
                        }
                    }
                }
                if (cursorB != null) {
                    cursorB.close();
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                cursorB = null;
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.f(this, 9), 4);
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return null;
    }

    public com.moengage.core.internal.model.e M() {
        com.moengage.core.internal.model.database.a aVar = (com.moengage.core.internal.model.database.a) this.f7781e;
        String string = aVar.f24296a.getString("device_identifier_tracking_preference", null);
        return new com.moengage.core.internal.model.e((string == null || string.length() == 0) ? false : in.swiggy.android.widget.list.label.di.a.l(new JSONObject(string)), aVar.f24296a.getBoolean("is_gaid_tracking_enabled", false));
    }

    public com.moengage.core.internal.model.f N() {
        return new com.moengage.core.internal.model.f(((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getBoolean("data_tracking_opt_out", false));
    }

    public String O() {
        String string;
        String string2 = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("core_device_unique_id", null);
        if (string2 != null) {
            return string2;
        }
        synchronized (this) {
            string = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("core_device_unique_id", null);
            if (string == null) {
                string = UUID.randomUUID().toString();
                com.moengage.core.internal.storage.preference.c cVar = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a;
                string.getClass();
                cVar.putString("core_device_unique_id", string);
            }
        }
        return string;
    }

    public String P() {
        String string = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("PREF_KEY_MOE_GAID", "");
        return string == null ? "" : string;
    }

    public String Q(IntegrationPartner integrationPartner) {
        com.moengage.core.internal.model.database.a aVar = (com.moengage.core.internal.model.database.a) this.f7781e;
        int i2 = com.moengage.core.internal.repository.local.i.f24522a[integrationPartner.ordinal()];
        if (i2 == 1) {
            return aVar.f24296a.getString("segment_anonymous_id", null);
        }
        if (i2 == 2) {
            return aVar.f24296a.getString("core_partner_integration_unique_id", null);
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public String R() {
        String string = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("push_service", FirebaseMessaging.INSTANCE_ID_SCOPE);
        return string == null ? FirebaseMessaging.INSTANCE_ID_SCOPE : string;
    }

    public androidx.work.impl.model.c S() {
        androidx.work.impl.model.c cVar;
        synchronized (this.f7784h) {
            try {
                String string = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("registration_id", "");
                if (string == null) {
                    string = "";
                }
                String string2 = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("mi_push_token", "");
                if (string2 == null) {
                    string2 = "";
                }
                cVar = new androidx.work.impl.model.c(string, string2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public String T() {
        String str;
        com.moengage.core.internal.model.database.entity.a aVarG = G("USER_ATTRIBUTE_UNIQUE_ID", UserAttributeLevel.PROJECT);
        return (aVarG == null || (str = aVarG.b) == null) ? ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("user_attribute_unique_id", null) : str;
    }

    public Map U() {
        String string = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getString("core_user_identifiers", null);
        if (string == null || StringsKt.T(string)) {
            return null;
        }
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        aVar.getClass();
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return (Map) aVar.b(string, new kotlinx.serialization.internal.r0(z1Var, z1Var));
    }

    public String V() {
        try {
            return T();
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f7782f).a(), 1, th, null, new com.moengage.core.internal.repository.local.f(this, 29), 4);
            return null;
        }
    }

    public long W() {
        return ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getLong("verfication_registration_time");
    }

    public boolean X(int i2) {
        return (((androidx.compose.ui.p) this.f7783g).f7913d & i2) != 0;
    }

    public boolean Y(String str, UserAttributeLevel userAttributeLevel) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        Cursor cursorB = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(19, this, str), 7);
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
            String[] strArr = com.moengage.core.internal.storage.database.contract.a.f24581a;
            String[] strArr2 = {str, userAttributeLevel.name()};
            cursorB = gVar.b("ATTRIBUTE_CACHE", new com.google.android.gms.cloudmessaging.l(strArr, new androidx.work.impl.model.e(12, "name = ? AND attribute_level = ?", strArr2), null, 0, 60));
            if (cursorB != null && cursorB.moveToFirst()) {
                cursorB.close();
                return true;
            }
            if (cursorB == null) {
                return false;
            }
            return false;
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.e(this, 2), 4);
                if (cursorB == null) {
                    return false;
                }
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
    }

    public boolean Z() {
        return ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.getBoolean("enable_logs", false);
    }

    @Override // com.moengage.core.internal.repository.local.c
    public List a() {
        return ((com.moengage.core.internal.repository.local.c) this.f7779c).a();
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean b(String str) {
        str.getClass();
        return ((com.moengage.core.internal.repository.local.a) this.b).b(str);
    }

    public void b0(Activity activity, Bundle bundle) {
        activity.getClass();
        if (!in.swiggy.android.orderdetails.utils.b.G((IFeatureFlags) ((dagger.a) this.f7780d).get())) {
            int i2 = PrintDocumentActivity.E;
            in.swiggy.android.widget.rxcards.viewmodels.rig.h.A(activity, bundle);
            return;
        }
        ArrayList arrayList = null;
        ArrayList parcelableArrayList = bundle != null ? bundle.getParcelableArrayList("shared_file_uris_for_print") : null;
        String string = bundle != null ? bundle.getString("screenName") : null;
        String string2 = bundle != null ? bundle.getString("storeId") : null;
        if (parcelableArrayList != null) {
            arrayList = new ArrayList(kotlin.collections.b0.q(parcelableArrayList, 10));
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                String string3 = ((Uri) it.next()).toString();
                string3.getClass();
                arrayList.add(string3);
            }
        }
        InstamartPrintUploadRoute instamartPrintUploadRoute = new InstamartPrintUploadRoute(112, string, string2, arrayList, !(parcelableArrayList == null || parcelableArrayList.isEmpty()));
        Intent intent = new Intent(activity, (Class<?>) InstamartPrintComposeHostActivity.class);
        kc.r(intent, instamartPrintUploadRoute);
        activity.startActivity(intent);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean c(com.moengage.core.internal.model.database.entity.h hVar) {
        return ((com.moengage.core.internal.repository.local.a) this.b).c(hVar);
    }

    public void c0() {
        for (androidx.compose.ui.p pVar = (androidx.compose.ui.p) this.f7783g; pVar != null; pVar = pVar.f7915f) {
            pVar.W0();
            if (pVar.f7918i) {
                androidx.collection.h0 h0Var = h1.f7815a;
                if (!pVar.n) {
                    androidx.compose.ui.internal.a.c("autoInvalidateInsertedNode called on unattached node");
                }
                h1.a(pVar, -1, 1);
            }
            if (pVar.f7919j) {
                h1.c(pVar);
            }
            pVar.f7918i = false;
            pVar.f7919j = false;
        }
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean d() {
        return ((com.moengage.core.internal.repository.local.a) this.b).d();
    }

    public void d0(com.moengage.core.internal.model.logging.c cVar) {
        com.moengage.core.internal.storage.preference.c cVar2 = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a;
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        aVar.getClass();
        cVar2.putString("core_debugger_log_config", aVar.d(com.moengage.core.internal.model.logging.c.Companion.serializer(), cVar));
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean e(String str) {
        str.getClass();
        return ((com.moengage.core.internal.repository.local.a) this.b).e(str);
    }

    public void e0(com.moengage.core.internal.model.database.entity.a aVar) {
        ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a.putString("user_attribute_unique_id", aVar.b);
        s(aVar);
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int f() {
        return ((com.moengage.core.internal.repository.local.c) this.f7779c).f();
    }

    public void f0(String str) {
        e0(new com.moengage.core.internal.model.database.entity.a("USER_ATTRIBUTE_UNIQUE_ID", str, System.currentTimeMillis(), DataTypes.STRING.toString(), UserAttributeLevel.PROJECT));
    }

    @Override // com.moengage.core.internal.repository.local.c
    public Map g() {
        return ((com.moengage.core.internal.repository.local.c) this.f7779c).g();
    }

    public void g0(Map map) {
        com.moengage.core.internal.storage.preference.c cVar = ((com.moengage.core.internal.model.database.a) this.f7781e).f24296a;
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        aVar.getClass();
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        cVar.putString("core_user_identifiers", aVar.d(new kotlinx.serialization.internal.r0(z1Var, z1Var), map));
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int h(long j2) {
        return ((com.moengage.core.internal.repository.local.c) this.f7779c).h(j2);
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0142 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0128  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0191  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:78:0x01a0
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void h0(int r32, androidx.compose.runtime.collection.c r33, androidx.compose.runtime.collection.c r34, androidx.compose.ui.p r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.c1.h0(int, androidx.compose.runtime.collection.c, androidx.compose.runtime.collection.c, androidx.compose.ui.p, boolean):void");
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean i() {
        return ((com.moengage.core.internal.repository.local.a) this.b).i();
    }

    public void i0() {
        z zVar;
        n1 n1Var;
        f0 f0Var = (f0) this.b;
        g1 g1Var = (t) this.f7780d;
        for (androidx.compose.ui.p pVar = ((y1) this.f7782f).f7914e; pVar != null; pVar = pVar.f7914e) {
            w wVarD = k.d(pVar);
            if (wVarD != null) {
                g1 g1Var2 = pVar.f7917h;
                if (g1Var2 != null) {
                    zVar = (z) g1Var2;
                    w wVar = zVar.X;
                    zVar.K1(wVarD);
                    if (wVar != pVar && (n1Var = zVar.O) != null) {
                        ((androidx.compose.ui.platform.o1) n1Var).c();
                    }
                } else {
                    zVar = new z(f0Var, wVarD);
                    pVar.Z0(zVar);
                }
                g1Var.t = zVar;
                zVar.s = g1Var;
                g1Var = zVar;
            } else {
                pVar.Z0(g1Var);
            }
        }
        f0 f0VarV = f0Var.v();
        g1Var.t = f0VarV != null ? (t) f0VarV.G.f7780d : null;
        this.f7781e = g1Var;
    }

    @Override // com.moengage.core.internal.repository.local.a
    public int j(ArrayList arrayList) {
        return ((com.moengage.core.internal.repository.local.a) this.b).j(arrayList);
    }

    @Override // com.moengage.core.internal.repository.local.c
    public void k(int i2) {
        ((com.moengage.core.internal.repository.local.c) this.f7779c).k(i2);
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int m() {
        return ((com.moengage.core.internal.repository.local.c) this.f7779c).m();
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean n(com.moengage.core.internal.model.database.entity.c cVar) {
        return ((com.moengage.core.internal.repository.local.a) this.b).n(cVar);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean o(long j2) {
        return ((com.moengage.core.internal.repository.local.a) this.b).o(j2);
    }

    @Override // com.moengage.core.internal.repository.local.a
    public List p() {
        return ((com.moengage.core.internal.repository.local.a) this.b).p();
    }

    public long q(com.moengage.core.internal.model.database.entity.d dVar) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.h(this, dVar, 0), 7);
            return ((com.moengage.core.internal.storage.database.g) this.f7786j).a("DATAPOINTS", ((com.moengage.core.internal.repository.local.j) this.f7785i).f(dVar));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.f(this, 18), 4);
            return -1L;
        }
    }

    public void r(String str, String str2) {
        HashMap map = (HashMap) this.f7783g;
        if (map != null) {
            map.put(str, str2);
        } else {
            defpackage.e.f("Property \"autoMetadata\" has not been set");
        }
    }

    public void s(com.moengage.core.internal.model.database.entity.a aVar) {
        String str = aVar.f24298a;
        com.moengage.core.internal.repository.local.j jVar = (com.moengage.core.internal.repository.local.j) this.f7785i;
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(21, this, aVar), 7);
            UserAttributeLevel userAttributeLevel = aVar.f24301e;
            if (!Y(str, userAttributeLevel)) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.e(this, 9), 7);
                gVar.a("ATTRIBUTE_CACHE", jVar.c(aVar));
                return;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.e(this, 8), 7);
            ContentValues contentValuesC = jVar.c(aVar);
            String[] strArr = {str, userAttributeLevel.name()};
            gVar.getClass();
            androidx.appcompat.app.v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                if (writableDatabase == null) {
                    writableDatabase.update("ATTRIBUTE_CACHE", contentValuesC, "name = ? AND attribute_level = ?", strArr);
                } else {
                    SQLiteInstrumentation.update(writableDatabase, "ATTRIBUTE_CACHE", contentValuesC, "name = ? AND attribute_level = ?", strArr);
                }
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, 14), 4);
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.local.e(this, 10), 4);
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public boolean t() {
        return ((com.moengage.core.internal.repository.local.c) this.f7779c).t();
    }

    public String toString() {
        switch (this.f7778a) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                androidx.compose.ui.p pVar = (androidx.compose.ui.p) this.f7783g;
                y1 y1Var = (y1) this.f7782f;
                if (pVar == y1Var) {
                    sb.append("]");
                } else {
                    while (pVar != null && pVar != y1Var) {
                        sb.append(String.valueOf(pVar));
                        if (pVar.f7915f == y1Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            pVar = pVar.f7915f;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public void u(Map map) {
        map.getClass();
        ((com.moengage.core.internal.repository.local.c) this.f7779c).u(map);
    }

    public void v(androidx.compose.foundation.text.input.internal.n nVar) {
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.compose.animation.core.d(11, this, nVar), 7);
            ContentValues contentValuesG = ((com.moengage.core.internal.repository.local.j) this.f7785i).g(nVar);
            String str = (String) nVar.b;
            if (L(str) == null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 12), 7);
                gVar.a("USERATTRIBUTES", contentValuesG);
                return;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.f(this, 10), 7);
            String[] strArr = {str};
            gVar.getClass();
            androidx.appcompat.app.v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                if (writableDatabase == null) {
                    writableDatabase.update("USERATTRIBUTES", contentValuesG, "attribute_name =? ", strArr);
                } else {
                    SQLiteInstrumentation.update(writableDatabase, "USERATTRIBUTES", contentValuesG, "attribute_name =? ", strArr);
                }
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, 14), 4);
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.local.f(this, 13), 4);
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int w(ArrayList arrayList) {
        return ((com.moengage.core.internal.repository.local.c) this.f7779c).w(arrayList);
    }

    public com.google.android.datatransport.runtime.i x() {
        String strConcat = ((String) this.b) == null ? " transportName" : "";
        if (((com.google.android.datatransport.runtime.l) this.f7780d) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.f7781e) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.f7782f) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.f7783g) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new com.google.android.datatransport.runtime.i((String) this.b, (Integer) this.f7779c, (com.google.android.datatransport.runtime.l) this.f7780d, ((Long) this.f7781e).longValue(), ((Long) this.f7782f).longValue(), (HashMap) this.f7783g, (Integer) this.f7784h, (String) this.f7785i, (byte[]) this.f7786j, (byte[]) this.f7787k);
        }
        defpackage.e.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public int z(long j2) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f7782f;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.compose.ui.text.platform.e(this, j2, 1), 7);
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f7786j;
            String[] strArr = {String.valueOf(j2)};
            gVar.getClass();
            androidx.appcompat.app.v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                return writableDatabase == null ? writableDatabase.delete("BATCH_DATA", "_id = ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, "BATCH_DATA", "_id = ?", strArr);
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
                return -1;
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.local.f(this, 0), 4);
            return -1;
        }
    }

    public c1(f0 f0Var) {
        this.b = f0Var;
        b1 b1Var = new b1();
        b1Var.f7913d = -1;
        this.f7779c = b1Var;
        t tVar = new t(f0Var);
        this.f7780d = tVar;
        this.f7781e = tVar;
        y1 y1Var = tVar.X;
        this.f7782f = y1Var;
        this.f7783g = y1Var;
        this.f7786j = new androidx.compose.runtime.collection.c(new androidx.compose.ui.q[16]);
    }

    public c1(dagger.a aVar, Optional optional, dagger.a aVar2) {
        aVar.getClass();
        optional.getClass();
        aVar2.getClass();
        this.b = aVar;
        this.f7779c = optional;
        this.f7780d = aVar2;
    }

    public /* synthetic */ c1() {
    }
}
