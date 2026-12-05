package in.swiggy.android.instamart_widgets.colorvariant;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.instamart_widgets.f;
import in.swiggy.android.tejas.commons.feature.g;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.e f54482a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.multivariant.viewmodel.a f54484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.multivariant.viewmodel.b f54485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.util.d f54486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HeaderStyling f54487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f54488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f54489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f54490j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f54491k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f54492l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f54493m;
    public final String n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final in.swiggy.dls.componentkit.tabs.b r;

    public b(i iVar, j jVar, k kVar, in.swiggy.android.instamart_widgets.multivariant.viewmodel.a aVar, in.swiggy.android.instamart_widgets.multivariant.viewmodel.b bVar, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.tejas.commons.feature.e eVar, HeaderStyling headerStyling, in.swiggy.dls.componentkit.util.d dVar) {
        String text;
        jVar.getClass();
        iVar.getClass();
        kVar2.getClass();
        this.f54482a = eVar;
        this.b = kVar;
        this.f54483c = kVar2;
        this.f54484d = aVar;
        this.f54485e = bVar;
        this.f54486f = dVar;
        this.f54487g = headerStyling;
        this.f54488h = new ObservableArrayList();
        this.f54490j = new ObservableField();
        in.swiggy.android.tejas.commons.feature.a cta = eVar.getCta();
        final int i2 = 0;
        this.f54491k = ((cta == null || (text = cta.getText()) == null) ? 0 : text.length()) > 0 ? 0 : 8;
        this.f54492l = new ObservableField(0);
        this.f54493m = p0.e(new Pair(e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.color_variant_item)));
        String title = eVar.getTitle();
        this.n = title != null ? title.concat(ComposeSessionReplayConstants.Formats.COLON_SPACE) : "";
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.colorvariant.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B0;
                TextStyleV2 textStyleV2L0;
                TextColor textColor;
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        HeaderStyling headerStyling2 = bVar2.f54487g;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54487g;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54487g == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        final int i3 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.colorvariant.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B0;
                TextStyleV2 textStyleV2L0;
                TextColor textColor;
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        HeaderStyling headerStyling2 = bVar2.f54487g;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54487g;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54487g == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        final int i4 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.colorvariant.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B0;
                TextStyleV2 textStyleV2L0;
                TextColor textColor;
                int i5 = i4;
                b bVar2 = this.b;
                switch (i5) {
                    case 0:
                        HeaderStyling headerStyling2 = bVar2.f54487g;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54487g;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54487g == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        this.r = new in.swiggy.dls.componentkit.tabs.b(500L);
    }

    public final void a(e eVar, boolean z) {
        g gVar;
        e eVar2 = this.f54489i;
        String id = (eVar2 == null || (gVar = eVar2.f54496a) == null) ? null : gVar.getId();
        g gVar2 = eVar.f54496a;
        if (Intrinsics.e(id, gVar2.getId())) {
            return;
        }
        e eVar3 = this.f54489i;
        if (eVar3 != null) {
            eVar3.f54499e.f(false);
            eVar3.b();
        }
        eVar.f54499e.f(true);
        eVar.b();
        this.f54489i = eVar;
        String text = gVar2.getText();
        if (text == null) {
            text = "";
        }
        this.f54490j.f(text);
        if (z) {
            this.f54484d.invoke(this.f54482a.getId(), gVar2.getId());
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.f54488h) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableArrayList observableArrayList = this.f54488h;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }
}
