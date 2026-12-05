package in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel;

import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a f82942a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DropdownType f82943c;

    public a(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar, e eVar, DropdownType dropdownType, int i2) {
        aVar = (i2 & 1) != 0 ? null : aVar;
        eVar = (i2 & 2) != 0 ? null : eVar;
        dropdownType = (i2 & 4) != 0 ? DropdownType.NONE : dropdownType;
        dropdownType.getClass();
        this.f82942a = aVar;
        this.b = eVar;
        this.f82943c = dropdownType;
    }

    public final int a() {
        e eVar;
        DropdownType dropdownType = DropdownType.GUEST;
        DropdownType dropdownType2 = this.f82943c;
        if (dropdownType2 == dropdownType) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = this.f82942a;
            if (aVar != null) {
                return (aVar.f82497d - aVar.f82496c) + 1;
            }
        } else if (dropdownType2 == DropdownType.DATE && (eVar = this.b) != null) {
            return eVar.f82552d.size();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82942a, aVar.f82942a) && Intrinsics.e(this.b, aVar.b) && this.f82943c == aVar.f82943c;
    }

    public final int hashCode() {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = this.f82942a;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        e eVar = this.b;
        return this.f82943c.hashCode() + ((iHashCode + (eVar != null ? eVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "GuestAndDateDropDownDataModel(guestCountDataModel=" + this.f82942a + ", dateAndSlotDataModel=" + this.b + ", dropdownType=" + this.f82943c + ")";
    }
}
