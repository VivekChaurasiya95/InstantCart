package androidx.compose.foundation.lazy.staggeredgrid;

import android.content.Context;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.lazy.layout.d0;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.text.a1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4192a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f4193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4196f;

    public /* synthetic */ m(Context context, ResolveInfo resolveInfo, boolean z, String str, long j2) {
        this.f4194d = context;
        this.f4195e = resolveInfo;
        this.b = z;
        this.f4196f = str;
        this.f4193c = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4192a;
        Object obj2 = this.f4196f;
        Object obj3 = this.f4195e;
        Object obj4 = this.f4194d;
        switch (i2) {
            case 0:
                final ArrayList arrayList = (ArrayList) obj3;
                final t0 t0Var = (t0) obj2;
                s1 s1Var = (s1) obj;
                final boolean z = this.b;
                final long j2 = this.f4193c;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        androidx.compose.ui.graphics.layer.b bVar;
                        int i3;
                        int i4;
                        s1 s1Var2 = (s1) obj5;
                        ArrayList arrayList2 = arrayList;
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            s sVar = (s) arrayList2.get(i5);
                            boolean zM = t0Var.b.M();
                            boolean z2 = sVar.f4223d;
                            if (sVar.o == Integer.MIN_VALUE) {
                                androidx.compose.foundation.internal.a.a("position() should be called first");
                            }
                            List list = sVar.f4222c;
                            int size2 = list.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                t1 t1Var = (t1) list.get(i6);
                                int i7 = sVar.p - (z2 ? t1Var.b : t1Var.f7711a);
                                int i8 = sVar.q;
                                int i9 = i5;
                                long j3 = sVar.t;
                                ArrayList arrayList3 = arrayList2;
                                int i10 = size;
                                d0 d0VarA = sVar.f4229j.a(i6, sVar.b);
                                if (d0VarA != null) {
                                    if (zM) {
                                        d0VarA.r = j3;
                                    } else {
                                        long jD = androidx.compose.ui.unit.k.d(!androidx.compose.ui.unit.k.b(d0VarA.r, 9223372034707292159L) ? d0VarA.r : j3, ((androidx.compose.ui.unit.k) ((w2) d0VarA.q).getValue()).f8732a);
                                        if ((sVar.k(j3) <= i7 && sVar.k(jD) <= i7) || (sVar.k(j3) >= i8 && sVar.k(jD) >= i8)) {
                                            d0VarA.b();
                                        }
                                        j3 = jD;
                                    }
                                    bVar = d0VarA.n;
                                } else {
                                    zM = zM;
                                    z2 = z2;
                                    list = list;
                                    size2 = size2;
                                    bVar = null;
                                }
                                if (z) {
                                    if (z2) {
                                        i3 = (int) (j3 >> 32);
                                    } else {
                                        i3 = (sVar.o - ((int) (j3 >> 32))) - (z2 ? t1Var.b : t1Var.f7711a);
                                    }
                                    if (z2) {
                                        i4 = (sVar.o - ((int) (j3 & 4294967295L))) - (z2 ? t1Var.b : t1Var.f7711a);
                                    } else {
                                        i4 = (int) (j3 & 4294967295L);
                                    }
                                    j3 = (((long) i4) & 4294967295L) | (((long) i3) << 32);
                                }
                                long jD2 = androidx.compose.ui.unit.k.d(j3, j2);
                                if (!zM && d0VarA != null) {
                                    d0VarA.f3966m = jD2;
                                }
                                if (bVar != null) {
                                    s1.t(s1Var2, t1Var, jD2, bVar);
                                } else {
                                    s1.o(s1Var2, t1Var, jD2);
                                }
                                i6++;
                                zM = zM;
                                i5 = i9;
                                arrayList2 = arrayList3;
                                size = i10;
                                z2 = z2;
                                list = list;
                                size2 = size2;
                            }
                            i5++;
                        }
                        return Unit.f87273a;
                    }
                };
                s1Var.f7697a = true;
                function1.invoke(s1Var);
                s1Var.f7697a = false;
                ((l) obj4).f4180a.u.getValue();
                break;
            default:
                Boolean boolValueOf = Boolean.valueOf(this.b);
                a1 a1Var = new a1(this.f4193c);
                androidx.compose.foundation.text.contextmenu.b.b.c0((Context) obj4, (ResolveInfo) obj3, boolValueOf, (String) obj2, a1Var);
                ((androidx.compose.foundation.text.contextmenu.data.g) obj).close();
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(l lVar, ArrayList arrayList, boolean z, long j2, t0 t0Var) {
        this.f4194d = lVar;
        this.f4195e = arrayList;
        this.b = z;
        this.f4193c = j2;
        this.f4196f = t0Var;
    }
}
