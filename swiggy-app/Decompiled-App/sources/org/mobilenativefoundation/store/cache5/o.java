package org.mobilenativefoundation.store.cache5;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f90403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f90404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f90405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f90406h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(Object obj, int i2, m mVar, int i3) {
        super(obj, i2, mVar);
        this.f90403e = i3;
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public m a() {
        switch (this.f90403e) {
            case 0:
                return this.f90406h;
            default:
                return super.a();
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public void b(m mVar) {
        switch (this.f90403e) {
            case 1:
                mVar.getClass();
                this.f90406h = mVar;
                break;
            default:
                super.b(mVar);
                break;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public m c() {
        switch (this.f90403e) {
            case 1:
                return this.f90405g;
            default:
                return super.c();
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public void f(m mVar) {
        switch (this.f90403e) {
            case 1:
                mVar.getClass();
                this.f90405g = mVar;
                break;
            default:
                super.f(mVar);
                break;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public m g() {
        switch (this.f90403e) {
            case 0:
                return this.f90405g;
            default:
                return super.g();
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public m h() {
        switch (this.f90403e) {
            case 1:
                return this.f90406h;
            default:
                return super.h();
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public long j() {
        switch (this.f90403e) {
            case 1:
                return this.f90404f;
            default:
                return super.j();
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public void k(m mVar) {
        switch (this.f90403e) {
            case 0:
                mVar.getClass();
                this.f90406h = mVar;
                break;
            default:
                super.k(mVar);
                break;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public void l(long j2) {
        switch (this.f90403e) {
            case 0:
                this.f90404f = j2;
                break;
            default:
                super.l(j2);
                break;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public long n() {
        switch (this.f90403e) {
            case 0:
                return this.f90404f;
            default:
                return super.n();
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public void o(long j2) {
        switch (this.f90403e) {
            case 1:
                this.f90404f = j2;
                break;
            default:
                super.o(j2);
                break;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.q, org.mobilenativefoundation.store.cache5.m
    public void p(m mVar) {
        switch (this.f90403e) {
            case 0:
                mVar.getClass();
                this.f90405g = mVar;
                break;
            default:
                super.p(mVar);
                break;
        }
    }
}
