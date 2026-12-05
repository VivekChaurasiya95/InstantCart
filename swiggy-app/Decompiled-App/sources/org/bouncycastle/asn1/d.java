package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c[] f89284d = new c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c[] f89285a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f89286c;

    public d(int i2) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("'initialCapacity' must not be negative");
            throw null;
        }
        this.f89285a = i2 == 0 ? f89284d : new c[i2];
        this.b = 0;
        this.f89286c = false;
    }

    public final void a(c cVar) {
        if (cVar == null) {
            com.google.gson.internal.c.s("'element' cannot be null");
            return;
        }
        c[] cVarArr = this.f89285a;
        int length = cVarArr.length;
        int i2 = this.b + 1;
        if (this.f89286c | (i2 > length)) {
            c[] cVarArr2 = new c[Math.max(cVarArr.length, (i2 >> 1) + i2)];
            System.arraycopy(this.f89285a, 0, cVarArr2, 0, this.b);
            this.f89285a = cVarArr2;
            this.f89286c = false;
        }
        this.f89285a[this.b] = cVar;
        this.b = i2;
    }

    public final c b(int i2) {
        if (i2 < this.b) {
            return this.f89285a[i2];
        }
        throw new ArrayIndexOutOfBoundsException(i2 + " >= " + this.b);
    }

    public d() {
        this(10);
    }
}
