package androidx.navigationevent;

import androidx.collection.m0;
import androidx.collection.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f11260a = kotlinx.coroutines.flow.i.a(k.f11272a);
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f11261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.collections.r f11262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.collections.r f11263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f11264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f11266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m0 f11267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m0 f11268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m0 f11269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11271m;
    public boolean n;

    public j() {
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new f());
        this.b = q0VarA;
        this.f11261c = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f11262d = new kotlin.collections.r();
        this.f11263e = new kotlin.collections.r();
        this.f11267i = v0.a();
        this.f11268j = v0.a();
        this.f11269k = v0.a();
    }

    public final void a(c cVar, h hVar, int i2) {
        m0 m0Var;
        boolean z;
        cVar.getClass();
        hVar.getClass();
        if (hVar.f11259a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(hVar);
            c cVar2 = hVar.f11259a;
            sb.append("' is already added to dispatcher ");
            sb.append(cVar2);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i2 != 0) {
            m0Var = i2 != 1 ? this.f11267i : this.f11268j;
        } else {
            m0Var = this.f11269k;
        }
        m0Var.g(hVar);
        hVar.f11259a = cVar;
        ((f) this.f11261c.f87960a.getValue()).getClass();
        if (i2 != 0) {
            z = i2 != 1 ? this.n : this.f11270l;
        } else {
            z = this.f11271m;
        }
        hVar.b(z);
    }

    public final void b() {
        boolean z;
        boolean z2;
        kotlin.collections.r rVar = this.f11262d;
        if (rVar == null || !rVar.isEmpty()) {
            Iterator it = rVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    e eVar = (e) it.next();
                    if (eVar.f11252e || eVar.f11253f) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        kotlin.collections.r rVar2 = this.f11263e;
        if (rVar2 == null || !rVar2.isEmpty()) {
            Iterator it2 = rVar2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    e eVar2 = (e) it2.next();
                    if (eVar2.f11252e || eVar2.f11253f) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        } else {
            z2 = false;
        }
        boolean z3 = z || z2;
        boolean z4 = this.f11271m != z;
        boolean z5 = this.f11270l != z2;
        boolean z6 = this.n != z3;
        if (z4) {
            m0 m0Var = this.f11269k;
            Object[] objArr = m0Var.b;
            long[] jArr = m0Var.f2166c;
            int i2 = m0Var.f2168e;
            while (i2 != Integer.MAX_VALUE) {
                int i3 = (int) ((jArr[i2] >> 31) & 2147483647L);
                ((h) objArr[i2]).b(z);
                i2 = i3;
            }
        }
        if (z5) {
            m0 m0Var2 = this.f11268j;
            Object[] objArr2 = m0Var2.b;
            long[] jArr2 = m0Var2.f2166c;
            int i4 = m0Var2.f2168e;
            while (i4 != Integer.MAX_VALUE) {
                int i5 = (int) ((jArr2[i4] >> 31) & 2147483647L);
                ((h) objArr2[i4]).b(z2);
                i4 = i5;
            }
        }
        if (z6) {
            m0 m0Var3 = this.f11267i;
            Object[] objArr3 = m0Var3.b;
            long[] jArr3 = m0Var3.f2166c;
            int i6 = m0Var3.f2168e;
            while (i6 != Integer.MAX_VALUE) {
                int i7 = (int) ((jArr3[i6] >> 31) & 2147483647L);
                ((h) objArr3[i6]).b(z3);
                i6 = i7;
            }
        }
        this.f11271m = z;
        this.f11270l = z2;
        this.n = z3;
        e eVarC = this.f11264f;
        if (eVarC == null) {
            eVarC = c(0);
        }
        d(eVarC);
    }

    public final e c(int i2) {
        Object next;
        Object next2;
        e eVar;
        Object next3;
        kotlin.collections.r rVar = this.f11263e;
        kotlin.collections.r rVar2 = this.f11262d;
        Object obj = null;
        if (i2 == -1) {
            Iterator it = rVar2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((e) next).f11252e);
            e eVar2 = (e) next;
            if (eVar2 != null) {
                return eVar2;
            }
            for (Object obj2 : rVar) {
                if (((e) obj2).f11252e) {
                    obj = obj2;
                    break;
                }
            }
            return (e) obj;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i2 + "'.").toString());
            }
            Iterator it2 = rVar2.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (!((e) next3).f11253f);
            e eVar3 = (e) next3;
            if (eVar3 != null) {
                return eVar3;
            }
            for (Object obj3 : rVar) {
                if (((e) obj3).f11253f) {
                    obj = obj3;
                    break;
                }
            }
            return (e) obj;
        }
        Iterator it3 = rVar2.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            eVar = (e) next2;
            if (eVar.f11252e) {
                break;
            }
        } while (!eVar.f11253f);
        e eVar4 = (e) next2;
        if (eVar4 != null) {
            return eVar4;
        }
        for (Object obj4 : rVar) {
            e eVar5 = (e) obj4;
            if (eVar5.f11252e || eVar5.f11253f) {
                obj = obj4;
                break;
            }
        }
        return (e) obj;
    }

    public final void d(e eVar) {
        f fVar;
        e eVarC = this.f11264f;
        if (eVarC == null) {
            eVarC = c(0);
        }
        if (Intrinsics.e(eVarC, eVar)) {
            if (eVarC == null) {
                fVar = new f();
            } else {
                ArrayList arrayList = new ArrayList();
                for (e eVar2 : this.f11262d) {
                    if (eVar2.f11252e && !eVar2.b.isEmpty()) {
                        arrayList.addAll(eVar2.b);
                    }
                }
                for (e eVar3 : this.f11263e) {
                    if (eVar3.f11252e && !eVar3.b.isEmpty()) {
                        arrayList.addAll(eVar3.b);
                    }
                }
                g gVar = eVarC.f11249a;
                List list = eVarC.f11250c;
                gVar.getClass();
                list.getClass();
                fVar = new f(gVar, arrayList, list, arrayList.size());
            }
            q0 q0Var = this.b;
            if (Intrinsics.e((f) q0Var.getValue(), fVar)) {
                return;
            }
            q0Var.getClass();
            q0Var.l(null, fVar);
            m0 m0Var = this.f11269k;
            Object[] objArr = m0Var.b;
            long[] jArr = m0Var.f2166c;
            int i2 = m0Var.f2168e;
            while (i2 != Integer.MAX_VALUE) {
                int i3 = (int) (2147483647L & (jArr[i2] >> 31));
                ((h) objArr[i2]).getClass();
                i2 = i3;
            }
            m0 m0Var2 = this.f11268j;
            Object[] objArr2 = m0Var2.b;
            long[] jArr2 = m0Var2.f2166c;
            int i4 = m0Var2.f2168e;
            while (i4 != Integer.MAX_VALUE) {
                int i5 = (int) ((jArr2[i4] >> 31) & 2147483647L);
                ((h) objArr2[i4]).getClass();
                i4 = i5;
            }
            m0 m0Var3 = this.f11267i;
            Object[] objArr3 = m0Var3.b;
            long[] jArr3 = m0Var3.f2166c;
            int i6 = m0Var3.f2168e;
            while (i6 != Integer.MAX_VALUE) {
                int i7 = (int) ((jArr3[i6] >> 31) & 2147483647L);
                ((h) objArr3[i6]).getClass();
                i6 = i7;
            }
        }
    }
}
