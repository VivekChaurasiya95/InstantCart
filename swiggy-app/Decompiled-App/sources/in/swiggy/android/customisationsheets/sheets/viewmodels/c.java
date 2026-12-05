package in.swiggy.android.customisationsheets.sheets.viewmodels;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.wibmo.threeds2.sdk.ui.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.customisationsheets.utils.m;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements in.swiggy.android.mvvm.base.a {
    public final l A;
    public final com.google.android.exoplayer2.text.pgs.c B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.composer.feature.customisationsheets.data.a f39227a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f39230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f39231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f39232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f39233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f39234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThemeType f39235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f39236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f39237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f39238m;
    public final boolean n;
    public int o;
    public final String p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final String s;
    public final ObservableInt t;
    public final boolean u;
    public final boolean v;
    public final ObservableBoolean w;
    public final ObservableField x;
    public final ObservableField y;
    public final com.google.android.gms.dynamic.d z;

    public c(in.swiggy.android.composer.feature.customisationsheets.data.a aVar, int i2, boolean z, boolean z2, MutableLiveData mutableLiveData, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, boolean z3, boolean z4, int i3, in.swiggy.android.differentialapps.b bVar, ThemeType themeType) {
        aVar.getClass();
        h1 h1Var = aVar.f37849c;
        mutableLiveData.getClass();
        kVar.getClass();
        themeType.getClass();
        this.f39227a = aVar;
        this.b = i2;
        this.f39228c = z;
        this.f39229d = z2;
        this.f39230e = mutableLiveData;
        this.f39231f = iFeatureFlags;
        this.f39232g = kVar;
        this.f39233h = z3;
        this.f39234i = z4;
        this.f39235j = themeType;
        int i4 = 1;
        this.f39236k = themeType != ThemeType.GOURMET_DARK;
        this.f39237l = new MutableLiveData();
        this.f39238m = new ObservableInt();
        this.n = aVar.f37855i;
        int iIntValue = ((Number) ((w2) h1Var).getValue()).intValue();
        this.o = iIntValue;
        this.p = iIntValue > 0 ? String.valueOf(iIntValue) : "";
        this.q = new ObservableInt(((Number) ((w2) h1Var).getValue()).intValue());
        this.r = new ObservableInt(1);
        String value = iFeatureFlags.getValue("");
        this.s = value == null ? "Some items from this customisation are unavailable at the moment" : value;
        this.t = new ObservableInt();
        this.u = z3 && z && (i2 == i3 || i2 == 0);
        this.v = ThemeType.DEFAULT == ThemeType.TOING;
        this.w = new ObservableBoolean(z4);
        this.x = new ObservableField();
        this.y = new ObservableField(TextColor.COLOR_POSITIVE);
        this.z = new com.google.android.gms.dynamic.d(this, 18);
        this.A = new l(this, i4);
        this.B = new com.google.android.exoplayer2.text.pgs.c(this, 25);
    }

    public final void a(int i2) {
        if (this.f39233h) {
            ObservableBoolean observableBoolean = this.w;
            if (i2 <= 0 && this.b == 0 && this.u) {
                observableBoolean.f(false);
            } else if (this.f39234i) {
                observableBoolean.f(true);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ThemeColorMode themeColorMode;
        int[] iArr = b.f39226a;
        ThemeType themeType = this.f39235j;
        final int i2 = 1;
        if (iArr[themeType.ordinal()] == 1) {
            themeColorMode = ThemeColorMode.Dark;
        } else {
            int i3 = m.f39275a[themeType.ordinal()];
            if (i3 == 1) {
                themeColorMode = ThemeColorMode.DigitalMenuBrandBlue;
            } else if (i3 == 2) {
                themeColorMode = ThemeColorMode.DigitalMenuBrandBlack;
            } else if (i3 != 3) {
                themeColorMode = i3 != 4 ? null : ThemeColorMode.DigitalMenuBrandOrange;
            } else {
                themeColorMode = ThemeColorMode.DigitalMenuBrandGreen;
            }
        }
        this.x.f(themeColorMode);
        this.y.f(TextColor.COLOR_POSITIVE);
        in.swiggy.android.composer.feature.customisationsheets.data.a aVar = this.f39227a;
        if (aVar.f37855i) {
            boolean z = aVar.f37852f;
            ObservableInt observableInt = this.f39238m;
            if (z) {
                observableInt.f(in.swiggy.android.dls.i.dls_ic_veg_12dp);
            } else {
                observableInt.f(in.swiggy.android.dls.i.dls_ic_non_veg_12dp);
            }
        }
        boolean z2 = aVar.f37853g;
        in.swiggy.android.mvvm.services.k kVar = this.f39232g;
        ObservableInt observableInt2 = this.t;
        if (z2) {
            observableInt2.f(kVar.n(in.swiggy.android.dls.h.spacing_large));
        } else {
            observableInt2.f(kVar.n(in.swiggy.android.dls.h.spacing_medium));
        }
        a(this.o);
        final int i4 = 0;
        this.f39237l.setValue(new in.swiggy.android.dls.addbutton.g(u.f43985c, new Function0(this) { // from class: in.swiggy.android.customisationsheets.sheets.viewmodels.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        cVar.f39230e.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.g(cVar.b)));
                        break;
                    default:
                        cVar.f39230e.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.d(cVar.b)));
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function0(this) { // from class: in.swiggy.android.customisationsheets.sheets.viewmodels.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        cVar.f39230e.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.g(cVar.b)));
                        break;
                    default:
                        cVar.f39230e.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.d(cVar.b)));
                        break;
                }
                return Unit.f87273a;
            }
        }, new in.swiggy.android.composer.feature.referral.ui.pop.a(7), null, this.o, null, null, null, null, this.v ? ThemeType.TOING : ThemeType.DEFAULT, null, null, null, null, null, null, 260032));
    }
}
