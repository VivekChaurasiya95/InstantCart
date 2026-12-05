package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.a0 f2525a;
    public final androidx.collection.b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f2527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f2528e = z1.f2699a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f2529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f2530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f2531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f2532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o f2533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f2534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float[] f2535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.airbnb.lottie.network.d f2536m;

    public f2(androidx.collection.a0 a0Var, androidx.collection.b0 b0Var, int i2, w wVar) {
        this.f2525a = a0Var;
        this.b = b0Var;
        this.f2526c = i2;
        this.f2527d = wVar;
        float[] fArr = z1.b;
        this.f2529f = fArr;
        this.f2534k = fArr;
        this.f2535l = fArr;
        this.f2536m = z1.f2700c;
    }

    @Override // androidx.compose.animation.core.a2
    public final int c() {
        return 0;
    }

    @Override // androidx.compose.animation.core.a2
    public final int e() {
        return this.f2526c;
    }

    @Override // androidx.compose.animation.core.y1
    public final o f(long j2, o oVar, o oVar2, o oVar3) {
        long j3 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
        int[] iArr = z1.f2699a;
        long j4 = this.f2526c;
        if (j3 < 0) {
            j3 = 0;
        }
        long j5 = j3 > j4 ? j4 : j3;
        if (j5 < 0) {
            return oVar3;
        }
        j(oVar, oVar2, oVar3);
        o oVar4 = this.f2531h;
        oVar4.getClass();
        int i2 = 0;
        if (this.f2536m != z1.f2700c) {
            int i3 = (int) j5;
            float fI = i(h(i3), i3, false);
            float[] fArr = this.f2535l;
            q[][] qVarArr = (q[][]) this.f2536m.b;
            float f2 = qVarArr[0][0].f2618a;
            float f3 = qVarArr[qVarArr.length - 1][0].b;
            if (fI < f2) {
                fI = f2;
            }
            if (fI <= f3) {
                f3 = fI;
            }
            int length = fArr.length;
            boolean z = false;
            for (q[] qVarArr2 : qVarArr) {
                int i4 = 0;
                int i5 = 0;
                while (i4 < length - 1) {
                    q qVar = qVarArr2[i5];
                    if (f3 <= qVar.b) {
                        if (qVar.p) {
                            fArr[i4] = qVar.q;
                            fArr[i4 + 1] = qVar.r;
                        } else {
                            qVar.c(f3);
                            fArr[i4] = qVar.a();
                            fArr[i4 + 1] = qVar.b();
                        }
                        z = true;
                    }
                    i4 += 2;
                    i5++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i2 < length2) {
                oVar4.e(fArr[i2], i2);
                i2++;
            }
        } else {
            o oVarG = g((j5 - 1) * Constants.Network.MAX_PAYLOAD_SIZE, oVar, oVar2, oVar3);
            o oVarG2 = g(j5 * Constants.Network.MAX_PAYLOAD_SIZE, oVar, oVar2, oVar3);
            int iB = oVarG.b();
            while (i2 < iB) {
                oVar4.e((oVarG.a(i2) - oVarG2.a(i2)) * 1000.0f, i2);
                i2++;
            }
        }
        return oVar4;
    }

    @Override // androidx.compose.animation.core.y1
    public final o g(long j2, o oVar, o oVar2, o oVar3) {
        o oVar4;
        o oVar5;
        o oVar6 = oVar;
        long j3 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
        int[] iArr = z1.f2699a;
        int i2 = this.f2526c;
        long j4 = i2;
        if (j3 < 0) {
            j3 = 0;
        }
        if (j3 <= j4) {
            j4 = j3;
        }
        int i3 = (int) j4;
        androidx.collection.b0 b0Var = this.b;
        e2 e2Var = (e2) b0Var.b(i3);
        if (e2Var != null) {
            return e2Var.f2514a;
        }
        if (i3 >= i2) {
            return oVar2;
        }
        if (i3 <= 0) {
            return oVar6;
        }
        j(oVar6, oVar2, oVar3);
        o oVar7 = this.f2530g;
        oVar7.getClass();
        int i4 = 0;
        if (this.f2536m != z1.f2700c) {
            float fI = i(h(i3), i3, false);
            float[] fArr = this.f2534k;
            q[][] qVarArr = (q[][]) this.f2536m.b;
            int length = qVarArr.length - 1;
            float f2 = qVarArr[0][0].f2618a;
            float f3 = qVarArr[length][0].b;
            int length2 = fArr.length;
            if (fI < f2 || fI > f3) {
                if (fI > f3) {
                    f2 = f3;
                } else {
                    length = 0;
                }
                float f4 = fI - f2;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2 - 1) {
                    q qVar = qVarArr[length][i6];
                    boolean z = qVar.p;
                    float f5 = qVar.r;
                    float f6 = qVar.q;
                    if (z) {
                        float f7 = qVar.f2618a;
                        float f8 = qVar.f2627k;
                        float f9 = qVar.f2619c;
                        fArr[i5] = (f6 * f4) + androidx.appcompat.widget.a1.a(qVar.f2621e, f9, (f2 - f7) * f8, f9);
                        float f10 = (f2 - f7) * f8;
                        float f11 = qVar.f2620d;
                        fArr[i5 + 1] = (f5 * f4) + androidx.appcompat.widget.a1.a(qVar.f2622f, f11, f10, f11);
                    } else {
                        qVar.c(f2);
                        fArr[i5] = (qVar.a() * f4) + (qVar.n * qVar.f2624h) + f6;
                        fArr[i5 + 1] = (qVar.b() * f4) + (qVar.o * qVar.f2625i) + f5;
                    }
                    i5 += 2;
                    i6++;
                    qVarArr = qVarArr;
                }
            } else {
                int length3 = qVarArr.length;
                int i7 = 0;
                boolean z2 = false;
                while (i7 < length3) {
                    int i8 = i4;
                    int i9 = i8;
                    while (i8 < length2 - 1) {
                        q qVar2 = qVarArr[i7][i9];
                        if (fI <= qVar2.b) {
                            if (qVar2.p) {
                                float f12 = qVar2.f2618a;
                                float f13 = qVar2.f2627k;
                                float f14 = qVar2.f2619c;
                                fArr[i8] = androidx.appcompat.widget.a1.a(qVar2.f2621e, f14, (fI - f12) * f13, f14);
                                float f15 = qVar2.f2620d;
                                fArr[i8 + 1] = androidx.appcompat.widget.a1.a(qVar2.f2622f, f15, (fI - f12) * f13, f15);
                            } else {
                                qVar2.c(fI);
                                fArr[i8] = (qVar2.n * qVar2.f2624h) + qVar2.q;
                                fArr[i8 + 1] = (qVar2.o * qVar2.f2625i) + qVar2.r;
                            }
                            z2 = true;
                        }
                        i8 += 2;
                        i9++;
                    }
                    if (z2) {
                        break;
                    }
                    i7++;
                    i4 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i10 = 0; i10 < length4; i10++) {
                oVar7.e(fArr[i10], i10);
            }
        } else {
            int iH = h(i3);
            float fI2 = i(iH, i3, true);
            androidx.collection.a0 a0Var = this.f2525a;
            e2 e2Var2 = (e2) b0Var.b(a0Var.c(iH));
            if (e2Var2 != null && (oVar5 = e2Var2.f2514a) != null) {
                oVar6 = oVar5;
            }
            e2 e2Var3 = (e2) b0Var.b(a0Var.c(iH + 1));
            if (e2Var3 == null || (oVar4 = e2Var3.f2514a) == null) {
                oVar4 = oVar2;
            }
            int iB = oVar7.b();
            for (int i11 = 0; i11 < iB; i11++) {
                oVar7.e((oVar4.a(i11) * fI2) + ((1.0f - fI2) * oVar6.a(i11)), i11);
            }
        }
        return oVar7;
    }

    public final int h(int i2) {
        int i3;
        androidx.collection.a0 a0Var = this.f2525a;
        int i4 = a0Var.b;
        int i5 = 0;
        if (i4 <= 0) {
            kotlinx.io.a.i("");
            return 0;
        }
        int i6 = i4 - 1;
        while (true) {
            if (i5 <= i6) {
                i3 = (i5 + i6) >>> 1;
                int i7 = a0Var.f2098a[i3];
                if (i7 >= i2) {
                    if (i7 <= i2) {
                        break;
                    }
                    i6 = i3 - 1;
                } else {
                    i5 = i3 + 1;
                }
            } else {
                i3 = -(i5 + 1);
                break;
            }
        }
        return i3 < -1 ? -(i3 + 2) : i3;
    }

    public final float i(int i2, int i3, boolean z) {
        w wVar;
        float f2;
        androidx.collection.a0 a0Var = this.f2525a;
        if (i2 >= a0Var.b - 1) {
            f2 = i3;
        } else {
            int iC = a0Var.c(i2);
            int iC2 = a0Var.c(i2 + 1);
            if (i3 != iC) {
                int i4 = iC2 - iC;
                e2 e2Var = (e2) this.b.b(iC);
                if (e2Var == null || (wVar = e2Var.b) == null) {
                    wVar = this.f2527d;
                }
                float f3 = i4;
                float fA = wVar.a((i3 - iC) / f3);
                return z ? fA : ((f3 * fA) + iC) / 1000.0f;
            }
            f2 = iC;
        }
        return f2 / 1000.0f;
    }

    public final void j(o oVar, o oVar2, o oVar3) {
        float[] fArr;
        boolean z = this.f2536m != z1.f2700c;
        o oVar4 = this.f2530g;
        androidx.collection.b0 b0Var = this.b;
        androidx.collection.a0 a0Var = this.f2525a;
        if (oVar4 == null) {
            this.f2530g = oVar.c();
            this.f2531h = oVar3.c();
            int i2 = a0Var.b;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = a0Var.c(i3) / 1000.0f;
            }
            this.f2529f = fArr2;
            int i4 = a0Var.b;
            int[] iArr = new int[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                iArr[i5] = 0;
            }
            this.f2528e = iArr;
        }
        if (z) {
            if (this.f2536m != z1.f2700c && Intrinsics.e(this.f2532i, oVar) && Intrinsics.e(this.f2533j, oVar2)) {
                return;
            }
            this.f2532i = oVar;
            this.f2533j = oVar2;
            int iB = oVar.b() + (oVar.b() % 2);
            this.f2534k = new float[iB];
            this.f2535l = new float[iB];
            int i6 = a0Var.b;
            float[][] fArr3 = new float[i6][];
            for (int i7 = 0; i7 < i6; i7++) {
                int iC = a0Var.c(i7);
                e2 e2Var = (e2) b0Var.b(iC);
                if (iC == 0 && e2Var == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = oVar.a(i8);
                    }
                } else if (iC == this.f2526c && e2Var == null) {
                    fArr = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr[i9] = oVar2.a(i9);
                    }
                } else {
                    e2Var.getClass();
                    o oVar5 = e2Var.f2514a;
                    float[] fArr4 = new float[iB];
                    for (int i10 = 0; i10 < iB; i10++) {
                        fArr4[i10] = oVar5.a(i10);
                    }
                    fArr = fArr4;
                }
                fArr3[i7] = fArr;
            }
            this.f2536m = new com.airbnb.lottie.network.d(this.f2528e, this.f2529f, fArr3);
        }
    }
}
