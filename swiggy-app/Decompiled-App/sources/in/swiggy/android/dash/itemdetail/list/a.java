package in.swiggy.android.dash.itemdetail.list;

import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.payu.crashlogger.e;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.dash.c;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableInt f40824a;
    public final ObservableInt b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f40825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f40826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f40827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f40828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f40829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f40830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SpannableString f40831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SpannableString f40832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f40833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f40834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f40835m;
    public final ObservableFloat n;

    /* JADX WARN: Code duplicated, block: B:46:0x016a  */
    public a(String str, String str2, k kVar, PaymentDetailUnit paymentDetailUnit, d dVar) {
        ObservableInt observableInt;
        ObservableInt observableInt2;
        str.getClass();
        kVar.getClass();
        dVar.getClass();
        ObservableInt observableInt3 = new ObservableInt();
        this.f40824a = observableInt3;
        ObservableInt observableInt4 = new ObservableInt();
        this.b = observableInt4;
        ObservableField observableField = new ObservableField();
        this.f40825c = observableField;
        ObservableField observableField2 = new ObservableField();
        ObservableInt observableInt5 = new ObservableInt(8);
        this.f40826d = observableInt5;
        ObservableInt observableInt6 = new ObservableInt(8);
        this.f40827e = observableInt6;
        ObservableInt observableInt7 = new ObservableInt(kVar.a(f.guavaGreen100));
        this.f40828f = observableInt7;
        ObservableInt observableInt8 = new ObservableInt(7);
        this.f40829g = observableInt8;
        ObservableInt observableInt9 = new ObservableInt();
        this.f40830h = observableInt9;
        ObservableFloat observableFloat = new ObservableFloat();
        this.n = observableFloat;
        SpannableString spannableString = new SpannableString("");
        if (paymentDetailUnit != null) {
            if (paymentDetailUnit.getOriginalAmount() == null) {
                TextSpan amount = paymentDetailUnit.getAmount();
                observableInt = observableInt6;
                if (amount != null) {
                    this.f40833k = amount.getStriked();
                    this.f40831i = e.x(amount, -16777216, dVar);
                    observableFloat.f(kVar.s(g.dimen_0dp));
                }
            } else {
                observableInt = observableInt6;
                TextSpan originalAmount = paymentDetailUnit.getOriginalAmount();
                if (originalAmount != null) {
                    this.f40833k = originalAmount.getStriked();
                    this.f40831i = e.x(originalAmount, -16777216, dVar);
                    observableFloat.f(kVar.s(g.dimen_4dp));
                }
                TextSpan amount2 = paymentDetailUnit.getAmount();
                if (amount2 != null) {
                    this.f40834l = amount2.getStriked();
                    this.f40832j = e.x(amount2, -16777216, dVar);
                }
            }
            TextSpan text = paymentDetailUnit.getText();
            if (text != null) {
                spannableString = e.x(text, -16777216, dVar);
                this.f40835m = text.getStriked();
            } else {
                spannableString = spannableString;
            }
        } else {
            observableInt = observableInt6;
        }
        spannableString = paymentDetailUnit == null ? new SpannableString(str) : spannableString;
        String str3 = this.f40831i;
        SpannableString spannableString2 = new SpannableString(str3 == null ? "--" : str3);
        if (this.f40831i == null) {
            this.f40831i = spannableString2;
            observableFloat.f(kVar.s(g.dimen_0dp));
        }
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1644602037:
                    observableInt2 = observableInt5;
                    if (str2.equals("NEED_CLARITY")) {
                        observableField.f(spannableString);
                        observableField2.f(spannableString2);
                        observableInt3.f(in.swiggy.android.payment.g.TextMedium14spBlackGrape80);
                        observableInt4.f(in.swiggy.android.payment.g.TextRegular14spBlackGrape80);
                        observableInt8.f(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        observableInt9.f(kVar.n(in.swiggy.android.dash.f.font_size_18sp));
                        observableInt7.f(kVar.a(f.orange100));
                        observableInt2.f(0);
                    }
                    break;
                case -72603754:
                    observableInt2 = observableInt5;
                    if (str2.equals("INITIAL_STATE")) {
                        observableField.f(spannableString);
                        observableField2.f(spannableString2);
                        observableInt3.f(in.swiggy.android.payment.g.TextMedium14spBlackGrape80);
                        observableInt4.f(in.swiggy.android.payment.g.TextRegular14spBlackGrape80);
                        observableInt2.f(4);
                        observableInt.f(0);
                    }
                    break;
                case 140722205:
                    if (!str2.equals("NOT_AVAILABLE")) {
                        observableInt2 = observableInt5;
                    }
                    spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 17);
                    if (!Intrinsics.e(spannableString2.toString(), "--")) {
                        spannableString2.setSpan(new StrikethroughSpan(), 0, spannableString2.length(), 17);
                    }
                    observableField.f(spannableString);
                    observableField2.f(spannableString2);
                    this.f40831i = spannableString2;
                    observableInt3.f(o.TextRegular14spBlackGrape50);
                    observableInt4.f(o.TextRegular14spBlackGrape50);
                    observableInt8.f(32);
                    observableInt9.f(kVar.n(in.swiggy.android.dash.f.font_size_11sp));
                    observableInt7.f(kVar.a(f.melonRed100));
                    observableInt5.f(0);
                    break;
                case 174130302:
                    if (!str2.equals("REJECTED")) {
                        observableInt2 = observableInt5;
                    }
                    spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 17);
                    if (!Intrinsics.e(spannableString2.toString(), "--")) {
                        spannableString2.setSpan(new StrikethroughSpan(), 0, spannableString2.length(), 17);
                    }
                    observableField.f(spannableString);
                    observableField2.f(spannableString2);
                    this.f40831i = spannableString2;
                    observableInt3.f(o.TextRegular14spBlackGrape50);
                    observableInt4.f(o.TextRegular14spBlackGrape50);
                    observableInt8.f(32);
                    observableInt9.f(kVar.n(in.swiggy.android.dash.f.font_size_11sp));
                    observableInt7.f(kVar.a(f.melonRed100));
                    observableInt5.f(0);
                    break;
                case 1982485311:
                    if (!str2.equals("CONFIRMED")) {
                        observableInt2 = observableInt5;
                    } else {
                        observableField.f(spannableString);
                        observableField2.f(spannableString2);
                        observableInt3.f(in.swiggy.android.payment.g.TextMedium14spBlackGrape80);
                        observableInt4.f(in.swiggy.android.payment.g.TextRegular14spBlackGrape80);
                        observableInt8.f(7);
                        observableInt9.f(kVar.n(in.swiggy.android.dash.f.font_size_13sp));
                        observableInt7.f(kVar.a(f.guavaGreen100));
                        observableInt5.f(0);
                    }
                    break;
                default:
                    observableInt2 = observableInt5;
                    break;
            }
            return;
        }
        observableInt2 = observableInt5;
        observableField.f(spannableString);
        observableField2.f(spannableString2);
        observableInt3.f(o.TextRegular14spBlackGrape50);
        observableInt4.f(o.TextRegular14spBlackGrape50);
        observableInt2.f(8);
    }
}
