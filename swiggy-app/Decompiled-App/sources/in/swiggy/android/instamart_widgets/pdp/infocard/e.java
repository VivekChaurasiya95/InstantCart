package in.swiggy.android.instamart_widgets.pdp.infocard;

import android.text.Html;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import in.swiggy.android.tejas.im.pdp.data.InfoCardEntity;
import in.swiggy.android.tejas.im.pdp.data.ViewType;
import in.swiggy.android.tejas.utils.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.instamart_widgets_kit.pdp.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f54782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f54783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f54784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f54785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.pdp.data.c f54786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f54787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f54788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f54789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f54790m;
    public final ObservableField n;
    public final ObservableField o;
    public final ArrayList p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final HashMap w;
    public Set x;
    public Set y;
    public in.swiggy.android.analytics.interfaces.a z;

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    public e(InfoCardEntity infoCardEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, int i2, boolean z) {
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        infoCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        this.f54781d = str;
        this.f54782e = analyticsData;
        this.f54783f = function0;
        this.f54784g = i2;
        this.f54785h = z;
        in.swiggy.android.tejas.im.pdp.data.c data = infoCardEntity.getData();
        this.f54786i = data;
        boolean z2 = true;
        boolean z3 = data.getViewType() == ViewType.VIEW_TYPE_ITEM_PASS;
        this.f54787j = z3;
        String titleStyle = data.getTitleStyle();
        TextStyleV2 textStyleV2L1 = null;
        if (titleStyle != null) {
            LabelFont.INSTANCE.getClass();
            LabelFont labelFontA = LabelFont.Companion.a(titleStyle);
            textStyleV2L0 = (labelFontA == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA, null)) == null) ? null : i.l0(dlsFontV2B1);
            textStyleV2L0 = textStyleV2L0 == null ? TextStyleV2.BODY2_NEUTRAL_BOLD : textStyleV2L0;
        }
        this.f54788k = textStyleV2L0;
        String descriptionStyle = data.getDescriptionStyle();
        if (descriptionStyle != null) {
            LabelFont.INSTANCE.getClass();
            LabelFont labelFontA2 = LabelFont.Companion.a(descriptionStyle);
            if (labelFontA2 != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA2, null)) != null) {
                textStyleV2L1 = i.l0(dlsFontV2B0);
            }
        }
        this.f54789l = textStyleV2L1;
        this.f54790m = z3 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        String title = data.getTitle();
        this.n = new ObservableField(title == null ? "" : title);
        this.o = new ObservableField(EmptyList.f87280a);
        this.p = new ArrayList();
        this.q = new ObservableBoolean((z || z3) ? false : true);
        Boolean expand = data.getExpand();
        this.r = new ObservableBoolean((expand != null ? expand.booleanValue() : false) || z || z3);
        this.s = new ObservableBoolean(!z);
        this.t = new ObservableBoolean((z || z3) ? false : true);
        if (!z && !z3) {
            z2 = false;
        }
        this.u = new ObservableBoolean(z2);
        this.v = new ObservableBoolean(false);
        this.w = p0.e(new Pair(in.swiggy.android.instamart_widgets.pdp.content.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.instamart_widgets.f.description_text)), new Pair(in.swiggy.android.instamart_widgets.pdp.content.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.instamart_widgets.f.description_image)), new Pair(in.swiggy.android.instamart_widgets.pdp.content.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.instamart_widgets.f.description_section_divider)));
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final boolean D0() {
        Boolean expand = this.f54786i.getExpand();
        if (expand != null) {
            return expand.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final void M0() {
        this.r.f(true);
    }

    public final in.swiggy.android.instamart_widgets_kit.pdp.content.c R3(String str) {
        String strO = l.o(com.airbnb.lottie.compose.a.m("\n+$", x.t(Html.fromHtml(x.t(x.t(x.t(x.t(str, "<strong>", "{{", true), "</strong>", "}}", true), "<b>", "{{", true), "</b>", "}}", true), 63).toString(), "\n", "\n\n", false), ""), this.f54787j ? "" : "\n");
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
        return new in.swiggy.android.instamart_widgets_kit.pdp.content.c(eVar);
    }

    public final ArrayList S3(String str) {
        ArrayList arrayList = new ArrayList();
        k kVar = new k(Regex.c(new Regex("<a[^>]*>([^<]*\\.(?:png|jpg|jpeg|gif|webp))</a>|<img[^>]*src=\"([^\"]*)\"[^>]*>"), str));
        int i2 = 0;
        while (kVar.hasNext()) {
            MatchResult matchResult = (MatchResult) kVar.next();
            String strSubstring = str.substring(i2, matchResult.b().f87487a);
            if (strSubstring.length() > 0) {
                arrayList.add(R3(strSubstring));
            }
            Object obj = matchResult.a().get(1);
            if (((String) obj).length() <= 0) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 == null) {
                str2 = (String) matchResult.a().get(2);
            }
            arrayList.add(new in.swiggy.android.instamart_widgets_kit.pdp.content.a(str2));
            i2 = matchResult.b().b + 1;
        }
        String strSubstring2 = str.substring(i2);
        if (strSubstring2.length() > 0) {
            arrayList.add(R3(strSubstring2));
        }
        return arrayList;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final void u(boolean z) {
        this.q.f(false);
    }
}
