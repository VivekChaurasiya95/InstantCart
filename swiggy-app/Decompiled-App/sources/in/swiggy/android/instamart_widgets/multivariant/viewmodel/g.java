package in.swiggy.android.instamart_widgets.multivariant.viewmodel;

import android.text.Spanned;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements in.swiggy.android.mvvm.base.a, in.swiggy.swiggy.mxn_kit.multivariant.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.commons.cardheader.g f54710a;
    public final in.swiggy.android.widget.commons.cardheader.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Padding f54712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.decorations.d f54713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f54714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f54715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f54716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f54717i;

    public g(ItemWidgetType itemWidgetType, in.swiggy.android.widget.commons.cardheader.g gVar, in.swiggy.android.widget.commons.cardheader.b bVar, Padding padding, in.swiggy.android.commonsui.view.decorations.d dVar) {
        Spanned spanned;
        itemWidgetType.getClass();
        padding.getClass();
        this.f54710a = gVar;
        this.b = bVar;
        this.f54711c = 5;
        this.f54712d = padding;
        this.f54713e = dVar;
        boolean z = false;
        if (gVar != null && (spanned = (Spanned) gVar.t.getF87262a()) != null && spanned.length() > 0) {
            z = true;
        }
        this.f54714f = z;
        this.f54715g = itemWidgetType.name();
        this.f54716h = o0.b(new Pair("VIEW_TYPE_OIC_V4_LITE", Integer.valueOf(in.swiggy.android.instamart_widgets.f.shimmer_layout_oic_v4_lite)));
        this.f54717i = "";
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final String V() {
        return this.f54717i;
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final void Y(String str) {
        str.getClass();
        this.f54717i = str;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
