package in.swiggy.android.feature.landing.viewmodel;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f49373a;

    public j(k kVar) {
        this.f49373a = kVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        k kVar = this.f49373a;
        in.swiggy.android.tejas.feature.listing.faq.model.b bVar = kVar.f49375a;
        CTA ctaA = bVar.a();
        if ((ctaA != null ? ctaA.getLink() : null) != null) {
            kVar.f2(kVar.f49382i, "click-faq-hyperlink", new FaqItemViewModel$launchDeepLink$1(1, kVar.b, in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
            CTA ctaA2 = bVar.a();
            ctaA2.getClass();
            in.swiggy.android.listingkit.interfaces.k.v(kVar.f49377d, "deeplink", ctaA2.getLink(), null, 4);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f49373a.f49376c.a(in.swiggy.android.commonapp.e.color_7302060C));
    }
}
