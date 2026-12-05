package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.discovery.usecases.b1;
import in.swiggy.android.discovery.usecases.c1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42219a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f42219a = i2;
        this.b = obj;
    }

    @Override // dagger.a
    public final Object get() {
        int i2 = this.f42219a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((k) obj).m4();
            case 1:
                return (b1) obj;
            default:
                return (c1) obj;
        }
    }
}
