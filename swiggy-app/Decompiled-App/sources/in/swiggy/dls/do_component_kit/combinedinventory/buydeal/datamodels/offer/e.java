package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82581a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dataencryption.c f82584e;

    public e(String str, String str2, TextColor textColor, List list, in.swiggy.android.dataencryption.c cVar) {
        textColor.getClass();
        list.getClass();
        this.f82581a = str;
        this.b = str2;
        this.f82582c = textColor;
        this.f82583d = list;
        this.f82584e = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return Intrinsics.e(this.f82581a, eVar.f82581a) && Intrinsics.e(this.b, eVar.b) && this.f82582c == eVar.f82582c && Intrinsics.e(this.f82583d, eVar.f82583d) && this.f82584e == eVar.f82584e;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f82581a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.f82584e.hashCode() + l.d(x0.c(this.f82582c, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.f82583d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DealOfferWidgetDataModel(title=", this.f82581a, ", footer=", this.b, ", footerTextColor=");
        sbW.append(this.f82582c);
        sbW.append(", dealOfferList=");
        sbW.append(this.f82583d);
        sbW.append(", onOffersListEmpty=");
        sbW.append(this.f82584e);
        sbW.append(")");
        return sbW.toString();
    }
}
