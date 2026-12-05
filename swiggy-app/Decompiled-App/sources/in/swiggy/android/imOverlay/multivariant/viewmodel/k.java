package in.swiggy.android.imOverlay.multivariant.viewmodel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.tejas.commons.feature.DisplayStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public class k implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f52621a;
    public final ObservableArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f52622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f52623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f52624e;

    public k(Map map) {
        map.getClass();
        this.f52621a = map;
        this.b = new ObservableArrayList();
        this.f52622c = LazyKt.lazy(new in.swiggy.android.food.pmm.g(29));
        this.f52623d = LazyKt.lazy(new j(0));
        this.f52624e = p0.g(new Pair("DISPLAY_STYLE_INVALID", Integer.valueOf(in.swiggy.android.instamart_widgets.f.display_style_with_text_shimmer)), new Pair("DISPLAY_STYLE_WITH_TEXT", Integer.valueOf(in.swiggy.android.instamart_widgets.f.display_style_with_text_shimmer)), new Pair("DISPLAY_STYLE_SWATCH", Integer.valueOf(in.swiggy.android.instamart_widgets.f.display_style_swatch_shimmer)), new Pair("DISPLAY_STYLE_WITH_IMAGE_AND_TEXT", Integer.valueOf(in.swiggy.android.instamart_widgets.f.display_style_with_image_text)), new Pair("DISPLAY_STYLE_WITH_TEXT_AND_PRICE", Integer.valueOf(in.swiggy.android.instamart_widgets.f.display_style_with_text_and_price_shimmer)), new Pair("DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE", Integer.valueOf(in.swiggy.android.instamart_widgets.f.display_style_with_image_text_price_shimmer)), new Pair("VIEW_TYPE_OIC_V4_LITE", Integer.valueOf(in.swiggy.android.instamart_widgets.f.shimmer_layout_oic_v4_lite)));
    }

    public in.swiggy.android.commonsui.view.decorations.d a() {
        return (in.swiggy.android.commonsui.view.decorations.d) this.f52622c.getF87262a();
    }

    public final void b(in.swiggy.android.tejas.commons.feature.c cVar) {
        List presentationInfo;
        String strName;
        if (cVar == null || (presentationInfo = cVar.getPresentationInfo()) == null) {
            return;
        }
        List list = presentationInfo;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DisplayStyle displayStyle = ((in.swiggy.android.tejas.commons.feature.e) it.next()).getDisplayStyle();
            if (displayStyle == null || (strName = displayStyle.name()) == null) {
                strName = "DISPLAY_STYLE_INVALID";
            }
            arrayList.add(strName);
        }
        c(arrayList);
    }

    public final void c(List list) {
        list.getClass();
        ObservableArrayList observableArrayList = this.b;
        observableArrayList.clear();
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new in.swiggy.android.mxn.grid.viewmodels.b((String) it.next(), this.f52624e, (in.swiggy.android.commonsui.view.decorations.d) this.f52623d.getF87262a()));
        }
        observableArrayList.addAll(arrayList);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableArrayList observableArrayList = this.b;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }
}
