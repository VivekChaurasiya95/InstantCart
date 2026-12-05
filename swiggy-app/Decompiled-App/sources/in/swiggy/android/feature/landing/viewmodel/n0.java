package in.swiggy.android.feature.landing.viewmodel;

import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.superV2.collection.g f49416a;
    public final y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f49417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f49418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f49419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f49420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f49421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f49422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f49423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f49424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f49425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f49426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f49427m;
    public final ObservableBoolean n;

    public n0(in.swiggy.android.tejas.superV2.collection.g gVar, in.swiggy.android.mvvm.services.k kVar, y yVar) {
        gVar.getClass();
        this.f49416a = gVar;
        this.b = yVar;
        this.f49417c = new ObservableField("");
        this.f49418d = new ObservableField("");
        this.f49419e = new ObservableField("");
        this.f49420f = new ObservableField();
        this.f49421g = new ObservableField("");
        this.f49422h = new ObservableField(8);
        this.f49423i = new ObservableField(8);
        this.f49424j = new ObservableField(8);
        this.f49425k = new ObservableBoolean(false);
        this.f49426l = new ObservableInt(in.swiggy.android.commonapp.g.swiggy_one_trial_plan_banner_gradient);
        this.f49427m = new ObservableInt(in.swiggy.android.commonapp.g.rounded_corners_with_grey_border_16dp);
        this.n = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.superV2.collection.g gVar = this.f49416a;
        String badgeType = gVar.getBadgeType();
        int i2 = 1;
        if (badgeType != null) {
            int iHashCode = badgeType.hashCode();
            ObservableInt observableInt = this.f49426l;
            ObservableBoolean observableBoolean = this.f49425k;
            if (iHashCode != -1578823882) {
                if (iHashCode != -1121573379) {
                    if (iHashCode == 80090870 && badgeType.equals("TRIAL")) {
                        observableBoolean.f(true);
                        observableInt.f(in.swiggy.android.commonapp.g.swiggy_one_trial_plan_banner_gradient);
                    }
                } else if (badgeType.equals("MOST_POPULAR")) {
                    observableBoolean.f(false);
                    observableInt.f(in.swiggy.android.commonapp.g.swiggy_one_trial_plan_banner_gradient);
                }
            } else if (badgeType.equals("BEST_VALUE")) {
                observableBoolean.f(false);
                observableInt.f(in.swiggy.android.commonapp.g.swiggy_one_best_value_banner);
            }
        }
        d dVar = new d(this, i2);
        ObservableBoolean observableBoolean2 = this.n;
        in.swiggy.android.commons.utils.p.a(observableBoolean2, dVar);
        if (gVar.getIsRecommended()) {
            this.b.invoke();
        }
        observableBoolean2.f(gVar.getIsRecommended());
        this.f49417c.f(gVar.getDuration());
        String planFooter = gVar.getPlanFooter();
        if (planFooter != null && com.google.android.play.core.appupdate.b.v0(planFooter)) {
            this.f49423i.f(0);
            this.f49418d.f(gVar.getPlanFooter());
        }
        String badgeText = gVar.getBadgeText();
        if (badgeText != null && com.google.android.play.core.appupdate.b.v0(badgeText)) {
            this.f49422h.f(0);
            this.f49421g.f(badgeText);
        }
        String planOfferHeaderText = gVar.getPlanOfferHeaderText();
        this.f49424j.f(Integer.valueOf((planOfferHeaderText == null || planOfferHeaderText.length() == 0) ? 8 : 0));
        String priceComm = gVar.getPriceComm();
        List listSplit$default = priceComm != null ? StringsKt__StringsKt.split$default(kotlin.text.x.t(priceComm, "</del>", "", false), new String[]{"<del>"}, false, 0, 6, null) : null;
        if (listSplit$default != null) {
            int i3 = 0;
            for (Object obj : listSplit$default) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                String str = (String) obj;
                if (i3 == 0) {
                    this.f49419e.f(str);
                } else {
                    SpannableString spannableStringValueOf = str != null ? SpannableString.valueOf(str) : null;
                    if (spannableStringValueOf != null) {
                        spannableStringValueOf.setSpan(new StrikethroughSpan(), 0, str != null ? str.length() : 0, 33);
                    }
                    this.f49420f.f(spannableStringValueOf);
                }
                i3 = i4;
            }
        }
    }
}
