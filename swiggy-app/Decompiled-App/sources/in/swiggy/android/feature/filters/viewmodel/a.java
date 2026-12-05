package in.swiggy.android.feature.filters.viewmodel;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.base.h {
    public final Function1 A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public int G;
    public final Function0 H;
    public final ObservableField I;
    public final ObservableField J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableField N;
    public final in.swiggy.android.dodigitalmenu.navigator.b O;
    public final ObservableField P;
    public final in.swiggy.android.dls.cardcontainer.a Q;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final ThemeType z;

    public a(String str, String str2, boolean z, String str3, Function1 function1, String str4, ThemeType themeType, l lVar, in.swiggy.android.dls.span.d dVar, int i2) {
        Long selectedMax;
        Long selectedMin;
        Long max;
        Long min;
        String str5 = (i2 & 2) != 0 ? null : str2;
        String str6 = (i2 & 64) != 0 ? null : str4;
        l lVar2 = (i2 & 256) != 0 ? null : lVar;
        in.swiggy.android.dls.span.d dVar2 = (i2 & 512) == 0 ? dVar : null;
        str.getClass();
        str3.getClass();
        themeType.getClass();
        this.v = str;
        this.w = str5;
        this.x = str3;
        this.y = str6;
        this.z = themeType;
        this.A = dVar2;
        Boolean bool = Boolean.FALSE;
        ObservableField observableField = new ObservableField(bool);
        this.B = observableField;
        ObservableField observableField2 = new ObservableField();
        this.C = observableField2;
        ObservableField observableField3 = new ObservableField();
        this.D = observableField3;
        this.E = new ObservableField(TextStyleV2.BODY2_NEUTRAL_REGULAR);
        this.F = new ObservableField(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.G = in.swiggy.android.dls.f.colorBackgroundPrimary;
        this.H = new in.swiggy.android.feature.collection.compose.a(10);
        ObservableField observableField4 = new ObservableField(bool);
        this.I = observableField4;
        ObservableField observableField5 = new ObservableField(bool);
        this.J = observableField5;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ObservableField observableField6 = new ObservableField(fValueOf);
        this.K = observableField6;
        Float fValueOf2 = Float.valueOf(Float.MAX_VALUE);
        ObservableField observableField7 = new ObservableField(fValueOf2);
        this.L = observableField7;
        this.M = new ObservableField(fValueOf);
        this.N = new ObservableField(fValueOf2);
        ObservableField observableField8 = new ObservableField(fValueOf);
        this.P = observableField8;
        this.Q = new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BORDER_SECONDARY), in.swiggy.android.dls.cardcontainer.f.p, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 8);
        observableField.f(Boolean.valueOf(z));
        i4(z);
        in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
        if (str3.equals(in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO)) {
            observableField3.f(4);
            observableField2.f(0);
            observableField4.f(bool);
            observableField5.f(Boolean.TRUE);
        } else if (str3.equals(in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE)) {
            observableField2.f(4);
            observableField3.f(4);
            observableField4.f(Boolean.TRUE);
            float fLongValue = (lVar2 == null || (min = lVar2.getMin()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : min.longValue();
            float fLongValue2 = 1.0f;
            float fLongValue3 = (lVar2 == null || (max = lVar2.getMax()) == null) ? 1.0f : max.longValue();
            float fLongValue4 = (lVar2 == null || (selectedMin = lVar2.getSelectedMin()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : selectedMin.longValue();
            if (lVar2 != null && (selectedMax = lVar2.getSelectedMax()) != null) {
                fLongValue2 = selectedMax.longValue();
            }
            if (fLongValue < fLongValue3) {
                observableField6.f(Float.valueOf(fLongValue));
                observableField7.f(Float.valueOf(fLongValue3));
                h4(fLongValue4, fLongValue2, fLongValue, fLongValue3);
            }
            if (lVar2 != null) {
                Long min2 = lVar2.getMin();
                Long max2 = lVar2.getMax();
                if (min2 != null && max2 != null) {
                    observableField8.f(Float.valueOf((max2.longValue() - min2.longValue()) * 0.1f));
                }
            }
            if (this.O == null) {
                this.O = new in.swiggy.android.dodigitalmenu.navigator.b(this, 19);
            }
        } else {
            observableField2.f(4);
            observableField3.f(0);
            observableField4.f(bool);
        }
        this.H = new in.swiggy.android.dash.tracking.cards.viewmodels.l(29, this, function1);
    }

    public final void h4(float f2, float f3, float f4, float f5) {
        float fC = r.c(f2, f4, f5);
        float fC2 = r.c(f3, f4, f5);
        ObservableField observableField = this.N;
        ObservableField observableField2 = this.M;
        if (fC < fC2) {
            observableField2.f(Float.valueOf(fC));
            observableField.f(Float.valueOf(fC2));
        } else {
            observableField2.f(Float.valueOf(f4));
            observableField.f(Float.valueOf(f5));
        }
    }

    public final void i4(boolean z) {
        this.B.f(Boolean.valueOf(z));
        ObservableField observableField = this.E;
        ObservableField observableField2 = this.F;
        if (z) {
            observableField2.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField.f(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
        } else {
            observableField2.f(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            observableField.f(TextStyleV2.BODY2_NEUTRAL_REGULAR);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final void j4(Float f2, Float f3, Float f4, Float f5) {
        if (f2 == null || f3 == null) {
            return;
        }
        ObservableField observableField = this.K;
        float fFloatValue = (f4 == null && (f4 = (Float) observableField.b) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f4.floatValue();
        ObservableField observableField2 = this.L;
        float fFloatValue2 = (f5 == null && (f5 = (Float) observableField2.b) == null) ? Float.MAX_VALUE : f5.floatValue();
        if (fFloatValue < fFloatValue2) {
            observableField.f(Float.valueOf(fFloatValue));
            observableField2.f(Float.valueOf(fFloatValue2));
            h4(f2.floatValue(), f3.floatValue(), fFloatValue, fFloatValue2);
        }
    }
}
