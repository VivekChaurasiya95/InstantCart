package in.swiggy.android.searchsuggestion;

import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemeType f64185a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f64186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f64188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f64189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SpannableStringBuilder f64190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SearchEntryPoint f64191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f64192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f64193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f64194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.a f64195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f64196m;
    public Function1 n;

    public j0(in.swiggy.android.tejas.feature.listing.cta.model.a aVar, ThemeType themeType) {
        aVar.getClass();
        themeType.getClass();
        this.f64185a = themeType;
        final int i2 = 0;
        this.f64189f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchsuggestion.i0
            public final /* synthetic */ j0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j0 j0Var = this.b;
                switch (i3) {
                    case 0:
                        return new ObservableInt(in.swiggy.android.menu.header.s.w(j0Var.f64185a) ? -1 : 0);
                    default:
                        return new ObservableInt(j0Var.b().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                }
            }
        });
        this.f64190g = new SpannableStringBuilder("");
        this.f64191h = SearchEntryPoint.FOOD;
        this.f64192i = new ObservableField("");
        this.f64193j = new ObservableField(new ColorDrawable(0));
        final int i3 = 1;
        this.f64194k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchsuggestion.i0
            public final /* synthetic */ j0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j0 j0Var = this.b;
                switch (i4) {
                    case 0:
                        return new ObservableInt(in.swiggy.android.menu.header.s.w(j0Var.f64185a) ? -1 : 0);
                    default:
                        return new ObservableInt(j0Var.b().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                }
            }
        });
        this.f64195l = aVar.a();
        this.f64196m = "";
    }

    public final String a() {
        String strM = in.swiggy.android.searchutils.c.m("{}", "categoryPage", this.f64191h.name());
        String str = (String) this.f64192i.b;
        if (str == null) {
            str = "";
        }
        return in.swiggy.android.searchutils.c.b(strM, "asTab", str);
    }

    public final in.swiggy.android.mvvm.services.k b() {
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2;
        int i3;
        this.f64190g = new SpannableStringBuilder("");
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, this.f64195l.d(), "{{", "}}");
        ThemeType themeType = this.f64185a;
        int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i4 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i2 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            int length = this.f64190g.length();
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                this.f64190g.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                SpannableStringBuilder spannableStringBuilder = this.f64190g;
                in.swiggy.android.commonsui.view.fonts.d dVar = this.f64186c;
                if (dVar == null) {
                    Intrinsics.l("fontService");
                    throw null;
                }
                spannableStringBuilder.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.DLSGilroyRegular), 2), length, this.f64190g.length(), 33);
                this.f64190g.setSpan(new ForegroundColorSpan(b().t(in.swiggy.android.dls.f.textColorMedEmphasis, i2)), length, this.f64190g.length(), 18);
                this.f64190g.setSpan(new AbsoluteSizeSpan(b().n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), length, this.f64190g.length(), 18);
            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                this.f64190g.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                SpannableStringBuilder spannableStringBuilder2 = this.f64190g;
                in.swiggy.android.commonsui.view.fonts.d dVar2 = this.f64186c;
                if (dVar2 == null) {
                    Intrinsics.l("fontService");
                    throw null;
                }
                spannableStringBuilder2.setSpan(new androidx.compose.ui.text.android.style.l(dVar2.a(Font.DLSGilroyBold), 2), length, this.f64190g.length(), 33);
                this.f64190g.setSpan(new ForegroundColorSpan(b().t(in.swiggy.android.dls.f.textColorHighEmphasis, i2)), length, this.f64190g.length(), 18);
                this.f64190g.setSpan(new AbsoluteSizeSpan(b().n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), length, this.f64190g.length(), 18);
            } else {
                continue;
            }
        }
        SearchEntryPoint searchEntryPoint = this.f64191h;
        if (searchEntryPoint == SearchEntryPoint.DINEOUT || searchEntryPoint == SearchEntryPoint.EVENTS) {
            int i5 = themeType != null ? in.swiggy.android.dlsutils.g.b[themeType.ordinal()] : -1;
            if (i5 == 1) {
                i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i5 != 2) {
                i3 = i5 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i3 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
            this.f64193j.f(new ColorDrawable(b().t(in.swiggy.android.dls.f.colorBackgroundPrimary, i3)));
            ((ObservableInt) this.f64194k.getF87262a()).f(0);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f64187d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        k().a(k().f(9999, "presearch", "impression-show-all-cta", this.f64190g.toString(), a()));
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        String link;
        String string;
        CTA ctaB = this.f64195l.b();
        String str = "";
        if (ctaB != null && (link = ctaB.getLink()) != null) {
            if (link.length() <= 0) {
                link = null;
            }
            if (link != null) {
                try {
                    string = Uri.parse(link).buildUpon().appendQueryParameter("submitAction", "DEEPLINK_CTA").appendQueryParameter("category", this.f64196m).build().toString();
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("ShowAllSuggestionViewModelV2", e2);
                    string = "";
                }
                if (string != null) {
                    str = string;
                }
            }
        }
        Function1 function1 = this.n;
        if (function1 != null) {
            function1.invoke(str);
        } else {
            in.swiggy.android.listingkit.interfaces.k kVar = this.f64188e;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", str, null, 4);
        }
        k().d(k().f(9999, "presearch", "click-show-all-cta", this.f64190g.toString(), a()));
    }
}
