package in.swiggy.android.dash.timeline.list.viewModel;

import android.util.DisplayMetrics;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41167a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f41169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableFloat f41170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableFloat f41171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f41172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f41173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f41174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f41175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f41176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f41177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f41178m;
    public final ObservableInt n;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public q(String str, String str2, String str3, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        double dC;
        double d2;
        kVar.getClass();
        cVar.getClass();
        this.f41167a = str2;
        this.b = kVar;
        this.f41168c = cVar;
        this.f41169d = new f(3);
        this.f41170e = new ObservableFloat();
        this.f41171f = new ObservableFloat();
        ObservableInt observableInt = new ObservableInt(in.swiggy.android.commonsui.ui.o.TextMedium15spGuavaGreen100);
        this.f41172g = observableInt;
        ObservableInt observableInt2 = new ObservableInt(0);
        this.f41173h = observableInt2;
        ObservableInt observableInt3 = new ObservableInt(4);
        this.f41174i = observableInt3;
        ObservableInt observableInt4 = new ObservableInt(8);
        this.f41175j = observableInt4;
        ObservableField observableField = new ObservableField();
        this.f41176k = observableField;
        ObservableField observableField2 = new ObservableField();
        this.f41177l = observableField2;
        ObservableInt observableInt5 = new ObservableInt();
        this.f41178m = observableInt5;
        ObservableInt observableInt6 = new ObservableInt();
        this.n = observableInt6;
        switch (str3.hashCode()) {
            case -1644602037:
                if (str3.equals("NEED_CLARITY")) {
                    observableInt3.f(8);
                    observableInt2.f(0);
                }
                break;
            case 140722205:
                if (str3.equals("NOT_AVAILABLE")) {
                    observableInt3.f(0);
                    observableInt2.f(8);
                    observableField.f(kVar.getString(in.swiggy.android.dash.l.item_not_available_lable));
                    observableInt.f(in.swiggy.android.payment.g.TextMedium15spBlackGrape100);
                }
                break;
            case 174130302:
                if (str3.equals("REJECTED")) {
                    observableInt4.f(0);
                    observableInt3.f(0);
                    observableInt2.f(8);
                    observableField.f(kVar.getString(in.swiggy.android.dash.l.item_cancelled_lable));
                    observableInt.f(in.swiggy.android.payment.g.TextMedium15spBlackGrape100);
                }
                break;
            case 1982485311:
                if (str3.equals("CONFIRMED")) {
                    observableInt3.f(0);
                    observableInt2.f(8);
                    observableField.f(kVar.getString(in.swiggy.android.dash.l.item_confirmed_lable));
                    observableInt.f(in.swiggy.android.commonsui.ui.o.TextMedium15spGuavaGreen100);
                }
                break;
        }
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        in.swiggy.android.commons.utils.j jVar = bVar.b;
        float fC = jVar.c() / ((DisplayMetrics) bVar.u().f12685c).density;
        if (fC <= 700.0f) {
            dC = jVar.c();
            d2 = 0.4d;
        } else if (fC <= 700.0f || fC > 780.0f) {
            dC = jVar.c();
            d2 = 0.46d;
        } else {
            dC = jVar.c();
            d2 = 0.43000000000000005d;
        }
        int i2 = (int) (dC * d2);
        observableInt6.f((int) (((double) i2) / 1.2d));
        observableInt5.f(i2);
        String strL = str == null ? "" : str;
        Boolean boolValueOf = str != null ? Boolean.valueOf(StringsKt.K(str, "https://", false)) : null;
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(boolValueOf, bool)) {
            if (!Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, "http://", false)) : null, bool)) {
                strL = in.swiggy.android.commons.utils.contextservice.c.l(this.f41168c, this.f41178m.b, this.n.b, strL, null, 56);
            }
        }
        observableField2.f(strL);
    }

    public final void a(boolean z, boolean z2) {
        ObservableFloat observableFloat = this.f41170e;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (z) {
            observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        } else if (!z && z2) {
            observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_8dp));
        }
        ObservableFloat observableFloat2 = this.f41171f;
        if (z2) {
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        } else {
            if (z2) {
                return;
            }
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_8dp));
        }
    }
}
