package in.swiggy.android.instamart_widgets.quantityvariant;

import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_widgets.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.g;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.e f54857a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f54858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f54859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f54860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f54861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.multivariant.viewmodel.a f54862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.multivariant.viewmodel.b f54863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f54864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f54865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.util.d f54866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HeaderStyling f54867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f54868m;
    public e n;
    public final ObservableField o;
    public final int p;
    public final ObservableField q;
    public final HashMap r;
    public final String s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final in.swiggy.dls.componentkit.tabs.b w;

    public b(in.swiggy.android.tejas.commons.feature.e eVar, j jVar, i iVar, boolean z, boolean z2, k kVar, in.swiggy.android.instamart_widgets.multivariant.viewmodel.a aVar, in.swiggy.android.instamart_widgets.multivariant.viewmodel.b bVar, boolean z3, String str, in.swiggy.dls.componentkit.util.d dVar, HeaderStyling headerStyling) {
        String text;
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f54857a = eVar;
        this.b = jVar;
        this.f54858c = iVar;
        this.f54859d = z;
        this.f54860e = z2;
        this.f54861f = kVar;
        this.f54862g = aVar;
        this.f54863h = bVar;
        this.f54864i = z3;
        this.f54865j = str;
        this.f54866k = dVar;
        this.f54867l = headerStyling;
        this.f54868m = new ObservableArrayList();
        this.o = new ObservableField();
        in.swiggy.android.tejas.commons.feature.a cta = eVar.getCta();
        final int i2 = 0;
        this.p = ((cta == null || (text = cta.getText()) == null) ? 0 : text.length()) > 0 ? 0 : 8;
        this.q = new ObservableField(0);
        this.r = p0.e(new Pair(e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.quantity_variant_item)));
        String title = eVar.getTitle();
        this.s = title != null ? title.concat(ComposeSessionReplayConstants.Formats.COLON_SPACE) : "";
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.quantityvariant.a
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
                        HeaderStyling headerStyling2 = bVar2.f54867l;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54867l;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54867l == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        final int i3 = 1;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.quantityvariant.a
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
                        HeaderStyling headerStyling2 = bVar2.f54867l;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54867l;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54867l == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        final int i4 = 2;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.quantityvariant.a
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
                        HeaderStyling headerStyling2 = bVar2.f54867l;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54867l;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54867l == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        this.w = new in.swiggy.dls.componentkit.tabs.b(500L);
    }

    public final void a(e eVar, boolean z) {
        String text;
        g gVar;
        e eVar2 = this.n;
        String lowerCase = null;
        String id = (eVar2 == null || (gVar = eVar2.f54871a) == null) ? null : gVar.getId();
        g gVar2 = eVar.f54871a;
        if (Intrinsics.e(id, gVar2.getId())) {
            return;
        }
        e eVar3 = this.n;
        if (eVar3 != null) {
            eVar3.f54878i.f(false);
            eVar3.h();
        }
        eVar.f54878i.f(true);
        eVar.h();
        this.n = eVar;
        in.swiggy.android.tejas.commons.feature.e eVar4 = this.f54857a;
        String title = eVar4.getTitle();
        if (title != null) {
            lowerCase = title.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        boolean zE = Intrinsics.e(lowerCase, "quantity");
        String str = "";
        if (zE) {
            String text2 = gVar2.getText();
            str = text2 != null ? text2 : "";
            String str2 = this.f54865j;
            if (str2.length() != 0) {
                text = l.p(str, " (", str2, ")");
                str = text;
            }
        } else {
            text = gVar2.getText();
            if (text != null) {
                str = text;
            }
        }
        this.o.f(str);
        if (z) {
            this.f54862g.invoke(eVar4.getId(), gVar2.getId());
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableArrayList observableArrayList = this.f54868m;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }
}
