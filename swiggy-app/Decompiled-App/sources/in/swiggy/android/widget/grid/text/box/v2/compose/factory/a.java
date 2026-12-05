package in.swiggy.android.widget.grid.text.box.v2.compose.factory;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.h;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.grid.text.box.v2.compose.kit.b;
import java.util.Map;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73035a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f73037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f73038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f73039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f73042i;

    public a(h hVar, String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, String str2, int i2, Map map) {
        aVar3.getClass();
        str2.getClass();
        map.getClass();
        this.f73035a = aVar3;
        this.b = str2;
        this.f73036c = i2;
        this.f73037d = map;
        in.swiggy.android.widget.grid.text.box.v2.compose.kit.a aVarW = coil3.svg.internal.a.W(hVar.a().getHeaderStyling(), LabelFont.DlsHeader4, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        in.swiggy.android.widget.grid.text.box.v2.compose.kit.a aVarW2 = coil3.svg.internal.a.W(hVar.a().getSubTextStyling(), LabelFont.DlsBody1Regular, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        String text = hVar.a().getText();
        String strH = coil3.svg.internal.a.h(text == null ? "" : text, aVarW.f73043a);
        String subText = hVar.a().getSubText();
        this.f73038e = i.d(i.a(new b(str, strH, aVarW, coil3.svg.internal.a.h(subText != null ? subText : "", aVarW2.f73043a), aVarW2, aVar, aVar2)));
        this.f73040g = "impression-text-box";
        String text2 = hVar.a().getText();
        this.f73041h = text2 == null ? "-" : text2;
        this.f73042i = "-";
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.f73042i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.f73039f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.f73041h;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.f73040g;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f73038e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f73036c);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.f73039f = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f73035a;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        m(this.f73037d);
    }
}
