package in.swiggy.android.widget.grid.dish.first.compose.kit;

import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72188a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GridDishFirstDietaryType f72190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f72194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f72195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f72196j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f72197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f72198l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f72199m;
    public final List n;
    public final m0 o;
    public final String p;
    public final ItemButtonSize q;

    public j0(String str, String str2, String str3, GridDishFirstDietaryType gridDishFirstDietaryType, String str4, String str5, String str6, boolean z, boolean z2, String str7, String str8, kotlinx.coroutines.flow.e0 e0Var, String str9, m0 m0Var, int i2) {
        String str10 = (i2 & 4096) != 0 ? null : str9;
        EmptyList emptyList = EmptyList.f87280a;
        m0 m0Var2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? m0Var : null;
        ItemButtonSize itemButtonSize = ItemButtonSize.SMALL;
        gridDishFirstDietaryType.getClass();
        emptyList.getClass();
        itemButtonSize.getClass();
        this.f72188a = str;
        this.b = str2;
        this.f72189c = str3;
        this.f72190d = gridDishFirstDietaryType;
        this.f72191e = str4;
        this.f72192f = str5;
        this.f72193g = str6;
        this.f72194h = z;
        this.f72195i = z2;
        this.f72196j = str7;
        this.f72197k = str8;
        this.f72198l = e0Var;
        this.f72199m = str10;
        this.n = emptyList;
        this.o = m0Var2;
        this.p = "";
        this.q = itemButtonSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f72188a, j0Var.f72188a) && Intrinsics.e(this.b, j0Var.b) && Intrinsics.e(this.f72189c, j0Var.f72189c) && this.f72190d == j0Var.f72190d && Intrinsics.e(this.f72191e, j0Var.f72191e) && Intrinsics.e(this.f72192f, j0Var.f72192f) && Intrinsics.e(this.f72193g, j0Var.f72193g) && this.f72194h == j0Var.f72194h && this.f72195i == j0Var.f72195i && Intrinsics.e(this.f72196j, j0Var.f72196j) && Intrinsics.e(this.f72197k, j0Var.f72197k) && Intrinsics.e(this.f72198l, j0Var.f72198l) && Intrinsics.e(this.f72199m, j0Var.f72199m) && Intrinsics.e(this.n, j0Var.n) && Intrinsics.e(this.o, j0Var.o) && Intrinsics.e(this.p, j0Var.p) && this.q == j0Var.q;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f72188a.hashCode() * 31, 31, this.b);
        String str = this.f72189c;
        int iHashCode = (this.f72190d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f72191e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72192f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f72193g;
        int iB2 = defpackage.w.b(defpackage.w.c(defpackage.w.c((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f72194h), 31, this.f72195i), 31, this.f72196j);
        String str5 = this.f72197k;
        int iE = com.swiggy.gandalf.widgets.v2.h.e(this.f72198l, (iB2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.f72199m;
        int iD = androidx.camera.camera2.internal.l.d((iE + (str6 == null ? 0 : str6.hashCode())) * 31, 29791, this.n);
        m0 m0Var = this.o;
        return this.q.hashCode() + defpackage.w.b((iD + (m0Var != null ? m0Var.hashCode() : 0)) * 28629151, 961, this.p);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridDishFirstUiData(title=", this.f72188a, ", price=", this.b, ", struckThroughPrice=");
        sbW.append(this.f72189c);
        sbW.append(", dietaryType=");
        sbW.append(this.f72190d);
        sbW.append(", imageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f72191e, ", ratingText=", this.f72192f, ", metaInfoText=");
        androidx.compose.ui.unit.a.A(sbW, this.f72193g, ", isUnavailable=", this.f72194h, ", showAddButton=");
        androidx.compose.ui.unit.a.B(sbW, this.f72195i, ", addButtonText=", this.f72196j, ", outOfStockText=");
        sbW.append(this.f72197k);
        sbW.append(", quantity=");
        sbW.append(this.f72198l);
        sbW.append(", tagAssetId=");
        androidx.activity.a.A(sbW, this.f72199m, ", metaTags=", this.n, ", imageBadge=null, contentDescription=null, valueOffer=");
        sbW.append(this.o);
        sbW.append(", ratingBand=null, menuTag=null, oneBanner=null, restaurantInfo=null, accessibilityDescription=");
        sbW.append(this.p);
        sbW.append(", priceWithSuperscriptHtml=null, unavailableButtonSize=");
        sbW.append(this.q);
        sbW.append(")");
        return sbW.toString();
    }
}
