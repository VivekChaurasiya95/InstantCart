package in.swiggy.android.locationhalfcard.viewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55538a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f55538a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f55538a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.f55548m.f(bVar.f55543h != null ? in.swiggy.android.commonapp.g.dineout_location_address_selector : in.swiggy.android.commonsui.ui.h.location_address_selector);
                bVar.f55546k.f(1);
                bVar.R3(true);
                Address address = bVar.f55539d;
                if (address != null) {
                    bVar.f55541f.invoke(address);
                }
                in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2 = bVar.f55540e;
                if (bVar2 != null) {
                    bVar.f55542g.invoke(bVar2);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.swiggylocation.base.a aVar = bVar.o;
                if (aVar != null) {
                    return new ObservableField(((in.swiggy.address.utils.c) aVar).h(AddressIconSize.size20, false));
                }
                Intrinsics.l("addressPresentation");
                throw null;
            case 2:
                Integer num = bVar.f55543h;
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                k kVar = bVar.n;
                if (kVar != null) {
                    return Integer.valueOf(kVar.t(in.swiggy.android.dls.f.textColorHighestEmphasis, iIntValue));
                }
                Intrinsics.l("mResourcesService");
                throw null;
            default:
                Integer num2 = bVar.f55543h;
                if (num2 == null) {
                    return null;
                }
                int iIntValue2 = num2.intValue();
                k kVar2 = bVar.n;
                if (kVar2 != null) {
                    return Integer.valueOf(kVar2.t(in.swiggy.android.dls.f.textColorMedEmphasis, iIntValue2));
                }
                Intrinsics.l("mResourcesService");
                throw null;
        }
    }
}
