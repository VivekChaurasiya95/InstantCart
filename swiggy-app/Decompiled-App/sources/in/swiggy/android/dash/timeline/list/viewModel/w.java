package in.swiggy.android.dash.timeline.list.viewModel;

import android.text.SpannableString;
import android.util.DisplayMetrics;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.feature.timeline.model.CarouselInfo;
import in.swiggy.android.tejas.feature.timeline.model.CartInfo;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.InstructionData;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.timeline.model.PaymentInfo;
import in.swiggy.android.tejas.feature.timeline.model.StoreData;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends b {
    public final String D;
    public final OrderInfo E;
    public in.swiggy.android.dash.timeline.k F;
    public dagger.b G;
    public final ObservableField H;
    public final ObservableInt I;
    public final ObservableArrayList J;
    public final ObservableField K;
    public final ObservableInt L;
    public final ObservableField M;
    public final ObservableField N;
    public final ObservableField O;
    public final ObservableInt P;
    public final double Q;
    public final in.swiggy.android.compose.cartcrouton.f R;
    public final ObservableInt S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(TimelineState timelineState, String str, OrderInfo orderInfo, in.swiggy.android.dash.timeline.g gVar) {
        super(timelineState, gVar);
        timelineState.getClass();
        this.D = str;
        this.E = orderInfo;
        this.H = new ObservableField();
        this.I = new ObservableInt(8);
        this.J = new ObservableArrayList();
        this.K = new ObservableField();
        this.L = new ObservableInt(8);
        this.M = new ObservableField();
        this.N = new ObservableField();
        this.O = new ObservableField();
        this.P = new ObservableInt();
        this.Q = 0.3d;
        this.R = new in.swiggy.android.compose.cartcrouton.f(this, 25);
        this.S = new ObservableInt();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.lang.Throwable] */
    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        MetaInfo meta;
        CartInfo cartInfo;
        List chargeDetails;
        MetaInfo meta2;
        InstructionData instructionData;
        List spans;
        MetaInfo meta3;
        List chargeDetails2;
        MetaInfo meta4;
        MetaInfo meta5;
        MetaInfo meta6;
        StoreData storeData;
        MetaInfo meta7;
        MetaInfo meta8;
        CartInfo cartInfo2;
        MetaInfo meta9;
        PaymentInfo paymentInfo;
        MetaInfo meta10;
        CarouselInfo carouselInfo;
        Image image;
        MetaInfo meta11;
        CarouselInfo carouselInfo2;
        MetaInfo meta12;
        CarouselInfo carouselInfo3;
        MetaInfo meta13;
        CarouselInfo carouselInfo4;
        super.d(aVar);
        TimelineState timelineState = this.x;
        SpannableString spannableString = null;
        HashMap mapE = p0.e(new Pair("id", timelineState != null ? timelineState.getId() : null));
        TimelineState timelineState2 = this.x;
        this.N.f((timelineState2 == null || (meta13 = timelineState2.getMeta()) == null || (carouselInfo4 = meta13.getCarouselInfo()) == null) ? null : carouselInfo4.getButtonText());
        TimelineState timelineState3 = this.x;
        this.M.f((timelineState3 == null || (meta12 = timelineState3.getMeta()) == null || (carouselInfo3 = meta12.getCarouselInfo()) == null) ? null : carouselInfo3.getDescription());
        TimelineState timelineState4 = this.x;
        this.S.f(in.swiggy.android.instamart_widgets.di.b.V((timelineState4 == null || (meta11 = timelineState4.getMeta()) == null || (carouselInfo2 = meta11.getCarouselInfo()) == null) ? null : carouselInfo2.getBgColor(), c().a(in.swiggy.android.commonsui.ui.f.blackGrape60)));
        TimelineState timelineState5 = this.x;
        String id = (timelineState5 == null || (meta10 = timelineState5.getMeta()) == null || (carouselInfo = meta10.getCarouselInfo()) == null || (image = carouselInfo.getImage()) == null) ? null : image.getId();
        String strA = id == null ? "" : id;
        Boolean boolValueOf = id != null ? Boolean.valueOf(StringsKt.K(id, "https://", false)) : null;
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(boolValueOf, bool)) {
            if (!Intrinsics.e(id != null ? Boolean.valueOf(StringsKt.K(id, "http://", false)) : null, bool)) {
                strA = in.swiggy.android.commons.utils.contextservice.c.a(a(), strA, mapE);
            }
        }
        this.O.f(strA);
        TimelineState timelineState6 = this.x;
        String paymentLink = (timelineState6 == null || (meta9 = timelineState6.getMeta()) == null || (paymentInfo = meta9.getPaymentInfo()) == null) ? null : paymentInfo.getPaymentLink();
        ObservableInt observableInt = this.I;
        if (paymentLink != null) {
            observableInt.f(0);
            TimelineState timelineState7 = this.x;
            Boolean isConfirmed = (timelineState7 == null || (meta8 = timelineState7.getMeta()) == null || (cartInfo2 = meta8.getCartInfo()) == null) ? null : cartInfo2.getIsConfirmed();
            TimelineState timelineState8 = this.x;
            PaymentInfo paymentInfo2 = (timelineState8 == null || (meta7 = timelineState8.getMeta()) == null) ? null : meta7.getPaymentInfo();
            TimelineState timelineState9 = this.x;
            g gVar = new g(this.D, "PAY_TO_CONFIRM", isConfirmed, paymentInfo2, (timelineState9 == null || (meta6 = timelineState9.getMeta()) == null || (storeData = meta6.getStoreData()) == null) ? null : storeData.getId(), 400001, this.E, null, "HOST");
            dagger.b bVar = this.G;
            if (bVar == null) {
                Intrinsics.l("confirmCartLayoutViewModelInjector");
                throw null;
            }
            bVar.injectMembers(gVar);
            gVar.a();
            this.H.f(gVar);
        } else {
            observableInt.f(8);
        }
        ObservableArrayList observableArrayList = this.J;
        observableArrayList.clear();
        TimelineState timelineState10 = this.x;
        List chargeDetails3 = (timelineState10 == null || (meta5 = timelineState10.getMeta()) == null) ? null : meta5.getChargeDetails();
        TimelineState timelineState11 = this.x;
        if (chargeDetails3 != null) {
            if (timelineState11 == null || (meta4 = timelineState11.getMeta()) == null) {
                chargeDetails = null;
            } else {
                chargeDetails = meta4.getChargeDetails();
            }
        } else if (timelineState11 == null || (meta = timelineState11.getMeta()) == null || (cartInfo = meta.getCartInfo()) == null) {
            chargeDetails = null;
        } else {
            chargeDetails = cartInfo.getChargeDetails();
        }
        if (chargeDetails != null) {
            int i2 = 0;
            for (Object obj : chargeDetails) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    ?? r20 = spannableString;
                    a0.p();
                    throw r20;
                }
                PaymentDetailUnit paymentDetailUnit = (PaymentDetailUnit) obj;
                TextSpan text = paymentDetailUnit.getText();
                TextSpan amount = paymentDetailUnit.getAmount();
                TextSpan originalAmount = paymentDetailUnit.getOriginalAmount();
                String icon = paymentDetailUnit.getIcon();
                in.swiggy.android.commons.utils.contextservice.c cVarA = a();
                in.swiggy.android.mvvm.services.k kVarC = c();
                in.swiggy.android.commonsui.view.fonts.d dVarB = b();
                boolean z = i2 == 0;
                SpannableString spannableString2 = spannableString;
                TimelineState timelineState12 = this.x;
                observableArrayList.add(new d(text, amount, originalAmount, icon, cVarA, kVarC, dVarB, z, i2 == ((timelineState12 == null || (meta3 = timelineState12.getMeta()) == null || (chargeDetails2 = meta3.getChargeDetails()) == null) ? 0 : chargeDetails2.size()) - 1));
                spannableString = spannableString2;
                i2 = i3;
            }
        }
        SpannableString spannableString3 = spannableString;
        TimelineState timelineState13 = this.x;
        SpannableString spannableStringY = (timelineState13 == null || (meta2 = timelineState13.getMeta()) == null || (instructionData = meta2.getInstructionData()) == null || (spans = instructionData.getSpans()) == null) ? spannableString3 : com.payu.crashlogger.e.y(spans, c().a(in.swiggy.android.commonsui.ui.f.blackGrape90), b());
        ObservableInt observableInt2 = this.L;
        if (spannableStringY == null || spannableStringY.length() == 0) {
            observableInt2.f(8);
        } else {
            this.K.f(spannableStringY);
            observableInt2.f(0);
        }
        float fC = ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c() / ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) a()).u().f12685c).density;
        double d2 = this.Q;
        ObservableInt observableInt3 = this.P;
        if (fC <= 700.0f) {
            observableInt3.f((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c()) * d2));
        } else if (fC <= 700.0f || fC > 780.0f) {
            observableInt3.f((int) ((d2 + 0.12d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
        } else {
            observableInt3.f((int) ((d2 + 0.05d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
        }
    }
}
