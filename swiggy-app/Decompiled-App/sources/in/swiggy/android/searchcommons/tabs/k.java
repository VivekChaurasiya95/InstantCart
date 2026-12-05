package in.swiggy.android.searchcommons.tabs;

import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public class k implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.mvvm.recyclerview.adapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tab f63550a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f63551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f63553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function2 f63554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f63555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.searchkit.l f63556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f63557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f63558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f63559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f63560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f63561m;
    public final ObservableField n;
    public in.swiggy.android.analytics.interfaces.a o;
    public in.swiggy.android.mvvm.services.k p;
    public final ObservableBoolean q;
    public final ObservableField r;
    public final ObservableInt s;
    public final ObservableInt t;
    public boolean u;
    public final in.swiggy.android.mvvm.viewmodels.j v;

    public k(Tab tab, String str, boolean z, int i2, AnalyticsData analyticsData, Function2 function2, HashMap map, in.swiggy.android.searchkit.l lVar) {
        tab.getClass();
        str.getClass();
        this.f63550a = tab;
        this.b = str;
        this.f63551c = z;
        this.f63552d = i2;
        this.f63553e = analyticsData;
        this.f63554f = function2;
        this.f63555g = map;
        this.f63556h = lVar;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.f63557i = new ObservableField(textColor);
        TextStyle textStyle = TextStyle.BODY1_REGULAR;
        this.f63558j = new ObservableField(textStyle);
        this.f63559k = new ObservableField();
        this.f63560l = new ObservableField(Boolean.FALSE);
        this.f63561m = new ObservableField(textColor);
        this.n = new ObservableField(textStyle);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.q = observableBoolean;
        this.r = new ObservableField("");
        this.s = new ObservableInt();
        this.t = new ObservableInt();
        this.v = new in.swiggy.android.mvvm.viewmodels.j(this, 11);
        observableBoolean.f(z);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.p;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0090 A[PHI: r0
  0x0090: PHI (r0v6 com.moengage.pushbase.model.b) = (r0v4 com.moengage.pushbase.model.b), (r0v5 com.moengage.pushbase.model.b) binds: [B:20:0x008e, B:23:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    public void b(boolean z) {
        TextColor textColorG;
        TextColor textColorG2;
        TextColor textColorG3;
        TextColor textColorG4;
        ObservableField observableField = this.f63558j;
        ObservableField observableField2 = this.f63557i;
        Tab tab = this.f63550a;
        ObservableBoolean observableBoolean = this.q;
        if (z) {
            observableBoolean.f(true);
            try {
                Color.parseColor(tab.getSelectedTextColor());
                textColorG4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            } catch (Exception unused) {
                textColorG4 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(tab.getSelectedTextColor(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            }
            observableField2.f(textColorG4);
            observableField.f(TextStyle.BODY1_BOLD);
        } else {
            observableBoolean.f(false);
            try {
                Color.parseColor(tab.getSelectedTextColor());
                textColorG = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            } catch (Exception unused2) {
                textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(tab.getUnselectedTextColor(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            }
            observableField2.f(textColorG);
            observableField.f(TextStyle.BODY1_REGULAR);
        }
        boolean zE = Intrinsics.e(this.f63556h, in.swiggy.android.searchkit.i.b);
        ObservableField observableField3 = this.n;
        ObservableField observableField4 = this.f63561m;
        ObservableField observableField5 = this.f63560l;
        ObservableField observableField6 = this.f63559k;
        if (!zE) {
            if (this.u) {
                String subTitle = tab.getSubTitle();
                observableField5.f(Boolean.valueOf(!(subTitle == null || StringsKt.T(subTitle))));
                if (subTitle == null || StringsKt.T(subTitle)) {
                    return;
                }
                observableField6.f(subTitle);
                if (z) {
                    try {
                        Color.parseColor(tab.getSelectedTextColor());
                        textColorG2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    } catch (Exception unused3) {
                        textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(tab.getSelectedTextColor(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                    }
                    observableField4.f(textColorG2);
                } else {
                    try {
                        Color.parseColor(tab.getUnselectedTextColor());
                        textColorG3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    } catch (Exception unused4) {
                        textColorG3 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(tab.getUnselectedTextColor(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                    }
                    observableField4.f(textColorG3);
                }
                observableField.f(TextStyle.DISCOUNT_HEADER2);
                observableField3.f(TextStyle.BODY3_BOLD);
                return;
            }
            return;
        }
        String id = tab.getId();
        id.getClass();
        String upperCase = id.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        com.moengage.pushbase.model.b bVar = b.f63532d;
        if (!upperCase.equals((String) bVar.f24753a)) {
            com.moengage.pushbase.model.b bVar2 = c.f63533d;
            if (upperCase.equals((String) bVar2.f24753a)) {
                bVar = bVar2;
            } else {
                bVar2 = a.f63531d;
                if (upperCase.equals((String) bVar2.f24753a)) {
                    bVar = bVar2;
                }
            }
        }
        TextColor textColor = (TextColor) bVar.f24754c;
        observableField6.f((String) bVar.b);
        CharSequence charSequence = (CharSequence) observableField6.b;
        observableField5.f(Boolean.valueOf(!(charSequence == null || charSequence.length() == 0)));
        observableField2.f(textColor);
        observableField4.f(textColor);
        observableField.f(TextStyle.DISCOUNT_HEADER2);
        observableField3.f(TextStyle.BODY3_BOLD);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        in.swiggy.android.mvvm.viewmodels.j jVar = this.v;
        ObservableBoolean observableBoolean = this.q;
        observableBoolean.z(jVar);
        this.r.f(this.b);
        b(observableBoolean.b);
        in.swiggy.android.searchkit.l lVar = this.f63556h;
        in.swiggy.android.searchkit.i iVar = in.swiggy.android.searchkit.i.b;
        int iN = (Intrinsics.e(lVar, iVar) || this.u) ? a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp) : a().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        this.s.f(iN);
        int iN2 = (Intrinsics.e(lVar, iVar) || this.u) ? a().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : a().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.t.f(iN2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f63553e;
    }

    public void onClick() {
        super.onClick();
        this.f63554f.invoke(this.f63550a, this);
    }

    public /* synthetic */ k(Tab tab, String str, boolean z, int i2, AnalyticsData analyticsData, Function2 function2, int i3) {
        this(tab, str, z, (i3 & 8) != 0 ? 0 : i2, analyticsData, function2, null, null);
    }
}
