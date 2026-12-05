package in.swiggy.android.mvvm.viewmodels.account;

import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58009a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Address f58010c;

    public /* synthetic */ g(i iVar, Address address, int i2) {
        this.f58009a = i2;
        this.b = iVar;
        this.f58010c = address;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58009a;
        Address address = this.f58010c;
        i iVar = this.b;
        switch (i2) {
            case 0:
                iVar.e1.setValue(null);
                h hVar = (h) iVar.Y.getF87262a();
                hVar.getClass();
                address.getClass();
                i iVar2 = hVar.f58011a;
                String id = address.getId();
                if (id == null) {
                    id = "";
                }
                iVar2.r4();
                iVar2.u4("no-delete-address-click", id, address.z());
                break;
            default:
                iVar.e1.setValue(null);
                ((h) iVar.Y.getF87262a()).a(address);
                break;
        }
        return Unit.f87273a;
    }
}
