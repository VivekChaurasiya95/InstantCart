package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableBoolean;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52847a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f52849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f52850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f52855j;

    public c0(String str, String str2, String str3, TextColor textColor, boolean z, String str4, String str5, in.swiggy.android.analytics.interfaces.a aVar) {
        str2.getClass();
        textColor.getClass();
        this.f52847a = str;
        this.b = str2;
        this.f52848c = str3;
        this.f52849d = textColor;
        this.f52850e = z;
        this.f52851f = str4;
        this.f52852g = str5;
        this.f52853h = aVar;
        boolean z2 = false;
        this.f52854i = new ObservableBoolean(false);
        if (str.length() != 0 && !z) {
            z2 = true;
        }
        this.f52855j = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f52847a.equals(c0Var.f52847a) && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f52848c, c0Var.f52848c) && this.f52849d == c0Var.f52849d && this.f52850e == c0Var.f52850e && Intrinsics.e(this.f52851f, c0Var.f52851f) && Intrinsics.e(this.f52852g, c0Var.f52852g) && this.f52853h.equals(c0Var.f52853h);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f52847a.hashCode() * 31, 31, this.b);
        String str = this.f52848c;
        int iC = defpackage.w.c(x0.c(this.f52849d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f52850e);
        String str2 = this.f52851f;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f52852g;
        return this.f52853h.hashCode() + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() throws JSONException {
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        String str = this.f52851f;
        linkedHashMapT.put("item_id", str == null ? "" : str);
        String str2 = this.f52852g;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMapT.put("store_id", str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("information-tag", this.b);
        jSONObject.put("item_id", str != null ? str : "");
        String string = JSONObjectInstrumentation.toString(jSONObject);
        in.swiggy.android.analytics.interfaces.a aVar = this.f52853h;
        aVar.a(aVar.s("store-item-view-instamart", "impression-product-information-tag", "-", 0, string, linkedHashMapT));
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ImPdpTagItemViewModel(iconUrl=", this.f52847a, ", text=", this.b, ", backgroundColor=");
        o6.y(sbW, this.f52848c, ", textColor=", this.f52849d, ", useSwitchBackground=");
        androidx.compose.ui.unit.a.B(sbW, this.f52850e, ", itemId=", this.f52851f, ", storeId=");
        sbW.append(this.f52852g);
        sbW.append(", eventHandler=");
        sbW.append(this.f52853h);
        sbW.append(")");
        return sbW.toString();
    }
}
