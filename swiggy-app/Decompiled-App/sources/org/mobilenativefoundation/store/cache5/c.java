package org.mobilenativefoundation.store.cache5;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90393a;
    public final m b;

    public c(int i2) {
        this.f90393a = i2;
        switch (i2) {
            case 1:
                b bVar = new b(1);
                bVar.b = bVar;
                bVar.f90392c = bVar;
                this.b = bVar;
                break;
            default:
                b bVar2 = new b(0);
                bVar2.b = bVar2;
                bVar2.f90392c = bVar2;
                this.b = bVar2;
                break;
        }
    }

    public final boolean a(m mVar) {
        int i2 = this.f90393a;
        k kVar = k.f90401a;
        mVar.getClass();
        switch (i2) {
            case 0:
                m mVarA = mVar.a();
                m mVarG = mVar.g();
                mVarA.p(mVarG);
                mVarG.k(mVarA);
                mVar.p(kVar);
                mVar.k(kVar);
                return mVarG != kVar;
            default:
                m mVarH = mVar.h();
                m mVarC = mVar.c();
                mVarH.f(mVarC);
                mVarC.b(mVarH);
                mVar.f(kVar);
                mVar.b(kVar);
                return mVarC != kVar;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.l
    public final void add(Object obj) {
        int i2 = this.f90393a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                m mVar2 = (m) obj;
                mVar2.getClass();
                m mVarA = mVar2.a();
                m mVarG = mVar2.g();
                mVarA.p(mVarG);
                mVarG.k(mVarA);
                b bVar = (b) mVar;
                m mVar3 = bVar.f90392c;
                mVar3.p(mVar2);
                mVar2.k(mVar3);
                mVar2.p(bVar);
                bVar.f90392c = mVar2;
                break;
            default:
                m mVar4 = (m) obj;
                mVar4.getClass();
                m mVarH = mVar4.h();
                m mVarC = mVar4.c();
                mVarH.f(mVarC);
                mVarC.b(mVarH);
                b bVar2 = (b) mVar;
                m mVar5 = bVar2.f90392c;
                mVar5.f(mVar4);
                mVar4.b(mVar5);
                mVar4.f(bVar2);
                bVar2.f90392c = mVar4;
                break;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.j
    public final void clear() {
        int i2 = this.f90393a;
        k kVar = k.f90401a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) mVar;
                m mVar2 = bVar.b;
                while (mVar2 != bVar) {
                    m mVarG = mVar2.g();
                    mVar2.p(kVar);
                    mVar2.k(kVar);
                    mVar2 = mVarG;
                }
                bVar.b = bVar;
                bVar.f90392c = bVar;
                break;
            default:
                b bVar2 = (b) mVar;
                m mVar3 = bVar2.b;
                while (mVar3 != bVar2) {
                    m mVarC = mVar3.c();
                    mVar3.f(kVar);
                    mVar3.b(kVar);
                    mVar3 = mVarC;
                }
                bVar2.b = bVar2;
                bVar2.f90392c = bVar2;
                break;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.j
    public final boolean contains(Object obj) {
        int i2 = this.f90393a;
        k kVar = k.f90401a;
        switch (i2) {
            case 0:
                return ((m) obj).g() != kVar;
            default:
                return ((m) obj).c() != kVar;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f90393a) {
            case 0:
                return kotlin.sequences.o.a(new LocalCache$AccessQueue$iterator$1(this, null));
            default:
                return kotlin.sequences.o.a(new LocalCache$WriteQueue$iterator$1(this, null));
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.j
    public final Object peek() {
        int i2 = this.f90393a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) mVar;
                m mVar2 = bVar.b;
                if (mVar2 == bVar) {
                    return null;
                }
                return mVar2;
            default:
                b bVar2 = (b) mVar;
                m mVar3 = bVar2.b;
                if (mVar3 == bVar2) {
                    return null;
                }
                return mVar3;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.l
    public final Object poll() {
        int i2 = this.f90393a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) mVar;
                m mVar2 = bVar.b;
                if (mVar2 == bVar) {
                    return null;
                }
                a(mVar2);
                return mVar2;
            default:
                b bVar2 = (b) mVar;
                m mVar3 = bVar2.b;
                if (mVar3 == bVar2) {
                    return null;
                }
                a(mVar3);
                return mVar3;
        }
    }

    @Override // org.mobilenativefoundation.store.cache5.j
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        switch (this.f90393a) {
            case 0:
                break;
        }
        return a((m) obj);
    }
}
