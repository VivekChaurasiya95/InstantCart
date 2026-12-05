package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.internal.measurement.zzpd;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class u2 extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c3 f21652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0 f21653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Boolean f21654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v2 f21655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.n1 f21656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f21657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v2 f21658j;

    public u2(f1 f1Var) {
        super(f1Var);
        this.f21657i = new ArrayList();
        this.f21656h = new androidx.compose.foundation.gestures.n1(f1Var.n);
        this.f21652d = new c3(this);
        this.f21655g = new v2(this, f1Var, 0);
        this.f21658j = new v2(this, f1Var, 1);
    }

    @Override // com.google.android.gms.measurement.internal.y
    public final boolean B() {
        return false;
    }

    public final void C(zzaf zzafVar) {
        boolean zD;
        v();
        z();
        f0 f0VarK = ((f1) this.b).k();
        f0VarK.u();
        byte[] bArrL0 = a4.l0(zzafVar);
        if (bArrL0.length > 131072) {
            f0VarK.zzj().f21444h.b("Conditional user property too long for local database. Sending directly to service");
            zD = false;
        } else {
            zD = f0VarK.D(2, bArrL0);
        }
        boolean z = zD;
        E(new x2(this, O(true), z, new zzaf(zzafVar), zzafVar));
    }

    /* JADX WARN: Code duplicated, block: B:152:0x024a A[Catch: all -> 0x024e, TryCatch #32 {all -> 0x024e, blocks: (B:150:0x0244, B:152:0x024a, B:155:0x0251, B:173:0x028b), top: B:245:0x0244 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x025f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0264  */
    /* JADX WARN: Code duplicated, block: B:166:0x0277  */
    /* JADX WARN: Code duplicated, block: B:168:0x027c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0299  */
    /* JADX WARN: Code duplicated, block: B:177:0x029e  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:245:0x0244 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x02a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x02a1 A[SYNTHETIC] */
    public final void D(c0 c0Var, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) throws Throwable {
        int i2;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseG;
        Cursor cursorQuery;
        Cursor cursor2;
        SQLiteDatabase sQLiteDatabase;
        String str;
        String[] strArr;
        Cursor cursor3;
        int i3;
        zzaf zzafVarCreateFromParcel;
        zzok zzokVarCreateFromParcel;
        ArrayList arrayList;
        int size;
        v();
        z();
        int i4 = 100;
        int i5 = 0;
        int i6 = 100;
        int i7 = 0;
        while (i7 < 1001 && i6 == i4) {
            ArrayList arrayList2 = new ArrayList();
            f0 f0VarK = ((f1) this.b).k();
            f0VarK.v();
            if (f0VarK.f21410e) {
                i2 = i4;
                arrayList = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                if (((f1) f0VarK.b).f21411a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i8 = 5;
                    int i9 = i5;
                    int i10 = 5;
                    while (true) {
                        if (i9 < i8) {
                            int i11 = 1;
                            try {
                                sQLiteDatabaseG = f0VarK.G();
                                if (sQLiteDatabaseG == null) {
                                    try {
                                        try {
                                            try {
                                                f0VarK.f21410e = true;
                                                if (sQLiteDatabaseG != null) {
                                                    sQLiteDatabaseG.close();
                                                }
                                                i2 = i4;
                                            } catch (Throwable th) {
                                                th = th;
                                                sQLiteDatabaseG = sQLiteDatabaseG;
                                                cursor = null;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseG != null) {
                                                    sQLiteDatabaseG.close();
                                                }
                                                throw th;
                                            }
                                        } catch (SQLiteFullException e2) {
                                            e = e2;
                                            i2 = i4;
                                            cursorQuery = null;
                                            f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                            f0VarK.f21410e = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.close();
                                            }
                                            i9++;
                                            arrayList3 = arrayList3;
                                            i4 = i2;
                                            i5 = 0;
                                            i8 = 5;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        i2 = i4;
                                        sQLiteDatabase = sQLiteDatabaseG;
                                        cursor2 = null;
                                        try {
                                            SystemClock.sleep(i10);
                                            i10 += 20;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i9++;
                                            arrayList3 = arrayList3;
                                            i4 = i2;
                                            i5 = 0;
                                            i8 = 5;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursor2;
                                            sQLiteDatabaseG = sQLiteDatabase;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        i2 = i4;
                                        sQLiteDatabaseG = sQLiteDatabaseG;
                                        cursorQuery = null;
                                        if (sQLiteDatabaseG != null) {
                                            try {
                                                if (sQLiteDatabaseG.inTransaction()) {
                                                    sQLiteDatabaseG.endTransaction();
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseG != null) {
                                                    sQLiteDatabaseG.close();
                                                }
                                                throw th;
                                            }
                                        }
                                        f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                        f0VarK.f21410e = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseG != null) {
                                            sQLiteDatabaseG.close();
                                        }
                                        arrayList3 = arrayList3;
                                        i9++;
                                        arrayList3 = arrayList3;
                                        i4 = i2;
                                        i5 = 0;
                                        i8 = 5;
                                    }
                                } else {
                                    try {
                                        sQLiteDatabaseG.beginTransaction();
                                        long jC = f0.C(sQLiteDatabaseG);
                                        long j2 = -1;
                                        if (jC != -1) {
                                            String[] strArr2 = new String[1];
                                            strArr2[i5] = String.valueOf(jC);
                                            str = "rowid<?";
                                            strArr = strArr2;
                                        } else {
                                            str = null;
                                            strArr = null;
                                        }
                                        i2 = i4;
                                        try {
                                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseG, "messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(i2));
                                            sQLiteDatabaseG = sQLiteDatabaseG;
                                            while (cursorQuery.moveToNext()) {
                                                try {
                                                    try {
                                                        j2 = cursorQuery.getLong(i5);
                                                        int i12 = cursorQuery.getInt(i11);
                                                        try {
                                                            try {
                                                                byte[] blob = cursorQuery.getBlob(2);
                                                                if (i12 == 0) {
                                                                    try {
                                                                        Parcel parcelObtain = Parcel.obtain();
                                                                        try {
                                                                            cursor3 = cursorQuery;
                                                                            try {
                                                                                try {
                                                                                    parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                    parcelObtain.setDataPosition(0);
                                                                                    zzbh zzbhVarCreateFromParcel = zzbh.CREATOR.createFromParcel(parcelObtain);
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    parcelObtain.recycle();
                                                                                                    if (zzbhVarCreateFromParcel != null) {
                                                                                                        arrayList3.add(zzbhVarCreateFromParcel);
                                                                                                    }
                                                                                                } catch (Throwable th4) {
                                                                                                    th = th4;
                                                                                                    cursor = cursor3;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseG != null) {
                                                                                                        sQLiteDatabaseG.close();
                                                                                                    }
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (SQLiteException e4) {
                                                                                                e = e4;
                                                                                                cursorQuery = cursor3;
                                                                                                if (sQLiteDatabaseG != null) {
                                                                                                    if (sQLiteDatabaseG.inTransaction()) {
                                                                                                        sQLiteDatabaseG.endTransaction();
                                                                                                    }
                                                                                                }
                                                                                                f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                                                                                f0VarK.f21410e = true;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseG != null) {
                                                                                                    sQLiteDatabaseG.close();
                                                                                                }
                                                                                                arrayList3 = arrayList3;
                                                                                                i9++;
                                                                                                arrayList3 = arrayList3;
                                                                                                i4 = i2;
                                                                                                i5 = 0;
                                                                                                i8 = 5;
                                                                                            }
                                                                                        } catch (SQLiteDatabaseLockedException unused2) {
                                                                                            sQLiteDatabase = sQLiteDatabaseG;
                                                                                            cursor2 = cursor3;
                                                                                            SystemClock.sleep(i10);
                                                                                            i10 += 20;
                                                                                            if (cursor2 != null) {
                                                                                                cursor2.close();
                                                                                            }
                                                                                            if (sQLiteDatabase != null) {
                                                                                                sQLiteDatabase.close();
                                                                                            }
                                                                                            i9++;
                                                                                            arrayList3 = arrayList3;
                                                                                            i4 = i2;
                                                                                            i5 = 0;
                                                                                            i8 = 5;
                                                                                        }
                                                                                    } catch (SQLiteFullException e5) {
                                                                                        e = e5;
                                                                                        arrayList3 = arrayList3;
                                                                                        cursorQuery = cursor3;
                                                                                        f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                                                                        f0VarK.f21410e = true;
                                                                                        if (cursorQuery != null) {
                                                                                            cursorQuery.close();
                                                                                        }
                                                                                        if (sQLiteDatabaseG != null) {
                                                                                            sQLiteDatabaseG.close();
                                                                                        }
                                                                                        i9++;
                                                                                        arrayList3 = arrayList3;
                                                                                        i4 = i2;
                                                                                        i5 = 0;
                                                                                        i8 = 5;
                                                                                    }
                                                                                } catch (SafeParcelReader$ParseException unused3) {
                                                                                    f0VarK.zzj().f21443g.b("Failed to load event from local database");
                                                                                    parcelObtain.recycle();
                                                                                }
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                parcelObtain.recycle();
                                                                                throw th;
                                                                            }
                                                                        } catch (SafeParcelReader$ParseException unused4) {
                                                                            cursor3 = cursorQuery;
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                        }
                                                                        i3 = 0;
                                                                        i5 = i3;
                                                                        cursorQuery = cursor3;
                                                                        i11 = 1;
                                                                    } catch (SQLiteFullException e6) {
                                                                        e = e6;
                                                                        arrayList3 = arrayList3;
                                                                        f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                                                        f0VarK.f21410e = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (sQLiteDatabaseG != null) {
                                                                            sQLiteDatabaseG.close();
                                                                        }
                                                                        i9++;
                                                                        arrayList3 = arrayList3;
                                                                        i4 = i2;
                                                                        i5 = 0;
                                                                        i8 = 5;
                                                                    }
                                                                } else {
                                                                    cursor3 = cursorQuery;
                                                                    if (i12 == 1) {
                                                                        Parcel parcelObtain2 = Parcel.obtain();
                                                                        try {
                                                                            try {
                                                                                parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                parcelObtain2.setDataPosition(0);
                                                                                zzokVarCreateFromParcel = zzok.CREATOR.createFromParcel(parcelObtain2);
                                                                                parcelObtain2.recycle();
                                                                            } catch (SafeParcelReader$ParseException unused5) {
                                                                                f0VarK.zzj().f21443g.b("Failed to load user property from local database");
                                                                                parcelObtain2.recycle();
                                                                                zzokVarCreateFromParcel = null;
                                                                            }
                                                                            if (zzokVarCreateFromParcel != null) {
                                                                                arrayList3.add(zzokVarCreateFromParcel);
                                                                            }
                                                                            i3 = 0;
                                                                        } catch (Throwable th7) {
                                                                            parcelObtain2.recycle();
                                                                            throw th7;
                                                                        }
                                                                    } else if (i12 == 2) {
                                                                        try {
                                                                            Parcel parcelObtain3 = Parcel.obtain();
                                                                            try {
                                                                                i3 = 0;
                                                                                try {
                                                                                    try {
                                                                                        parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                        parcelObtain3.setDataPosition(0);
                                                                                        zzafVarCreateFromParcel = zzaf.CREATOR.createFromParcel(parcelObtain3);
                                                                                        try {
                                                                                            parcelObtain3.recycle();
                                                                                        } catch (SQLiteDatabaseLockedException unused6) {
                                                                                            sQLiteDatabase = sQLiteDatabaseG;
                                                                                            cursor2 = cursor3;
                                                                                            SystemClock.sleep(i10);
                                                                                            i10 += 20;
                                                                                            if (cursor2 != null) {
                                                                                                cursor2.close();
                                                                                            }
                                                                                            if (sQLiteDatabase != null) {
                                                                                                sQLiteDatabase.close();
                                                                                            }
                                                                                            i9++;
                                                                                            arrayList3 = arrayList3;
                                                                                            i4 = i2;
                                                                                            i5 = 0;
                                                                                            i8 = 5;
                                                                                        } catch (SQLiteException e7) {
                                                                                            e = e7;
                                                                                            cursorQuery = cursor3;
                                                                                            if (sQLiteDatabaseG != null) {
                                                                                                if (sQLiteDatabaseG.inTransaction()) {
                                                                                                    sQLiteDatabaseG.endTransaction();
                                                                                                }
                                                                                            }
                                                                                            f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                                                                            f0VarK.f21410e = true;
                                                                                            if (cursorQuery != null) {
                                                                                                cursorQuery.close();
                                                                                            }
                                                                                            if (sQLiteDatabaseG != null) {
                                                                                                sQLiteDatabaseG.close();
                                                                                            }
                                                                                            arrayList3 = arrayList3;
                                                                                            i9++;
                                                                                            arrayList3 = arrayList3;
                                                                                            i4 = i2;
                                                                                            i5 = 0;
                                                                                            i8 = 5;
                                                                                        }
                                                                                    } catch (SafeParcelReader$ParseException unused7) {
                                                                                        f0VarK.zzj().f21443g.b("Failed to load conditional user property from local database");
                                                                                        parcelObtain3.recycle();
                                                                                        zzafVarCreateFromParcel = null;
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    parcelObtain3.recycle();
                                                                                    throw th;
                                                                                }
                                                                            } catch (SafeParcelReader$ParseException unused8) {
                                                                                i3 = 0;
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                            }
                                                                            if (zzafVarCreateFromParcel != null) {
                                                                                arrayList3.add(zzafVarCreateFromParcel);
                                                                            }
                                                                        } catch (SQLiteFullException e8) {
                                                                            e = e8;
                                                                            arrayList3 = arrayList3;
                                                                            cursorQuery = cursor3;
                                                                            f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                                                            f0VarK.f21410e = true;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (sQLiteDatabaseG != null) {
                                                                                sQLiteDatabaseG.close();
                                                                            }
                                                                            i9++;
                                                                            arrayList3 = arrayList3;
                                                                            i4 = i2;
                                                                            i5 = 0;
                                                                            i8 = 5;
                                                                        } catch (SQLiteException e9) {
                                                                            e = e9;
                                                                        }
                                                                    } else {
                                                                        i3 = 0;
                                                                        if (i12 == 3) {
                                                                            f0VarK.zzj().f21446j.b("Skipping app launch break");
                                                                        } else {
                                                                            f0VarK.zzj().f21443g.b("Unknown record type in local database");
                                                                        }
                                                                    }
                                                                    i5 = i3;
                                                                    cursorQuery = cursor3;
                                                                    i11 = 1;
                                                                }
                                                            } catch (SQLiteFullException e10) {
                                                                e = e10;
                                                            }
                                                        } catch (SQLiteDatabaseLockedException unused9) {
                                                            cursor3 = cursorQuery;
                                                        } catch (SQLiteException e11) {
                                                            e = e11;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        cursor3 = cursorQuery;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused10) {
                                                    cursor3 = cursorQuery;
                                                } catch (SQLiteFullException e12) {
                                                    e = e12;
                                                } catch (SQLiteException e13) {
                                                    e = e13;
                                                }
                                                i9++;
                                                arrayList3 = arrayList3;
                                                i4 = i2;
                                                i5 = 0;
                                                i8 = 5;
                                            }
                                            Cursor cursor4 = cursorQuery;
                                            if (SQLiteInstrumentation.delete(sQLiteDatabaseG, "messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList3.size()) {
                                                f0VarK.zzj().f21443g.b("Fewer entries removed from local database than expected");
                                            }
                                            sQLiteDatabaseG.setTransactionSuccessful();
                                            sQLiteDatabaseG.endTransaction();
                                            cursor4.close();
                                            sQLiteDatabaseG.close();
                                        } catch (SQLiteDatabaseLockedException unused11) {
                                            sQLiteDatabase = sQLiteDatabaseG;
                                            cursor2 = null;
                                            SystemClock.sleep(i10);
                                            i10 += 20;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i9++;
                                            arrayList3 = arrayList3;
                                            i4 = i2;
                                            i5 = 0;
                                            i8 = 5;
                                        } catch (SQLiteFullException e14) {
                                            e = e14;
                                            cursorQuery = null;
                                            f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                            f0VarK.f21410e = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.close();
                                            }
                                            i9++;
                                            arrayList3 = arrayList3;
                                            i4 = i2;
                                            i5 = 0;
                                            i8 = 5;
                                        } catch (SQLiteException e15) {
                                            e = e15;
                                            sQLiteDatabaseG = sQLiteDatabaseG;
                                            cursorQuery = null;
                                            if (sQLiteDatabaseG != null) {
                                                if (sQLiteDatabaseG.inTransaction()) {
                                                    sQLiteDatabaseG.endTransaction();
                                                }
                                            }
                                            f0VarK.zzj().f21443g.c("Error reading entries from local database", e);
                                            f0VarK.f21410e = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.close();
                                            }
                                            arrayList3 = arrayList3;
                                            i9++;
                                            arrayList3 = arrayList3;
                                            i4 = i2;
                                            i5 = 0;
                                            i8 = 5;
                                        }
                                    } catch (SQLiteFullException e16) {
                                        e = e16;
                                        i2 = i4;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused12) {
                                i2 = i4;
                                cursor2 = null;
                                sQLiteDatabase = null;
                            } catch (SQLiteFullException e17) {
                                e = e17;
                                i2 = i4;
                                arrayList3 = arrayList3;
                                cursorQuery = null;
                                sQLiteDatabaseG = null;
                            } catch (SQLiteException e18) {
                                e = e18;
                                i2 = i4;
                                cursorQuery = null;
                                sQLiteDatabaseG = null;
                            } catch (Throwable th11) {
                                th = th11;
                                cursor = null;
                                sQLiteDatabaseG = null;
                            }
                        } else {
                            i2 = i4;
                            f0VarK.zzj().f21446j.b("Failed to read events from database in reasonable time");
                        }
                        arrayList = null;
                    }
                } else {
                    i2 = i4;
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = 0;
            }
            int i13 = i2;
            if (abstractSafeParcelable != null && size < i13) {
                arrayList2.add(abstractSafeParcelable);
            }
            int size2 = arrayList2.size();
            int i14 = 0;
            while (i14 < size2) {
                int i15 = i14 + 1;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList2.get(i14);
                if (abstractSafeParcelable2 instanceof zzbh) {
                    try {
                        c0Var.F((zzbh) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e19) {
                        zzj().f21443g.c("Failed to send event to the service", e19);
                    }
                } else if (abstractSafeParcelable2 instanceof zzok) {
                    try {
                        c0Var.x0((zzok) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e20) {
                        zzj().f21443g.c("Failed to send user property to the service", e20);
                    }
                } else if (abstractSafeParcelable2 instanceof zzaf) {
                    try {
                        c0Var.K((zzaf) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e21) {
                        zzj().f21443g.c("Failed to send conditional user property to the service", e21);
                    }
                } else {
                    zzj().f21443g.b("Discarding data. Unrecognized parcel type.");
                }
                i14 = i15;
            }
            i7++;
            i6 = size;
            i4 = i13;
            i5 = 0;
        }
    }

    public final void E(Runnable runnable) {
        v();
        if (J()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f21657i;
        if (arrayList.size() >= 1000) {
            zzj().f21443g.b("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.f21658j.b(60000L);
        H();
    }

    public final void F(AtomicReference atomicReference) {
        v();
        z();
        E(new androidx.core.provider.j(this, atomicReference, O(false), false, 10));
    }

    public final void G(boolean z) {
        f1 f1Var = (f1) this.b;
        v();
        z();
        if ((!zzpd.zza() || !f1Var.f21416g.I(null, t.a1)) && z) {
            f1Var.k().E();
        }
        if (K()) {
            E(new z2(this, O(false), 1));
        }
    }

    public final void H() {
        v();
        z();
        if (J()) {
            return;
        }
        if (L()) {
            c3 c3Var = this.f21652d;
            c3Var.f21365c.v();
            Context context = ((f1) c3Var.f21365c.b).f21411a;
            synchronized (c3Var) {
                try {
                    if (c3Var.f21364a) {
                        c3Var.f21365c.zzj().o.b("Connection attempt already in progress");
                        return;
                    }
                    if (c3Var.b != null && (c3Var.b.isConnecting() || c3Var.b.isConnected())) {
                        c3Var.f21365c.zzj().o.b("Already awaiting connection attempt");
                        return;
                    }
                    c3Var.b = new i0(context, Looper.getMainLooper(), com.google.android.gms.common.internal.j.a(context), com.google.android.gms.common.d.b, 93, c3Var, c3Var, null);
                    c3Var.f21365c.zzj().o.b("Connecting to remote service");
                    c3Var.f21364a = true;
                    com.google.android.gms.common.internal.c0.i(c3Var.b);
                    c3Var.b.checkAvailabilityAndConnect();
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (((f1) this.b).f21416g.A()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = ((f1) this.b).f21411a.getPackageManager().queryIntentServices(new Intent().setClassName(((f1) this.b).f21411a, "com.google.android.gms.measurement.AppMeasurementService"), Streams.DEFAULT_BUFFER_SIZE);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzj().f21443g.b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(((f1) this.b).f21411a, "com.google.android.gms.measurement.AppMeasurementService"));
        c3 c3Var2 = this.f21652d;
        c3Var2.f21365c.v();
        Context context2 = ((f1) c3Var2.f21365c.b).f21411a;
        com.google.android.gms.common.stats.a aVarB = com.google.android.gms.common.stats.a.b();
        synchronized (c3Var2) {
            try {
                boolean z = c3Var2.f21364a;
                u2 u2Var = c3Var2.f21365c;
                if (z) {
                    u2Var.zzj().o.b("Connection attempt already in progress");
                    return;
                }
                u2Var.zzj().o.b("Using local app measurement service");
                c3Var2.f21364a = true;
                aVarB.a(context2, intent, c3Var2.f21365c.f21652d, 129);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void I() {
        v();
        z();
        c3 c3Var = this.f21652d;
        if (c3Var.b != null && (c3Var.b.isConnected() || c3Var.b.isConnecting())) {
            c3Var.b.disconnect();
        }
        c3Var.b = null;
        try {
            com.google.android.gms.common.stats.a.b().c(((f1) this.b).f21411a, this.f21652d);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f21653e = null;
    }

    public final boolean J() {
        v();
        z();
        return this.f21653e != null;
    }

    public final boolean K() {
        v();
        z();
        return !L() || u().A0() >= ((Integer) t.r0.a(null)).intValue();
    }

    public final boolean L() {
        boolean z;
        v();
        z();
        if (this.f21654f == null) {
            v();
            z();
            q0 q0VarT = t();
            q0VarT.v();
            boolean z2 = false;
            Boolean boolValueOf = !q0VarT.E().contains("use_service") ? null : Boolean.valueOf(q0VarT.E().getBoolean("use_service", false));
            boolean z3 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                d0 d0VarJ = ((f1) this.b).j();
                d0VarJ.z();
                if (d0VarJ.f21380l == 1) {
                    z = true;
                } else {
                    zzj().o.b("Checking service availability");
                    int iC = com.google.android.gms.common.d.b.c(((f1) u().b).f21411a, 12451000);
                    if (iC != 0) {
                        if (iC == 1) {
                            zzj().o.b("Service missing");
                        } else if (iC != 2) {
                            if (iC == 3) {
                                zzj().f21446j.b("Service disabled");
                            } else if (iC == 9) {
                                zzj().f21446j.b("Service invalid");
                            } else if (iC != 18) {
                                zzj().f21446j.c("Unexpected service status", Integer.valueOf(iC));
                            } else {
                                zzj().f21446j.b("Service updating");
                            }
                            z = false;
                            z3 = false;
                        } else {
                            zzj().n.b("Service container out of date");
                            if (u().A0() >= 17443) {
                                z3 = boolValueOf == null;
                                z = false;
                            }
                        }
                        z = true;
                        z3 = false;
                    } else {
                        zzj().o.b("Service available");
                    }
                    z = true;
                }
                if (z3 || !((f1) this.b).f21416g.A()) {
                    z2 = z;
                } else {
                    zzj().f21443g.b("No way to upload. Consider using the full version of Analytics");
                }
                if (z2) {
                    q0 q0VarT2 = t();
                    q0VarT2.v();
                    SharedPreferences.Editor editorEdit = q0VarT2.E().edit();
                    editorEdit.putBoolean("use_service", z3);
                    editorEdit.apply();
                }
            }
            this.f21654f = Boolean.valueOf(z3);
        }
        return this.f21654f.booleanValue();
    }

    public final void M() {
        v();
        j0 j0Var = zzj().o;
        ArrayList arrayList = this.f21657i;
        j0Var.c("Processing queued up service tasks", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e2) {
                zzj().f21443g.c("Task exception while flushing queue", e2);
            }
        }
        arrayList.clear();
        this.f21658j.a();
    }

    public final void N() {
        v();
        androidx.compose.foundation.gestures.n1 n1Var = this.f21656h;
        ((com.google.android.gms.common.util.c) ((com.google.android.gms.common.util.b) n1Var.b)).getClass();
        n1Var.f3402a = SystemClock.elapsedRealtime();
        this.f21655g.b(((Long) t.L.a(null)).longValue());
    }

    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final com.google.android.gms.measurement.internal.zzp O(boolean r45) {
        /*
            Method dump skipped, instruction units count: 993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.u2.O(boolean):com.google.android.gms.measurement.internal.zzp");
    }
}
