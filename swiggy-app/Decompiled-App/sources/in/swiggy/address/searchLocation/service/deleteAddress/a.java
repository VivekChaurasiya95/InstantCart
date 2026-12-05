package in.swiggy.address.searchLocation.service.deleteAddress;

import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28495a;
    public final /* synthetic */ Address b;

    public /* synthetic */ a(Address address, int i2) {
        this.f28495a = i2;
        this.b = address;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zEquals;
        int i2 = this.f28495a;
        Address address = this.b;
        Address address2 = (Address) obj;
        switch (i2) {
            case 0:
                zEquals = !Intrinsics.e(address2.getId(), address.getId());
                break;
            default:
                address2.getClass();
                String id = address2.getId();
                if (id == null) {
                    id = "";
                }
                zEquals = id.equals(address.getId());
                break;
        }
        return Boolean.valueOf(zEquals);
    }
}
