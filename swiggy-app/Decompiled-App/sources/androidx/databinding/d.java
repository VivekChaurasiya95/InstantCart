package androidx.databinding;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f10118a = new ArrayList();
    public long b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f10119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.logout.a f10121e;

    public d(in.swiggy.android.feature.logout.a aVar) {
        this.f10121e = aVar;
    }

    public final synchronized void a(Object obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f10118a.lastIndexOf(obj);
            if (iLastIndexOf < 0 || b(iLastIndexOf)) {
                this.f10118a.add(obj);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b(int i2) {
        int i3;
        if (i2 < 64) {
            return (this.b & (1 << i2)) != 0;
        }
        long[] jArr = this.f10119c;
        if (jArr != null && (i3 = (i2 / 64) - 1) < jArr.length) {
            return ((1 << (i2 % 64)) & jArr[i3]) != 0;
        }
        return false;
    }

    public synchronized void c(int i2, Object obj, Object obj2) {
        try {
            try {
                this.f10120d++;
                int size = this.f10118a.size();
                long[] jArr = this.f10119c;
                int length = jArr == null ? -1 : jArr.length - 1;
                e(obj, i2, length, obj2);
                d(obj, i2, obj2, (length + 2) * 64, size, 0L);
                int i3 = this.f10120d - 1;
                this.f10120d = i3;
                if (i3 == 0) {
                    long[] jArr2 = this.f10119c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j2 = this.f10119c[length2];
                            if (j2 != 0) {
                                g((length2 + 1) * 64, j2);
                                this.f10119c[length2] = 0;
                            }
                        }
                    }
                    long j3 = this.b;
                    if (j3 != 0) {
                        g(0, j3);
                        this.b = 0L;
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object clone() {
        d dVar;
        CloneNotSupportedException e2;
        synchronized (this) {
            try {
                dVar = (d) super.clone();
                try {
                    dVar.b = 0L;
                    dVar.f10119c = null;
                    dVar.f10120d = 0;
                    dVar.f10118a = new ArrayList();
                    int size = this.f10118a.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (!b(i2)) {
                            dVar.f10118a.add(this.f10118a.get(i2));
                        }
                    }
                } catch (CloneNotSupportedException e3) {
                    e2 = e3;
                    e2.printStackTrace();
                }
            } catch (CloneNotSupportedException e4) {
                dVar = null;
                e2 = e4;
            }
        }
        return dVar;
    }

    public final void d(Object obj, int i2, Object obj2, int i3, int i4, long j2) {
        long j3 = 1;
        while (i3 < i4) {
            if ((j2 & j3) == 0) {
                this.f10121e.Q(i2, this.f10118a.get(i3), obj, obj2);
            }
            j3 <<= 1;
            i3++;
        }
    }

    public final void e(Object obj, int i2, int i3, Object obj2) {
        if (i3 < 0) {
            d(obj, i2, obj2, 0, Math.min(64, this.f10118a.size()), this.b);
            return;
        }
        long j2 = this.f10119c[i3];
        int i4 = (i3 + 1) * 64;
        int iMin = Math.min(this.f10118a.size(), i4 + 64);
        e(obj, i2, i3 - 1, obj2);
        d(obj, i2, obj2, i4, iMin, j2);
    }

    public final synchronized void f(Object obj) {
        try {
            int i2 = this.f10120d;
            ArrayList arrayList = this.f10118a;
            if (i2 == 0) {
                arrayList.remove(obj);
            } else {
                int iLastIndexOf = arrayList.lastIndexOf(obj);
                if (iLastIndexOf >= 0) {
                    h(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(int i2, long j2) {
        long j3 = Long.MIN_VALUE;
        for (int i3 = i2 + 63; i3 >= i2; i3--) {
            if ((j2 & j3) != 0) {
                this.f10118a.remove(i3);
            }
            j3 >>>= 1;
        }
    }

    public final void h(int i2) {
        if (i2 < 64) {
            this.b = (1 << i2) | this.b;
            return;
        }
        int i3 = (i2 / 64) - 1;
        long[] jArr = this.f10119c;
        if (jArr == null) {
            this.f10119c = new long[this.f10118a.size() / 64];
        } else if (jArr.length <= i3) {
            long[] jArr2 = new long[this.f10118a.size() / 64];
            long[] jArr3 = this.f10119c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f10119c = jArr2;
        }
        long[] jArr4 = this.f10119c;
        jArr4[i3] = (1 << (i2 % 64)) | jArr4[i3];
    }
}
