package androidx.work.impl.model;

import android.database.Cursor;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12668a;
    public final /* synthetic */ androidx.room.x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f12669c;

    public /* synthetic */ v(x xVar, androidx.room.x xVar2, int i2) {
        this.f12668a = i2;
        this.f12669c = xVar;
        this.b = xVar2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f12668a;
        int i3 = 4;
        int i4 = 3;
        androidx.room.x xVar = this.b;
        x xVar2 = this.f12669c;
        switch (i2) {
            case 0:
                WorkDatabase_Impl workDatabase_Impl = xVar2.f12671a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVar, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorG.moveToNext()) {
                            String string = cursorG.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorG.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorG.moveToPosition(-1);
                        xVar2.b(map);
                        xVar2.a(map2);
                        ArrayList arrayList = new ArrayList(cursorG.getCount());
                        while (cursorG.moveToNext()) {
                            String string3 = cursorG.getString(0);
                            WorkInfo$State workInfo$StateI0 = com.facebook.internal.x.i0(cursorG.getInt(1));
                            byte[] blob = cursorG.getBlob(2);
                            androidx.work.g gVar = androidx.work.g.b;
                            androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                            int i5 = cursorG.getInt(i4);
                            int i6 = cursorG.getInt(i3);
                            arrayList.add(new r(string3, workInfo$StateI0, gVarJ, cursorG.getLong(14), cursorG.getLong(15), cursorG.getLong(16), new androidx.work.e(com.facebook.internal.x.J0(cursorG.getBlob(6)), com.facebook.internal.x.g0(cursorG.getInt(5)), cursorG.getInt(7) != 0, cursorG.getInt(8) != 0, cursorG.getInt(9) != 0, cursorG.getInt(10) != 0, cursorG.getLong(11), cursorG.getLong(12), com.facebook.internal.x.x(cursorG.getBlob(13))), i5, com.facebook.internal.x.f0(cursorG.getInt(17)), cursorG.getLong(18), cursorG.getLong(19), cursorG.getInt(20), i6, cursorG.getLong(21), cursorG.getInt(22), (ArrayList) map.get(cursorG.getString(0)), (ArrayList) map2.get(cursorG.getString(0))));
                            i3 = 4;
                            i4 = 3;
                        }
                        workDatabase_Impl.v();
                        cursorG.close();
                        workDatabase_Impl.r();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorG.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.r();
                    throw th2;
                }
            default:
                WorkDatabase_Impl workDatabase_Impl2 = xVar2.f12671a;
                workDatabase_Impl2.c();
                try {
                    Cursor cursorG2 = androidx.room.util.a.g(workDatabase_Impl2, xVar, true);
                    try {
                        HashMap map3 = new HashMap();
                        HashMap map4 = new HashMap();
                        while (cursorG2.moveToNext()) {
                            String string4 = cursorG2.getString(0);
                            if (!map3.containsKey(string4)) {
                                map3.put(string4, new ArrayList());
                            }
                            String string5 = cursorG2.getString(0);
                            if (!map4.containsKey(string5)) {
                                map4.put(string5, new ArrayList());
                            }
                        }
                        cursorG2.moveToPosition(-1);
                        xVar2.b(map3);
                        xVar2.a(map4);
                        ArrayList arrayList2 = new ArrayList(cursorG2.getCount());
                        while (cursorG2.moveToNext()) {
                            String string6 = cursorG2.getString(0);
                            WorkInfo$State workInfo$StateI1 = com.facebook.internal.x.i0(cursorG2.getInt(1));
                            byte[] blob2 = cursorG2.getBlob(2);
                            androidx.work.g gVar2 = androidx.work.g.b;
                            androidx.work.g gVarJ2 = com.bumptech.glide.e.j(blob2);
                            int i7 = cursorG2.getInt(3);
                            int i8 = cursorG2.getInt(4);
                            arrayList2.add(new r(string6, workInfo$StateI1, gVarJ2, cursorG2.getLong(14), cursorG2.getLong(15), cursorG2.getLong(16), new androidx.work.e(com.facebook.internal.x.J0(cursorG2.getBlob(6)), com.facebook.internal.x.g0(cursorG2.getInt(5)), cursorG2.getInt(7) != 0, cursorG2.getInt(8) != 0, cursorG2.getInt(9) != 0, cursorG2.getInt(10) != 0, cursorG2.getLong(11), cursorG2.getLong(12), com.facebook.internal.x.x(cursorG2.getBlob(13))), i7, com.facebook.internal.x.f0(cursorG2.getInt(17)), cursorG2.getLong(18), cursorG2.getLong(19), cursorG2.getInt(20), i8, cursorG2.getLong(21), cursorG2.getInt(22), (ArrayList) map3.get(cursorG2.getString(0)), (ArrayList) map4.get(cursorG2.getString(0))));
                        }
                        workDatabase_Impl2.v();
                        cursorG2.close();
                        workDatabase_Impl2.r();
                        return arrayList2;
                    } catch (Throwable th3) {
                        cursorG2.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    workDatabase_Impl2.r();
                    throw th4;
                }
        }
    }

    public final void finalize() {
        int i2 = this.f12668a;
        androidx.room.x xVar = this.b;
        switch (i2) {
            case 0:
                xVar.k();
                break;
            default:
                xVar.k();
                break;
        }
    }
}
