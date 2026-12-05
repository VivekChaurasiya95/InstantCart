package androidx.compose.ui.spatial;

import androidx.collection.b0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.i0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.p;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8288a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f8289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f8290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8293g = Long.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f8294h;

    public d(e eVar, int i2, p pVar, Function1 function1) {
        this.f8294h = eVar;
        this.f8288a = i2;
        this.b = pVar;
        this.f8289c = function1;
    }

    public final void a(long j2, long j3, long j4, long j5, float[] fArr) {
        c cVarS = in.swiggy.android.commons.utils.c.S(j2, j3, j4, j5, this.f8294h.f8299f, this.b, fArr);
        if (cVarS == null) {
            return;
        }
        this.f8289c.invoke(cVarS);
    }

    public final void b() {
        e eVar = this.f8294h;
        b0 b0Var = eVar.f8295a;
        int i2 = this.f8288a;
        d dVar = (d) b0Var.g(i2);
        if (dVar != null) {
            if (dVar == this) {
                d dVar2 = this.f8290d;
                this.f8290d = null;
                if (dVar2 == null) {
                    f0 f0VarJ = k.j(this.b.f7911a);
                    if (f0VarJ.f7807g) {
                        i0.a(f0VarJ).getRectManager().b.i(f0VarJ.b, false);
                        return;
                    }
                    return;
                }
                int iD = b0Var.d(i2);
                Object[] objArr = b0Var.f2179c;
                Object obj = objArr[iD];
                b0Var.b[iD] = i2;
                objArr[iD] = dVar2;
                return;
            }
            int iD2 = b0Var.d(i2);
            Object[] objArr2 = b0Var.f2179c;
            Object obj2 = objArr2[iD2];
            b0Var.b[iD2] = i2;
            objArr2[iD2] = dVar;
            while (true) {
                d dVar3 = dVar.f8290d;
                if (dVar3 == null) {
                    break;
                }
                if (dVar3 == this) {
                    dVar.f8290d = this.f8290d;
                    this.f8290d = null;
                    return;
                }
                dVar = dVar3;
            }
        }
        d dVar4 = eVar.b;
        if (dVar4 == this) {
            eVar.b = dVar4.f8290d;
            this.f8290d = null;
            return;
        }
        d dVar5 = dVar4 != null ? dVar4.f8290d : null;
        while (true) {
            d dVar6 = dVar4;
            dVar4 = dVar5;
            if (dVar4 == null) {
                return;
            }
            if (dVar4 == this) {
                if (dVar6 != null) {
                    dVar6.f8290d = dVar4.f8290d;
                }
                this.f8290d = null;
                return;
            }
            dVar5 = dVar4.f8290d;
        }
    }
}
