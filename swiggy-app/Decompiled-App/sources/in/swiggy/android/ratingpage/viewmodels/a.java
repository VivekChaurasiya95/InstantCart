package in.swiggy.android.ratingpage.viewmodels;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.databinding.ObservableField;
import in.swiggy.android.base.g;
import in.swiggy.android.commonsui.ui.f;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends g {
    public final in.swiggy.android.feature.offers.newsortfilter.a D;
    public final SharedPreferences E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableField I;
    public final ObservableField J;
    public final ObservableField K;

    public a(in.swiggy.android.feature.offers.newsortfilter.a aVar, SharedPreferences sharedPreferences) {
        aVar.getClass();
        sharedPreferences.getClass();
        this.D = aVar;
        this.E = sharedPreferences;
        this.F = new ObservableField();
        this.G = new ObservableField();
        this.H = new ObservableField();
        this.I = new ObservableField();
        this.J = new ObservableField();
        this.K = new ObservableField("");
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.J.f(Integer.valueOf(Y3().a(f.white)));
        this.K.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/playstore.lottie");
        b4().a(b4().t("app-rating-nudge-screen", "app-rating-nudge-screen", "-", 9999));
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        if (bundle != null) {
            this.F.f(bundle.getString("rate_title"));
            this.G.f(bundle.getString("rate_subtitle"));
            this.I.f(bundle.getString("rate_button_title"));
            this.H.f(bundle.getString("rate_skip_title"));
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        b4().h("app-rating-nudge-screen");
    }
}
