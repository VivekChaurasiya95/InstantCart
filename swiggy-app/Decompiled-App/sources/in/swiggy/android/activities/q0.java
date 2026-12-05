package in.swiggy.android.activities;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29865a;
    public final /* synthetic */ SearchLocationActivityV3 b;

    public /* synthetic */ q0(SearchLocationActivityV3 searchLocationActivityV3, int i2) {
        this.f29865a = i2;
        this.b = searchLocationActivityV3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29865a;
        SearchLocationActivityV3 searchLocationActivityV3 = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = SearchLocationActivityV3.B;
                if (zBooleanValue) {
                    searchLocationActivityV3.C0().S3();
                }
                break;
            case 1:
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                int i4 = SearchLocationActivityV3.B;
                if (jVar instanceof in.swiggy.android.permission.g) {
                    searchLocationActivityV3.C0().V3();
                } else if (jVar instanceof in.swiggy.android.permission.h) {
                    searchLocationActivityV3.C0().N3(true);
                }
                break;
            default:
                in.swiggy.android.permission.b bVar = searchLocationActivityV3.z;
                in.swiggy.address.ui.addAddress.b bVar2 = (in.swiggy.address.ui.addAddress.b) obj;
                if ((bVar2 instanceof in.swiggy.address.ui.addAddress.d) || (bVar2 instanceof in.swiggy.address.ui.addAddress.e)) {
                    bVar.f62154d.invoke();
                } else if (bVar2 instanceof in.swiggy.address.ui.addAddress.c) {
                    searchLocationActivityV3.A.c();
                } else {
                    int i5 = SearchLocationActivityV3.B;
                }
                break;
        }
        return Unit.f87273a;
    }
}
