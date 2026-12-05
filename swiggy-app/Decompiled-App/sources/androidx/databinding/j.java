package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
public final class j extends in.swiggy.android.feature.logout.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10125g;

    public /* synthetic */ j(int i2) {
        this.f10125g = i2;
    }

    @Override // in.swiggy.android.feature.logout.a
    public final void Q(int i2, Object obj, Object obj2, Object obj3) {
        switch (this.f10125g) {
            case 0:
                p pVar = (p) obj;
                q qVar = (q) obj2;
                k kVar = (k) obj3;
                if (i2 == 1) {
                    pVar.e(qVar, kVar.f10126a, kVar.b);
                } else if (i2 == 2) {
                    pVar.f(qVar, kVar.f10126a, kVar.b);
                } else if (i2 == 3) {
                    pVar.g(kVar.f10126a, qVar);
                } else if (i2 == 4) {
                    pVar.h(qVar, kVar.f10126a, kVar.b);
                } else {
                    pVar.d(qVar);
                }
                break;
            default:
                ((m) obj).d(i2, (n) obj2);
                break;
        }
    }
}
