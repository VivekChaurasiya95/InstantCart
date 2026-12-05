package androidx.compose.ui.input.pointer;

import androidx.camera.camera2.internal.u1;
import androidx.collection.l0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.layout.c0 f7510a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0 f7514f = new l0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f7515g = new i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.collection.e0 f7516h = new androidx.collection.e0(10);

    public c(androidx.compose.ui.layout.c0 c0Var) {
        this.f7510a = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    public final void a(long j2, List list, boolean z) {
        androidx.collection.e0 e0Var;
        long[] jArr;
        h hVar;
        Object objD;
        Object obj;
        int size = list.size();
        i iVar = this.f7515g;
        i iVar2 = iVar;
        boolean z2 = true;
        int i2 = 0;
        while (true) {
            e0Var = this.f7516h;
            if (i2 >= size) {
                break;
            }
            final androidx.compose.ui.p pVar = (androidx.compose.ui.p) list.get(i2);
            if (pVar.n) {
                pVar.f7922m = new Function0<Unit>() { // from class: androidx.compose.ui.input.pointer.HitPathTracker$addHitPath$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        this.b.d(pVar);
                        return Unit.f87273a;
                    }
                };
                if (z2) {
                    androidx.compose.runtime.collection.c cVar = iVar2.f7544a;
                    Object[] objArr = cVar.f6310a;
                    int i3 = cVar.f6311c;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i4];
                        if (Intrinsics.e(((h) obj).f7535c, pVar)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    hVar = (h) obj;
                    if (hVar != null) {
                        hVar.f7541i = true;
                        hVar.f7536d.a(j2);
                        if (z) {
                            Object objD2 = e0Var.d(j2);
                            if (objD2 == null) {
                                objD2 = new l0();
                                e0Var.g(j2, objD2);
                            }
                            ((l0) objD2).a(hVar);
                        }
                    } else {
                        z2 = false;
                        hVar = new h(pVar);
                        hVar.f7536d.a(j2);
                        if (z) {
                            objD = e0Var.d(j2);
                            if (objD == null) {
                                objD = new l0();
                                e0Var.g(j2, objD);
                            }
                            ((l0) objD).a(hVar);
                        }
                        iVar2.f7544a.b(hVar);
                    }
                } else {
                    hVar = new h(pVar);
                    hVar.f7536d.a(j2);
                    if (z) {
                        objD = e0Var.d(j2);
                        if (objD == null) {
                            objD = new l0();
                            e0Var.g(j2, objD);
                        }
                        ((l0) objD).a(hVar);
                    }
                    iVar2.f7544a.b(hVar);
                }
                iVar2 = hVar;
            }
            i2++;
        }
        if (z) {
            long[] jArr2 = e0Var.b;
            Object[] objArr2 = e0Var.f2119c;
            long[] jArr3 = e0Var.f2118a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j3 = jArr3[i5];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((255 & j3) < 128) {
                                int i9 = (i5 << 3) + i8;
                                long j4 = jArr2[i9];
                                l0 l0Var = (l0) objArr2[i9];
                                androidx.compose.runtime.collection.c cVar2 = iVar.f7544a;
                                Object[] objArr3 = cVar2.f6310a;
                                int i10 = cVar2.f6311c;
                                for (int i11 = 0; i11 < i10; i11++) {
                                    ((h) objArr3[i11]).f(j4, l0Var);
                                }
                            }
                            j3 >>= i6;
                            i8++;
                            i6 = i6;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i7 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr2 = jArr;
                }
            }
        }
        e0Var.a();
    }

    public final boolean b(u1 u1Var, boolean z) {
        androidx.collection.u uVarI = u1Var.i();
        androidx.compose.ui.layout.c0 c0Var = this.f7510a;
        i iVar = this.f7515g;
        boolean zA = iVar.a(uVarI, c0Var, u1Var, z);
        androidx.compose.runtime.collection.c cVar = iVar.f7544a;
        if (!zA) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        boolean z3 = false;
        for (int i3 = 0; i3 < i2; i3++) {
            z3 = ((h) objArr[i3]).e(u1Var, z) || z3;
        }
        Object[] objArr2 = cVar.f6310a;
        int i4 = cVar.f6311c;
        boolean z4 = false;
        for (int i5 = 0; i5 < i4; i5++) {
            z4 = ((h) objArr2[i5]).d(u1Var) || z4;
        }
        iVar.b(u1Var);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.f7513e) {
            this.f7513e = false;
            l0 l0Var = this.f7514f;
            int i6 = l0Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                d((androidx.compose.ui.p) l0Var.f(i7));
            }
            l0Var.d();
        }
        if (this.f7511c) {
            this.f7511c = false;
            c();
        }
        if (this.f7512d) {
            this.f7512d = false;
            iVar.f7544a.g();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.f7511c = true;
            return;
        }
        i iVar = this.f7515g;
        androidx.compose.runtime.collection.c cVar = iVar.f7544a;
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            ((h) objArr[i3]).c();
        }
        if (this.f7512d) {
            this.f7512d = true;
        } else {
            iVar.f7544a.g();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(androidx.compose.ui.p pVar) {
        if (this.b) {
            this.f7513e = true;
            this.f7514f.a(pVar);
            return;
        }
        i iVar = this.f7515g;
        l0 l0Var = iVar.b;
        l0Var.d();
        l0Var.a(iVar);
        while (l0Var.i()) {
            i iVar2 = (i) l0Var.k(l0Var.b - 1);
            int i2 = 0;
            while (true) {
                androidx.compose.runtime.collection.c cVar = iVar2.f7544a;
                if (i2 < cVar.f6311c) {
                    h hVar = (h) cVar.f6310a[i2];
                    if (Intrinsics.e(hVar.f7535c, pVar)) {
                        iVar2.f7544a.j(hVar);
                        hVar.c();
                    } else {
                        l0Var.a(hVar);
                        i2++;
                    }
                }
            }
        }
    }
}
