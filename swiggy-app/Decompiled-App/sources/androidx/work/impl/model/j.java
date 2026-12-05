package androidx.work.impl.model;

import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Typeface;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.work.impl.WorkDatabase_Impl;
import com.bumptech.glide.load.engine.c0;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.dagger.w1;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes.dex */
public class j implements com.moengage.core.internal.repository.local.c, in.swiggy.android.mvvm.services.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12629a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f12631d;

    public j(in.swiggy.android.mvvm.services.m mVar) {
        this.f12629a = mVar;
        try {
            SwiggyApplication swiggyApplication = (SwiggyApplication) ((in.swiggy.android.interfaces.d) mVar.getContext().getApplicationContext());
            swiggyApplication.getClass();
            ((w1) swiggyApplication.u()).X(this);
            C(mVar.a0(), (in.swiggy.android.analytics.newrelic.b) this.b, (in.swiggy.android.commons.utils.a) this.f12631d);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.h("UIComponentService", e2.getMessage());
        }
    }

    public static j z(Typeface typeface, MappedByteBuffer mappedByteBuffer) throws IOException {
        j jVar;
        long j2;
        int i2;
        int i3;
        int i4;
        int i5;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i6 = byteBufferDuplicate.getShort() & 65535;
        if (i6 > 100) {
            kotlinx.io.a.B("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                jVar = null;
                j2 = -1;
                break;
            }
            int i8 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            jVar = null;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i8) {
                break;
            }
            i7++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i9 = 0; i9 < j3; i9++) {
                int i10 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i10 || 1701669481 == i10) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    androidx.text.emoji.flatbuffer.b bVar = new androidx.text.emoji.flatbuffer.b();
                    bVar.f12075a = byteBufferDuplicate.position() + androidx.compose.ui.unit.a.b(byteBufferDuplicate, ByteOrder.LITTLE_ENDIAN);
                    bVar.b = byteBufferDuplicate;
                    j jVar2 = new j();
                    jVar2.f12631d = typeface;
                    jVar2.f12629a = bVar;
                    jVar2.f12630c = new androidx.emoji.text.k(1024);
                    int iA = bVar.a(6);
                    if (iA != 0) {
                        int i11 = iA + bVar.f12075a;
                        i2 = bVar.b.getInt(bVar.b.getInt(i11) + i11);
                    } else {
                        i2 = 0;
                    }
                    jVar2.b = new char[i2 * 2];
                    int iA2 = bVar.a(6);
                    if (iA2 != 0) {
                        int i12 = iA2 + bVar.f12075a;
                        i3 = bVar.b.getInt(bVar.b.getInt(i12) + i12);
                    } else {
                        i3 = 0;
                    }
                    for (int i13 = 0; i13 < i3; i13++) {
                        androidx.emoji.text.e eVar = new androidx.emoji.text.e(jVar2, i13);
                        androidx.text.emoji.flatbuffer.a aVarB = eVar.b();
                        int iA3 = aVarB.a(4);
                        Character.toChars(iA3 != 0 ? aVarB.b.getInt(iA3 + aVarB.f12075a) : 0, (char[]) jVar2.b, i13 * 2);
                        androidx.text.emoji.flatbuffer.a aVarB2 = eVar.b();
                        int iA4 = aVarB2.a(16);
                        if (iA4 != 0) {
                            int i14 = iA4 + aVarB2.f12075a;
                            i4 = aVarB2.b.getInt(aVarB2.b.getInt(i14) + i14);
                        } else {
                            i4 = 0;
                        }
                        in.swiggy.android.feature.logout.a.j(i4 > 0, "invalid metadata codepoint length");
                        androidx.emoji.text.k kVar = (androidx.emoji.text.k) jVar2.f12630c;
                        androidx.text.emoji.flatbuffer.a aVarB3 = eVar.b();
                        int iA5 = aVarB3.a(16);
                        if (iA5 != 0) {
                            int i15 = iA5 + aVarB3.f12075a;
                            i5 = aVarB3.b.getInt(aVarB3.b.getInt(i15) + i15);
                        } else {
                            i5 = 0;
                        }
                        kVar.a(eVar, 0, i5 - 1);
                    }
                    return jVar2;
                }
            }
        }
        kotlinx.io.a.B("Cannot read metadata.");
        return jVar;
    }

    public h A(k kVar) {
        kVar.getClass();
        String str = kVar.f12632a;
        int i2 = kVar.b;
        androidx.room.x xVarA = androidx.room.x.a(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        xVarA.n0(1, str);
        xVarA.b(2, i2);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f12629a;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            return cursorG.moveToFirst() ? new h(cursorG.getString(com.facebook.appevents.cloudbridge.c.t(cursorG, "work_spec_id")), cursorG.getInt(com.facebook.appevents.cloudbridge.c.t(cursorG, "generation")), cursorG.getInt(com.facebook.appevents.cloudbridge.c.t(cursorG, "system_id"))) : null;
        } finally {
            cursorG.close();
            xVarA.k();
        }
    }

    public void B() {
        ((in.swiggy.android.mvvm.services.m) this.f12629a).I0();
    }

    public void C(AppCompatActivity appCompatActivity, final in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commons.utils.a aVar) {
        bVar.getClass();
        aVar.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        dVar.f41467a.getClass();
        if (ActivityManager.isUserAMonkey()) {
            com.bumptech.glide.f.O(new Function0() { // from class: in.swiggy.android.utils.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    HashMap map = new HashMap();
                    map.put("is_monkey_user", Boolean.TRUE);
                    bVar.a("monkey_user_detected", map);
                    in.swiggy.android.commons.utils.w.i("MonkeyUserHandler", "monkey_user_detected", new Throwable("monkey_user_detected"));
                    return Unit.f87273a;
                }
            });
            if (appCompatActivity != null) {
                SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(appCompatActivity.getApplicationContext());
                sharedPreferencesF.getClass();
                String string = sharedPreferencesF.getString("android_monkey_user_detection_toggle", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                if (string == null) {
                    string = "";
                }
                if (com.facebook.appevents.j.O(string, false)) {
                    try {
                        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        if (supportFragmentManager != null) {
                            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MonkeyUserHandler");
                            CustomDialog customDialog = fragmentFindFragmentByTag instanceof CustomDialog ? (CustomDialog) fragmentFindFragmentByTag : null;
                            if (customDialog != null) {
                                q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
                                q1VarBeginTransaction.getClass();
                                q1VarBeginTransaction.i(customDialog);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                                supportFragmentManager.executePendingTransactions();
                            }
                            CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(1, appCompatActivity.getString(in.swiggy.android.base.f.monkey_user_text), appCompatActivity.getString(in.swiggy.android.base.f.monkey_user_subtext), null, null, null, dVar.a(), BusinessLine.Food);
                            customDialogU.setCancelable(false);
                            q1 q1VarBeginTransaction2 = supportFragmentManager.beginTransaction();
                            q1VarBeginTransaction2.getClass();
                            q1VarBeginTransaction2.g(0, customDialogU, "MonkeyUserHandler", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                            supportFragmentManager.executePendingTransactions();
                        }
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("MonkeyUserHandler", e2);
                    }
                }
            }
        }
    }

    public void D(h hVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f12629a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((b) this.b).s(hVar);
            workDatabase_Impl.v();
        } finally {
            workDatabase_Impl.r();
        }
    }

    public void E(Context context, com.moengage.core.internal.repository.c cVar, int i2) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12629a;
        if (((com.moengage.core.internal.model.database.a) cVar.b.f7781e).f24296a.getBoolean("pref_installed", false)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(this, 8), 7);
            return;
        }
        com.moengage.core.model.f fVarB = com.moengage.core.internal.global.a.b(context);
        androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
        aVar.a(Integer.valueOf(i2), "VERSION");
        aVar.a(Integer.valueOf(com.moengage.core.internal.utils.d.l()), "sdk_ver");
        aVar.a(Long.valueOf(System.currentTimeMillis()), "INSTALLED_TIME");
        aVar.a(fVarB.f24613a, "os");
        aVar.a(fVarB.b, "moe_os_type");
        String str = tVar.f24462a.f24344a;
        str.getClass();
        com.moengage.core.internal.model.t tVarB = com.moengage.core.internal.q.b(str);
        if (tVarB != null) {
            tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, context, "INSTALL", aVar, 2)));
        }
        ((com.moengage.core.internal.model.database.a) cVar.b.f7781e).f24296a.putBoolean("pref_installed", true);
    }

    public void F(Context context, com.moengage.core.internal.repository.c cVar, int i2) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12629a;
        int i3 = ((com.moengage.core.internal.model.database.a) cVar.b.f7781e).f24296a.getInt("appVersion", 0);
        if (i2 == i3) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new com.moengage.core.internal.p(this, 15), 6);
            return;
        }
        androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
        aVar.a(Integer.valueOf(i3), "VERSION_FROM");
        aVar.a(Integer.valueOf(i2), "VERSION_TO");
        aVar.a(new Date(), "UPDATED_ON");
        String str = tVar.f24462a.f24344a;
        context.getClass();
        str.getClass();
        com.moengage.core.internal.model.t tVarB = com.moengage.core.internal.q.b(str);
        if (tVarB == null) {
            return;
        }
        tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, context, "UPDATE", aVar, 2)));
    }

    @Override // com.moengage.core.internal.repository.local.c
    public List a() {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        int i2 = 4;
        Cursor cursor = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, i2), 7);
            Cursor cursorB = ((com.moengage.core.internal.storage.database.g) this.f12630c).b("CUSTOM_DEVICE_ATTRIBUTES", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.a.b, new e(12, "sync_status= ? ", new String[]{"0"}), "tracked_time ASC", 100, 12));
            if (cursorB != null && cursorB.getCount() != 0) {
                ListBuilder listBuilderB = kotlin.collections.z.b();
                while (cursorB.moveToNext()) {
                    listBuilderB.add(((com.moengage.core.internal.repository.local.j) this.f12631d).l(cursorB));
                }
                ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                cursorB.close();
                return listBuilderA;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 5), 7);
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
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.d(this, i2), 4);
                return EmptyList.f87280a;
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int f() {
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 12), 7);
        return ((com.moengage.core.internal.storage.database.g) this.f12630c).f24592a.i("CUSTOM_DEVICE_ATTRIBUTES");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x003a A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #0 {all -> 0x003f, blocks: (B:3:0x0015, B:5:0x0026, B:7:0x003a), top: B:16:0x0015 }] */
    @Override // com.moengage.core.internal.repository.local.c
    public Map g() {
        Object failure;
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 7), 7);
        try {
            kotlin.k kVar = Result.b;
            String string = ((com.moengage.core.internal.model.database.a) this.f12629a).f24296a.getString("core_feature_usage", null);
            if (string != null) {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                aVar.getClass();
                z1 z1Var = z1.f88597a;
                failure = (Map) aVar.b(string, new r0(z1Var, z1Var));
                if (failure == null) {
                    failure = p0.c();
                }
            } else {
                failure = p0.c();
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object objC = p0.c();
        if (failure instanceof Result.Failure) {
            failure = objC;
        }
        return (Map) failure;
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int h(long j2) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 9), 7);
        long j3 = j2 - (1000 * tVar.b().f24495c.f24435f);
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f12630c;
        String[] strArr = {String.valueOf(j3), "1"};
        androidx.appcompat.app.v vVar = gVar.f24592a;
        vVar.getClass();
        try {
            SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
            return writableDatabase == null ? writableDatabase.delete("CUSTOM_DEVICE_ATTRIBUTES", "tracked_time < ? AND sync_status = ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, "CUSTOM_DEVICE_ATTRIBUTES", "tracked_time < ? AND sync_status = ?", strArr);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
            return -1;
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public void k(int i2) {
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new com.moengage.core.internal.data.reports.a(this, i2, 1), 7);
        ((com.moengage.core.internal.model.database.a) this.f12629a).f24296a.b(i2, "core_usage_meta_data_sync_version");
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int m() {
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 6), 7);
        return ((com.moengage.core.internal.model.database.a) this.f12629a).f24296a.getInt("core_usage_meta_data_sync_version", -1);
    }

    @Override // com.moengage.core.internal.repository.local.c
    public boolean t() {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        int i2 = 2;
        boolean z = false;
        Cursor cursorB = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, i2), 7);
            cursorB = ((com.moengage.core.internal.storage.database.g) this.f12630c).b("CUSTOM_DEVICE_ATTRIBUTES", new com.google.android.gms.cloudmessaging.l(new String[]{"_id"}, new e(12, "sync_status= ? ", new String[]{"0"}), null, 1, 28));
            if (cursorB != null && cursorB.getCount() != 0) {
                z = true;
            }
            if (cursorB != null) {
                cursorB.close();
            }
            return z;
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.d(this, i2), 4);
                return false;
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public void u(Map map) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        map.getClass();
        int i2 = 3;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, i2), 7);
            com.moengage.core.internal.storage.preference.c cVar = ((com.moengage.core.internal.model.database.a) this.f12629a).f24296a;
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            z1 z1Var = z1.f88597a;
            cVar.putString("core_feature_usage", aVar.d(new r0(z1Var, z1Var), map));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.d(this, i2), 4);
        }
    }

    @Override // com.moengage.core.internal.repository.local.c
    public int w(ArrayList arrayList) {
        int iUpdate;
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 8), 7);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.moengage.core.internal.model.database.entity.e eVar = (com.moengage.core.internal.model.database.entity.e) it.next();
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f12630c;
            ContentValues contentValuesH = ((com.moengage.core.internal.repository.local.j) this.f12631d).h(eVar);
            String[] strArr = {eVar.b()};
            androidx.appcompat.app.v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                iUpdate = writableDatabase == null ? writableDatabase.update("CUSTOM_DEVICE_ATTRIBUTES", contentValuesH, "name = ?", strArr) : SQLiteInstrumentation.update(writableDatabase, "CUSTOM_DEVICE_ATTRIBUTES", contentValuesH, "name = ?", strArr);
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, 14), 4);
                iUpdate = -1;
            }
            if (iUpdate == -1) {
                return -1;
            }
        }
        return 0;
    }

    public synchronized void x(com.bumptech.glide.load.d dVar, com.bumptech.glide.load.engine.x xVar) {
        com.bumptech.glide.load.engine.c cVar = (com.bumptech.glide.load.engine.c) ((HashMap) this.b).put(dVar, new com.bumptech.glide.load.engine.c(dVar, xVar, (ReferenceQueue) this.f12630c));
        if (cVar != null) {
            cVar.f15182c = null;
            cVar.clear();
        }
    }

    public void y(com.bumptech.glide.load.engine.c cVar) {
        c0 c0Var;
        synchronized (this) {
            ((HashMap) this.b).remove(cVar.f15181a);
            if (cVar.b && (c0Var = cVar.f15182c) != null) {
                ((com.bumptech.glide.load.engine.q) this.f12631d).e(cVar.f15181a, new com.bumptech.glide.load.engine.x(c0Var, true, false, cVar.f15181a, (com.bumptech.glide.load.engine.q) this.f12631d));
            }
        }
    }
}
