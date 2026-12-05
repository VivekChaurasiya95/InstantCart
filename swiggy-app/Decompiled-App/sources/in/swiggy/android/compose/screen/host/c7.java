package in.swiggy.android.compose.screen.host;

import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c7 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34725a;
    public final /* synthetic */ j1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f34726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f34727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f34728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f34729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f34730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f34732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f34733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f34734k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f34735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f34736m;
    public final /* synthetic */ float n;
    public final /* synthetic */ float o;
    public final /* synthetic */ float p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ androidx.compose.runtime.internal.f r;
    public final /* synthetic */ androidx.compose.runtime.y2 s;
    public final /* synthetic */ androidx.compose.runtime.y2 t;
    public final /* synthetic */ androidx.compose.runtime.h1 u;
    public final /* synthetic */ androidx.compose.runtime.y2 v;
    public final /* synthetic */ androidx.compose.runtime.y2 w;
    public final /* synthetic */ androidx.compose.runtime.y2 x;

    public /* synthetic */ c7(j1 j1Var, androidx.compose.foundation.lazy.grid.y yVar, q7 q7Var, boolean z, boolean z2, boolean z3, androidx.compose.runtime.y2 y2Var, in.swiggy.android.widget.compose.factory.a aVar, boolean z4, boolean z5, int i2, boolean z6, float f2, float f3, float f4, boolean z7, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.y2 y2Var2, androidx.compose.runtime.y2 y2Var3, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.y2 y2Var4, androidx.compose.runtime.y2 y2Var5, androidx.compose.runtime.y2 y2Var6, int i3) {
        this.f34725a = i3;
        switch (i3) {
            case 1:
                this.b = j1Var;
                this.f34726c = yVar;
                this.f34727d = q7Var;
                this.f34728e = z;
                this.f34729f = z2;
                this.f34730g = z3;
                this.f34731h = y2Var;
                this.f34732i = aVar;
                this.f34733j = z4;
                this.f34734k = z5;
                this.f34735l = i2;
                this.f34736m = z6;
                this.n = f2;
                this.o = f3;
                break;
            default:
                this.b = j1Var;
                this.f34726c = yVar;
                this.f34727d = q7Var;
                this.f34728e = z;
                this.f34729f = z2;
                this.f34730g = z3;
                this.f34731h = y2Var;
                this.f34732i = aVar;
                this.f34733j = z4;
                this.f34734k = z5;
                this.f34735l = i2;
                this.f34736m = z6;
                this.n = f2;
                this.o = f3;
                break;
        }
        this.p = f4;
        this.q = z7;
        this.r = fVar;
        this.s = y2Var2;
        this.t = y2Var3;
        this.u = h1Var;
        this.v = y2Var4;
        this.w = y2Var5;
        this.x = y2Var6;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x03f3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jA;
        Object failure;
        androidx.compose.ui.n nVar;
        Object obj3;
        n7 n7Var;
        ?? r8;
        boolean z;
        boolean z2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.foundation.layout.w wVar;
        boolean z4;
        boolean z5;
        Object obj4;
        boolean z6;
        ?? r5;
        androidx.compose.runtime.i0 i0Var2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object landingCollectionScreenKt$LandingCollectionScreen$8$1$1$1$1;
        switch (this.f34725a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.y2 y2Var = this.f34731h;
                    String str = ((o) y2Var.getValue()).b;
                    if (((o) y2Var.getValue()).f35317a) {
                        i0Var3.j0(-319965637);
                        i0Var3.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        jA = wVar2.r0();
                        i0Var3.s(false);
                    } else if (str != null) {
                        i0Var3.j0(-319960710);
                        try {
                            kotlin.k kVar = Result.b;
                            failure = new androidx.compose.ui.graphics.a0(in.swiggy.android.listingkit.e.O(str));
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        i0Var3.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        Object a0Var = new androidx.compose.ui.graphics.a0(wVar3.Q1());
                        if (failure instanceof Result.Failure) {
                            failure = a0Var;
                        }
                        i0Var3.s(false);
                        jA = ((androidx.compose.ui.graphics.a0) failure).f7017a;
                    } else {
                        i0Var3.j0(-319957735);
                        i0Var3.j0(468356887);
                        jA = com.airbnb.lottie.compose.a.a(i0Var3, false, (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                    }
                    j1 j1Var = this.b;
                    androidx.compose.foundation.lazy.grid.y yVar = this.f34726c;
                    q7 q7Var = this.f34727d;
                    boolean z13 = this.f34728e;
                    boolean z14 = this.f34729f;
                    boolean z15 = this.f34730g;
                    j7.d(j1Var, yVar, q7Var, z13, z14, z15, i0Var3, 0);
                    androidx.compose.runtime.i0 i0Var4 = i0Var3;
                    androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function0);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.y2 y2Var2 = this.s;
                    in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) y2Var2.getValue();
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    in.swiggy.android.widget.compose.factory.a aVar = this.f34732i;
                    boolean z16 = this.f34733j;
                    boolean z17 = this.f34734k;
                    n7 n7Var2 = n7.f35304a;
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3660a;
                    if (h0Var != null) {
                        i0Var4.j0(-464698770);
                        in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) y2Var2.getValue();
                        if (h0Var2 == null) {
                            com.google.gson.internal.c.t("Required value was null.");
                            return null;
                        }
                        j7.i(h0Var2, aVar, i0Var4, 64);
                        if (z15 && z16) {
                            i0Var4.j0(-464470610);
                            boolean zI = i0Var4.i(j1Var);
                            Object objU = i0Var4.U();
                            if (zI || objU == w0Var) {
                                landingCollectionScreenKt$LandingCollectionScreen$8$1$1$1$1 = new LandingCollectionScreenKt$LandingCollectionScreen$8$1$1$1$1(0, j1Var, j1.class, "onBackPressed", "onBackPressed()V", 0);
                                i0Var4.t0(landingCollectionScreenKt$LandingCollectionScreen$8$1$1$1$1);
                            } else {
                                landingCollectionScreenKt$LandingCollectionScreen$8$1$1$1$1 = objU;
                            }
                            z10 = z16;
                            j7.b((Function0) ((kotlin.reflect.f) landingCollectionScreenKt$LandingCollectionScreen$8$1$1$1$1), z17, 16.0f, 12.0f, i0Var4, 27654, 0);
                            z11 = z17;
                            z12 = false;
                        } else {
                            z10 = z16;
                            z11 = z17;
                            n7Var2 = n7Var2;
                            w0Var = w0Var;
                            z12 = false;
                            i0Var4.j0(-475767072);
                        }
                        i0Var4.s(z12);
                        i0Var4.s(z12);
                        wVar = wVar4;
                        obj3 = w0Var;
                        n7Var = n7Var2;
                        nVar = nVar2;
                        z = z11;
                        z2 = z10;
                        r5 = z12;
                        i0Var2 = i0Var4;
                    } else if (z14) {
                        i0Var4.j0(-464069811);
                        com.payu.otpparser.d.i(((Boolean) this.t.getValue()).booleanValue() ? j1Var.j2 : j1Var.C, null, i0Var4, 0);
                        if (z15 && z16) {
                            i0Var4.j0(-463725370);
                            boolean zI2 = i0Var4.i(j1Var);
                            Object objU2 = i0Var4.U();
                            if (zI2 || objU2 == w0Var) {
                                LandingCollectionScreenKt$LandingCollectionScreen$8$1$1$2$1 landingCollectionScreenKt$LandingCollectionScreen$8$1$1$2$1 = new LandingCollectionScreenKt$LandingCollectionScreen$8$1$1$2$1(0, j1Var, j1.class, "aipAwareOnBackPressed", "aipAwareOnBackPressed()V", 0);
                                i0Var4.t0(landingCollectionScreenKt$LandingCollectionScreen$8$1$1$2$1);
                                objU2 = landingCollectionScreenKt$LandingCollectionScreen$8$1$1$2$1;
                            }
                            obj4 = w0Var;
                            j7.b((Function0) ((kotlin.reflect.f) objU2), z17, 16.0f, 12.0f, i0Var4, 27654, 0);
                            z5 = z17;
                            z6 = false;
                        } else {
                            z5 = z17;
                            obj4 = w0Var;
                            z6 = false;
                            i0Var4.j0(-475767072);
                        }
                        i0Var4.s(z6);
                        i0Var4.s(z6);
                        r5 = z6;
                        nVar = nVar2;
                        n7Var = n7Var2;
                        z = z5;
                        z2 = z16;
                        wVar = wVar4;
                        obj3 = obj4;
                        i0Var2 = i0Var4;
                    } else {
                        i0Var4.j0(-463275560);
                        int i2 = this.f34735l;
                        int i3 = z15 ? i2 : 0;
                        int i4 = z15 ? i2 : 0;
                        androidx.compose.ui.graphics.a0 a0Var2 = new androidx.compose.ui.graphics.a0(jA);
                        boolean z18 = this.f34736m;
                        float f2 = this.n;
                        androidx.compose.foundation.layout.c2 c2VarC = z18 ? androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13) : androidx.compose.foundation.layout.k.a();
                        if (z18 == 0) {
                            f2 = this.o;
                        }
                        Object objU3 = i0Var4.U();
                        int i5 = i3;
                        androidx.compose.runtime.h1 h1Var = this.u;
                        if (objU3 == w0Var) {
                            objU3 = new t6(1, h1Var);
                            i0Var4.t0(objU3);
                        }
                        nVar = nVar2;
                        obj3 = w0Var;
                        float f3 = f2;
                        n7Var = n7Var2;
                        g4.a(j1Var, aVar, yVar, null, i5, i4, a0Var2, c2VarC, f3, (Function1) objU3, i0Var4, 805306432);
                        androidx.compose.runtime.i0 i0Var5 = i0Var4;
                        j1Var = j1Var;
                        in.swiggy.android.viewmodelfactoryutils.f fVar = j1Var.L2;
                        if (z13 && z17) {
                            i0Var5.j0(-462285079);
                            int i6 = fVar.f68431f;
                            boolean zI3 = i0Var5.i(j1Var);
                            Object objU4 = i0Var5.U();
                            if (zI3 || objU4 == obj3) {
                                objU4 = new y0(j1Var, 15);
                                i0Var5.t0(objU4);
                            }
                            r8 = 0;
                            k.a.f(i6, (Function0) objU4, null, i0Var5, 0);
                        } else {
                            r8 = 0;
                            i0Var5.j0(-475767072);
                        }
                        i0Var5.s(r8);
                        if (!z13 || z17) {
                            i0Var5.j0(-475767072);
                        } else {
                            i0Var5.j0(-461853187);
                            k.a.e(fVar, null, i0Var5, r8);
                        }
                        i0Var5.s(r8);
                        if (z15) {
                            i0Var5.j0(-461700946);
                            j7.c(j1Var, yVar, this.p, z17, ((Boolean) h1Var.getValue()).booleanValue(), z16, (q0) this.v.getValue(), (f5) this.w.getValue(), z18, i0Var5, 6);
                            j1Var = j1Var;
                            z = z17;
                            z2 = z16;
                            i0Var = i0Var5;
                            z3 = false;
                        } else {
                            z = z17;
                            z2 = z16;
                            z3 = false;
                            i0Var5.j0(-475767072);
                            i0Var = i0Var5;
                        }
                        i0Var.s(z3);
                        if (z13 || z14 || !Intrinsics.e(q7Var, n7Var)) {
                            wVar = wVar4;
                            z4 = false;
                            i0Var.j0(-475767072);
                        } else {
                            androidx.compose.runtime.y2 y2Var3 = this.x;
                            if (((in.swiggy.matchhours.ui.compose.i) y2Var3.getValue()).f85290a != null) {
                                i0Var.j0(-460773674);
                                wVar = wVar4;
                                in.swiggy.matchhours.ui.compose.h.c((in.swiggy.matchhours.ui.compose.i) y2Var3.getValue(), j1Var.Y, androidx.compose.foundation.layout.z2.k(wVar.a(nVar, androidx.compose.ui.b.f6886i)), i0Var, 8);
                                z4 = false;
                            } else {
                                wVar = wVar4;
                                z4 = false;
                                i0Var.j0(-475767072);
                            }
                        }
                        i0Var.s(z4);
                        i0Var.s(z4);
                        r5 = z4;
                        i0Var2 = i0Var;
                    }
                    if (Intrinsics.e(q7Var, n7Var)) {
                        i0Var2.j0(-1123226682);
                        i0Var2.s(r5);
                    } else if (Intrinsics.e(q7Var, o7.f35328a)) {
                        i0Var2.j0(-1123224849);
                        kc.d(z15 ? androidx.compose.foundation.layout.z2.m(nVar) : nVar, i0Var2, r5);
                        i0Var2.s(r5);
                    } else if (Intrinsics.e(q7Var, m7.f35241a)) {
                        i0Var2.j0(-1123218785);
                        s0.d(null, i0Var2, r5);
                        i0Var2.s(r5);
                    } else {
                        if (!(q7Var instanceof p7)) {
                            throw defpackage.w.y(-1123228358, i0Var2, false);
                        }
                        i0Var2.j0(-1123215945);
                        p7 p7Var = (p7) q7Var;
                        j7.h(p7Var.f35363c, p7Var.f35362a, p7Var.b, null, i0Var2, 0);
                        i0Var2.s(false);
                    }
                    if (Intrinsics.e(q7Var, n7Var) || !z15 || !z2 || z13 || z14) {
                        z7 = z;
                        z8 = false;
                        i0Var2.j0(-475767072);
                    } else {
                        i0Var2.j0(-459259076);
                        boolean zI4 = i0Var2.i(j1Var);
                        Object objU5 = i0Var2.U();
                        if (zI4 || objU5 == obj3) {
                            LandingCollectionScreenKt$LandingCollectionScreen$8$1$1$5$1 landingCollectionScreenKt$LandingCollectionScreen$8$1$1$5$1 = new LandingCollectionScreenKt$LandingCollectionScreen$8$1$1$5$1(0, j1Var, j1.class, "aipAwareOnBackPressed", "aipAwareOnBackPressed()V", 0);
                            i0Var2.t0(landingCollectionScreenKt$LandingCollectionScreen$8$1$1$5$1);
                            objU5 = landingCollectionScreenKt$LandingCollectionScreen$8$1$1$5$1;
                        }
                        Function0 function1 = (Function0) ((kotlin.reflect.f) objU5);
                        z7 = z;
                        j7.b(function1, z7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var2, 6, 12);
                        z8 = false;
                    }
                    i0Var2.s(z8);
                    androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(wVar.a(nVar, androidx.compose.ui.b.f6885h), 1.0f);
                    WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.z2.n(qVarE, com.moengage.core.internal.utils.a.q(i0Var2).f3696e), z7 ? androidx.compose.ui.graphics.a0.b : androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), i0Var2, 0);
                    if (z13 || z14 || this.q || !Intrinsics.e(q7Var, n7Var)) {
                        z9 = false;
                        i0Var2.j0(-475767072);
                    } else {
                        i0Var2.j0(-458447992);
                        this.r.invoke(wVar, i0Var2, 6);
                        z9 = false;
                    }
                    i0Var2.s(z9);
                    i0Var2.s(true);
                    break;
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var6.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(-742231576, new c7(this.b, this.f34726c, this.f34727d, this.f34728e, this.f34729f, this.f34730g, this.f34731h, this.f34732i, this.f34733j, this.f34734k, this.f34735l, this.f34736m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, 0), i0Var6), i0Var6, 48, 1);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
        }
    }
}
