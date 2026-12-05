package in.swiggy.android.feature.search.presearchquery;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public class f extends d {
    public final boolean J;
    public final boolean K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final ObservableBoolean O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, k kVar, boolean z, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.e eVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, String str, BusinessLine businessLine, final in.swiggy.android.mvvm.services.k kVar2, AnalyticsData analyticsData, ThemeType themeType, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar) {
        super(bVar, kVar, cVar, kVar2, eVar, bVar2, str, businessLine, analyticsData, themeType, iFeatureFlags, aVar, null, 4096);
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        eVar.getClass();
        bVar2.getClass();
        str.getClass();
        businessLine.getClass();
        kVar2.getClass();
        themeType.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        this.J = z;
        this.K = str.equals("DO-presearch");
        final int i2 = 0;
        this.L = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.feature.search.presearchquery.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i3;
                int i4 = i2;
                f fVar = this;
                in.swiggy.android.mvvm.services.k kVar3 = kVar2;
                switch (i4) {
                    case 0:
                        int i5 = (fVar.K || fVar.C || fVar.Y3()) ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp;
                        iN = kVar3.n(i5);
                        break;
                    default:
                        if (fVar.Y3()) {
                            i3 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i3 = (!fVar.J || fVar.K || fVar.C) ? in.swiggy.android.commonsui.ui.g.dimen_24dp : in.swiggy.android.commonsui.ui.g.dimen_8dp;
                        }
                        iN = kVar3.n(i3);
                        break;
                }
                return Integer.valueOf(iN);
            }
        });
        final int i3 = 1;
        this.M = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.feature.search.presearchquery.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i4;
                int i5 = i3;
                f fVar = this;
                in.swiggy.android.mvvm.services.k kVar3 = kVar2;
                switch (i5) {
                    case 0:
                        int i6 = (fVar.K || fVar.C || fVar.Y3()) ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp;
                        iN = kVar3.n(i6);
                        break;
                    default:
                        if (fVar.Y3()) {
                            i4 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i4 = (!fVar.J || fVar.K || fVar.C) ? in.swiggy.android.commonsui.ui.g.dimen_24dp : in.swiggy.android.commonsui.ui.g.dimen_8dp;
                        }
                        iN = kVar3.n(i4);
                        break;
                }
                return Integer.valueOf(iN);
            }
        });
        this.N = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 10));
        this.O = new ObservableBoolean(false);
    }

    public void b4(in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar, in.swiggy.android.dls.span.e eVar) {
        hVar.getClass();
        boolean z = a0.j("presearch", "DO-presearch", "DO-Event-presearch", "store-menu-pre-search-instamart").contains(this.f50479j) || Y3();
        String strA = hVar.a();
        if (z) {
            strA = strA.toUpperCase(Locale.ROOT);
            strA.getClass();
        }
        if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
            TextStyle textStyle = z ? TextStyle.ALL_CAPS1 : TextStyle.SUBHEADER1_REGULAR;
            eVar.i(strA);
            eVar.g(textStyle);
            eVar.b(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            return;
        }
        if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
            TextStyle textStyle2 = z ? TextStyle.ALL_CAPS1 : TextStyle.SUBHEADER1_BOLD;
            eVar.i(strA);
            eVar.g(textStyle2);
            eVar.b(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        }
    }

    @Override // in.swiggy.android.feature.search.presearchquery.d
    public h c4(PreSearchQueryItem preSearchQueryItem, int i2, String str, AnalyticsData analyticsData, boolean z) {
        str.getClass();
        h hVar = new h(preSearchQueryItem, this.f50475f, this.f50474e.a().l(), i2, str, analyticsData, null, z, this.f50479j, this.f50480k);
        this.f50477h.f(hVar);
        hVar.init();
        return hVar;
    }

    @Override // in.swiggy.android.feature.search.presearchquery.d, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        this.O.f(Y3());
    }
}
