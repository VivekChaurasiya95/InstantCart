package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient t f10110a;

    public final void b() {
        synchronized (this) {
            try {
                t tVar = this.f10110a;
                if (tVar == null) {
                    return;
                }
                tVar.c(0, this, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(int i2) {
        synchronized (this) {
            try {
                t tVar = this.f10110a;
                if (tVar == null) {
                    return;
                }
                tVar.c(i2, this, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.n
    public void y3(m mVar) {
        synchronized (this) {
            try {
                t tVar = this.f10110a;
                if (tVar == null) {
                    return;
                }
                tVar.f(mVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.n
    public void z(m mVar) {
        synchronized (this) {
            try {
                if (this.f10110a == null) {
                    this.f10110a = new t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10110a.a(mVar);
    }
}
