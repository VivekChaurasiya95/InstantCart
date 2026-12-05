package in.swiggy.android.searchresults.removefilter;

import android.text.SpannableStringBuilder;
import androidx.compose.ui.text.android.style.l;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f64106k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i iVar, AnalyticsData analyticsData) {
        super(iVar, analyticsData);
        iVar.getClass();
        this.f64106k = iVar;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        i iVar = this.f64106k;
        for (h hVar : iVar.a().d()) {
            int length = spannableStringBuilder.length();
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                spannableStringBuilder.setSpan(new l(a().a(Font.Bold), 2), length, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) hVar.a());
            }
        }
        this.f64102g = spannableStringBuilder;
        Cta ctaB = iVar.a().b();
        if (ctaB != null) {
            String link = ctaB.getLink();
            link.getClass();
            this.f64104i = link;
            this.f64103h.f(com.google.android.play.core.appupdate.b.K(ctaB.getText()));
        }
    }
}
