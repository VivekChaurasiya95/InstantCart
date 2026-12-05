package androidx.work.impl.utils;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.x;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12725a;
    public final /* synthetic */ WorkDatabase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.q f12727d;

    public /* synthetic */ b(WorkDatabase workDatabase, String str, androidx.work.impl.q qVar, int i2) {
        this.f12725a = i2;
        this.b = workDatabase;
        this.f12726c = str;
        this.f12727d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12725a;
        androidx.work.impl.q qVar = this.f12727d;
        String str = this.f12726c;
        WorkDatabase workDatabase = this.b;
        switch (i2) {
            case 0:
                x xVarD = workDatabase.D();
                xVarD.getClass();
                androidx.room.x xVarA = androidx.room.x.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                xVarA.n0(1, str);
                WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
                workDatabase_Impl.b();
                Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
                try {
                    ArrayList arrayList = new ArrayList(cursorG.getCount());
                    while (cursorG.moveToNext()) {
                        arrayList.add(cursorG.getString(0));
                    }
                    cursorG.close();
                    xVarA.k();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        d.a(qVar, (String) it.next());
                    }
                    return;
                } catch (Throwable th) {
                    cursorG.close();
                    xVarA.k();
                    throw th;
                }
            default:
                x xVarD2 = workDatabase.D();
                xVarD2.getClass();
                androidx.room.x xVarA2 = androidx.room.x.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                xVarA2.n0(1, str);
                WorkDatabase_Impl workDatabase_Impl2 = xVarD2.f12671a;
                workDatabase_Impl2.b();
                Cursor cursorG2 = androidx.room.util.a.g(workDatabase_Impl2, xVarA2, false);
                try {
                    ArrayList arrayList2 = new ArrayList(cursorG2.getCount());
                    while (cursorG2.moveToNext()) {
                        arrayList2.add(cursorG2.getString(0));
                    }
                    cursorG2.close();
                    xVarA2.k();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        d.a(qVar, (String) it2.next());
                    }
                    return;
                } catch (Throwable th2) {
                    cursorG2.close();
                    xVarA2.k();
                    throw th2;
                }
        }
    }
}
