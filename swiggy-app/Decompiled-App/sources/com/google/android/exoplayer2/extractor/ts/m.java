package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f17638l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.b f17639a;
    public final com.bumptech.glide.util.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f17640c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f17641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f17642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f17643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17648k;

    public m(in.swiggy.android.web.intentChooser.b bVar) {
        this.f17639a = bVar;
        k kVar = new k();
        kVar.f17630e = new byte[128];
        this.f17641d = kVar;
        this.f17648k = -9223372036854775807L;
        this.f17642e = new u(178);
        this.b = new com.bumptech.glide.util.a();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        com.google.android.exoplayer2.util.b.c(this.f17640c);
        k kVar = this.f17641d;
        kVar.f17627a = false;
        kVar.f17628c = 0;
        kVar.b = 0;
        l lVar = this.f17643f;
        if (lVar != null) {
            lVar.b = false;
            lVar.f17632c = false;
            lVar.f17633d = false;
            lVar.f17634e = -1;
        }
        u uVar = this.f17642e;
        if (uVar != null) {
            uVar.c();
        }
        this.f17644g = 0L;
        this.f17648k = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0229  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) {
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        float f2;
        com.google.android.exoplayer2.util.c.j(this.f17643f);
        com.google.android.exoplayer2.util.c.j(this.f17646i);
        int i6 = aVar.b;
        int i7 = aVar.f15603c;
        byte[] bArr = aVar.f15602a;
        this.f17644g += (long) aVar.a();
        this.f17646i.c(aVar.a(), aVar);
        while (true) {
            int iE = com.google.android.exoplayer2.util.b.e(bArr, i6, i7, this.f17640c);
            k kVar = this.f17641d;
            u uVar = this.f17642e;
            if (iE == i7) {
                if (!this.f17647j) {
                    kVar.a(i6, bArr, i7);
                }
                this.f17643f.a(i6, bArr, i7);
                if (uVar != null) {
                    uVar.a(i6, bArr, i7);
                    return;
                }
                return;
            }
            int i8 = iE + 3;
            byte b = aVar.f15602a[i8];
            int i9 = b & 255;
            int i10 = iE - i6;
            if (this.f17647j) {
                i2 = i7;
                i3 = i8;
            } else {
                if (i10 > 0) {
                    kVar.a(i6, bArr, iE);
                }
                int i11 = i10 < 0 ? -i10 : 0;
                int i12 = kVar.b;
                if (i12 != 0) {
                    i2 = i7;
                    if (i12 == 1) {
                        i3 = i8;
                        i5 = 0;
                        if (i9 != 181) {
                            LogInstrumentation.w("H263Reader", "Unexpected start code value");
                            kVar.f17627a = false;
                            kVar.f17628c = 0;
                            kVar.b = 0;
                        } else {
                            kVar.b = 2;
                        }
                    } else if (i12 != 2) {
                        i3 = i8;
                        if (i12 != 3) {
                            if (i12 != 4) {
                                kotlinx.io.a.z();
                                return;
                            }
                            if (i9 == 179 || i9 == 181) {
                                kVar.f17628c -= i11;
                                kVar.f17627a = false;
                                com.google.android.exoplayer2.extractor.v vVar = this.f17646i;
                                int i13 = kVar.f17629d;
                                String str = this.f17645h;
                                str.getClass();
                                byte[] bArrCopyOf = Arrays.copyOf(kVar.f17630e, kVar.f17628c);
                                com.google.android.exoplayer2.extractor.x xVar = new com.google.android.exoplayer2.extractor.x(bArrCopyOf, bArrCopyOf.length);
                                xVar.s(i13);
                                xVar.s(4);
                                xVar.q();
                                xVar.r(8);
                                if (xVar.h()) {
                                    xVar.r(4);
                                    xVar.r(3);
                                }
                                int i14 = xVar.i(4);
                                if (i14 == 15) {
                                    int i15 = xVar.i(8);
                                    int i16 = xVar.i(8);
                                    if (i16 == 0) {
                                        LogInstrumentation.w("H263Reader", "Invalid aspect ratio");
                                        f2 = 1.0f;
                                    } else {
                                        f2 = i15 / i16;
                                    }
                                } else if (i14 < 7) {
                                    f2 = f17638l[i14];
                                } else {
                                    LogInstrumentation.w("H263Reader", "Invalid aspect ratio");
                                    f2 = 1.0f;
                                }
                                if (xVar.h()) {
                                    xVar.r(2);
                                    xVar.r(1);
                                    if (xVar.h()) {
                                        xVar.r(15);
                                        xVar.q();
                                        xVar.r(15);
                                        xVar.q();
                                        xVar.r(15);
                                        xVar.q();
                                        xVar.r(3);
                                        xVar.r(11);
                                        xVar.q();
                                        xVar.r(15);
                                        xVar.q();
                                    }
                                }
                                if (xVar.i(2) != 0) {
                                    LogInstrumentation.w("H263Reader", "Unhandled video object layer shape");
                                }
                                xVar.q();
                                int i17 = xVar.i(16);
                                xVar.q();
                                if (xVar.h()) {
                                    if (i17 == 0) {
                                        LogInstrumentation.w("H263Reader", "Invalid vop_increment_time_resolution");
                                    } else {
                                        int i18 = 0;
                                        for (int i19 = i17 - 1; i19 > 0; i19 >>= 1) {
                                            i18++;
                                        }
                                        xVar.r(i18);
                                    }
                                }
                                xVar.q();
                                int i20 = xVar.i(13);
                                xVar.q();
                                int i21 = xVar.i(13);
                                xVar.q();
                                xVar.q();
                                n0 n0Var = new n0();
                                n0Var.f18058a = str;
                                n0Var.f18067k = "video/mp4v-es";
                                n0Var.p = i20;
                                n0Var.q = i21;
                                n0Var.t = f2;
                                n0Var.f18069m = Collections.singletonList(bArrCopyOf);
                                vVar.b(new o0(n0Var));
                                this.f17647j = true;
                            } else {
                                i5 = 0;
                            }
                        } else if ((b & 240) != 32) {
                            LogInstrumentation.w("H263Reader", "Unexpected start code value");
                            i5 = 0;
                            kVar.f17627a = false;
                            kVar.f17628c = 0;
                            kVar.b = 0;
                        } else {
                            i5 = 0;
                            kVar.f17629d = kVar.f17628c;
                            kVar.b = 4;
                        }
                    } else {
                        i3 = i8;
                        i5 = 0;
                        if (i9 > 31) {
                            LogInstrumentation.w("H263Reader", "Unexpected start code value");
                            kVar.f17627a = false;
                            kVar.f17628c = 0;
                            kVar.b = 0;
                        } else {
                            kVar.b = 3;
                        }
                    }
                } else {
                    i2 = i7;
                    i3 = i8;
                    i5 = 0;
                    if (i9 == 176) {
                        kVar.b = 1;
                        kVar.f17627a = true;
                    }
                }
                kVar.a(i5, k.f17626f, 3);
            }
            this.f17643f.a(i6, bArr, iE);
            if (uVar == null) {
                z = true;
            } else {
                if (i10 > 0) {
                    uVar.a(i6, bArr, iE);
                    i4 = 0;
                } else {
                    i4 = -i10;
                }
                if (uVar.b(i4)) {
                    int iQ = com.google.android.exoplayer2.util.b.q(uVar.f17735e, uVar.f17734d);
                    int i22 = com.google.android.exoplayer2.util.x.f19759a;
                    byte[] bArr2 = uVar.f17734d;
                    com.bumptech.glide.util.a aVar2 = this.b;
                    aVar2.y(iQ, bArr2);
                    this.f17639a.h(this.f17648k, aVar2);
                }
                if (i9 == 178) {
                    z = true;
                    if (aVar.f15602a[iE + 2] == 1) {
                        uVar.d(i9);
                    }
                } else {
                    z = true;
                }
            }
            int i23 = i2 - iE;
            long j2 = this.f17644g - ((long) i23);
            l lVar = this.f17643f;
            boolean z2 = this.f17647j;
            if (lVar.f17634e == 182 && z2 && lVar.b) {
                long j3 = lVar.f17637h;
                if (j3 != -9223372036854775807L) {
                    lVar.f17631a.e(j3, lVar.f17633d ? 1 : 0, (int) (j2 - lVar.f17636g), i23, null);
                }
            }
            if (lVar.f17634e != 179) {
                lVar.f17636g = j2;
            }
            l lVar2 = this.f17643f;
            long j4 = this.f17648k;
            lVar2.f17634e = i9;
            lVar2.f17633d = false;
            lVar2.b = (i9 == 182 || i9 == 179) ? z : false;
            lVar2.f17632c = i9 == 182 ? z : false;
            lVar2.f17635f = 0;
            lVar2.f17637h = j4;
            i7 = i2;
            i6 = i3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        d0Var.a();
        d0Var.b();
        this.f17645h = (String) d0Var.f17581e;
        d0Var.b();
        com.google.android.exoplayer2.extractor.v vVarY = lVar.y(d0Var.f17579c, 2);
        this.f17646i = vVarY;
        this.f17643f = new l(vVarY);
        this.f17639a.i(lVar, d0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        if (j2 != -9223372036854775807L) {
            this.f17648k = j2;
        }
    }
}
