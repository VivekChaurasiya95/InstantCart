package in.swiggy.android.instamart_widgets.pdp.infocard;

import android.text.Html;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import in.swiggy.android.tejas.im.pdp.data.InfoCardEntity;
import in.swiggy.android.tejas.utils.g;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.instamart_widgets_kit.pdp.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f54770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f54771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f54772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f54773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f54774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f54775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.pdp.data.c f54776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f54777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f54778m;
    public final ObservableBoolean n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public in.swiggy.android.analytics.interfaces.a q;

    public b(InfoCardEntity infoCardEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, int i2, HashMap map) {
        infoCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        this.f54769d = str;
        this.f54770e = analyticsData;
        this.f54771f = function0;
        this.f54772g = i2;
        this.f54773h = map;
        final int i3 = 0;
        this.f54774i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.infocard.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        HashMap map2 = bVar.f54773h;
                        return Boolean.valueOf((map2 != null ? (WidgetVariant) map2.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) == WidgetVariant.VARIANT_PDP);
                    default:
                        return Integer.valueOf(((Boolean) bVar.f54774i.getF87262a()).booleanValue() ? in.swiggy.dls.componentkit.d.white : in.swiggy.dls.componentkit.d.dls_ck_transparent);
                }
            }
        });
        final int i4 = 1;
        this.f54775j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.infocard.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        HashMap map2 = bVar.f54773h;
                        return Boolean.valueOf((map2 != null ? (WidgetVariant) map2.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) == WidgetVariant.VARIANT_PDP);
                    default:
                        return Integer.valueOf(((Boolean) bVar.f54774i.getF87262a()).booleanValue() ? in.swiggy.dls.componentkit.d.white : in.swiggy.dls.componentkit.d.dls_ck_transparent);
                }
            }
        });
        in.swiggy.android.tejas.im.pdp.data.c data = infoCardEntity.getData();
        this.f54776k = data;
        String title = data.getTitle();
        this.f54777l = new ObservableField(title == null ? "" : title);
        String description = data.getDescription();
        String strO = l.o(com.airbnb.lottie.compose.a.m("\n+$", x.t(Html.fromHtml(x.t(x.t(x.t(x.t(description == null ? "" : description, "<strong>", "{{", true), "</strong>", "}}", true), "<b>", "{{", true), "</b>", "}}", true), 63).toString(), "\n", "\n\n", false), ""), "\n");
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        Iterator it = g.c(g.INSTANCE, strO, "{{", "}}").iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            h hVar = (h) next;
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                eVar.h(TextStyleV2.BODY3_NEUTRAL_REGULAR);
                eVar.b(TextColor.TEXT_COLOR_MED_EMPHASIS);
            } else {
                eVar.i(hVar.a());
                eVar.h(TextStyleV2.BODY3_NEUTRAL_BOLD);
                eVar.b(TextColor.TEXT_COLOR_MED_EMPHASIS);
            }
        }
        this.f54778m = new ObservableField(eVar);
        Boolean expand = this.f54776k.getExpand();
        this.n = new ObservableBoolean(expand != null ? expand.booleanValue() : false);
        this.o = new ObservableBoolean(false);
        this.p = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final boolean D0() {
        Boolean expand = this.f54776k.getExpand();
        if (expand != null) {
            return expand.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final void u(boolean z) {
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final void M0() {
    }
}
