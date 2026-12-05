package in.swiggy.android.imPdp.viewmodels;

import android.text.Html;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f52887a;
    public final in.swiggy.android.commonsui.utils.dls.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f52888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f52891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f52892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f52893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f52895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f52896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f52897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f52898m;
    public final ObservableBoolean n;
    public int o;
    public String p;
    public String q;

    public j(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, ObservableInt observableInt, in.swiggy.android.analytics.interfaces.a aVar, String str, v vVar) {
        observableInt.getClass();
        this.f52887a = jVar;
        this.b = iVar;
        this.f52888c = observableInt;
        this.f52889d = aVar;
        this.f52890e = str;
        this.f52891f = vVar;
        this.f52892g = new ObservableField(new in.swiggy.android.dls.span.e(""));
        this.f52893h = new ObservableField(new in.swiggy.android.dls.span.e(""));
        final int i2 = 0;
        this.f52894i = new ObservableBoolean(false);
        this.f52895j = new ObservableBoolean(false);
        this.f52896k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.viewmodels.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j jVar2 = this.b;
                switch (i3) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2.f52887a, BusinessLine.Instamart, null, null, false, false, 1022);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(jVar2.b, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                }
            }
        });
        final int i3 = 1;
        this.f52897l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.viewmodels.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar2 = this.b;
                switch (i4) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2.f52887a, BusinessLine.Instamart, null, null, false, false, 1022);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(jVar2.b, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                }
            }
        });
        this.f52898m = new ObservableField("");
        this.n = new ObservableBoolean(false);
        this.p = "";
        this.q = "";
    }

    public static in.swiggy.android.instamart_widgets_kit.pdp.content.c a(String str, TextColor textColor) {
        String strC = c(str);
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        Iterator it = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, strC, "{{", "}}").iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next;
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                eVar.h(TextStyleV2.BODY3_NEUTRAL_MEDIUM);
                eVar.b(textColor);
            } else {
                eVar.i(hVar.a());
                eVar.h(TextStyleV2.BODY3_NEUTRAL_BOLD);
                eVar.b(textColor);
            }
        }
        return new in.swiggy.android.instamart_widgets_kit.pdp.content.c(eVar);
    }

    public static String c(String str) {
        return com.airbnb.lottie.compose.a.m("\n+$", kotlin.text.x.t(Html.fromHtml(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(str, "<strong>", "{{", true), "</strong>", "}}", true), "<b>", "{{", true), "</b>", "}}", true), 63).toString(), "\n", "", false), "");
    }

    public final void b(String str, boolean z) {
        String strC;
        try {
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.g(new Pair("storeId", this.f52890e), new Pair("itemId", this.f52891f.invoke())));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
            strC = null;
        }
        String str2 = strC;
        if (str2 == null) {
            return;
        }
        HashMap mapE = p0.e(new Pair("display_text", kotlin.text.x.t(kotlin.text.x.t(this.p, "{{", "", true), "}}", "", true)), new Pair("starting_price_display", kotlin.text.x.t(kotlin.text.x.t(this.q, "{{", "", true), "}}", "", true)), new Pair("bl", "IM"));
        in.swiggy.android.analytics.interfaces.a aVar = this.f52889d;
        in.swiggy.android.analytics.gtm.c cVarI = aVar.i("store-item-view-instamart", str, "", "", str2, mapE);
        if (z) {
            aVar.a(cVarI);
        } else {
            aVar.d(cVarI);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
