package in.swiggy.android.dash.timeline.list.viewModel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dash.timeline.list.model.ItemDetailRowModel;
import in.swiggy.android.tejas.feature.timeline.model.CartInfo;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.InstructionData;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.timeline.model.PaymentInfo;
import in.swiggy.android.tejas.feature.timeline.model.StoreData;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends b {
    public final TimelineState D;
    public final String E;
    public final int F;
    public final OrderInfo G;
    public final String H;
    public final Function1 I;
    public in.swiggy.android.dash.timeline.k J;
    public dagger.b K;
    public final ObservableArrayList L;
    public final ObservableArrayList M;
    public final ObservableInt N;
    public final ObservableInt O;
    public final ObservableField P;
    public final ObservableInt Q;
    public final ObservableField R;
    public final ObservableInt S;
    public final ObservableField T;
    public final ObservableField U;
    public final i V;
    public final i W;
    public final ObservableField X;
    public final ObservableInt Y;
    public final ObservableField Z;
    public final ObservableInt c0;
    public final ObservableInt p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v11, types: [in.swiggy.android.dash.timeline.list.viewModel.i] */
    /* JADX WARN: Type inference failed for: r1v12, types: [in.swiggy.android.dash.timeline.list.viewModel.i] */
    public j(TimelineState timelineState, String str, int i2, OrderInfo orderInfo, String str2, Function1 function1, Function1 function2) {
        super(timelineState, function1);
        timelineState.getClass();
        this.D = timelineState;
        this.E = str;
        this.F = i2;
        this.G = orderInfo;
        this.H = str2;
        this.I = function2;
        this.L = new ObservableArrayList();
        this.M = new ObservableArrayList();
        this.N = new ObservableInt(8);
        this.O = new ObservableInt(8);
        this.P = new ObservableField();
        this.Q = new ObservableInt(8);
        this.R = new ObservableField();
        this.S = new ObservableInt(8);
        this.T = new ObservableField();
        this.U = new ObservableField();
        final int i3 = 0;
        this.V = new Function0(this) { // from class: in.swiggy.android.dash.timeline.list.viewModel.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MetaInfo meta;
                MetaInfo meta2;
                ItemInfo itemInfo;
                List<DashItem> itemList;
                int i4 = i3;
                ItemInfo itemInfo2 = null;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        TimelineState timelineState2 = jVar.x;
                        ArrayList arrayList = new ArrayList();
                        if (timelineState2 != null && (meta2 = timelineState2.getMeta()) != null && (itemInfo = meta2.getItemInfo()) != null && (itemList = itemInfo.getItemList()) != null) {
                            for (DashItem dashItem : itemList) {
                                if (com.facebook.appevents.j.C(dashItem.getIsRejected())) {
                                    String name = dashItem.getName();
                                    if (name == null) {
                                        name = "";
                                    }
                                    arrayList.add(new ItemDetailRowModel(name, dashItem.getPrice(), "CONFIRMED", dashItem.getItemViewDetails()));
                                }
                            }
                        }
                        in.swiggy.android.dash.timeline.k kVar = jVar.J;
                        if (kVar == null) {
                            return null;
                        }
                        TimelineState timelineState3 = jVar.x;
                        if (timelineState3 != null && (meta = timelineState3.getMeta()) != null) {
                            itemInfo2 = meta.getItemInfo();
                        }
                        kVar.d(arrayList, itemInfo2);
                        return Unit.f87273a;
                    default:
                        String str3 = (String) jVar.R.b;
                        if (str3 == null) {
                            return null;
                        }
                        jVar.I.invoke(str3);
                        return Unit.f87273a;
                }
            }
        };
        final int i4 = 1;
        this.W = new Function0(this) { // from class: in.swiggy.android.dash.timeline.list.viewModel.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MetaInfo meta;
                MetaInfo meta2;
                ItemInfo itemInfo;
                List<DashItem> itemList;
                int i5 = i4;
                ItemInfo itemInfo2 = null;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        TimelineState timelineState2 = jVar.x;
                        ArrayList arrayList = new ArrayList();
                        if (timelineState2 != null && (meta2 = timelineState2.getMeta()) != null && (itemInfo = meta2.getItemInfo()) != null && (itemList = itemInfo.getItemList()) != null) {
                            for (DashItem dashItem : itemList) {
                                if (com.facebook.appevents.j.C(dashItem.getIsRejected())) {
                                    String name = dashItem.getName();
                                    if (name == null) {
                                        name = "";
                                    }
                                    arrayList.add(new ItemDetailRowModel(name, dashItem.getPrice(), "CONFIRMED", dashItem.getItemViewDetails()));
                                }
                            }
                        }
                        in.swiggy.android.dash.timeline.k kVar = jVar.J;
                        if (kVar == null) {
                            return null;
                        }
                        TimelineState timelineState3 = jVar.x;
                        if (timelineState3 != null && (meta = timelineState3.getMeta()) != null) {
                            itemInfo2 = meta.getItemInfo();
                        }
                        kVar.d(arrayList, itemInfo2);
                        return Unit.f87273a;
                    default:
                        String str3 = (String) jVar.R.b;
                        if (str3 == null) {
                            return null;
                        }
                        jVar.I.invoke(str3);
                        return Unit.f87273a;
                }
            }
        };
        this.X = new ObservableField();
        this.Y = new ObservableInt(0);
        this.Z = new ObservableField();
        this.c0 = new ObservableInt();
        this.p0 = new ObservableInt(0);
    }

    public static int f(TimelineState timelineState) {
        MetaInfo meta;
        CartInfo cartInfo;
        List images;
        return (timelineState == null || (meta = timelineState.getMeta()) == null || (cartInfo = meta.getCartInfo()) == null || (images = cartInfo.getImages()) == null || !(images.isEmpty() ^ true)) ? 8 : 0;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        Boolean bool;
        String str;
        PaymentInfo paymentInfo;
        String id;
        MetaInfo meta;
        CartInfo cartInfo;
        String description;
        CartInfo cartInfo2;
        Image billImage;
        Integer itemCount;
        MetaInfo meta2;
        ItemInfo itemInfo;
        List itemList;
        Integer itemCount2;
        MetaInfo meta3;
        CartInfo cartInfo3;
        List chargeDetails;
        MetaInfo meta4;
        CartInfo cartInfo4;
        List chargeDetails2;
        MetaInfo meta5;
        CartInfo cartInfo5;
        List images;
        MetaInfo meta6;
        CartInfo cartInfo6;
        List images2;
        MetaInfo meta7;
        InstructionData instructionData;
        List spans;
        MetaInfo meta8;
        super.d(aVar);
        Boolean bool2 = Boolean.FALSE;
        TimelineState timelineState = this.x;
        if (timelineState == null || (meta8 = timelineState.getMeta()) == null) {
            bool = bool2;
            str = null;
            paymentInfo = null;
            id = null;
        } else {
            CartInfo cartInfo7 = meta8.getCartInfo();
            String type = cartInfo7 != null ? cartInfo7.getType() : null;
            CartInfo cartInfo8 = meta8.getCartInfo();
            Boolean isConfirmed = cartInfo8 != null ? cartInfo8.getIsConfirmed() : null;
            PaymentInfo paymentInfo2 = meta8.getPaymentInfo();
            StoreData storeData = meta8.getStoreData();
            str = type;
            id = storeData != null ? storeData.getId() : null;
            bool = isConfirmed;
            paymentInfo = paymentInfo2;
        }
        TimelineState timelineState2 = this.x;
        g gVar = new g(this.E, str, bool, paymentInfo, id, this.F, this.G, (timelineState2 == null || (meta7 = timelineState2.getMeta()) == null || (instructionData = meta7.getInstructionData()) == null || (spans = instructionData.getSpans()) == null) ? null : com.payu.crashlogger.e.y(spans, c().a(in.swiggy.android.commonsui.ui.f.blackGrape90), b()), this.H);
        dagger.b bVar = this.K;
        if (bVar == null) {
            Intrinsics.l("confirmCartLayoutViewModelInjector");
            throw null;
        }
        bVar.injectMembers(gVar);
        gVar.a();
        this.X.f(gVar);
        ObservableArrayList observableArrayList = this.L;
        observableArrayList.clear();
        TimelineState timelineState3 = this.x;
        int size = 0;
        if (timelineState3 != null && (meta5 = timelineState3.getMeta()) != null && (cartInfo5 = meta5.getCartInfo()) != null && (images = cartInfo5.getImages()) != null) {
            int i2 = 0;
            for (Object obj : images) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                Image image = (Image) obj;
                String id2 = image != null ? image.getId() : null;
                boolean z = i2 == 0;
                TimelineState timelineState4 = this.x;
                observableArrayList.add(new x(id2, c(), a(), z, i2 == ((timelineState4 == null || (meta6 = timelineState4.getMeta()) == null || (cartInfo6 = meta6.getCartInfo()) == null || (images2 = cartInfo6.getImages()) == null) ? 0 : images2.size()) - 1, -1, false, new in.swiggy.android.commonsui.ui.arch.c(this, 25)));
                i2 = i3;
            }
        }
        ObservableArrayList observableArrayList2 = this.M;
        observableArrayList2.clear();
        TimelineState timelineState5 = this.x;
        if (timelineState5 != null && (meta3 = timelineState5.getMeta()) != null && (cartInfo3 = meta3.getCartInfo()) != null && (chargeDetails = cartInfo3.getChargeDetails()) != null) {
            int i4 = 0;
            for (Object obj2 : chargeDetails) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                PaymentDetailUnit paymentDetailUnit = (PaymentDetailUnit) obj2;
                TextSpan text = paymentDetailUnit.getText();
                TextSpan amount = paymentDetailUnit.getAmount();
                TextSpan originalAmount = paymentDetailUnit.getOriginalAmount();
                String icon = paymentDetailUnit.getIcon();
                boolean z2 = i4 == 0;
                TimelineState timelineState6 = this.x;
                observableArrayList2.add(new d(text, amount, originalAmount, icon, a(), c(), b(), z2, i4 == ((timelineState6 == null || (meta4 = timelineState6.getMeta()) == null || (cartInfo4 = meta4.getCartInfo()) == null || (chargeDetails2 = cartInfo4.getChargeDetails()) == null) ? 0 : chargeDetails2.size()) - 1));
                i4 = i5;
            }
        }
        OrderInfo orderInfo = this.G;
        ObservableInt observableInt = this.N;
        ObservableInt observableInt2 = this.Q;
        ObservableInt observableInt3 = this.O;
        ObservableInt observableInt4 = this.p0;
        String str2 = this.H;
        ObservableInt observableInt5 = this.S;
        ObservableInt observableInt6 = this.c0;
        ObservableInt observableInt7 = this.Y;
        int i6 = this.F;
        if (i6 == 400001) {
            if (Intrinsics.e(str2, "HOST")) {
                observableInt4.f(0);
                observableInt7.f(0);
                observableInt6.f(4);
                observableInt3.f(8);
                observableInt2.f(8);
                observableInt5.f(0);
                int iIntValue = (orderInfo == null || (itemCount2 = orderInfo.getItemCount()) == null) ? 0 : itemCount2.intValue();
                TimelineState timelineState7 = this.x;
                if (timelineState7 != null && (meta2 = timelineState7.getMeta()) != null && (itemInfo = meta2.getItemInfo()) != null && (itemList = itemInfo.getItemList()) != null) {
                    size = itemList.size();
                }
                this.T.f(iIntValue + RemoteSettings.FORWARD_SLASH_STRING + size);
                this.U.f(c().getString(in.swiggy.android.dash.l.no_confirmation_needed));
            } else {
                observableInt4.f(8);
                observableInt5.f(8);
            }
            observableInt.f(f(this.x));
            return;
        }
        if (i6 == 400003) {
            if (Intrinsics.e(str2, "HOST")) {
                observableInt4.f(0);
                observableInt7.f(0);
                observableInt6.f(4);
                observableInt3.f(8);
                observableInt2.f(8);
            } else {
                observableInt4.f(8);
            }
            observableInt5.f(8);
            observableInt.f(f(this.x));
            return;
        }
        if (i6 == 400002) {
            observableInt4.f(0);
            observableInt5.f(8);
            observableInt.f(8);
            if (!Intrinsics.e(str2, "HOST")) {
                observableInt3.f(8);
                observableInt7.f(4);
                observableInt6.f(0);
                TimelineState timelineState8 = this.x;
                if (timelineState8 == null || (meta = timelineState8.getMeta()) == null || (cartInfo = meta.getCartInfo()) == null || (description = cartInfo.getDescription()) == null) {
                    return;
                }
                this.Z.f(description);
                return;
            }
            observableInt3.f(0);
            observableInt7.f(0);
            observableInt6.f(4);
            int iIntValue2 = (orderInfo == null || (itemCount = orderInfo.getItemCount()) == null) ? 0 : itemCount.intValue();
            HashMap mapE = p0.e(new Pair("id", this.E));
            this.P.f(c().d(iIntValue2 > 1 ? in.swiggy.android.dash.l.item_count_plural : in.swiggy.android.dash.l.item_count_singular, Integer.valueOf(iIntValue2)));
            MetaInfo meta9 = this.D.getMeta();
            if (meta9 == null || (cartInfo2 = meta9.getCartInfo()) == null || (billImage = cartInfo2.getBillImage()) == null) {
                return;
            }
            observableInt2.f(0);
            String id3 = billImage.getId();
            String strF = id3 == null ? "" : id3;
            Boolean boolValueOf = id3 != null ? Boolean.valueOf(StringsKt.K(id3, "https://", false)) : null;
            Boolean bool3 = Boolean.TRUE;
            if (!Intrinsics.e(boolValueOf, bool3)) {
                if (!Intrinsics.e(id3 != null ? Boolean.valueOf(StringsKt.K(id3, "http://", false)) : null, bool3)) {
                    strF = in.swiggy.android.commons.utils.contextservice.c.f(a(), c().n(in.swiggy.android.commonsui.ui.g.dimen_156dp), c().n(in.swiggy.android.commonsui.ui.g.dimen_128dp), strF, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                }
            }
            this.R.f(strF);
        }
    }
}
