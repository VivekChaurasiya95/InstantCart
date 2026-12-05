package coil3.decode;

import com.facebook.internal.x;
import okio.BufferedSource;
import okio.e0;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f13546a;
    public final okio.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AutoCloseable f13548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f13549e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k0 f13551g;

    public m(e0 e0Var, okio.o oVar, String str, AutoCloseable autoCloseable) {
        this.f13546a = e0Var;
        this.b = oVar;
        this.f13547c = str;
        this.f13548d = autoCloseable;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f13549e) {
            try {
                this.f13550f = true;
                k0 k0Var = this.f13551g;
                if (k0Var != null) {
                    try {
                        k0Var.close();
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused) {
                    }
                }
                AutoCloseable autoCloseable = this.f13548d;
                if (autoCloseable != null) {
                    try {
                        androidx.compose.ui.unit.a.t(autoCloseable);
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // coil3.decode.n
    public final e0 e1() {
        e0 e0Var;
        synchronized (this.f13549e) {
            if (this.f13550f) {
                throw new IllegalStateException("closed");
            }
            e0Var = this.f13546a;
        }
        return e0Var;
    }

    @Override // coil3.decode.n
    public final okio.o getFileSystem() {
        return this.b;
    }

    @Override // coil3.decode.n
    public final in.swiggy.android.menupage.fragment.g h() {
        return null;
    }

    @Override // coil3.decode.n
    public final BufferedSource source() {
        synchronized (this.f13549e) {
            if (this.f13550f) {
                throw new IllegalStateException("closed");
            }
            k0 k0Var = this.f13551g;
            if (k0Var != null) {
                return k0Var;
            }
            k0 k0VarS = x.s(this.b.source(this.f13546a));
            this.f13551g = k0VarS;
            return k0VarS;
        }
    }
}
