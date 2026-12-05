package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52878a;
    public final CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f52879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f52881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f52884h = LazyKt.lazy(new h0(this, 0));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f52886j;

    public i0(String str, CTA cta, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.analytics.interfaces.a aVar, ArrayList arrayList, String str2, String str3) {
        this.f52878a = str;
        this.b = cta;
        this.f52879c = kVar;
        this.f52880d = aVar;
        this.f52881e = arrayList;
        this.f52882f = str2;
        this.f52883g = str3;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f52885i = observableBoolean;
        ObservableField observableField = new ObservableField("");
        this.f52886j = observableField;
        String text = cta.getText();
        text = (text == null || StringsKt.T(text)) ? null : text;
        observableBoolean.f(true ^ (text == null || StringsKt.T(text)));
        if (text != null) {
            observableField.f(text);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f52880d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return (AnalyticsData) this.f52884h.getF87262a();
    }
}
