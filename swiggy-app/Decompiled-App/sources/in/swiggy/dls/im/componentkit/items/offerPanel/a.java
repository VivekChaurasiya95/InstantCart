package in.swiggy.dls.im.componentkit.items.offerPanel;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart_widgets.pdp.offerpanel.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83933a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f83935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.view.stackedimageview.a f83936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f83938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f83939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f83940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f83941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f83942k;

    public a(String str, TextColor textColor, String str2, TextColor textColor2, in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar, String str3, TextColor textColor3, boolean z, c cVar, String str4, Function1 function1) {
        this.f83933a = str;
        this.b = textColor;
        this.f83934c = str2;
        this.f83935d = textColor2;
        this.f83936e = aVar;
        this.f83937f = str3;
        this.f83938g = textColor3;
        this.f83939h = z;
        this.f83940i = cVar;
        this.f83941j = str4;
        this.f83942k = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f83933a, aVar.f83933a) && this.b == aVar.b && Intrinsics.e(this.f83934c, aVar.f83934c) && this.f83935d == aVar.f83935d && this.f83936e.equals(aVar.f83936e) && Intrinsics.e(this.f83937f, aVar.f83937f) && this.f83938g == aVar.f83938g && this.f83939h == aVar.f83939h && this.f83940i == aVar.f83940i && Intrinsics.e(this.f83941j, aVar.f83941j) && this.f83942k.equals(aVar.f83942k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f83933a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        String str2 = this.f83934c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextColor textColor2 = this.f83935d;
        int iHashCode4 = (this.f83936e.hashCode() + ((iHashCode3 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31)) * 31;
        String str3 = this.f83937f;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TextColor textColor3 = this.f83938g;
        int iHashCode6 = (this.f83940i.hashCode() + w.c((iHashCode5 + (textColor3 == null ? 0 : textColor3.hashCode())) * 31, 31, this.f83939h)) * 31;
        String str4 = this.f83941j;
        return this.f83942k.hashCode() + ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("OfferPanelDataModel(text=", this.f83933a, ", textColor=", this.b, ", subText=");
        o6.y(sbS, this.f83934c, ", subTextColor=", this.f83935d, ", stackedImageDataModel=");
        sbS.append(this.f83936e);
        sbS.append(", additionalInfoText=");
        sbS.append(this.f83937f);
        sbS.append(", additionalInfoTextColor=");
        sbS.append(this.f83938g);
        sbS.append(", showBorder=");
        sbS.append(this.f83939h);
        sbS.append(", additionalInfoBackgroundColor=");
        sbS.append(this.f83940i);
        sbS.append(", ctaLink=");
        sbS.append(this.f83941j);
        sbS.append(", onCtaClick=");
        return androidx.activity.a.q(sbS, this.f83942k, ")");
    }
}
