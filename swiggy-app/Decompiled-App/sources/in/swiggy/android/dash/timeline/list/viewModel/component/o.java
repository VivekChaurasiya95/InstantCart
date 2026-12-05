package in.swiggy.android.dash.timeline.list.viewModel.component;

import android.text.SpannableString;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.CartInfo;
import in.swiggy.android.tejas.feature.timeline.model.InstructionData;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentViewData;
import in.swiggy.android.tejas.feature.timeline.model.StoreData;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends z {
    public String A;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OrderInfo f41079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f41081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.statusupdate.a f41082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f41084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f41085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41086j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f41087k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f41088l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f41089m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableInt r;
    public final ObservableInt s;
    public final ObservableField t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableInt x;
    public final SpannableString y;
    public PaymentInfo z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(TimelineState timelineState, String str, OrderInfo orderInfo, int i2, String str2, in.swiggy.android.dash.timeline.k kVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.tejas.feature.statusupdate.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commonsui.view.fonts.d dVar) {
        InstructionData instructionData;
        List spans;
        CartInfo cartInfo;
        super("payment_view");
        timelineState.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.b = str;
        this.f41079c = orderInfo;
        this.f41080d = i2;
        this.f41081e = str2;
        this.f41082f = aVar2;
        this.f41083g = aVar3;
        this.f41084h = kVar2;
        this.f41085i = 1001;
        this.f41086j = 1000;
        this.f41087k = new ObservableField(new in.swiggy.android.dash.timeline.list.viewModel.f(14));
        MetaInfo meta = timelineState.getMeta();
        SpannableString spannableStringY = null;
        this.f41088l = (meta == null || (cartInfo = meta.getCartInfo()) == null) ? null : cartInfo.getType();
        this.f41089m = new ObservableInt(0);
        this.n = new ObservableInt(8);
        this.o = new ObservableInt(8);
        this.p = new ObservableField();
        this.q = new ObservableField();
        this.r = new ObservableInt();
        this.s = new ObservableInt(8);
        this.t = new ObservableField();
        this.u = new ObservableField();
        this.v = new ObservableField();
        this.w = new ObservableField();
        this.x = new ObservableInt(8);
        MetaInfo meta2 = timelineState.getMeta();
        if (meta2 != null && (instructionData = meta2.getInstructionData()) != null && (spans = instructionData.getSpans()) != null) {
            spannableStringY = com.payu.crashlogger.e.y(spans, kVar2.a(in.swiggy.android.commonsui.ui.f.blackGrape90), dVar);
        }
        this.y = spannableStringY;
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return true;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        CartInfo cartInfo;
        StoreData storeData;
        timelineState.getClass();
        MetaInfo meta = timelineState.getMeta();
        Boolean isConfirmed = null;
        this.z = meta != null ? meta.getPaymentInfo() : null;
        MetaInfo meta2 = timelineState.getMeta();
        this.A = (meta2 == null || (storeData = meta2.getStoreData()) == null) ? null : storeData.getId();
        MetaInfo meta3 = timelineState.getMeta();
        if (meta3 != null && (cartInfo = meta3.getCartInfo()) != null) {
            isConfirmed = cartInfo.getIsConfirmed();
        }
        int i2 = this.f41080d;
        if (i2 != 400001 && i2 != 400003) {
            if (i2 == 400002) {
                this.f41088l = "PAY_TO_CONFIRM";
                if (Intrinsics.e(isConfirmed, Boolean.TRUE)) {
                    f(1008);
                    return;
                } else {
                    f(1006);
                    return;
                }
            }
            return;
        }
        if (Intrinsics.e(this.f41088l, "PAY_TO_CONFIRM")) {
            if (Intrinsics.e(isConfirmed, Boolean.TRUE)) {
                f(1008);
                return;
            } else {
                f(1006);
                return;
            }
        }
        if (Intrinsics.e(isConfirmed, Boolean.TRUE)) {
            f(1008);
        } else {
            f(2000);
        }
    }

    public final void f(int i2) {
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
        ObservableField observableField = this.u;
        ObservableField observableField2 = this.t;
        ObservableInt observableInt = this.s;
        ObservableField observableField3 = this.v;
        String str = this.f41081e;
        ObservableInt observableInt2 = this.x;
        ObservableInt observableInt3 = this.o;
        ObservableInt observableInt4 = this.n;
        ObservableField observableField4 = this.w;
        ObservableInt observableInt5 = this.f41089m;
        SpannableString spannableString = this.y;
        String text = null;
        if (i2 == 1006) {
            observableInt5.f(0);
            observableInt4.f(8);
            observableInt3.f(8);
            PaymentInfo paymentInfo = this.z;
            observableField3.f((paymentInfo == null || (paymentView8 = paymentInfo.getPaymentView()) == null || (title4 = paymentView8.getTitle()) == null) ? null : title4.getText());
            PaymentInfo paymentInfo2 = this.z;
            observableField4.f((paymentInfo2 == null || (paymentView7 = paymentInfo2.getPaymentView()) == null || (subtitle4 = paymentView7.getSubtitle()) == null) ? null : subtitle4.getText());
            CharSequence charSequence = (CharSequence) observableField4.b;
            if (charSequence != null && charSequence.length() != 0) {
                observableInt2.f(0);
            }
            if (Intrinsics.e(str, "GUEST")) {
                observableInt5.f(4);
                observableInt.f(0);
                PaymentInfo paymentInfo3 = this.z;
                observableField2.f((paymentInfo3 == null || (paymentView6 = paymentInfo3.getPaymentView()) == null || (title3 = paymentView6.getTitle()) == null) ? null : title3.getText());
                PaymentInfo paymentInfo4 = this.z;
                if (paymentInfo4 != null && (paymentView5 = paymentInfo4.getPaymentView()) != null && (subtitle3 = paymentView5.getSubtitle()) != null) {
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
        ObservableField observableField5 = this.f41087k;
        if (i2 == 2000) {
            observableInt5.f(0);
            observableInt4.f(8);
            observableInt3.f(8);
            observableField3.f(this.f41084h.getString(in.swiggy.android.dash.l.confrim_cart));
            observableField5.f(new in.swiggy.android.compose.cartcrouton.f(this, 28));
            if (Intrinsics.e(str, "GUEST")) {
                observableInt5.f(4);
                observableInt.f(0);
                PaymentInfo paymentInfo5 = this.z;
                observableField2.f((paymentInfo5 == null || (paymentView4 = paymentInfo5.getPaymentView()) == null || (title2 = paymentView4.getTitle()) == null) ? null : title2.getText());
                PaymentInfo paymentInfo6 = this.z;
                if (paymentInfo6 != null && (paymentView3 = paymentInfo6.getPaymentView()) != null && (subtitle2 = paymentView3.getSubtitle()) != null) {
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
            observableField5.f(new in.swiggy.android.dash.timeline.list.viewModel.f(12));
            return;
        }
        if (i2 != 1008) {
            if (i2 == 1009) {
                f(this.f41086j);
                return;
            }
            return;
        }
        observableInt5.f(0);
        observableInt4.f(8);
        observableInt3.f(0);
        observableField5.f(new in.swiggy.android.dash.timeline.list.viewModel.f(13));
        PaymentInfo paymentInfo7 = this.z;
        this.p.f((paymentInfo7 == null || (paymentView2 = paymentInfo7.getPaymentView()) == null || (title = paymentView2.getTitle()) == null) ? null : title.getText());
        PaymentInfo paymentInfo8 = this.z;
        if (paymentInfo8 != null && (paymentView = paymentInfo8.getPaymentView()) != null && (subtitle = paymentView.getSubtitle()) != null) {
            text = subtitle.getText();
        }
        ObservableField observableField6 = this.q;
        observableField6.f(text);
        CharSequence charSequence2 = (CharSequence) observableField6.b;
        ObservableInt observableInt6 = this.r;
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
