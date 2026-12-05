package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.util.Log;
import androidx.collection.a1;
import androidx.collection.d1;
import androidx.core.view.d2;
import androidx.navigation.a0;
import androidx.navigation.c0;
import androidx.navigation.z;
import com.google.android.gms.internal.cloudmessaging.zze;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.u;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.q;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static l f20556f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20557a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f20559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20560e;

    public l(kotlinx.serialization.json.i iVar) {
        this.f20557a = 4;
        this.f20558c = iVar;
        this.f20559d = new Object[8];
        int[] iArr = new int[8];
        for (int i2 = 0; i2 < 8; i2++) {
            iArr[i2] = -1;
        }
        this.f20560e = iArr;
        this.b = -1;
    }

    public static synchronized l i(Context context) {
        try {
            if (f20556f == null) {
                zze.zza();
                f20556f = new l(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new com.google.android.gms.common.util.concurrent.a("MessengerIpcClient", 0))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f20556f;
    }

    public void a(String str, String str2) {
        if (((com.moengage.core.internal.rest.h) ((androidx.work.impl.model.e) this.f20559d).b).f24533g) {
            com.moengage.core.internal.logger.g.a(((t) this.f20560e).a(), 4, null, null, new com.moengage.core.internal.rest.interceptor.f(str, this, str2, 1), 6);
        }
    }

    public void b(String str, String str2, Throwable th) {
        if (((com.moengage.core.internal.rest.h) ((androidx.work.impl.model.e) this.f20559d).b).f24533g) {
            com.moengage.core.internal.logger.g.a(((t) this.f20560e).a(), 1, th, null, new com.moengage.core.internal.rest.interceptor.f(str, this, str2, 0), 4);
        }
    }

    public a0 c(int i2, a0 a0Var, a0 a0Var2, boolean z) {
        c0 c0Var = (c0) this.f20558c;
        a1 a1Var = (a1) this.f20559d;
        a0 a0VarC = (a0) a1Var.b(i2);
        if (a0Var2 != null) {
            if (Intrinsics.e(a0VarC, a0Var2) && Intrinsics.e(a0VarC.f10944c, a0Var2.f10944c)) {
                return a0VarC;
            }
            a0VarC = null;
        } else if (a0VarC != null) {
            return a0VarC;
        }
        if (z) {
            Iterator it = q.b(new d1(a1Var, 0)).iterator();
            do {
                if (!it.hasNext()) {
                    a0VarC = null;
                    break;
                }
                a0 a0Var3 = (a0) it.next();
                a0VarC = (!(a0Var3 instanceof c0) || a0Var3.equals(a0Var)) ? null : ((c0) a0Var3).f10950g.c(i2, c0Var, a0Var2, true);
            } while (a0VarC == null);
        }
        if (a0VarC != null) {
            return a0VarC;
        }
        c0 c0Var2 = c0Var.f10944c;
        if (c0Var2 == null || c0Var2.equals(a0Var)) {
            return null;
        }
        c0 c0Var3 = c0Var.f10944c;
        c0Var3.getClass();
        return c0Var3.f10950g.c(i2, c0Var, a0Var2, z);
    }

    public String d() {
        StringBuilder sb = new StringBuilder("$");
        int i2 = this.b + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = ((Object[]) this.f20559d)[i3];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                boolean zE = Intrinsics.e(serialDescriptor.d(), kotlinx.serialization.descriptors.j.f88493c);
                int[] iArr = (int[]) this.f20560e;
                if (!zE) {
                    int i4 = iArr[i3];
                    if (i4 >= 0) {
                        sb.append(CLConstants.DOT_SALT_DELIMETER);
                        sb.append(serialDescriptor.f(i4));
                    }
                } else if (iArr[i3] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.f20560e)[i3]);
                    sb.append("]");
                }
            } else if (obj == kotlinx.serialization.json.internal.l.f88660a) {
                sb.append("[<debug info disabled>]");
            } else if (obj != kotlinx.serialization.json.internal.m.f88661a) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public z e(z zVar, com.facebook.applinks.c cVar, boolean z, a0 a0Var) {
        z zVarK;
        c0 c0Var = (c0) this.f20558c;
        ArrayList arrayList = new ArrayList();
        Iterator it = c0Var.iterator();
        while (true) {
            androidx.navigation.internal.k kVar = (androidx.navigation.internal.k) it;
            zVarK = null;
            if (!kVar.hasNext()) {
                break;
            }
            a0 a0Var2 = (a0) kVar.next();
            zVarK = Intrinsics.e(a0Var2, a0Var) ? null : a0Var2.f(cVar);
            if (zVarK != null) {
                arrayList.add(zVarK);
            }
        }
        z zVar2 = (z) CollectionsKt.e0(arrayList);
        c0 c0Var2 = c0Var.f10944c;
        if (c0Var2 != null && z && !c0Var2.equals(a0Var)) {
            zVarK = c0Var2.k(cVar, c0Var);
        }
        return (z) CollectionsKt.e0(x.v(new z[]{zVar, zVar2, zVarK}));
    }

    public com.google.android.play.core.integrity.d f(androidx.work.impl.model.e eVar) {
        int i2 = this.b;
        List list = (List) this.f20558c;
        if (i2 < list.size()) {
            return ((com.moengage.core.internal.rest.interceptor.e) list.get(i2)).a(new l(i2 + 1, list, eVar, (t) this.f20560e));
        }
        Object lVar = (com.moengage.core.internal.rest.g) eVar.f12623c;
        if (lVar == null) {
            lVar = new com.moengage.core.internal.rest.l(-100, "", p0.c(), null);
        }
        return new com.google.android.play.core.integrity.d(lVar);
    }

    public void g() {
        int i2 = this.b * 2;
        this.f20559d = Arrays.copyOf((Object[]) this.f20559d, i2);
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = -1;
        }
        u.h(0, (int[]) this.f20560e, 0, iArr, 14);
        this.f20560e = iArr;
    }

    public void h(int i2) {
        c0 c0Var = (c0) this.f20558c;
        if (i2 == c0Var.b.f11041e) {
            d2.f(" cannot use the same id as the graph ", c0Var, "Start destination ", i2);
        } else {
            this.b = i2;
            this.f20560e = null;
        }
    }

    public synchronized com.google.android.gms.tasks.q j(k kVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                LogInstrumentation.d("MessengerIpcClient", "Queueing ".concat(kVar.toString()));
            }
            if (!((j) this.f20560e).d(kVar)) {
                j jVar = new j(this);
                this.f20560e = jVar;
                jVar.d(kVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return kVar.b.f21802a;
    }

    public String toString() {
        switch (this.f20557a) {
            case 4:
                return d();
            default:
                return super.toString();
        }
    }

    public l(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f20557a = 0;
        this.f20560e = new j(this);
        this.b = 1;
        this.f20559d = scheduledExecutorService;
        this.f20558c = context.getApplicationContext();
    }

    public l(String[] strArr, androidx.work.impl.model.e eVar, String str, int i2, int i3) {
        this.f20557a = 2;
        str = (i3 & 16) != 0 ? null : str;
        i2 = (i3 & 32) != 0 ? -1 : i2;
        strArr.getClass();
        this.f20558c = strArr;
        this.f20559d = eVar;
        this.f20560e = str;
        this.b = i2;
    }

    public l(int i2, List list, androidx.work.impl.model.e eVar, t tVar) {
        this.f20557a = 3;
        list.getClass();
        tVar.getClass();
        this.b = i2;
        this.f20558c = list;
        this.f20559d = eVar;
        this.f20560e = tVar;
    }

    public l(c0 c0Var) {
        this.f20557a = 1;
        this.f20558c = c0Var;
        this.f20559d = new a1(0);
    }
}
