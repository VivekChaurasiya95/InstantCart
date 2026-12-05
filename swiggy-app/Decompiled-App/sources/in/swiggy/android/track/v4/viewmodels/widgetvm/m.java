package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends in.swiggy.android.mvvm.aarch.a {
    public final boolean A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.data.actionableinfo.model.a f67739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f67742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f67743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f67745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f67746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f67747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f67748m;
    public final boolean n;
    public final String o;
    public final MutableLiveData p;
    public final StylizedText q;
    public final boolean r;
    public final String s;
    public final TextColor t;
    public final MutableLiveData u;
    public final String v;
    public final Lazy w;
    public final MutableLiveData x;
    public final int y;
    public final MutableLiveData z;

    public m(in.swiggy.android.track.v4.data.actionableinfo.model.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.track.v4.navigation.a aVar2, int i2, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.differentialapps.b bVar) {
        String normal_text_colour;
        String body;
        StylizedText stylizedText = aVar.f66425k;
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        this.f67739d = aVar;
        this.f67740e = kVar;
        this.f67741f = aVar2;
        this.f67742g = true;
        this.f67743h = analyticsData;
        this.f67744i = aVar3;
        this.f67745j = bVar;
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp);
        Lazy lazy = LazyKt.lazy(new l(this, 0));
        this.f67746k = lazy;
        this.f67747l = LazyKt.lazy(new l(this, 1 == true ? 1 : 0));
        String strL = in.swiggy.android.commons.utils.contextservice.c.l(cVar, i2, i2, aVar.f66416a, null, 56);
        this.f67748m = strL;
        this.n = strL.length() > 0;
        String str = aVar.b;
        this.o = str == null ? "" : str;
        this.p = new MutableLiveData("");
        this.q = stylizedText;
        this.r = (stylizedText == null || (body = stylizedText.getBody()) == null || StringsKt.T(body)) ? false : true;
        TextColor textColorP = null;
        this.s = stylizedText != null ? stylizedText.getBackground_color() : null;
        if (stylizedText != null && (normal_text_colour = stylizedText.getNormal_text_colour()) != null) {
            textColorP = in.swiggy.android.instamart_widgets.di.a.P(normal_text_colour, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
        this.t = textColorP;
        Boolean bool = Boolean.FALSE;
        this.u = new MutableLiveData(bool);
        String strL2 = in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, ((Number) lazy.getF87262a()).intValue(), aVar.f66419e, null, 56);
        this.v = strL2;
        this.w = LazyKt.lazy(new l(this, 2));
        this.x = new MutableLiveData(1);
        this.y = 5;
        this.z = new MutableLiveData(bool);
        this.A = strL2.length() > 0 && aVar.f66418d != null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.track.v4.data.actionableinfo.model.a aVar = this.f67739d;
        String str = aVar.f66417c;
        if (str == null) {
            str = "";
        }
        this.p.setValue(str);
        String str2 = aVar.f66417c;
        this.u.setValue(Boolean.valueOf(!(str2 == null || str2.length() == 0)));
    }
}
