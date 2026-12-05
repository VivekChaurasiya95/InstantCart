package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class x implements androidx.sqlite.db.f, androidx.sqlite.db.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TreeMap f11917i = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11918a;
    public volatile String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f11919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f11920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f11921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f11922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f11923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11924h;

    public x(int i2) {
        this.f11918a = i2;
        int i3 = i2 + 1;
        this.f11923g = new int[i3];
        this.f11919c = new long[i3];
        this.f11920d = new double[i3];
        this.f11921e = new String[i3];
        this.f11922f = new byte[i3][];
    }

    public static final x a(int i2, String str) {
        TreeMap treeMap = f11917i;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
            if (entryCeilingEntry == null) {
                x xVar = new x(i2);
                xVar.b = str;
                xVar.f11924h = i2;
                return xVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            x xVar2 = (x) entryCeilingEntry.getValue();
            xVar2.b = str;
            xVar2.f11924h = i2;
            return xVar2;
        }
    }

    @Override // androidx.sqlite.db.e
    public final void G0(int i2, byte[] bArr) {
        this.f11923g[i2] = 5;
        this.f11922f[i2] = bArr;
    }

    @Override // androidx.sqlite.db.e
    public final void b(int i2, long j2) {
        this.f11923g[i2] = 2;
        this.f11919c[i2] = j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.sqlite.db.f
    public final String d() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        defpackage.e.f("Required value was null.");
        return null;
    }

    @Override // androidx.sqlite.db.f
    public final void e(androidx.sqlite.db.e eVar) {
        int i2 = this.f11924h;
        if (1 > i2) {
            return;
        }
        int i3 = 1;
        while (true) {
            int i4 = this.f11923g[i3];
            if (i4 == 1) {
                eVar.i(i3);
            } else if (i4 == 2) {
                eVar.b(i3, this.f11919c[i3]);
            } else if (i4 == 3) {
                eVar.p(i3, this.f11920d[i3]);
            } else if (i4 == 4) {
                String str = this.f11921e[i3];
                if (str == null) {
                    com.google.gson.internal.c.t("Required value was null.");
                    return;
                }
                eVar.n0(i3, str);
            } else if (i4 == 5) {
                byte[] bArr = this.f11922f[i3];
                if (bArr == null) {
                    com.google.gson.internal.c.t("Required value was null.");
                    return;
                }
                eVar.G0(i3, bArr);
            }
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // androidx.sqlite.db.e
    public final void i(int i2) {
        this.f11923g[i2] = 1;
    }

    public final void k() {
        TreeMap treeMap = f11917i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f11918a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i2 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i2;
                }
            }
        }
    }

    @Override // androidx.sqlite.db.e
    public final void n0(int i2, String str) {
        str.getClass();
        this.f11923g[i2] = 4;
        this.f11921e[i2] = str;
    }

    @Override // androidx.sqlite.db.e
    public final void p(int i2, double d2) {
        this.f11923g[i2] = 3;
        this.f11920d[i2] = d2;
    }
}
