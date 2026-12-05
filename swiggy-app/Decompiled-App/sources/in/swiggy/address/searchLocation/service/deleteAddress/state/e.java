package in.swiggy.address.searchLocation.service.deleteAddress.state;

import defpackage.w;
import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f28508a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f28510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f28511e;

    public e(Address address, String str, String str2, a aVar, b bVar) {
        this.f28508a = address;
        this.b = str;
        this.f28509c = str2;
        this.f28510d = aVar;
        this.f28511e = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f28508a.equals(eVar.f28508a) && this.b.equals(eVar.b) && this.f28509c.equals(eVar.f28509c) && this.f28510d.equals(eVar.f28510d) && this.f28511e.equals(eVar.f28511e);
    }

    public final int hashCode() {
        return this.f28511e.hashCode() + ((this.f28510d.hashCode() + w.c((((((this.f28509c.hashCode() + w.b(((this.f28508a.hashCode() * 31) + 528764844) * 31, 31, this.b)) * 31) + 88775) * 31) + 2529) * 31, 31, false)) * 31);
    }

    public final String toString() {
        return "ShowDialog(address=" + this.f28508a + ", title=Are you sure you want to delete this address?, subTitleBold=" + this.b + ", subTitle=" + this.f28509c + ", ctaPositive=Yes, ctaNegative=No, dismissible=false, positiveAction=" + this.f28510d + ", negativeAction=" + this.f28511e + ")";
    }
}
