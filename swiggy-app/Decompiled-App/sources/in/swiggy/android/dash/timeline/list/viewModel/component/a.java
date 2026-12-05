package in.swiggy.android.dash.timeline.list.viewModel.component;

import android.text.SpannableString;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.CartInfo;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends z {
    public final /* synthetic */ in.swiggy.android.commonapp.navigator.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OrderInfo f40995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f40997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f40998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f40999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dash.timeline.k f41000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f41001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableArrayList f41002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f41003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f41004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f41005m;
    public final ObservableInt n;
    public final ObservableField o;
    public final ObservableInt p;
    public final ObservableField q;
    public final ObservableInt r;
    public Function0 s;
    public Function0 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TimelineState timelineState, OrderInfo orderInfo, String str, boolean z, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dash.timeline.k kVar2, in.swiggy.android.commonsui.view.fonts.d dVar) {
        super("bill_view_items");
        timelineState.getClass();
        this.b = new in.swiggy.android.commonapp.navigator.d(4);
        this.f40995c = orderInfo;
        this.f40996d = str;
        this.f40997e = z;
        this.f40998f = kVar;
        this.f40999g = cVar;
        this.f41000h = kVar2;
        this.f41001i = dVar;
        this.f41002j = new ObservableArrayList();
        this.f41003k = new ObservableInt(8);
        this.f41004l = new ObservableField(8);
        this.f41005m = new ObservableField();
        this.n = new ObservableInt(8);
        this.o = new ObservableField();
        this.p = new ObservableInt(4);
        this.q = new ObservableField();
        this.r = new ObservableInt(4);
        this.s = new in.swiggy.android.dash.timeline.list.viewModel.f(5);
        this.t = new in.swiggy.android.dash.timeline.list.viewModel.f(6);
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return (this.p.b == 0) | (this.r.b == 0) | (this.f41003k.b == 0);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        CartInfo cartInfo;
        String description;
        CartInfo cartInfo2;
        Image billImage;
        Integer itemCount;
        CartInfo cartInfo3;
        Integer itemCount2;
        CartInfo cartInfo4;
        timelineState.getClass();
        ObservableArrayList observableArrayList = this.f41002j;
        observableArrayList.clear();
        ObservableField observableField = this.f41004l;
        observableField.f(8);
        this.t = new in.swiggy.android.composer.feature.referral.ui.n(25, this, timelineState);
        MetaInfo meta = timelineState.getMeta();
        List chargeDetails = (meta == null || (cartInfo4 = meta.getCartInfo()) == null) ? null : cartInfo4.getChargeDetails();
        HashMap mapE = p0.e(new Pair("id", timelineState.getId()));
        if (chargeDetails != null) {
            int i2 = 0;
            for (Object obj : chargeDetails) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                PaymentDetailUnit paymentDetailUnit = (PaymentDetailUnit) obj;
                observableArrayList.add(Intrinsics.e(paymentDetailUnit.getType(), PaymentDetailUnit.BILL_TYPE) ? new in.swiggy.android.dash.timeline.list.viewModel.d(paymentDetailUnit.getText(), paymentDetailUnit.getAmount(), paymentDetailUnit.getOriginalAmount(), paymentDetailUnit.getIcon(), this.f40999g, this.f40998f, this.f41001i, i2 == 0, i2 == chargeDetails.size() - 1) : Intrinsics.e(paymentDetailUnit.getType(), PaymentDetailUnit.LINE_TYPE) ? new in.swiggy.android.dash.timeline.list.viewModel.s() : null);
                i2 = i3;
            }
        }
        OrderInfo orderInfo = this.f40995c;
        int iIntValue = (orderInfo == null || (itemCount2 = orderInfo.getItemCount()) == null) ? 0 : itemCount2.intValue();
        boolean z = this.f40997e;
        in.swiggy.android.mvvm.services.k kVar = this.f40998f;
        if (z && iIntValue > 0) {
            this.f41003k.f(0);
            MetaInfo meta2 = timelineState.getMeta();
            TextSpan titleSpan = (meta2 == null || (cartInfo3 = meta2.getCartInfo()) == null) ? null : cartInfo3.getTitleSpan();
            SpannableString spannableStringX = titleSpan != null ? com.payu.crashlogger.e.x(titleSpan, -16777216, this.f41001i) : null;
            if (spannableStringX == null || StringsKt.T(spannableStringX)) {
                spannableStringX = new SpannableString(kVar.j(in.swiggy.android.dash.k.bill_item_count, (orderInfo == null || (itemCount = orderInfo.getItemCount()) == null) ? 0 : itemCount.intValue()));
            }
            this.f41005m.f(spannableStringX);
            observableField.f(0);
        }
        boolean zE = Intrinsics.e(this.f40996d, "HOST");
        ObservableInt observableInt = this.r;
        ObservableInt observableInt2 = this.p;
        if (zE) {
            if (!observableArrayList.isEmpty()) {
                observableInt2.f(0);
            }
            observableInt.f(4);
            MetaInfo meta3 = timelineState.getMeta();
            if (meta3 != null && (cartInfo2 = meta3.getCartInfo()) != null && (billImage = cartInfo2.getBillImage()) != null) {
                this.n.f(0);
                String id = billImage.getId();
                String strF = id == null ? "" : id;
                Boolean boolValueOf = id != null ? Boolean.valueOf(StringsKt.K(id, "https://", false)) : null;
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.e(boolValueOf, bool)) {
                    if (!Intrinsics.e(id != null ? Boolean.valueOf(StringsKt.K(id, "http://", false)) : null, bool)) {
                        strF = in.swiggy.android.commons.utils.contextservice.c.f(this.f40999g, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_156dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_128dp), strF, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    }
                }
                this.o.f(strF);
            }
        } else {
            observableInt2.f(4);
            MetaInfo meta4 = timelineState.getMeta();
            if (meta4 != null && (cartInfo = meta4.getCartInfo()) != null && (description = cartInfo.getDescription()) != null) {
                observableInt.f(0);
                this.q.f(description);
            }
        }
        this.s = new in.swiggy.android.compose.cartcrouton.f(this, 27);
    }
}
