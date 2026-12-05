package androidx.work.impl.utils;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.c0;
import androidx.work.impl.model.x;
import androidx.work.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(androidx.work.impl.q qVar, String str) {
        c0 c0VarB;
        WorkDatabase workDatabase = qVar.f12701c;
        workDatabase.getClass();
        x xVarD = workDatabase.D();
        androidx.work.impl.model.c cVarX = workDatabase.x();
        ArrayList arrayListL = a0.l(str);
        while (!arrayListL.isEmpty()) {
            String str2 = (String) f0.C(arrayListL);
            WorkInfo$State workInfo$StateI = xVarD.i(str2);
            if (workInfo$StateI != WorkInfo$State.SUCCEEDED && workInfo$StateI != WorkInfo$State.FAILED) {
                WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
                workDatabase_Impl.b();
                androidx.work.impl.model.i iVar = xVarD.f12675f;
                androidx.sqlite.db.framework.h hVarG = iVar.g();
                hVarG.n0(1, str2);
                try {
                    workDatabase_Impl.c();
                    try {
                        hVarG.a();
                        workDatabase_Impl.v();
                        workDatabase_Impl.r();
                        iVar.p(hVarG);
                    } catch (Throwable th) {
                        workDatabase_Impl.r();
                        throw th;
                    }
                } catch (Throwable th2) {
                    iVar.p(hVarG);
                    throw th2;
                }
            }
            arrayListL.addAll(cVarX.g(str2));
        }
        androidx.work.impl.e eVar = qVar.f12704f;
        eVar.getClass();
        synchronized (eVar.f12587k) {
            androidx.work.r.e().a(androidx.work.impl.e.f12577l, "Processor cancelling " + str);
            eVar.f12585i.add(str);
            c0VarB = eVar.b(str);
        }
        androidx.work.impl.e.d(str, c0VarB, 1);
        Iterator it = qVar.f12703e.iterator();
        while (it.hasNext()) {
            ((androidx.work.impl.g) it.next()).a(str);
        }
    }

    public static final y b(final androidx.work.impl.q qVar) {
        qVar.getClass();
        androidx.work.s sVar = qVar.b.p;
        androidx.appcompat.app.r rVar = ((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a;
        rVar.getClass();
        return com.facebook.appevents.internal.e.N(sVar, "CancelAllWork", rVar, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forAll$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.work.impl.q qVar2 = qVar;
                WorkDatabase workDatabase = qVar2.f12701c;
                workDatabase.getClass();
                workDatabase.u(new androidx.compose.foundation.relocation.b(new c(0, workDatabase, qVar2), 16));
                return Unit.f87273a;
            }
        });
    }

    public static final y c(final androidx.work.impl.q qVar, final UUID uuid) {
        uuid.getClass();
        qVar.getClass();
        androidx.work.s sVar = qVar.b.p;
        androidx.appcompat.app.r rVar = ((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a;
        rVar.getClass();
        return com.facebook.appevents.internal.e.N(sVar, "CancelWorkById", rVar, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.work.impl.q qVar2 = qVar;
                WorkDatabase workDatabase = qVar2.f12701c;
                workDatabase.getClass();
                workDatabase.u(new androidx.compose.foundation.relocation.b(new c(qVar2, uuid), 16));
                androidx.work.impl.j.b(qVar2.b, qVar2.f12701c, qVar2.f12703e);
                return Unit.f87273a;
            }
        });
    }

    public static final y d(final androidx.work.impl.q qVar, final String str) {
        str.getClass();
        qVar.getClass();
        androidx.work.s sVar = qVar.b.p;
        String strConcat = "CancelWorkByName_".concat(str);
        androidx.appcompat.app.r rVar = ((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a;
        rVar.getClass();
        return com.facebook.appevents.internal.e.N(sVar, strConcat, rVar, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forName$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str2 = str;
                str2.getClass();
                androidx.work.impl.q qVar2 = qVar;
                qVar2.getClass();
                WorkDatabase workDatabase = qVar2.f12701c;
                workDatabase.getClass();
                workDatabase.u(new androidx.compose.foundation.relocation.b(new b(workDatabase, str2, qVar2, 0), 16));
                androidx.work.impl.j.b(qVar2.b, workDatabase, qVar2.f12703e);
                return Unit.f87273a;
            }
        });
    }

    public static final y e(final androidx.work.impl.q qVar, final String str) {
        str.getClass();
        qVar.getClass();
        androidx.work.s sVar = qVar.b.p;
        String strConcat = "CancelWorkByTag_".concat(str);
        androidx.appcompat.app.r rVar = ((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a;
        rVar.getClass();
        return com.facebook.appevents.internal.e.N(sVar, strConcat, rVar, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.work.impl.q qVar2 = qVar;
                WorkDatabase workDatabase = qVar2.f12701c;
                workDatabase.getClass();
                workDatabase.u(new androidx.compose.foundation.relocation.b(new b(workDatabase, str, qVar2, 1), 16));
                androidx.work.impl.j.b(qVar2.b, qVar2.f12701c, qVar2.f12703e);
                return Unit.f87273a;
            }
        });
    }
}
