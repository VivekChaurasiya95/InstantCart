package in.swiggy.dls.componentkit.deals.datamodels;

import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.k;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f80843a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f80844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f80845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f80846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f80847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f80848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f80849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f80850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f80851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.b f80852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget_item_booking_card.b f80853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f80854m;

    public b(c cVar, f fVar, f fVar2, f fVar3, g gVar, e eVar, ArrayList arrayList, String str, TextColor textColor, String str2, in.swiggy.dls.common_component_kit.model.b bVar, in.swiggy.android.widget_item_booking_card.b bVar2, k kVar) {
        str2.getClass();
        this.f80843a = cVar;
        this.b = fVar;
        this.f80844c = fVar2;
        this.f80845d = fVar3;
        this.f80846e = gVar;
        this.f80847f = eVar;
        this.f80848g = arrayList;
        this.f80849h = str;
        this.f80850i = textColor;
        this.f80851j = str2;
        this.f80852k = bVar;
        this.f80853l = bVar2;
        this.f80854m = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f80843a.equals(bVar.f80843a) && this.b.equals(bVar.b) && this.f80844c.equals(bVar.f80844c) && this.f80845d.equals(bVar.f80845d) && this.f80846e.equals(bVar.f80846e) && this.f80847f.equals(bVar.f80847f) && this.f80848g.equals(bVar.f80848g) && Intrinsics.e(this.f80849h, bVar.f80849h) && this.f80850i == bVar.f80850i && Intrinsics.e(this.f80851j, bVar.f80851j) && this.f80852k.equals(bVar.f80852k) && this.f80853l == bVar.f80853l && Intrinsics.e(this.f80854m, bVar.f80854m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f80848g, (this.f80847f.hashCode() + ((this.f80846e.hashCode() + ((this.f80845d.hashCode() + ((this.f80844c.hashCode() + ((this.b.hashCode() + (this.f80843a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31);
        String str = this.f80849h;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        TextColor textColor = this.f80850i;
        int iHashCode2 = (this.f80853l.hashCode() + ((this.f80852k.hashCode() + w.b((iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31, 31, this.f80851j)) * 31)) * 31;
        k kVar = this.f80854m;
        return iHashCode2 + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        return "DealInfoCardDataModel(dealStatusInfo=" + this.f80843a + ", dateInfo=" + this.b + ", dayInfo=" + this.f80844c + ", guestInfo=" + this.f80845d + ", venueDetails=" + this.f80846e + ", offerDetails=" + this.f80847f + ", ctas=" + this.f80848g + ", callOutText=" + this.f80849h + ", callOutTextColor=" + this.f80850i + ", accessibilityText=" + this.f80851j + ", borderStyle=" + this.f80852k + ", onLocationButtonClick=" + this.f80853l + ", nudge=" + this.f80854m + ")";
    }
}
