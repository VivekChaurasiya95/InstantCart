package in.swiggy.android.dash.timeline.list.viewModel;

import android.text.SpannableString;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentViewData;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41134a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PaymentInfo f41135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f41136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f41137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OrderInfo f41138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SpannableString f41139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f41140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.statusupdate.a f41141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f41142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f41143k;
    public String n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41144l = 1001;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41145m = 1000;
    public final ObservableInt o = new ObservableInt(0);
    public final ObservableInt p = new ObservableInt(8);
    public final ObservableInt q = new ObservableInt(8);
    public final ObservableField r = new ObservableField();
    public final ObservableField s = new ObservableField();
    public final ObservableInt t = new ObservableInt();
    public final ObservableInt u = new ObservableInt(8);
    public final ObservableInt v = new ObservableInt(8);
    public final ObservableInt w = new ObservableInt(8);
    public final ObservableField x = new ObservableField();
    public final ObservableField y = new ObservableField();
    public final ObservableField z = new ObservableField();
    public final ObservableField A = new ObservableField();
    public final ObservableField B = new ObservableField(new f(0));
    public final ObservableInt C = new ObservableInt(8);

    public g(String str, String str2, Boolean bool, PaymentInfo paymentInfo, String str3, int i2, OrderInfo orderInfo, SpannableString spannableString, String str4) {
        this.f41134a = str;
        this.b = bool;
        this.f41135c = paymentInfo;
        this.f41136d = str3;
        this.f41137e = i2;
        this.f41138f = orderInfo;
        this.f41139g = spannableString;
        this.f41140h = str4;
        this.n = str2;
    }

    public final void a() {
        Boolean bool = this.b;
        int i2 = this.f41137e;
        if (i2 != 400001 && i2 != 400003) {
            if (i2 == 400002) {
                this.n = "PAY_TO_CONFIRM";
                if (Intrinsics.e(bool, Boolean.TRUE)) {
                    b(1008);
                    return;
                } else {
                    b(1006);
                    return;
                }
            }
            return;
        }
        if (Intrinsics.e(this.n, "PAY_TO_CONFIRM")) {
            if (Intrinsics.e(bool, Boolean.TRUE)) {
                b(1008);
                return;
            } else {
                b(1006);
                return;
            }
        }
        if (Intrinsics.e(bool, Boolean.TRUE)) {
            b(1008);
        } else {
            b(2000);
        }
    }

    public final void b(int i2) {
        int i3;
        PaymentViewData paymentView;
        TextSpan subtitle;
        PaymentViewData paymentView2;
        TextSpan title;
        PaymentViewData paymentView3;
        TextSpan subtitle2;
        PaymentViewData paymentView4;
        TextSpan title2;
        PaymentViewData paymentView5;
        TextSpan subtitle3;
        PaymentViewData paymentView6;
        TextSpan title3;
        PaymentViewData paymentView7;
        TextSpan subtitle4;
        PaymentViewData paymentView8;
        TextSpan title4;
        this.f41144l = i2;
        ObservableField observableField = this.y;
        ObservableField observableField2 = this.x;
        ObservableInt observableInt = this.w;
        ObservableField observableField3 = this.z;
        String str = this.f41140h;
        ObservableInt observableInt2 = this.C;
        ObservableInt observableInt3 = this.q;
        ObservableInt observableInt4 = this.p;
        ObservableField observableField4 = this.A;
        ObservableInt observableInt5 = this.o;
        SpannableString spannableString = this.f41139g;
        PaymentInfo paymentInfo = this.f41135c;
        String text = null;
        if (i2 == 1006) {
            observableInt5.f(0);
            observableInt4.f(8);
            observableInt3.f(8);
            this.u.f(8);
            this.v.f(8);
            observableField3.f((paymentInfo == null || (paymentView8 = paymentInfo.getPaymentView()) == null || (title4 = paymentView8.getTitle()) == null) ? null : title4.getText());
            observableField4.f((paymentInfo == null || (paymentView7 = paymentInfo.getPaymentView()) == null || (subtitle4 = paymentView7.getSubtitle()) == null) ? null : subtitle4.getText());
            CharSequence charSequence = (CharSequence) observableField4.b;
            if (charSequence != null && charSequence.length() != 0) {
                observableInt2.f(0);
            }
            if (Intrinsics.e(str, "GUEST")) {
                observableInt5.f(4);
                observableInt.f(0);
                observableField2.f((paymentInfo == null || (paymentView6 = paymentInfo.getPaymentView()) == null || (title3 = paymentView6.getTitle()) == null) ? null : title3.getText());
                if (paymentInfo != null && (paymentView5 = paymentInfo.getPaymentView()) != null && (subtitle3 = paymentView5.getSubtitle()) != null) {
                    text = subtitle3.getText();
                }
                observableField.f(text);
                if (spannableString == null) {
                    observableInt2.f(8);
                    return;
                } else {
                    observableInt2.f(0);
                    observableField4.f(spannableString);
                    return;
                }
            }
            return;
        }
        ObservableField observableField5 = this.B;
        if (i2 == 2000) {
            observableInt5.f(0);
            observableInt4.f(8);
            observableInt3.f(8);
            in.swiggy.android.mvvm.services.k kVar = this.f41143k;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            observableField3.f(kVar.getString(in.swiggy.android.dash.l.confrim_cart));
            observableField5.f(new in.swiggy.android.compose.cartcrouton.f(this, 22));
            if (Intrinsics.e(str, "GUEST")) {
                observableInt5.f(4);
                observableInt.f(0);
                observableField2.f((paymentInfo == null || (paymentView4 = paymentInfo.getPaymentView()) == null || (title2 = paymentView4.getTitle()) == null) ? null : title2.getText());
                if (paymentInfo != null && (paymentView3 = paymentInfo.getPaymentView()) != null && (subtitle2 = paymentView3.getSubtitle()) != null) {
                    text = subtitle2.getText();
                }
                observableField.f(text);
                if (spannableString == null) {
                    observableInt2.f(8);
                    return;
                } else {
                    observableInt2.f(0);
                    observableField4.f(spannableString);
                    return;
                }
            }
            return;
        }
        if (i2 == 1007) {
            observableInt4.f(0);
            observableInt3.f(8);
            observableField5.f(new f(1));
            return;
        }
        if (i2 != 1008) {
            if (i2 == 1009) {
                b(this.f41145m);
                return;
            }
            return;
        }
        observableInt5.f(0);
        observableInt4.f(8);
        observableInt3.f(0);
        observableField5.f(new f(2));
        this.r.f((paymentInfo == null || (paymentView2 = paymentInfo.getPaymentView()) == null || (title = paymentView2.getTitle()) == null) ? null : title.getText());
        if (paymentInfo != null && (paymentView = paymentInfo.getPaymentView()) != null && (subtitle = paymentView.getSubtitle()) != null) {
            text = subtitle.getText();
        }
        ObservableField observableField6 = this.s;
        observableField6.f(text);
        CharSequence charSequence2 = (CharSequence) observableField6.b;
        ObservableInt observableInt6 = this.t;
        if (charSequence2 == null || charSequence2.length() == 0) {
            i3 = 8;
            observableInt6.f(8);
        } else {
            observableInt6.f(0);
            i3 = 8;
        }
        if (Intrinsics.e(str, "GUEST")) {
            if (spannableString == null) {
                observableInt2.f(i3);
            } else {
                observableInt2.f(0);
                observableField4.f(spannableString);
            }
        }
    }
}
