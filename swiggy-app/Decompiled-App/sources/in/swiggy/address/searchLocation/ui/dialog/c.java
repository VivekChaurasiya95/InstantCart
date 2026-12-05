package in.swiggy.address.searchLocation.ui.dialog;

import defpackage.w;
import in.swiggy.android.menu.header.s;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28745a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f28746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f28747d;

    public c(String str, String str2, s sVar, s sVar2) {
        this.f28745a = str;
        this.b = str2;
        this.f28746c = sVar;
        this.f28747d = sVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f28745a.equals(cVar.f28745a) && this.b.equals(cVar.b) && this.f28746c.equals(cVar.f28746c) && this.f28747d.equals(cVar.f28747d);
    }

    public final int hashCode() {
        return this.f28747d.hashCode() + ((this.f28746c.hashCode() + w.c((((((this.b.hashCode() + w.b(-788159020, 31, this.f28745a)) * 31) + 88775) * 31) + 2529) * 31, 31, false)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SearchLocationDialogState(title=Are you sure you want to delete this address?, subTitleBold=", this.f28745a, ", subTitle=", this.b, ", ctaPositive=Yes, ctaNegative=No, dismissible=false, positiveAction=");
        sbW.append(this.f28746c);
        sbW.append(", negativeAction=");
        sbW.append(this.f28747d);
        sbW.append(")");
        return sbW.toString();
    }
}
