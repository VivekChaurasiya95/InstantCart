package in.swiggy.android.dash.timeline.list.viewModel;

import android.util.DisplayMetrics;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41195a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f41196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableFloat f41197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableFloat f41198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f41199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f41200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f41201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.compose.cartcrouton.f f41202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableFloat f41203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f41204k;

    public x(String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, boolean z2, int i2, boolean z3, Function1 function1) {
        double d2;
        double d3;
        Pair pair;
        kVar.getClass();
        cVar.getClass();
        this.f41195a = str;
        this.b = cVar;
        this.f41196c = function1;
        ObservableFloat observableFloat = new ObservableFloat();
        this.f41197d = observableFloat;
        ObservableFloat observableFloat2 = new ObservableFloat();
        this.f41198e = observableFloat2;
        ObservableInt observableInt = new ObservableInt();
        this.f41199f = observableInt;
        ObservableInt observableInt2 = new ObservableInt();
        this.f41200g = observableInt2;
        ObservableField observableField = new ObservableField();
        this.f41201h = observableField;
        this.f41202i = new in.swiggy.android.compose.cartcrouton.f(this, 26);
        ObservableFloat observableFloat3 = new ObservableFloat();
        this.f41203j = observableFloat3;
        ObservableInt observableInt3 = new ObservableInt();
        this.f41204k = observableInt3;
        if (z) {
            observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_14dp));
        } else {
            observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_7dp));
        }
        if (z2) {
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_14dp));
        } else {
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_7dp));
        }
        if (i2 != -1) {
            pair = new Pair(Integer.valueOf(i2), Integer.valueOf(i2));
        } else {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float f2 = ((DisplayMetrics) bVar.u().f12685c).heightPixels / ((DisplayMetrics) bVar.u().f12685c).density;
            if (f2 <= 700.0f) {
                d2 = ((DisplayMetrics) bVar.u().f12685c).heightPixels;
                d3 = 0.28d;
            } else if (f2 <= 700.0f || f2 > 780.0f) {
                d2 = ((DisplayMetrics) bVar.u().f12685c).heightPixels;
                d3 = 0.32d;
            } else {
                d2 = ((DisplayMetrics) bVar.u().f12685c).heightPixels;
                d3 = 0.30000000000000004d;
            }
            int i3 = (int) (d2 * d3);
            pair = new Pair(Integer.valueOf((int) (((double) i3) / 1.2d)), Integer.valueOf(i3));
        }
        observableInt2.f(((Number) pair.f87263a).intValue());
        observableInt.f(((Number) pair.b).intValue());
        String strL = str == null ? "" : str;
        Boolean boolValueOf = str != null ? Boolean.valueOf(StringsKt.K(str, "https://", false)) : null;
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(boolValueOf, bool)) {
            if (!Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, "http://", false)) : null, bool)) {
                strL = in.swiggy.android.commons.utils.contextservice.c.l(this.b, this.f41199f.b, this.f41200g.b, strL, null, 56);
            }
        }
        observableField.f(strL);
        if (z3) {
            observableInt3.f(in.swiggy.android.commonsui.ui.h.rectangle_white_rounded_corner_4);
            observableFloat3.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
        } else {
            observableInt3.f(in.swiggy.android.commonsui.ui.h.rectangle_white);
            observableFloat3.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_0dp));
        }
    }
}
