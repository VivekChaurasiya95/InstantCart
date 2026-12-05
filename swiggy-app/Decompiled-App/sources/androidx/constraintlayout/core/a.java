package androidx.constraintlayout.core;

import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.z;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f8964c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8963a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8965d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f8966e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f8967f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f8968g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8969h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8970i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8971j = false;

    public a(b bVar, z zVar) {
        this.b = bVar;
        this.f8964c = zVar;
    }

    public final void a(g gVar, float f2, boolean z) {
        if (f2 <= -0.001f || f2 >= 0.001f) {
            int i2 = this.f8969h;
            b bVar = this.b;
            if (i2 == -1) {
                this.f8969h = 0;
                this.f8968g[0] = f2;
                this.f8966e[0] = gVar.b;
                this.f8967f[0] = -1;
                gVar.f9002l++;
                gVar.a(bVar);
                this.f8963a++;
                if (this.f8971j) {
                    return;
                }
                int i3 = this.f8970i + 1;
                this.f8970i = i3;
                int[] iArr = this.f8966e;
                if (i3 >= iArr.length) {
                    this.f8971j = true;
                    this.f8970i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i2 != -1 && i5 < this.f8963a; i5++) {
                int i6 = this.f8966e[i2];
                int i7 = gVar.b;
                if (i6 == i7) {
                    float[] fArr = this.f8968g;
                    float f3 = fArr[i2] + f2;
                    if (f3 > -0.001f && f3 < 0.001f) {
                        f3 = 0.0f;
                    }
                    fArr[i2] = f3;
                    if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        int i8 = this.f8969h;
                        int[] iArr2 = this.f8967f;
                        if (i2 == i8) {
                            this.f8969h = iArr2[i2];
                        } else {
                            iArr2[i4] = iArr2[i2];
                        }
                        if (z) {
                            gVar.b(bVar);
                        }
                        if (this.f8971j) {
                            this.f8970i = i2;
                        }
                        gVar.f9002l--;
                        this.f8963a--;
                        return;
                    }
                    return;
                }
                if (i6 < i7) {
                    i4 = i2;
                }
                i2 = this.f8967f[i2];
            }
            int length = this.f8970i;
            int i9 = length + 1;
            if (this.f8971j) {
                int[] iArr3 = this.f8966e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i9;
            }
            int[] iArr4 = this.f8966e;
            if (length >= iArr4.length && this.f8963a < iArr4.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr5 = this.f8966e;
                    if (i10 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i10] == -1) {
                        length = i10;
                        break;
                    }
                    i10++;
                }
            }
            int[] iArr6 = this.f8966e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i11 = this.f8965d * 2;
                this.f8965d = i11;
                this.f8971j = false;
                this.f8970i = length - 1;
                this.f8968g = Arrays.copyOf(this.f8968g, i11);
                this.f8966e = Arrays.copyOf(this.f8966e, this.f8965d);
                this.f8967f = Arrays.copyOf(this.f8967f, this.f8965d);
            }
            this.f8966e[length] = gVar.b;
            this.f8968g[length] = f2;
            int[] iArr7 = this.f8967f;
            if (i4 != -1) {
                iArr7[length] = iArr7[i4];
                iArr7[i4] = length;
            } else {
                iArr7[length] = this.f8969h;
                this.f8969h = length;
            }
            gVar.f9002l++;
            gVar.a(bVar);
            this.f8963a++;
            if (!this.f8971j) {
                this.f8970i++;
            }
            int i12 = this.f8970i;
            int[] iArr8 = this.f8966e;
            if (i12 >= iArr8.length) {
                this.f8971j = true;
                this.f8970i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i2 = this.f8969h;
        for (int i3 = 0; i2 != -1 && i3 < this.f8963a; i3++) {
            g gVar = ((g[]) this.f8964c.f12686d)[this.f8966e[i2]];
            if (gVar != null) {
                gVar.b(this.b);
            }
            i2 = this.f8967f[i2];
        }
        this.f8969h = -1;
        this.f8970i = -1;
        this.f8971j = false;
        this.f8963a = 0;
    }

    public final float c(g gVar) {
        int i2 = this.f8969h;
        for (int i3 = 0; i2 != -1 && i3 < this.f8963a; i3++) {
            if (this.f8966e[i2] == gVar.b) {
                return this.f8968g[i2];
            }
            i2 = this.f8967f[i2];
        }
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final int d() {
        return this.f8963a;
    }

    public final g e(int i2) {
        int i3 = this.f8969h;
        for (int i4 = 0; i3 != -1 && i4 < this.f8963a; i4++) {
            if (i4 == i2) {
                return ((g[]) this.f8964c.f12686d)[this.f8966e[i3]];
            }
            i3 = this.f8967f[i3];
        }
        return null;
    }

    public final float f(int i2) {
        int i3 = this.f8969h;
        for (int i4 = 0; i3 != -1 && i4 < this.f8963a; i4++) {
            if (i4 == i2) {
                return this.f8968g[i3];
            }
            i3 = this.f8967f[i3];
        }
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void g(g gVar, float f2) {
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            h(gVar, true);
            return;
        }
        int i2 = this.f8969h;
        b bVar = this.b;
        if (i2 == -1) {
            this.f8969h = 0;
            this.f8968g[0] = f2;
            this.f8966e[0] = gVar.b;
            this.f8967f[0] = -1;
            gVar.f9002l++;
            gVar.a(bVar);
            this.f8963a++;
            if (this.f8971j) {
                return;
            }
            int i3 = this.f8970i + 1;
            this.f8970i = i3;
            int[] iArr = this.f8966e;
            if (i3 >= iArr.length) {
                this.f8971j = true;
                this.f8970i = iArr.length - 1;
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i2 != -1 && i5 < this.f8963a; i5++) {
            int i6 = this.f8966e[i2];
            int i7 = gVar.b;
            if (i6 == i7) {
                this.f8968g[i2] = f2;
                return;
            }
            if (i6 < i7) {
                i4 = i2;
            }
            i2 = this.f8967f[i2];
        }
        int length = this.f8970i;
        int i8 = length + 1;
        if (this.f8971j) {
            int[] iArr2 = this.f8966e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i8;
        }
        int[] iArr3 = this.f8966e;
        if (length >= iArr3.length && this.f8963a < iArr3.length) {
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.f8966e;
                if (i9 >= iArr4.length) {
                    break;
                }
                if (iArr4[i9] == -1) {
                    length = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr5 = this.f8966e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i10 = this.f8965d * 2;
            this.f8965d = i10;
            this.f8971j = false;
            this.f8970i = length - 1;
            this.f8968g = Arrays.copyOf(this.f8968g, i10);
            this.f8966e = Arrays.copyOf(this.f8966e, this.f8965d);
            this.f8967f = Arrays.copyOf(this.f8967f, this.f8965d);
        }
        this.f8966e[length] = gVar.b;
        this.f8968g[length] = f2;
        int[] iArr6 = this.f8967f;
        if (i4 != -1) {
            iArr6[length] = iArr6[i4];
            iArr6[i4] = length;
        } else {
            iArr6[length] = this.f8969h;
            this.f8969h = length;
        }
        gVar.f9002l++;
        gVar.a(bVar);
        int i11 = this.f8963a + 1;
        this.f8963a = i11;
        if (!this.f8971j) {
            this.f8970i++;
        }
        int[] iArr7 = this.f8966e;
        if (i11 >= iArr7.length) {
            this.f8971j = true;
        }
        if (this.f8970i >= iArr7.length) {
            this.f8971j = true;
            this.f8970i = iArr7.length - 1;
        }
    }

    public final float h(g gVar, boolean z) {
        int i2 = this.f8969h;
        if (i2 == -1) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        int i3 = 0;
        int i4 = -1;
        while (i2 != -1 && i3 < this.f8963a) {
            if (this.f8966e[i2] == gVar.b) {
                int i5 = this.f8969h;
                int[] iArr = this.f8967f;
                if (i2 == i5) {
                    this.f8969h = iArr[i2];
                } else {
                    iArr[i4] = iArr[i2];
                }
                if (z) {
                    gVar.b(this.b);
                }
                gVar.f9002l--;
                this.f8963a--;
                this.f8966e[i2] = -1;
                if (this.f8971j) {
                    this.f8970i = i2;
                }
                return this.f8968g[i2];
            }
            i3++;
            i4 = i2;
            i2 = this.f8967f[i2];
        }
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final String toString() {
        int i2 = this.f8969h;
        String string = "";
        for (int i3 = 0; i2 != -1 && i3 < this.f8963a; i3++) {
            StringBuilder sbY = l.y(androidx.activity.a.h(this.f8968g[i2], " : ", l.y(string.concat(" -> "))));
            sbY.append(((g[]) this.f8964c.f12686d)[this.f8966e[i2]]);
            string = sbY.toString();
            i2 = this.f8967f[i2];
        }
        return string;
    }
}
