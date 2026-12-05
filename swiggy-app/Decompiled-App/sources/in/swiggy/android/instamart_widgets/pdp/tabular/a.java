package in.swiggy.android.instamart_widgets.pdp.tabular;

import android.text.Html;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_widgets.f;
import in.swiggy.android.tejas.feature.listing.removefilter.model.HighlightedTextType;
import in.swiggy.android.tejas.feature.listing.removefilter.model.d;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import in.swiggy.android.tejas.utils.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets_kit.pdp.tabular.a f54837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f54838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Set f54839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f54840g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f54842i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f54841h = new ObservableBoolean(true);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableArrayList f54843j = new ObservableArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f54844k = p0.e(new Pair(in.swiggy.android.instamart_widgets.pdp.content.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.description_text)), new Pair(in.swiggy.android.instamart_widgets.pdp.content.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.description_image)));

    public a(in.swiggy.android.instamart_widgets_kit.pdp.tabular.a aVar, boolean z) {
        this.f54837d = aVar;
        this.f54838e = z;
        this.f54842i = aVar.f55047a;
    }

    public static in.swiggy.android.instamart_widgets_kit.pdp.content.c R3(String str) {
        String str2 = ((Object) Html.fromHtml(x.t(x.t(x.t(x.t(str, "<strong>", "[[", true), "</strong>", "]]", true), "<b>", "[[", true), "</b>", "]]", true), 63)) + "\n";
        e eVar = new e();
        ArrayList<h> arrayListC = g.c(g.INSTANCE, str2, "[[", "]]");
        HighlightedTextType highlightedTextType = HighlightedTextType.Medium;
        highlightedTextType.getClass();
        ArrayList arrayList = new ArrayList();
        for (h hVar : arrayListC) {
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                arrayList.addAll(g.b(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a(), "{{", "}}", highlightedTextType));
            } else {
                arrayList.add(hVar);
            }
        }
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            h hVar2 = (h) next;
            if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar2).a());
                eVar.h(TextStyleV2.BODY3_NEUTRAL_REGULAR);
                eVar.b(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            } else if (hVar2 instanceof d) {
                eVar.i(((d) hVar2).a());
                eVar.h(TextStyleV2.BODY3_NEUTRAL_REGULAR);
                eVar.b(TextColor.TEXT_COLOR_MED_EMPHASIS);
            } else {
                eVar.i(hVar2.a());
                eVar.h(TextStyleV2.BODY3_NEUTRAL_BOLD);
                eVar.b(TextColor.TEXT_COLOR_MED_EMPHASIS);
            }
        }
        return new in.swiggy.android.instamart_widgets_kit.pdp.content.c(eVar);
    }
}
