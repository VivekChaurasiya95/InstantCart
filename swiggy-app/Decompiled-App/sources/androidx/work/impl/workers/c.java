package androidx.work.impl.workers;

import android.database.Cursor;
import androidx.room.x;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.h;
import androidx.work.impl.model.j;
import androidx.work.impl.model.k;
import androidx.work.impl.model.m;
import androidx.work.impl.model.s;
import androidx.work.impl.model.z;
import androidx.work.r;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12821a = r.g("DiagnosticsWrkr");

    public static final String a(m mVar, z zVar, j jVar, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            k kVarE = in.swiggy.android.feature.logout.a.E(sVar);
            String str = sVar.f12654a;
            h hVarA = jVar.A(kVarE);
            Integer numValueOf = hVarA != null ? Integer.valueOf(hVarA.f12627c) : null;
            mVar.getClass();
            x xVarA = x.a(1, "SELECT name FROM workname WHERE work_spec_id=?");
            xVarA.n0(1, str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mVar.f12634a;
            workDatabase_Impl.b();
            Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
            try {
                ArrayList arrayList2 = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    arrayList2.add(cursorG.getString(0));
                }
                cursorG.close();
                xVarA.k();
                String strB0 = CollectionsKt.b0(arrayList2, ",", null, null, null, 62);
                String strB1 = CollectionsKt.b0(zVar.A(str), ",", null, null, null, 62);
                StringBuilder sbV = w.v("\n", str, "\t ");
                androidx.activity.a.y(numValueOf, sVar.f12655c, "\t ", "\t ", sbV);
                sbV.append(sVar.b.name());
                sbV.append("\t ");
                sbV.append(strB0);
                sbV.append("\t ");
                sbV.append(strB1);
                sbV.append('\t');
                sb.append(sbV.toString());
            } catch (Throwable th) {
                cursorG.close();
                xVarA.k();
                throw th;
            }
        }
        return sb.toString();
    }
}
