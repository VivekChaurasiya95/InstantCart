package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f67781a;

    public s(t tVar) {
        this.f67781a = tVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        t tVar = this.f67781a;
        in.swiggy.android.tejas.feature.listing.faq.model.b bVar = tVar.f67782a;
        CTA ctaA = bVar.a();
        if ((ctaA != null ? ctaA.getLink() : null) != null) {
            tVar.f2(tVar.f67789i, "click-faq-hyperlink", new TrackFaqV2ItemViewModel$launchDeepLink$1(1, tVar.b, in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
            in.swiggy.android.track.v4.navigation.a aVar = tVar.f67784d;
            CTA ctaA2 = bVar.a();
            ctaA2.getClass();
            in.swiggy.android.track.v4.navigation.a.b(aVar, ctaA2.getLink(), null, 6);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f67781a.f67783c.a(in.swiggy.android.track.g.track_faq_hyperlink_color));
    }
}
