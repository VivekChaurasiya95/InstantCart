package in.swiggy.android.activities;

import in.juspay.hyperutil.constants.LogLevel;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29827a;
    public final /* synthetic */ AddressActivityV5 b;

    public /* synthetic */ a(AddressActivityV5 addressActivityV5, int i2) {
        this.f29827a = i2;
        this.b = addressActivityV5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29827a;
        AddressActivityV5 addressActivityV5 = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = AddressActivityV5.y;
                if (zBooleanValue) {
                    addressActivityV5.C0().Y3();
                }
                return Unit.f87273a;
            case 1:
                Exception exc = (Exception) obj;
                int i4 = AddressActivityV5.y;
                exc.getClass();
                HashMap map = new HashMap();
                map.put(LogLevel.EXCEPTION, String.valueOf(exc.getMessage()));
                in.swiggy.android.analytics.newrelic.b bVar = addressActivityV5.f29749m;
                if (bVar != null) {
                    bVar.a("pin_revamp", map);
                    return Unit.f87273a;
                }
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            case 2:
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                int i5 = AddressActivityV5.y;
                if (jVar instanceof in.swiggy.android.permission.g) {
                    addressActivityV5.C0().p.setValue(in.swiggy.address.ui.addAddress.c.f28863a);
                } else if (jVar instanceof in.swiggy.android.permission.h) {
                    addressActivityV5.C0().R3(true);
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.permission.b bVar2 = addressActivityV5.q;
                in.swiggy.address.ui.addAddress.b bVar3 = (in.swiggy.address.ui.addAddress.b) obj;
                if ((bVar3 instanceof in.swiggy.address.ui.addAddress.d) || (bVar3 instanceof in.swiggy.address.ui.addAddress.e)) {
                    bVar2.f62154d.invoke();
                } else if (bVar3 instanceof in.swiggy.address.ui.addAddress.c) {
                    addressActivityV5.r.c();
                } else {
                    int i6 = AddressActivityV5.y;
                }
                return Unit.f87273a;
        }
    }
}
