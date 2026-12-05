package in.swiggy.android.widget.item.label;

import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public class d extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.widget.item.label.kit.a {
    public final String A;
    public final int B;
    public final int C;
    public final int D;
    public final ObservableField E;
    public final Lazy F;
    public final ObservableBoolean G;
    public final int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f74482a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f74483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f74484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f74486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f74487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SearchLabel f74488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f74489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LabelSpacing f74490j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f74491k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LabelSpacing f74492l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f74493m;
    public final boolean n;
    public final int o;
    public int p;
    public final int q;
    public final ObservableField r;
    public final Lazy s;
    public final int t;
    public final TextColor u;
    public final TextStyle v;
    public final TextStyleV2 w;
    public final TextStyle x;
    public final TextStyleV2 y;
    public final int z;

    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    public d(LabelEntity labelEntity, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar2, ThemeType themeType, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, boolean z) {
        TextStyleV2 textStyleV2L0;
        int iE;
        String string;
        labelEntity.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        themeType.getClass();
        aVar.getClass();
        this.f74482a = kVar;
        this.b = cVar;
        this.f74483c = kVar2;
        this.f74484d = themeType;
        this.f74485e = aVar;
        this.f74486f = analyticsData;
        this.f74487g = z;
        SearchLabel data = labelEntity.getData();
        this.f74488h = data;
        CTA cta = data.getCta();
        String strI = null;
        this.f74489i = cta != null ? cta.getLink() : null;
        this.f74490j = data.getMargin();
        final int i2 = 0;
        this.f74491k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.item.label.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        LabelSpacing labelSpacing = dVar.f74490j;
                        float left = labelSpacing.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left, cVar2), in.swiggy.android.utils.k.d(labelSpacing.getRight(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getTop(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getBottom(), cVar2));
                    case 1:
                        LabelSpacing labelSpacing2 = dVar.f74492l;
                        float left2 = labelSpacing2.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left2, cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getRight(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getTop(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getBottom(), cVar3));
                    case 2:
                        int i4 = dVar.p;
                        SearchLabel searchLabel = dVar.f74488h;
                        float borderWidth = searchLabel.getBorderWidth();
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.b;
                        return new in.swiggy.android.listingkit.model.a(in.swiggy.android.utils.k.d(searchLabel.getBorderRadius(), cVar4), i4, dVar.q, (int) in.swiggy.android.utils.k.d(borderWidth, cVar4));
                    default:
                        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                        SearchLabel searchLabel2 = dVar.f74488h;
                        String text = searchLabel2.getText();
                        String strF = p.f(searchLabel2.getPreString());
                        if (strF == null) {
                            strF = "{{";
                        }
                        String strF2 = p.f(searchLabel2.getPostString());
                        if (strF2 == null) {
                            strF2 = "}}";
                        }
                        ArrayList<h> arrayListC = in.swiggy.android.tejas.utils.g.c(gVar, text, strF, strF2);
                        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                        for (h hVar : arrayListC) {
                            ThemeType themeType2 = dVar.f74484d;
                            int iF = dVar.t;
                            hVar.getClass();
                            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                                TextStyle textStyle = dVar.v;
                                TextStyleV2 textStyleV2 = dVar.w;
                                if (textStyleV2 == null) {
                                    eVar.g(textStyle);
                                } else {
                                    eVar.h(textStyleV2);
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                                TextStyle textStyle2 = dVar.x;
                                TextStyleV2 textStyleV3 = dVar.y;
                                if (textStyleV3 == null) {
                                    eVar.g(textStyle2);
                                } else {
                                    eVar.h(textStyleV3);
                                }
                                String highlightedColor = searchLabel2.getHighlightedColor();
                                if (highlightedColor != null && highlightedColor.length() > 0) {
                                    iF = in.swiggy.android.dlsutils.e.f(searchLabel2.getHighlightedColor(), "button_background_primary");
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                                if (searchLabel2.getHighlightedTextUnderlined()) {
                                    eVar.j();
                                }
                            }
                        }
                        return eVar;
                }
            }
        });
        this.f74492l = data.getPadding();
        final char c2 = 1 == true ? 1 : 0;
        this.f74493m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.item.label.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = c2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        LabelSpacing labelSpacing = dVar.f74490j;
                        float left = labelSpacing.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left, cVar2), in.swiggy.android.utils.k.d(labelSpacing.getRight(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getTop(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getBottom(), cVar2));
                    case 1:
                        LabelSpacing labelSpacing2 = dVar.f74492l;
                        float left2 = labelSpacing2.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left2, cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getRight(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getTop(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getBottom(), cVar3));
                    case 2:
                        int i4 = dVar.p;
                        SearchLabel searchLabel = dVar.f74488h;
                        float borderWidth = searchLabel.getBorderWidth();
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.b;
                        return new in.swiggy.android.listingkit.model.a(in.swiggy.android.utils.k.d(searchLabel.getBorderRadius(), cVar4), i4, dVar.q, (int) in.swiggy.android.utils.k.d(borderWidth, cVar4));
                    default:
                        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                        SearchLabel searchLabel2 = dVar.f74488h;
                        String text = searchLabel2.getText();
                        String strF = p.f(searchLabel2.getPreString());
                        if (strF == null) {
                            strF = "{{";
                        }
                        String strF2 = p.f(searchLabel2.getPostString());
                        if (strF2 == null) {
                            strF2 = "}}";
                        }
                        ArrayList<h> arrayListC = in.swiggy.android.tejas.utils.g.c(gVar, text, strF, strF2);
                        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                        for (h hVar : arrayListC) {
                            ThemeType themeType2 = dVar.f74484d;
                            int iF = dVar.t;
                            hVar.getClass();
                            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                                TextStyle textStyle = dVar.v;
                                TextStyleV2 textStyleV2 = dVar.w;
                                if (textStyleV2 == null) {
                                    eVar.g(textStyle);
                                } else {
                                    eVar.h(textStyleV2);
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                                TextStyle textStyle2 = dVar.x;
                                TextStyleV2 textStyleV3 = dVar.y;
                                if (textStyleV3 == null) {
                                    eVar.g(textStyle2);
                                } else {
                                    eVar.h(textStyleV3);
                                }
                                String highlightedColor = searchLabel2.getHighlightedColor();
                                if (highlightedColor != null && highlightedColor.length() > 0) {
                                    iF = in.swiggy.android.dlsutils.e.f(searchLabel2.getHighlightedColor(), "button_background_primary");
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                                if (searchLabel2.getHighlightedTextUnderlined()) {
                                    eVar.j();
                                }
                            }
                        }
                        return eVar;
                }
            }
        });
        this.n = data.getAlignment() == LabelAlignment.CenterAlignment;
        String containerBackgroundColorString = data.getContainerBackgroundColorString();
        this.o = in.swiggy.android.dlsutils.e.h(containerBackgroundColorString) ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.dlsutils.e.f(containerBackgroundColorString, "button_background_primary");
        String backgroundColorString = data.getBackgroundColorString();
        this.p = in.swiggy.android.dlsutils.e.h(backgroundColorString) ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.dlsutils.e.f(backgroundColorString, "button_background_primary");
        String borderColorString = data.getBorderColorString();
        this.q = in.swiggy.android.dlsutils.e.h(borderColorString) ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.dlsutils.e.f(borderColorString, "button_background_primary");
        this.r = new ObservableField(Integer.valueOf(in.swiggy.android.commonsui.ui.f.transparent));
        final int i3 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.item.label.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        LabelSpacing labelSpacing = dVar.f74490j;
                        float left = labelSpacing.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left, cVar2), in.swiggy.android.utils.k.d(labelSpacing.getRight(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getTop(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getBottom(), cVar2));
                    case 1:
                        LabelSpacing labelSpacing2 = dVar.f74492l;
                        float left2 = labelSpacing2.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left2, cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getRight(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getTop(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getBottom(), cVar3));
                    case 2:
                        int i5 = dVar.p;
                        SearchLabel searchLabel = dVar.f74488h;
                        float borderWidth = searchLabel.getBorderWidth();
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.b;
                        return new in.swiggy.android.listingkit.model.a(in.swiggy.android.utils.k.d(searchLabel.getBorderRadius(), cVar4), i5, dVar.q, (int) in.swiggy.android.utils.k.d(borderWidth, cVar4));
                    default:
                        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                        SearchLabel searchLabel2 = dVar.f74488h;
                        String text = searchLabel2.getText();
                        String strF = p.f(searchLabel2.getPreString());
                        if (strF == null) {
                            strF = "{{";
                        }
                        String strF2 = p.f(searchLabel2.getPostString());
                        if (strF2 == null) {
                            strF2 = "}}";
                        }
                        ArrayList<h> arrayListC = in.swiggy.android.tejas.utils.g.c(gVar, text, strF, strF2);
                        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                        for (h hVar : arrayListC) {
                            ThemeType themeType2 = dVar.f74484d;
                            int iF = dVar.t;
                            hVar.getClass();
                            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                                TextStyle textStyle = dVar.v;
                                TextStyleV2 textStyleV2 = dVar.w;
                                if (textStyleV2 == null) {
                                    eVar.g(textStyle);
                                } else {
                                    eVar.h(textStyleV2);
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                                TextStyle textStyle2 = dVar.x;
                                TextStyleV2 textStyleV3 = dVar.y;
                                if (textStyleV3 == null) {
                                    eVar.g(textStyle2);
                                } else {
                                    eVar.h(textStyleV3);
                                }
                                String highlightedColor = searchLabel2.getHighlightedColor();
                                if (highlightedColor != null && highlightedColor.length() > 0) {
                                    iF = in.swiggy.android.dlsutils.e.f(searchLabel2.getHighlightedColor(), "button_background_primary");
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                                if (searchLabel2.getHighlightedTextUnderlined()) {
                                    eVar.j();
                                }
                            }
                        }
                        return eVar;
                }
            }
        });
        int iF = in.swiggy.android.dlsutils.e.f(data.getTextColorString(), "button_background_primary");
        this.t = iF;
        this.u = in.swiggy.android.dlsutils.e.g(iF, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        TextStyle textStyleL = in.swiggy.android.widget.clustercard.di.a.L(in.swiggy.android.instamart_widgets.di.b.Z(data.getFontName(), null));
        this.v = textStyleL;
        switch (c.f74481a[data.getFontName().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                textStyleV2L0 = i.l0(in.swiggy.android.instamart_widgets.di.b.b0(data.getFontName(), null));
                break;
            default:
                textStyleV2L0 = null;
                break;
        }
        this.w = textStyleV2L0;
        try {
            textStyleL = TextStyle.valueOf(x.t(textStyleL.toString(), "REGULAR", "BOLD", false));
        } catch (Exception unused) {
        }
        this.x = textStyleL;
        TextStyleV2 textStyleV2ValueOf = this.w;
        if (textStyleV2ValueOf != null) {
            try {
                textStyleV2ValueOf = TextStyleV2.valueOf(x.t(textStyleV2ValueOf.toString(), "REGULAR", "BOLD", false));
            } catch (IllegalArgumentException unused2) {
            }
        } else {
            textStyleV2ValueOf = null;
        }
        this.y = textStyleV2ValueOf;
        String iconSize = this.f74488h.getIconSize();
        if (iconSize == null || (string = StringsKt.u0(iconSize).toString()) == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) {
            iE = 14;
        } else {
            Integer intOrNull = intOrNull.intValue() <= 0 ? null : intOrNull;
            if (intOrNull != null) {
                iE = (int) in.swiggy.android.utils.k.e(intOrNull.intValue(), this.b);
            } else {
                iE = 14;
            }
        }
        int i4 = iE;
        this.z = i4;
        String iconUrl = this.f74488h.getIconUrl();
        if (iconUrl != null) {
            String str = (StringsKt.T(iconUrl) || i4 <= 0) ? null : iconUrl;
            if (str != null) {
                strI = in.swiggy.android.commons.utils.contextservice.c.i(i4, i4, 224, this.b, null, str, false, false);
            }
        }
        this.A = strI;
        this.B = (strI == null || StringsKt.T(strI) || i4 == 0) ? 8 : 0;
        this.C = Intrinsics.e(this.f74488h.getShowLeadingDivider(), Boolean.TRUE) ? 0 : 8;
        this.D = in.swiggy.android.dlsutils.e.f(this.f74488h.getLeadingDividerColor(), "divider_color");
        this.E = new ObservableField();
        final int i5 = 3;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.item.label.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        LabelSpacing labelSpacing = dVar.f74490j;
                        float left = labelSpacing.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left, cVar2), in.swiggy.android.utils.k.d(labelSpacing.getRight(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getTop(), cVar2), in.swiggy.android.utils.k.d(labelSpacing.getBottom(), cVar2));
                    case 1:
                        LabelSpacing labelSpacing2 = dVar.f74492l;
                        float left2 = labelSpacing2.getLeft();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.b;
                        return new LabelSpacing(in.swiggy.android.utils.k.d(left2, cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getRight(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getTop(), cVar3), in.swiggy.android.utils.k.d(labelSpacing2.getBottom(), cVar3));
                    case 2:
                        int i7 = dVar.p;
                        SearchLabel searchLabel = dVar.f74488h;
                        float borderWidth = searchLabel.getBorderWidth();
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.b;
                        return new in.swiggy.android.listingkit.model.a(in.swiggy.android.utils.k.d(searchLabel.getBorderRadius(), cVar4), i7, dVar.q, (int) in.swiggy.android.utils.k.d(borderWidth, cVar4));
                    default:
                        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                        SearchLabel searchLabel2 = dVar.f74488h;
                        String text = searchLabel2.getText();
                        String strF = p.f(searchLabel2.getPreString());
                        if (strF == null) {
                            strF = "{{";
                        }
                        String strF2 = p.f(searchLabel2.getPostString());
                        if (strF2 == null) {
                            strF2 = "}}";
                        }
                        ArrayList<h> arrayListC = in.swiggy.android.tejas.utils.g.c(gVar, text, strF, strF2);
                        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                        for (h hVar : arrayListC) {
                            ThemeType themeType2 = dVar.f74484d;
                            int iF2 = dVar.t;
                            hVar.getClass();
                            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                                TextStyle textStyle = dVar.v;
                                TextStyleV2 textStyleV2 = dVar.w;
                                if (textStyleV2 == null) {
                                    eVar.g(textStyle);
                                } else {
                                    eVar.h(textStyleV2);
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF2, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                                TextStyle textStyle2 = dVar.x;
                                TextStyleV2 textStyleV3 = dVar.y;
                                if (textStyleV3 == null) {
                                    eVar.g(textStyle2);
                                } else {
                                    eVar.h(textStyleV3);
                                }
                                String highlightedColor = searchLabel2.getHighlightedColor();
                                if (highlightedColor != null && highlightedColor.length() > 0) {
                                    iF2 = in.swiggy.android.dlsutils.e.f(searchLabel2.getHighlightedColor(), "button_background_primary");
                                }
                                eVar.c(in.swiggy.android.dlsutils.e.g(iF2, TextColor.TEXT_COLOR_HIGH_EMPHASIS), themeType2);
                                if (searchLabel2.getHighlightedTextUnderlined()) {
                                    eVar.j();
                                }
                            }
                        }
                        return eVar;
                }
            }
        });
        this.G = new ObservableBoolean(this.f74488h.getShowDivider());
        this.H = this.f74488h.getMaxLines();
    }

    public String F0() {
        return this.f74489i;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        String strF0 = F0();
        ObservableField observableField = this.E;
        if (strF0 == null || strF0.length() == 0) {
            observableField.f(null);
        } else {
            observableField.f(this.f74483c.getString(in.swiggy.android.widget.commons.h.action_open));
        }
        if (l() != null) {
            n();
        }
    }

    public in.swiggy.android.analytics.interfaces.a k() {
        return this.f74485e;
    }

    public AnalyticsData l() {
        return this.f74486f;
    }

    public void onClick() {
        super.onClick();
        CTA cta = this.f74488h.getCta();
        String type = cta != null ? cta.getType() : null;
        String strF0 = F0();
        if (type == null || strF0 == null) {
            return;
        }
        k.v(this.f74482a, type, strF0, null, 4);
    }
}
