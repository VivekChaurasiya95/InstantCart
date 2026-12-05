package com.swiggy.android.dw.state;

import androidx.concurrent.futures.q;
import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.l;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.k;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.o;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f26317a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f26318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f26319d;

    public a(l lVar, String str, r rVar) {
        Object failure;
        lVar.getClass();
        str.getClass();
        this.f26317a = n.c();
        try {
            k kVar = Result.b;
            Object objE = kotlinx.serialization.json.b.f88604d.e(str);
            failure = objE instanceof z ? (z) objE : null;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        z zVar = (z) (failure instanceof Result.Failure ? null : failure);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(zVar == null ? new z(p0.c()) : zVar);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(null);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(null);
        this.b = q0VarA3;
        q qVar = this.f26317a;
        kotlinx.serialization.json.a aVar = d.f26326a;
        qVar.getClass();
        com.swiggy.android.dw.schema.model.v2.state.c cVar = lVar.f26067e;
        z zVar2 = (z) q0VarA.getValue();
        String str2 = cVar != null ? cVar.f26104a : null;
        j jVar = new j(d.c(cVar, str2 == null ? "" : str2, zVar2), zVar2);
        o oVarA = m.a(new kotlinx.coroutines.flow.z(jVar, q0VarA, new StateManagerKt$manageState$states$1(cVar, null)), q0VarA2, q0VarA3, new StateManagerKt$manageState$inputs$1(4, null));
        l lVarD = d.d(jVar, lVar, cVar, (String) q0VarA2.getValue(), (SystemTheme) q0VarA3.getValue(), rVar);
        if (lVarD == null) {
            defpackage.e.f("Initial widget theme resolution failed; render diagnostics before invoking a renderer.");
            throw null;
        }
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(lVarD);
        n.w(qVar, null, CoroutineStart.UNDISPATCHED, new StateManagerKt$manageState$1(lVarD, oVarA, lVar, cVar, rVar, q0VarA4, null), 1);
        this.f26318c = q0VarA4;
    }

    public final void a() {
        u1 u1Var = this.f26319d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f26319d = null;
        n.h(this.f26317a, null);
    }

    public final void b(Function1 function1) {
        u1 u1Var = this.f26319d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f26319d = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(this.f26318c, new DynamicWidgetStateController$observe$1(2, function1, kotlin.jvm.internal.m.class, "suspendConversion1", "observe$suspendConversion1(Lkotlin/jvm/functions/Function1;Lcom/swiggy/android/dw/schema/model/v2/DynamicWidgetDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), 3), this.f26317a);
    }
}
