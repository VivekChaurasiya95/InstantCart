package in.swiggy.android.feature.landing.viewmodel;

import android.text.SpannableStringBuilder;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.faq.model.b f49375a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f49376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f49377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SpannableStringBuilder f49379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f49380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f49381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f49382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f49383j;

    public k(in.swiggy.android.tejas.feature.listing.faq.model.b bVar, int i2, String str, in.swiggy.android.analytics.interfaces.a aVar, HashMap map, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.listingkit.interfaces.k kVar2) {
        bVar.getClass();
        str.getClass();
        aVar.getClass();
        dVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        this.f49375a = bVar;
        this.b = aVar;
        this.f49376c = kVar;
        this.f49377d = kVar2;
        String strC = bVar.c();
        strC = strC == null ? "" : strC;
        this.f49378e = strC;
        String strB = bVar.b();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strB != null ? strB : "");
        CTA ctaA = bVar.a();
        if ((ctaA != null ? ctaA.getText() : null) != null) {
            int length = spannableStringBuilder.length() + 1;
            CTA ctaA2 = bVar.a();
            ctaA2.getClass();
            spannableStringBuilder.append((CharSequence) (" " + ctaA2.getText()));
            j jVar = new j(this);
            androidx.compose.ui.text.android.style.l lVar = new androidx.compose.ui.text.android.style.l(dVar.a(Font.Bold));
            CTA ctaA3 = bVar.a();
            ctaA3.getClass();
            String text = ctaA3.getText();
            text.getClass();
            spannableStringBuilder.setSpan(jVar, length, text.length() + length, 33);
            CTA ctaA4 = bVar.a();
            ctaA4.getClass();
            String text2 = ctaA4.getText();
            text2.getClass();
            spannableStringBuilder.setSpan(lVar, length, text2.length() + length, 33);
        }
        this.f49379f = spannableStringBuilder;
        int i3 = 0;
        this.f49380g = new ObservableBoolean(false);
        this.f49381h = bVar.a() != null;
        JSONObject jSONObject = new JSONObject();
        this.f49382i = new AnalyticsData(str, null, a1.o(jSONObject, jSONObject, "question", strC.length() >= 85 ? strC.substring(0, 85) : strC), "impression-faq-widget-detail", "click-faq-widget-detail", Integer.valueOf(i2), null, map, 66, null);
        this.f49383j = new i(this, i3);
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
        return this.f49382i;
    }
}
