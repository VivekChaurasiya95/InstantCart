package in.swiggy.android.feature.collection;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.contextualtriggerkit.models.TriggerReason;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 implements in.swiggy.android.contextualtriggerkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f48187a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f48189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f48190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f48191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f48192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f48193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f48194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.periodic.module.b f48195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f48196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f48197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dosplitbill.presentation.ui.b f48198m;

    public t0(in.swiggy.android.commonapp.navigator.d dVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar, String str, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.discovery.contextualtrigger.triggers.d dVar2) {
        ObservableField observableField;
        str.getClass();
        this.f48187a = cVar;
        this.b = kVar;
        this.f48188c = str;
        this.f48189d = aVar;
        this.f48190e = new ObservableField();
        this.f48191f = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f48192g = new MutableLiveData();
        this.f48193h = new ObservableBoolean(true);
        this.f48194i = new ObservableBoolean(false);
        this.f48195j = new in.swiggy.android.cappingsdk.periodic.module.b(15);
        this.f48196k = (dVar2 == null || (observableField = dVar2.f41721f) == null) ? new ObservableField(Float.valueOf(5.0f)) : observableField;
        this.f48197l = new h(this, 4);
        this.f48198m = new in.swiggy.android.dosplitbill.presentation.ui.b(9);
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableField a() {
        return this.f48190e;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableBoolean b() {
        return this.f48193h;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final Function0 c() {
        return this.f48197l;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void d() {
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void f() {
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final MutableLiveData g() {
        return this.f48192g;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableField h() {
        return this.f48196k;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void i() {
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void init() {
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void j(ContextualTrigger contextualTrigger) {
        String mediaUrl;
        String link;
        String str;
        if (contextualTrigger != null) {
            String collapsedTitle = contextualTrigger.getCollapsedTitle();
            String title = contextualTrigger.getTitle();
            String subtitle = contextualTrigger.getSubtitle();
            TextColor textColorJ = com.facebook.appevents.codeless.i.J(contextualTrigger.getSubtitleColor());
            TextColor textColorJ2 = com.facebook.appevents.codeless.i.J(contextualTrigger.getTitleColor());
            TextColor textColorJ3 = com.facebook.appevents.codeless.i.J(contextualTrigger.getCollapsedTitleColor());
            String strokeColor = contextualTrigger.getStrokeColor();
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            in.swiggy.android.dls.cardcontainer.p pVarD = in.swiggy.android.dlsutils.e.d(strokeColor, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
            String crossTintColor = contextualTrigger.getCrossTintColor();
            if (contextualTrigger.isLottie()) {
                mediaUrl = contextualTrigger.getMediaUrl();
            } else {
                String mediaUrl2 = contextualTrigger.getMediaUrl();
                if (!com.facebook.appevents.codeless.i.A(contextualTrigger)) {
                    f2 = 31.0f;
                }
                mediaUrl = in.swiggy.android.commonapp.navigator.d.o(mediaUrl2, f2, com.facebook.appevents.codeless.i.A(contextualTrigger) ? 54.0f : 28.0f, this.f48187a);
            }
            boolean zIsLottie = contextualTrigger.isLottie();
            CTA cta = contextualTrigger.getCta();
            if (cta == null || (link = cta.getLink()) == null) {
                link = "";
                str = link;
            } else {
                str = "";
            }
            String id = contextualTrigger.getId();
            String strM = str;
            String requestId = contextualTrigger.getRequestId();
            long showAfterTime = ((long) contextualTrigger.getShowAfterTime()) * 1000;
            long hideAfterTime = ((long) contextualTrigger.getHideAfterTime()) * 1000;
            String subtitleColor = contextualTrigger.getSubtitleColor();
            AccessibilityData accessibility = contextualTrigger.getAccessibility();
            if (accessibility != null) {
                strM = defpackage.w.m(accessibility.getAltText(), CLConstants.DOT_SALT_DELIMETER, accessibility.getAltTextCta());
            }
            CardThemeColor cardThemeColorA = in.swiggy.android.dlsutils.a.a(contextualTrigger.getFillColor(), CardThemeColor.COLOR_BACKGROUND_PRIMARY);
            CTA cta2 = contextualTrigger.getCta();
            String type = cta2 != null ? cta2.getType() : null;
            CTA cta3 = contextualTrigger.getCta();
            this.f48190e.f(new in.swiggy.android.contextualtriggerkit.models.a(collapsedTitle, title, subtitle, textColorJ, textColorJ2, textColorJ3, pVarD, crossTintColor, mediaUrl, zIsLottie, link, id, requestId, showAfterTime, hideAfterTime, subtitleColor, strM, cardThemeColorA, false, type, cta3 != null ? cta3.getText() : null, TriggerReason.Time, contextualTrigger.getFillColor().length() == 0, contextualTrigger.getHideCrossIcon()));
            CTA cta4 = contextualTrigger.getCta();
            if (kotlin.text.x.q(cta4 != null ? cta4.getType() : null, "call", false)) {
                this.f48194i.f(true);
                in.swiggy.android.analytics.interfaces.a aVar = this.f48189d;
                aVar.a(aVar.t(this.f48188c, "impression-need-help-button", "-", 9999));
            }
        }
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final Function1 k() {
        return this.f48198m;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void l() {
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final Function0 m() {
        return this.f48195j;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableField n() {
        return this.f48191f;
    }
}
