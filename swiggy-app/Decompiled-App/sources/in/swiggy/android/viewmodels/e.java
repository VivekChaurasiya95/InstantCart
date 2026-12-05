package in.swiggy.android.viewmodels;

import android.content.Context;
import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.filterchip.inline.p;
import in.swiggy.android.dls.filterchip.inline.q;
import in.swiggy.android.dls.filterchip.inline.r;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.view.filtergroup.d, in.swiggy.android.view.filtergroup.b, in.swiggy.android.view.filtergroup.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f68466a;
    public final in.swiggy.android.tejas.feature.listing.facets.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f68468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f68470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f68471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f68472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f68473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f68474j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f68475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f68476l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final FilterUiType f68477m;
    public final Integer n;
    public final UIType o;
    public final Function0 p;
    public final ObservableBoolean q;
    public boolean r;

    public e(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, boolean z, Function0 function0, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, BusinessLine businessLine, Function0 function1, boolean z2, in.swiggy.android.mvvm.services.k kVar, boolean z3, FilterUiType filterUiType, Integer num, UIType uIType, Function0 function2, int i2) {
        Integer num2 = (i2 & 8192) != 0 ? null : num;
        UIType uIType2 = (i2 & 16384) == 0 ? uIType : null;
        dVar.getClass();
        iVar.getClass();
        jVar.getClass();
        businessLine.getClass();
        kVar.getClass();
        filterUiType.getClass();
        this.f68466a = eVar;
        this.b = dVar;
        this.f68467c = z;
        this.f68468d = function0;
        this.f68469e = aVar;
        this.f68470f = iVar;
        this.f68471g = jVar;
        this.f68472h = businessLine;
        this.f68473i = function1;
        this.f68474j = z2;
        this.f68475k = kVar;
        this.f68476l = z3;
        this.f68477m = filterUiType;
        this.n = num2;
        this.o = uIType2;
        this.p = function2;
        this.q = new ObservableBoolean(true);
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String C0() {
        String strH = this.f68466a.h();
        return strH == null ? "" : strH;
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final boolean E3() {
        return this.q.b;
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final void L() {
        this.q.f(false);
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final boolean T0() {
        return com.google.android.play.core.appupdate.b.v0(a2()) && !this.f68466a.f();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    @Override // in.swiggy.android.view.filtergroup.d
    public final p V(Context context) {
        context.getClass();
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar = this.b;
        String icon = dVar.a().getIcon();
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.f68466a;
        if (icon == null) {
            icon = eVar.i();
        } else {
            if (icon.length() == 0) {
                icon = null;
            }
            if (icon == null) {
                icon = eVar.i();
            }
        }
        String selectedIcon = dVar.a().getSelectedIcon();
        if (selectedIcon == null) {
            selectedIcon = eVar.p();
        } else {
            if (selectedIcon.length() == 0) {
                selectedIcon = null;
            }
            if (selectedIcon == null) {
                selectedIcon = eVar.p();
            }
        }
        final int i2 = 1;
        if (icon != null && com.google.android.play.core.appupdate.b.v0(icon) && selectedIcon != null && com.google.android.play.core.appupdate.b.v0(selectedIcon)) {
            if (dVar.a().getSelected()) {
                icon = selectedIcon;
            }
            return new p(new in.swiggy.android.dls.filterchip.inline.b(dVar.a().getTitle(), new r(icon, new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a(this.f68471g, this.f68472h, null, null, false, false, 1022), this.f68470f.a(BucketKey$BucketKeyValue.PASSIVE, Integer.valueOf(in.swiggy.android.filters.e.inline_filter_placeholder))), true, new in.swiggy.android.tejas.feature.tracking.a(19)), "null", null), getId(), a(), new in.swiggy.android.tejas.feature.tracking.a(20), 4);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        BusinessLine businessLine2 = this.f68472h;
        if (businessLine2 == businessLine && "maxxsaver".equalsIgnoreCase(dVar.a().getTitle())) {
            final int i3 = 2;
            return new p(new in.swiggy.android.dls.filterchip.inline.b("", new q(new Function1(this) { // from class: in.swiggy.android.viewmodels.d
                public final /* synthetic */ e b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i3;
                    e eVar2 = this.b;
                    ThemeColorMode themeColorMode = (ThemeColorMode) obj;
                    switch (i4) {
                        case 0:
                            themeColorMode.getClass();
                            return eVar2.f68475k.f(in.swiggy.android.filters.e.gourmet_filter_drawable);
                        case 1:
                            themeColorMode.getClass();
                            return eVar2.f68475k.f(in.swiggy.android.filters.e.handpicked_wordmark);
                        default:
                            themeColorMode.getClass();
                            return eVar2.f68475k.f(in.swiggy.android.filters.e.maxx_saver_filter_icon);
                    }
                }
            }), dVar.a().getTitle(), null), getId(), a(), new in.swiggy.android.tejas.feature.tracking.a(21), 4);
        }
        if (businessLine2 == businessLine && in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.HANDPICKED_XP_KEY.equalsIgnoreCase(dVar.a().getTitle())) {
            return new p(new in.swiggy.android.dls.filterchip.inline.b("", new q(new Function1(this) { // from class: in.swiggy.android.viewmodels.d
                public final /* synthetic */ e b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i2;
                    e eVar2 = this.b;
                    ThemeColorMode themeColorMode = (ThemeColorMode) obj;
                    switch (i4) {
                        case 0:
                            themeColorMode.getClass();
                            return eVar2.f68475k.f(in.swiggy.android.filters.e.gourmet_filter_drawable);
                        case 1:
                            themeColorMode.getClass();
                            return eVar2.f68475k.f(in.swiggy.android.filters.e.handpicked_wordmark);
                        default:
                            themeColorMode.getClass();
                            return eVar2.f68475k.f(in.swiggy.android.filters.e.maxx_saver_filter_icon);
                    }
                }
            }), dVar.a().getTitle(), null), getId(), a(), new in.swiggy.android.tejas.feature.tracking.a(22), 4);
        }
        if (businessLine2 != businessLine || !"gourmet".equalsIgnoreCase(dVar.a().getTitle())) {
            return new p(new in.swiggy.android.dls.filterchip.inline.a(dVar.a().getTitle()), getId(), a(), new in.swiggy.android.tejas.feature.tracking.a(24), 4);
        }
        final int i4 = 0;
        return new p(new in.swiggy.android.dls.filterchip.inline.b("", new q(new Function1(this) { // from class: in.swiggy.android.viewmodels.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                e eVar2 = this.b;
                ThemeColorMode themeColorMode = (ThemeColorMode) obj;
                switch (i5) {
                    case 0:
                        themeColorMode.getClass();
                        return eVar2.f68475k.f(in.swiggy.android.filters.e.gourmet_filter_drawable);
                    case 1:
                        themeColorMode.getClass();
                        return eVar2.f68475k.f(in.swiggy.android.filters.e.handpicked_wordmark);
                    default:
                        themeColorMode.getClass();
                        return eVar2.f68475k.f(in.swiggy.android.filters.e.maxx_saver_filter_icon);
                }
            }
        }), dVar.a().getTitle(), null), getId(), a(), new in.swiggy.android.tejas.feature.tracking.a(23), 4);
    }

    public final in.swiggy.android.dls.filterchip.inline.UIType a() {
        return this.o == UIType.SWIGGY_AI ? in.swiggy.android.dls.filterchip.inline.UIType.SWIGGY_AI : in.swiggy.android.dls.filterchip.inline.UIType.DEFAULT;
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String a2() {
        String strL = this.f68466a.l();
        return strL == null ? "" : strL;
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final boolean d2() {
        return this.f68466a.f() && com.google.android.play.core.appupdate.b.v0(a2()) && com.google.android.play.core.appupdate.b.v0(l3()) && com.google.android.play.core.appupdate.b.v0(C0());
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String getId() {
        return Facet.b(this.b.a(), false, 2015).toString();
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String getLabel() {
        return this.b.a().getTitle();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean isChecked() {
        return this.f68467c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f68469e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return (AnalyticsData) this.f68468d.invoke();
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String l3() {
        String strS = this.f68466a.s();
        return strS == null ? "" : strS;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean m() {
        return this.f68474j && this.f68477m != FilterUiType.New;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.r) {
            return;
        }
        this.r = true;
        AnalyticsData analyticsData = (AnalyticsData) this.f68473i.invoke();
        f2(analyticsData, analyticsData != null ? analyticsData.getImpressionObjectName() : null, new DiscoveryFilterGroupInlineViewModel$onImpression$1(1, this.f68469e, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final void onClick() {
        this.p.invoke();
        super.onClick();
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String r0() {
        return null;
    }
}
