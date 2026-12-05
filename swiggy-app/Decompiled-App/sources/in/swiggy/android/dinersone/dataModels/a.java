package in.swiggy.android.dinersone.dataModels;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.viewmodels.q;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f41533a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f41534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f41535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f41536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f41537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f41538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f41539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f41540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f41541j;

    public a(int i2, GridLayout gridLayout, ArrayList arrayList, q qVar, q qVar2, q qVar3, q qVar4, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, q qVar5) {
        this.f41533a = i2;
        this.b = gridLayout;
        this.f41534c = arrayList;
        this.f41535d = qVar;
        this.f41536e = qVar2;
        this.f41537f = qVar3;
        this.f41538g = qVar4;
        this.f41539h = observableBoolean;
        this.f41540i = observableBoolean2;
        this.f41541j = qVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f41533a == aVar.f41533a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f41534c, aVar.f41534c) && this.f41535d == aVar.f41535d && this.f41536e == aVar.f41536e && this.f41537f == aVar.f41537f && this.f41538g == aVar.f41538g && Intrinsics.e(this.f41539h, aVar.f41539h) && this.f41540i == aVar.f41540i && this.f41541j == aVar.f41541j;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f41533a) * 31;
        GridLayout gridLayout = this.b;
        int iHashCode2 = (iHashCode + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        ArrayList arrayList = this.f41534c;
        int iHashCode3 = (this.f41538g.hashCode() + ((this.f41537f.hashCode() + ((this.f41536e.hashCode() + ((this.f41535d.hashCode() + ((iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        ObservableBoolean observableBoolean = this.f41539h;
        return this.f41541j.hashCode() + ((this.f41540i.hashCode() + ((iHashCode3 + (observableBoolean != null ? observableBoolean.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "EventsDropDownFilterDataModel(restaurantCount=" + this.f41533a + ", gridLayout=" + this.b + ", facetList=" + this.f41534c + ", onViewRendered=" + this.f41535d + ", onTitleClicked=" + this.f41536e + ", onFacetSelected=" + this.f41537f + ", onPopupVisible=" + this.f41538g + ", popupVisibilityEvent=" + this.f41539h + ", hasUserClicked=" + this.f41540i + ", requestScrollToAccommodatePopup=" + this.f41541j + ")";
    }
}
