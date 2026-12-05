package androidx.compose.foundation.lazy.layout;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f3972a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.b0 f3973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.c0 f3974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.z f3975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.b0 f3976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3983m;
    public boolean n;
    public int o;

    public f(y yVar, boolean z) {
        this.f3972a = yVar;
        this.b = z;
        androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
        this.f3973c = new androidx.collection.b0();
        this.f3974d = new androidx.collection.c0();
        int i2 = androidx.collection.m.f2164a;
        this.f3975e = new androidx.collection.z();
        this.f3976f = new androidx.collection.b0();
        this.f3978h = -1;
        this.f3980j = Integer.MAX_VALUE;
        this.f3981k = Integer.MIN_VALUE;
    }

    public final int f(g gVar, int i2, boolean z) {
        List list;
        List list2;
        androidx.collection.b0 b0Var = this.f3976f;
        if (b0Var.a(i2)) {
            Object objB = b0Var.b(i2);
            objB.getClass();
            return ((i) objB).b;
        }
        androidx.collection.b0 b0Var2 = this.f3973c;
        int i3 = 0;
        if (b0Var2.a(i2)) {
            if (!z || (list2 = (List) b0Var2.b(i2)) == null) {
                return -1;
            }
            int size = list2.size();
            while (i3 < size) {
                ((b1) list2.get(i3)).a();
                i3++;
            }
            return -1;
        }
        b0Var2.i(i2, gVar.g(i2, new e(this, gVar, 0)));
        if (!z || (list = (List) b0Var2.b(i2)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (i3 < size2) {
            ((b1) list.get(i3)).a();
            i3++;
        }
        return -1;
    }

    public final boolean g() {
        return (this.f3980j == Integer.MAX_VALUE || this.f3981k == Integer.MIN_VALUE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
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
    public final void h(g gVar, int i2, int i3) {
        int i4;
        androidx.collection.b0 b0Var = this.f3976f;
        i iVar = (i) b0Var.b(i2);
        h hVar = i.f3998c;
        if (iVar != null) {
            iVar.b = i3;
            iVar.f3999a = hVar;
        } else {
            iVar = new i();
            iVar.f3999a = hVar;
            iVar.b = i3;
        }
        b0Var.i(i2, iVar);
        if (i2 > this.f3981k) {
            this.f3981k = i2;
            this.f3983m -= i3;
        } else if (i2 < this.f3980j) {
            this.f3980j = i2;
            this.f3982l -= i3;
        }
        if (Math.signum(this.f3977g) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (this.f3983m > 0) {
                i4 = this.f3981k + 1;
            } else {
                i4 = -1;
            }
        } else if (Math.signum(this.f3977g) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.f3982l <= 0) {
            i4 = -1;
        } else {
            i4 = this.f3980j - 1;
        }
        if (i4 > 0 && gVar.o(i4) != -1 && gVar.o(i4) < this.o) {
            this.f3973c.i(i4, gVar.g(i4, new e(this, gVar, 1)));
        }
        n();
    }

    public final void i(g gVar, int i2, int i3, int i4, int i5, int i6, float f2, boolean z) {
        int i7;
        boolean z2 = Math.signum(f2) == Math.signum(this.f3977g);
        if (!z) {
            if (!z2 || this.n) {
                this.f3982l = i4 - i6;
                this.f3980j = i2;
            } else {
                int iB = kotlin.math.c.b(Math.abs(f2)) + this.f3982l;
                int i8 = i4 - i6;
                if (iB > i8) {
                    iB = i8;
                }
                this.f3982l = iB;
            }
            while (this.f3982l > 0 && (i7 = this.f3980j) > 0) {
                int iF = f(gVar, this.f3980j - 1, i7 + (-1) == i2 + (-1) && ((f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) != 0) && Math.abs(f2) >= ((float) i6));
                if (iF == -1) {
                    return;
                }
                this.f3980j--;
                this.f3982l -= iF;
            }
            return;
        }
        if (!z2 || this.n) {
            this.f3983m = i4 - i5;
            this.f3981k = i3;
        } else {
            int iB2 = kotlin.math.c.b(Math.abs(f2)) + this.f3983m;
            int i9 = i4 - i5;
            if (iB2 > i9) {
                iB2 = i9;
            }
            this.f3983m = iB2;
        }
        while (this.f3983m > 0 && gVar.o(this.f3981k) != -1 && gVar.o(this.f3981k) < this.o - 1) {
            int iF2 = f(gVar, this.f3981k + 1, this.f3981k + 1 == i3 + 1 && ((f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) != 0) && Math.abs(f2) >= ((float) i5));
            if (iF2 == -1) {
                return;
            }
            this.f3981k++;
            this.f3983m -= iF2;
        }
    }

    public final void j(g gVar, float f2) {
        int i2;
        int i3;
        n();
        boolean zA = gVar.a();
        y yVar = this.f3972a;
        if (zA) {
            int iA = gVar.getDensity() != null ? yVar.a(gVar.t()) : 0;
            this.o = gVar.w();
            int iH = gVar.h();
            int iP = gVar.p();
            int iW = gVar.w();
            int iR = gVar.r();
            int iU = gVar.u();
            androidx.collection.b0 b0Var = this.f3976f;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                this.f3982l = iA - iR;
                this.f3980j = iH;
                while (this.f3982l > 0 && (i3 = this.f3980j) > 0 && b0Var.a(i3 - 1)) {
                    Object objB = b0Var.b(this.f3980j - 1);
                    objB.getClass();
                    int i4 = ((i) objB).b;
                    this.f3980j--;
                    this.f3982l -= i4;
                }
                l(0, this.f3980j - 1);
            } else {
                this.f3983m = iA - iU;
                this.f3981k = iP;
                while (this.f3983m > 0 && (i2 = this.f3981k) < iW - 1 && b0Var.a(i2 + 1)) {
                    Object objB2 = b0Var.b(this.f3981k + 1);
                    objB2.getClass();
                    int i5 = ((i) objB2).b;
                    this.f3981k++;
                    this.f3983m -= i5;
                }
                l(this.f3981k + 1, iW - 1);
            }
        }
        if (gVar.a()) {
            int iB = gVar.getDensity() != null ? yVar.b(gVar.t()) : 0;
            int iH2 = gVar.h();
            int iP2 = gVar.p();
            int iR2 = gVar.r();
            boolean z = false;
            int iU2 = gVar.u();
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z = true;
            }
            i(gVar, iH2, iP2, iB, iU2, iR2, f2, z);
        }
        this.f3977g = f2;
        n();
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
    public final void k(g gVar) {
        f fVar;
        g gVar2;
        boolean z = this.f3979i;
        y yVar = this.f3972a;
        if (!z && this.b) {
            if ((gVar.getDensity() != null ? yVar.b(gVar.t()) : 0) != 0) {
                this.n = true;
            }
            this.f3979i = true;
        }
        int i2 = this.f3978h;
        if (i2 != -1 && i2 != gVar.w()) {
            this.n = true;
            if (gVar.a()) {
                int i3 = this.f3980j;
                if (i3 < 0) {
                    i3 = 0;
                }
                this.f3980j = i3;
                int iZ = gVar.z();
                if (iZ != -1) {
                    int i4 = this.f3981k;
                    if (i4 <= iZ) {
                        iZ = i4;
                    }
                    this.f3981k = iZ;
                }
                if (this.f3977g <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    l(gVar.p(), this.o - 1);
                } else {
                    l(0, gVar.h());
                }
            }
        }
        this.o = gVar.w();
        if (gVar.a()) {
            int iN = gVar.n();
            for (int i5 = 0; i5 < iN; i5++) {
                int iM = gVar.m(i5);
                Object objA = gVar.A(i5);
                int iS = gVar.s(i5);
                if (iM != -1) {
                    androidx.collection.b0 b0Var = this.f3976f;
                    if (b0Var.a(iM)) {
                        Object objB = b0Var.b(iM);
                        objB.getClass();
                        int i6 = ((i) objB).b;
                        Object objB2 = b0Var.b(iM);
                        objB2.getClass();
                        Object obj = ((i) objB2).f3999a;
                        if (i6 != iS || !Intrinsics.e(obj, objA)) {
                            this.n = true;
                        }
                    }
                    i iVar = (i) b0Var.b(iM);
                    if (iVar != null) {
                        iVar.b = iS;
                        iVar.f3999a = objA;
                    } else {
                        iVar = new i();
                        iVar.f3999a = objA;
                        iVar.b = iS;
                    }
                    b0Var.i(iM, iVar);
                    this.f3980j = Math.min(this.f3980j, iM);
                    this.f3981k = Math.max(this.f3981k, iM);
                    List list = (List) this.f3973c.g(iM);
                    if (list != null) {
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((b1) list.get(i7)).cancel();
                        }
                    }
                }
            }
            if (this.n) {
                boolean z2 = this.f3977g <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (gVar.a()) {
                    fVar = this;
                    gVar2 = gVar;
                    fVar.i(gVar2, gVar.h(), gVar.p(), gVar.getDensity() != null ? yVar.b(gVar.t()) : 0, gVar.u(), gVar.r(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2);
                } else {
                    fVar = this;
                    gVar2 = gVar;
                }
                fVar.n = false;
            } else {
                fVar = this;
                gVar2 = gVar;
            }
        } else {
            fVar = this;
            gVar2 = gVar;
            fVar.m();
        }
        fVar.f3978h = gVar2.w();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00f5 A[EDGE_INSN: B:102:0x00f5->B:59:0x00f5 BREAK  A[LOOP:4: B:45:0x00c1->B:58:0x00f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[LOOP:0: B:5:0x0020->B:18:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2 A[LOOP:4: B:45:0x00c1->B:58:0x00f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0063 A[EDGE_INSN: B:88:0x0063->B:20:0x0063 BREAK  A[LOOP:0: B:5:0x0020->B:18:0x0056], SYNTHETIC] */
    public final void l(int i2, int i3) {
        char c2;
        long j2;
        long j3;
        long j4;
        char c3;
        int[] iArr;
        long[] jArr;
        int i4;
        char c4;
        int i5;
        androidx.collection.c0 c0Var = this.f3974d;
        c0Var.b();
        androidx.collection.b0 b0Var = this.f3973c;
        int[] iArr2 = b0Var.b;
        long[] jArr2 = b0Var.f2178a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i6 = 0;
            j2 = 128;
            j3 = 255;
            while (true) {
                long j5 = jArr2[i6];
                c2 = 7;
                j4 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i6 != length) {
                        break;
                        break;
                    }
                    i6++;
                } else {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j5 & 255) < 128 && i2 <= (i5 = iArr2[(i6 << 3) + i8]) && i5 <= i3) {
                            c0Var.a(i5);
                        }
                        j5 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    } else if (i6 != length) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
        } else {
            c2 = 7;
            j2 = 128;
            j3 = 255;
            j4 = -9187201950435737472L;
        }
        androidx.collection.z zVar = this.f3975e;
        int[] iArr3 = zVar.b;
        long[] jArr3 = zVar.f2212a;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            int i9 = 0;
            while (true) {
                long j6 = jArr3[i9];
                if ((((~j6) << c2) & j6 & j4) != j4) {
                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j6 & j3) < j2) {
                            c4 = c2;
                            int i12 = iArr3[(i9 << 3) + i11];
                            if (i2 <= i12 && i12 <= i3) {
                                c0Var.a(i12);
                            }
                        } else {
                            c4 = c2;
                        }
                        j6 >>= 8;
                        i11++;
                        c2 = c4;
                    }
                    c3 = c2;
                    if (i10 != 8) {
                        break;
                    }
                } else {
                    c3 = c2;
                }
                if (i9 == length2) {
                    break;
                }
                i9++;
                c2 = c3;
            }
        } else {
            c3 = c2;
        }
        androidx.collection.b0 b0Var2 = this.f3976f;
        int[] iArr4 = b0Var2.b;
        long[] jArr4 = b0Var2.f2178a;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i13 = 0;
            while (true) {
                long j7 = jArr4[i13];
                if ((((~j7) << c3) & j7 & j4) == j4) {
                    if (i13 != length3) {
                        break;
                        break;
                    }
                    i13++;
                } else {
                    int i14 = 8 - ((~(i13 - length3)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j7 & j3) < j2 && i2 <= (i4 = iArr4[(i13 << 3) + i15]) && i4 <= i3) {
                            c0Var.a(i4);
                        }
                        j7 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    } else if (i13 != length3) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        int[] iArr5 = c0Var.b;
        long[] jArr5 = c0Var.f2106a;
        int length4 = jArr5.length - 2;
        if (length4 < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            long j8 = jArr5[i16];
            if ((((~j8) << c3) & j8 & j4) != j4) {
                int i17 = 8 - ((~(i16 - length4)) >>> 31);
                int i18 = 0;
                while (i18 < i17) {
                    if ((j8 & j3) < j2) {
                        int i19 = iArr5[(i16 << 3) + i18];
                        List list = (List) b0Var.g(i19);
                        if (list != null) {
                            int size = list.size();
                            for (int i20 = 0; i20 < size; i20++) {
                                ((b1) list.get(i20)).cancel();
                            }
                        }
                        int iC = zVar.c(i19);
                        if (iC >= 0) {
                            zVar.f2215e--;
                            long[] jArr6 = zVar.f2212a;
                            int i21 = zVar.f2214d;
                            int i22 = iC >> 3;
                            int i23 = (iC & 7) << 3;
                            long j9 = (jArr6[i22] & (~(j3 << i23))) | (254 << i23);
                            jArr6[i22] = j9;
                            jArr6[(((iC - 7) & i21) + (i21 & 7)) >> 3] = j9;
                        }
                        b0Var2.g(i19);
                    } else {
                        iArr5 = iArr5;
                        jArr5 = jArr5;
                    }
                    j8 >>= 8;
                    i18++;
                    iArr5 = iArr5;
                    jArr5 = jArr5;
                }
                iArr = iArr5;
                jArr = jArr5;
                if (i17 != 8) {
                    return;
                }
            } else {
                iArr = iArr5;
                jArr = jArr5;
            }
            if (i16 == length4) {
                return;
            }
            i16++;
            iArr5 = iArr;
            jArr5 = jArr;
        }
    }

    public final void m() {
        this.f3980j = Integer.MAX_VALUE;
        this.f3981k = Integer.MIN_VALUE;
        this.f3982l = 0;
        this.f3983m = 0;
        this.n = false;
        this.f3975e.a();
        this.f3976f.c();
        androidx.collection.b0 b0Var = this.f3973c;
        long[] jArr = b0Var.f2178a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        int i6 = b0Var.b[i5];
                        List list = (List) b0Var.f2179c[i5];
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((b1) list.get(i7)).cancel();
                        }
                        b0Var.h(i5);
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void n() {
        androidx.camera.camera2.internal.compat.a.v(this.f3982l, "prefetchWindowStartExtraSpace");
        androidx.camera.camera2.internal.compat.a.v(this.f3983m, "prefetchWindowEndExtraSpace");
        androidx.camera.camera2.internal.compat.a.v(this.f3980j, "prefetchWindowStartIndex");
        androidx.camera.camera2.internal.compat.a.v(this.f3981k, "prefetchWindowEndIndex");
    }
}
