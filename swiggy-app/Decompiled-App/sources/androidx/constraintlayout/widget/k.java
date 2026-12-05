package androidx.constraintlayout.widget;

import android.util.Log;
import java.util.Arrays;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f9477a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f9479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f9480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f9482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f9483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f9485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f9486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9487l;

    public final void a(float f2, int i2) {
        int i3 = this.f9481f;
        int[] iArr = this.f9479d;
        if (i3 >= iArr.length) {
            this.f9479d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f9480e;
            this.f9480e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f9479d;
        int i4 = this.f9481f;
        iArr2[i4] = i2;
        float[] fArr2 = this.f9480e;
        this.f9481f = i4 + 1;
        fArr2[i4] = f2;
    }

    public final void b(int i2, int i3) {
        int i4 = this.f9478c;
        int[] iArr = this.f9477a;
        if (i4 >= iArr.length) {
            this.f9477a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.b;
            this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f9477a;
        int i5 = this.f9478c;
        iArr3[i5] = i2;
        int[] iArr4 = this.b;
        this.f9478c = i5 + 1;
        iArr4[i5] = i3;
    }

    public final void c(int i2, String str) {
        int i3 = this.f9484i;
        int[] iArr = this.f9482g;
        if (i3 >= iArr.length) {
            this.f9482g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f9483h;
            this.f9483h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f9482g;
        int i4 = this.f9484i;
        iArr2[i4] = i2;
        String[] strArr2 = this.f9483h;
        this.f9484i = i4 + 1;
        strArr2[i4] = str;
    }

    public final void d(int i2, boolean z) {
        int i3 = this.f9487l;
        int[] iArr = this.f9485j;
        if (i3 >= iArr.length) {
            this.f9485j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f9486k;
            this.f9486k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f9485j;
        int i4 = this.f9487l;
        iArr2[i4] = i2;
        boolean[] zArr2 = this.f9486k;
        this.f9487l = i4 + 1;
        zArr2[i4] = z;
    }

    public final void e(l lVar) {
        for (int i2 = 0; i2 < this.f9478c; i2++) {
            int i3 = this.f9477a[i2];
            int i4 = this.b[i2];
            if (i3 == 6) {
                lVar.f9491e.D = i4;
            } else if (i3 == 7) {
                lVar.f9491e.E = i4;
            } else if (i3 == 8) {
                lVar.f9491e.K = i4;
            } else if (i3 == 27) {
                lVar.f9491e.F = i4;
            } else if (i3 == 28) {
                lVar.f9491e.H = i4;
            } else if (i3 == 41) {
                lVar.f9491e.W = i4;
            } else if (i3 == 42) {
                lVar.f9491e.X = i4;
            } else if (i3 == 61) {
                lVar.f9491e.A = i4;
            } else if (i3 == 62) {
                lVar.f9491e.B = i4;
            } else if (i3 == 72) {
                lVar.f9491e.g0 = i4;
            } else if (i3 == 73) {
                lVar.f9491e.h0 = i4;
            } else if (i3 == 2) {
                lVar.f9491e.J = i4;
            } else if (i3 == 31) {
                lVar.f9491e.L = i4;
            } else if (i3 == 34) {
                lVar.f9491e.I = i4;
            } else if (i3 == 38) {
                lVar.f9488a = i4;
            } else if (i3 == 64) {
                lVar.f9490d.b = i4;
            } else if (i3 == 66) {
                lVar.f9490d.f9511f = i4;
            } else if (i3 == 76) {
                lVar.f9490d.f9510e = i4;
            } else if (i3 == 78) {
                lVar.f9489c.f9520c = i4;
            } else if (i3 == 97) {
                lVar.f9491e.p0 = i4;
            } else if (i3 == 93) {
                lVar.f9491e.M = i4;
            } else if (i3 != 94) {
                switch (i3) {
                    case 11:
                        lVar.f9491e.Q = i4;
                        break;
                    case 12:
                        lVar.f9491e.R = i4;
                        break;
                    case 13:
                        lVar.f9491e.N = i4;
                        break;
                    case 14:
                        lVar.f9491e.P = i4;
                        break;
                    case 15:
                        lVar.f9491e.S = i4;
                        break;
                    case 16:
                        lVar.f9491e.O = i4;
                        break;
                    case 17:
                        lVar.f9491e.f9498e = i4;
                        break;
                    case 18:
                        lVar.f9491e.f9499f = i4;
                        break;
                    default:
                        switch (i3) {
                            case 21:
                                lVar.f9491e.f9497d = i4;
                                break;
                            case 22:
                                lVar.f9489c.b = i4;
                                break;
                            case 23:
                                lVar.f9491e.f9496c = i4;
                                break;
                            case 24:
                                lVar.f9491e.G = i4;
                                break;
                            default:
                                switch (i3) {
                                    case 54:
                                        lVar.f9491e.Y = i4;
                                        break;
                                    case 55:
                                        lVar.f9491e.Z = i4;
                                        break;
                                    case 56:
                                        lVar.f9491e.a0 = i4;
                                        break;
                                    case 57:
                                        lVar.f9491e.b0 = i4;
                                        break;
                                    case 58:
                                        lVar.f9491e.c0 = i4;
                                        break;
                                    case 59:
                                        lVar.f9491e.d0 = i4;
                                        break;
                                    default:
                                        switch (i3) {
                                            case 82:
                                                lVar.f9490d.f9508c = i4;
                                                break;
                                            case 83:
                                                lVar.f9492f.f9530i = i4;
                                                break;
                                            case 84:
                                                lVar.f9490d.f9515j = i4;
                                                break;
                                            default:
                                                switch (i3) {
                                                    case 87:
                                                        break;
                                                    case 88:
                                                        lVar.f9490d.f9517l = i4;
                                                        break;
                                                    case 89:
                                                        lVar.f9490d.f9518m = i4;
                                                        break;
                                                    default:
                                                        Log.w("ConstraintSet", "Unknown attribute 0x");
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                lVar.f9491e.T = i4;
            }
        }
        for (int i5 = 0; i5 < this.f9481f; i5++) {
            int i6 = this.f9479d[i5];
            float f2 = this.f9480e[i5];
            if (i6 == 19) {
                lVar.f9491e.f9500g = f2;
            } else if (i6 == 20) {
                lVar.f9491e.x = f2;
            } else if (i6 == 37) {
                lVar.f9491e.y = f2;
            } else if (i6 == 60) {
                lVar.f9492f.b = f2;
            } else if (i6 == 63) {
                lVar.f9491e.C = f2;
            } else if (i6 == 79) {
                lVar.f9490d.f9512g = f2;
            } else if (i6 == 85) {
                lVar.f9490d.f9514i = f2;
            } else if (i6 != 87) {
                if (i6 == 39) {
                    lVar.f9491e.V = f2;
                } else if (i6 != 40) {
                    switch (i6) {
                        case 43:
                            lVar.f9489c.f9521d = f2;
                            break;
                        case 44:
                            p pVar = lVar.f9492f;
                            pVar.n = f2;
                            pVar.f9534m = true;
                            break;
                        case 45:
                            lVar.f9492f.f9524c = f2;
                            break;
                        case 46:
                            lVar.f9492f.f9525d = f2;
                            break;
                        case 47:
                            lVar.f9492f.f9526e = f2;
                            break;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            lVar.f9492f.f9527f = f2;
                            break;
                        case 49:
                            lVar.f9492f.f9528g = f2;
                            break;
                        case 50:
                            lVar.f9492f.f9529h = f2;
                            break;
                        case 51:
                            lVar.f9492f.f9531j = f2;
                            break;
                        case 52:
                            lVar.f9492f.f9532k = f2;
                            break;
                        case 53:
                            lVar.f9492f.f9533l = f2;
                            break;
                        default:
                            switch (i6) {
                                case 67:
                                    lVar.f9490d.f9513h = f2;
                                    break;
                                case 68:
                                    lVar.f9489c.f9522e = f2;
                                    break;
                                case 69:
                                    lVar.f9491e.e0 = f2;
                                    break;
                                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                                    lVar.f9491e.f0 = f2;
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                    break;
                            }
                            break;
                    }
                } else {
                    lVar.f9491e.U = f2;
                }
            }
        }
        for (int i7 = 0; i7 < this.f9484i; i7++) {
            int i8 = this.f9482g[i7];
            String str = this.f9483h[i7];
            if (i8 == 5) {
                lVar.f9491e.z = str;
            } else if (i8 == 65) {
                lVar.f9490d.f9509d = str;
            } else if (i8 == 74) {
                m mVar = lVar.f9491e;
                mVar.k0 = str;
                mVar.j0 = null;
            } else if (i8 == 77) {
                lVar.f9491e.l0 = str;
            } else if (i8 != 87) {
                if (i8 != 90) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    lVar.f9490d.f9516k = str;
                }
            }
        }
        for (int i9 = 0; i9 < this.f9487l; i9++) {
            int i10 = this.f9485j[i9];
            boolean z = this.f9486k[i9];
            if (i10 == 44) {
                lVar.f9492f.f9534m = z;
            } else if (i10 == 75) {
                lVar.f9491e.o0 = z;
            } else if (i10 != 87) {
                if (i10 == 80) {
                    lVar.f9491e.m0 = z;
                } else if (i10 != 81) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    lVar.f9491e.n0 = z;
                }
            }
        }
    }
}
