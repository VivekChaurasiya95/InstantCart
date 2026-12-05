package in.swiggy.android.instamart_widgets.sizevariant;

import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
    public final in.swiggy.android.tejas.commons.feature.e f54907a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.multivariant.viewmodel.a f54908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.multivariant.viewmodel.b f54909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.util.d f54910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HeaderStyling f54911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f54912g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f54914i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f54916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f54917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f54918m;
    public final String n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final in.swiggy.dls.componentkit.tabs.b r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f54913h = new ObservableArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f54915j = new ObservableField();

    public b(in.swiggy.android.tejas.commons.feature.e eVar, k kVar, in.swiggy.android.instamart_widgets.multivariant.viewmodel.a aVar, in.swiggy.android.instamart_widgets.multivariant.viewmodel.b bVar, in.swiggy.dls.componentkit.util.d dVar, HeaderStyling headerStyling, boolean z) {
        String text;
        this.f54907a = eVar;
        this.b = kVar;
        this.f54908c = aVar;
        this.f54909d = bVar;
        this.f54910e = dVar;
        this.f54911f = headerStyling;
        this.f54912g = z;
        in.swiggy.android.tejas.commons.feature.a cta = eVar.getCta();
        final int i2 = 0;
        this.f54916k = ((cta == null || (text = cta.getText()) == null) ? 0 : text.length()) > 0 ? 0 : 8;
        this.f54917l = new ObservableField(0);
        this.f54918m = p0.e(new Pair(e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.size_variant_item)));
        String title = eVar.getTitle();
        this.n = title != null ? z ? title.concat(" ") : title.concat(ComposeSessionReplayConstants.Formats.COLON_SPACE) : "";
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.sizevariant.a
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
                        HeaderStyling headerStyling2 = bVar2.f54911f;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54911f;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54911f == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        final int i3 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.sizevariant.a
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
                        HeaderStyling headerStyling2 = bVar2.f54911f;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54911f;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54911f == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        final int i4 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.sizevariant.a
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
                        HeaderStyling headerStyling2 = bVar2.f54911f;
                        return (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2L0;
                    case 1:
                        HeaderStyling headerStyling3 = bVar2.f54911f;
                        return in.swiggy.android.dlsutils.e.c(headerStyling3 != null ? headerStyling3.getTitleColor() : null, "text_color_low_emphasis");
                    default:
                        return (bVar2.f54911f == null || (textColor = TextColor.TEXT_COLOR_MED_EMPHASIS) == null) ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
                }
            }
        });
        this.r = new in.swiggy.dls.componentkit.tabs.b(500L);
    }

    public final void a(e eVar, boolean z) {
        g gVar;
        e eVar2 = this.f54914i;
        String id = (eVar2 == null || (gVar = eVar2.f54921a) == null) ? null : gVar.getId();
        g gVar2 = eVar.f54921a;
        if (Intrinsics.e(id, gVar2.getId())) {
            return;
        }
        e eVar3 = this.f54914i;
        if (eVar3 != null) {
            eVar3.f54923d.f(false);
            eVar3.b();
        }
        eVar.f54923d.f(true);
        eVar.b();
        this.f54914i = eVar;
        if (!this.f54912g) {
            this.f54915j.f(gVar2.getText());
        }
        if (z) {
            this.f54908c.invoke(this.f54907a.getId(), gVar2.getId());
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.f54913h) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableArrayList observableArrayList = this.f54913h;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }
}
