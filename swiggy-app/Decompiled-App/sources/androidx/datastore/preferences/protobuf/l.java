package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10436a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10438d = 0;

    public l(j jVar) {
        Charset charset = c0.f10402a;
        this.f10436a = jVar;
        jVar.b = this;
    }

    public static void y(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 3) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    public static void z(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    public final int a() {
        int i2 = this.f10438d;
        if (i2 != 0) {
            this.b = i2;
            this.f10438d = 0;
        } else {
            this.b = this.f10436a.u();
        }
        int i3 = this.b;
        if (i3 == 0 || i3 == this.f10437c) {
            return Integer.MAX_VALUE;
        }
        return i3 >>> 3;
    }

    public final void b(Object obj, y0 y0Var, p pVar) {
        int i2 = this.f10437c;
        this.f10437c = ((this.b >>> 3) << 3) | 4;
        try {
            y0Var.e(obj, this, pVar);
            if (this.b != this.f10437c) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            this.f10437c = i2;
        } catch (Throwable th) {
            this.f10437c = i2;
            throw th;
        }
    }

    public final void c(Object obj, y0 y0Var, p pVar) throws InvalidProtocolBufferException {
        j jVar = this.f10436a;
        int iV = jVar.v();
        if (jVar.f10432a >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = jVar.e(iV);
        jVar.f10432a++;
        y0Var.e(obj, this, pVar);
        jVar.a(0);
        jVar.f10432a--;
        jVar.d(iE);
    }

    public final void d(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Boolean.valueOf(jVar.f()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Boolean.valueOf(jVar.f()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final ByteString e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        w(2);
        return this.f10436a.g();
    }

    public final void f(b bVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iU;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((w0) bVar).add(e());
            j jVar = this.f10436a;
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.b);
        this.f10438d = iU;
    }

    public final void g(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 1) {
            do {
                ((w0) bVar).add(Double.valueOf(jVar.h()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iV = jVar.v();
        z(iV);
        int iB = jVar.b() + iV;
        do {
            ((w0) bVar).add(Double.valueOf(jVar.h()));
        } while (jVar.b() < iB);
    }

    public final void h(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Integer.valueOf(jVar.i()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Integer.valueOf(jVar.i()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final Object i(WireFormat$FieldType wireFormat$FieldType, Class cls, p pVar) throws InvalidProtocolBufferException {
        int i2 = k.f10434a[wireFormat$FieldType.ordinal()];
        j jVar = this.f10436a;
        switch (i2) {
            case 1:
                w(0);
                return Boolean.valueOf(jVar.f());
            case 2:
                return e();
            case 3:
                w(1);
                return Double.valueOf(jVar.h());
            case 4:
                w(0);
                return Integer.valueOf(jVar.i());
            case 5:
                w(5);
                return Integer.valueOf(jVar.j());
            case 6:
                w(1);
                return Long.valueOf(jVar.k());
            case 7:
                w(5);
                return Float.valueOf(jVar.l());
            case 8:
                w(0);
                return Integer.valueOf(jVar.m());
            case 9:
                w(0);
                return Long.valueOf(jVar.n());
            case 10:
                w(2);
                y0 y0VarA = v0.f10478c.a(cls);
                z zVarNewInstance = y0VarA.newInstance();
                c(zVarNewInstance, y0VarA, pVar);
                y0VarA.c(zVarNewInstance);
                return zVarNewInstance;
            case 11:
                w(5);
                return Integer.valueOf(jVar.o());
            case 12:
                w(1);
                return Long.valueOf(jVar.p());
            case 13:
                w(0);
                return Integer.valueOf(jVar.q());
            case 14:
                w(0);
                return Long.valueOf(jVar.r());
            case 15:
                w(2);
                return jVar.t();
            case 16:
                w(0);
                return Integer.valueOf(jVar.v());
            case 17:
                w(0);
                return Long.valueOf(jVar.w());
            default:
                com.google.gson.internal.c.t("unsupported field type.");
                return null;
        }
    }

    public final void j(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 2) {
            int iV = jVar.v();
            y(iV);
            int iB = jVar.b() + iV;
            do {
                ((w0) bVar).add(Integer.valueOf(jVar.j()));
            } while (jVar.b() < iB);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((w0) bVar).add(Integer.valueOf(jVar.j()));
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.b);
        this.f10438d = iU;
    }

    public final void k(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 1) {
            do {
                ((w0) bVar).add(Long.valueOf(jVar.k()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iV = jVar.v();
        z(iV);
        int iB = jVar.b() + iV;
        do {
            ((w0) bVar).add(Long.valueOf(jVar.k()));
        } while (jVar.b() < iB);
    }

    public final void l(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 2) {
            int iV = jVar.v();
            y(iV);
            int iB = jVar.b() + iV;
            do {
                ((w0) bVar).add(Float.valueOf(jVar.l()));
            } while (jVar.b() < iB);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((w0) bVar).add(Float.valueOf(jVar.l()));
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.b);
        this.f10438d = iU;
    }

    public final void m(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Integer.valueOf(jVar.m()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Integer.valueOf(jVar.m()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final void n(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Long.valueOf(jVar.n()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Long.valueOf(jVar.n()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final void o(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 2) {
            int iV = jVar.v();
            y(iV);
            int iB = jVar.b() + iV;
            do {
                ((w0) bVar).add(Integer.valueOf(jVar.o()));
            } while (jVar.b() < iB);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((w0) bVar).add(Integer.valueOf(jVar.o()));
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.b);
        this.f10438d = iU;
    }

    public final void p(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 1) {
            do {
                ((w0) bVar).add(Long.valueOf(jVar.p()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iV = jVar.v();
        z(iV);
        int iB = jVar.b() + iV;
        do {
            ((w0) bVar).add(Long.valueOf(jVar.p()));
        } while (jVar.b() < iB);
    }

    public final void q(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Integer.valueOf(jVar.q()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Integer.valueOf(jVar.q()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final void r(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Long.valueOf(jVar.r()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Long.valueOf(jVar.r()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final void s(b bVar, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String strS;
        int iU;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            j jVar = this.f10436a;
            if (z) {
                w(2);
                strS = jVar.t();
            } else {
                w(2);
                strS = jVar.s();
            }
            ((w0) bVar).add(strS);
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.b);
        this.f10438d = iU;
    }

    public final void t(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Integer.valueOf(jVar.v()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Integer.valueOf(jVar.v()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final void u(b bVar) throws InvalidProtocolBufferException {
        int iU;
        int i2 = this.b & 7;
        j jVar = this.f10436a;
        if (i2 == 0) {
            do {
                ((w0) bVar).add(Long.valueOf(jVar.w()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.b);
            this.f10438d = iU;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((w0) bVar).add(Long.valueOf(jVar.w()));
        } while (jVar.b() < iB);
        v(iB);
    }

    public final void v(int i2) throws InvalidProtocolBufferException {
        if (this.f10436a.b() != i2) {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void w(int i2) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i2) {
            throw InvalidProtocolBufferException.b();
        }
    }

    public final boolean x() {
        int i2;
        j jVar = this.f10436a;
        if (jVar.c() || (i2 = this.b) == this.f10437c) {
            return false;
        }
        return jVar.x(i2);
    }
}
