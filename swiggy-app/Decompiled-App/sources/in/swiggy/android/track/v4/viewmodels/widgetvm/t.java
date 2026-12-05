package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.text.SpannableStringBuilder;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.faq.model.b f67782a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f67785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SpannableStringBuilder f67786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f67787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f67788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f67789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f67790j;

    public t(in.swiggy.android.tejas.feature.listing.faq.model.b bVar, int i2, String str, in.swiggy.android.analytics.interfaces.a aVar, HashMap map, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.track.v4.navigation.a aVar2, String str2) {
        String text;
        bVar.getClass();
        str.getClass();
        aVar.getClass();
        dVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f67782a = bVar;
        this.b = aVar;
        this.f67783c = kVar;
        this.f67784d = aVar2;
        String strC = bVar.c();
        strC = strC == null ? "" : strC;
        this.f67785e = strC;
        String strB = bVar.b();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strB != null ? strB : "");
        CTA ctaA = bVar.a();
        if (ctaA != null && (text = ctaA.getText()) != null) {
            int length = spannableStringBuilder.length() + 1;
            spannableStringBuilder.append((CharSequence) " ".concat(text));
            s sVar = new s(this);
            androidx.compose.ui.text.android.style.l lVar = new androidx.compose.ui.text.android.style.l(dVar.a(Font.Bold));
            spannableStringBuilder.setSpan(sVar, length, text.length() + length, 33);
            spannableStringBuilder.setSpan(lVar, length, text.length() + length, 33);
        }
        this.f67786f = spannableStringBuilder;
        int i3 = 0;
        this.f67787g = new ObservableBoolean(false);
        this.f67788h = bVar.a() != null;
        JSONObject jSONObject = new JSONObject();
        this.f67789i = new AnalyticsData(str, null, a1.o(jSONObject, jSONObject, str2 != null ? "faq_question" : "question", strC.length() >= 85 ? strC.substring(0, 85) : strC), "impression-faq-widget-detail", str2 == null ? "click-faq-details" : str2, Integer.valueOf(i2), null, map, 66, null);
        this.f67790j = new r(this, i3);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f67789i;
    }
}
