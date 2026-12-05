package in.swiggy.android.dash.orderdetails.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.feature.order.model.network.DashAttachment;
import in.swiggy.android.tejas.feature.order.model.network.MetaDeliveryDetail;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderItemDetails;
import in.swiggy.android.tejas.feature.orderdetails.DashPricingDetails;
import in.swiggy.android.tejas.feature.orderdetails.PudoItemDetails;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.OrderHistoryDetailItem;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public DashOrderDetails f40919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dash.orderdetails.a f40920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f40921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f40922j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.disposables.a f40923k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f40924l;
    public in.swiggy.android.tejas.feature.orderdetails.a n;
    public final in.swiggy.android.commons.utils.contextservice.c o;
    public int p;
    public final c0 q;
    public final in.swiggy.android.tejas.feature.order.refund.c s;
    public final in.swiggy.android.analytics.interfaces.a t;
    public final z u;
    public final SharedPreferences v;
    public final boolean w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f40914a = new ObservableField();
    public final ObservableField b = new ObservableField();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f40915c = new ObservableField();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f40916d = new ObservableBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableArrayList f40917e = new ObservableArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f40918f = new ObservableBoolean();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f40925m = new ObservableBoolean();
    public final a0 r = new a0(ThemeType.DEFAULT, new OrderDetailsViewModel$1(0, this, t.class, "handleViewRefundStatusClickAction", "handleViewRefundStatusClickAction()V", 0));

    public t(in.swiggy.android.dash.orderdetails.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, io.reactivex.disposables.a aVar2, in.swiggy.android.commons.utils.contextservice.c cVar, String str, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.tejas.feature.order.refund.c cVar2, SharedPreferences sharedPreferences, boolean z) {
        this.f40920h = aVar;
        this.f40921i = kVar;
        this.f40922j = dVar;
        this.f40923k = aVar2;
        this.f40924l = str;
        this.o = cVar;
        this.s = cVar2;
        this.t = aVar3;
        this.q = new c0(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_16dp), in.swiggy.android.commonsui.ui.f.blackGrape0);
        this.u = new z(kVar.getString(in.swiggy.android.dash.l.refund_error_message), new OrderDetailsViewModel$2(0, this, t.class, "handleRetryFetchRefundDetailsClickAction", "handleRetryFetchRefundDetailsClickAction()V", 0));
        this.v = sharedPreferences;
        this.w = z;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:129:0x021d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0223  */
    /* JADX WARN: Code duplicated, block: B:134:0x022d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0234  */
    /* JADX WARN: Code duplicated, block: B:137:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0240  */
    /* JADX WARN: Code duplicated, block: B:140:0x0247  */
    /* JADX WARN: Code duplicated, block: B:141:0x025a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0273  */
    /* JADX WARN: Code duplicated, block: B:144:0x0291  */
    /* JADX WARN: Code duplicated, block: B:149:0x02b1 A[Catch: NumberFormatException -> 0x02c0, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x02c0, blocks: (B:147:0x02a9, B:149:0x02b1), top: B:231:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:157:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:178:0x0387 A[LOOP:0: B:176:0x0381->B:178:0x0387, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:185:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:200:0x0471  */
    /* JADX WARN: Code duplicated, block: B:202:0x047d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0489  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:210:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:212:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:214:0x0504  */
    /* JADX WARN: Code duplicated, block: B:220:0x053f A[LOOP:1: B:218:0x0539->B:220:0x053f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x0572  */
    /* JADX WARN: Code duplicated, block: B:231:0x02a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x0158  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b4  */
    public final void a(DashOrderDetails dashOrderDetails) {
        String str;
        int i2;
        Integer historyStatus;
        int i3;
        int i4;
        OrderHistoryDetailItem orderHistoryDetail;
        Boolean boolValueOf;
        MetaDeliveryDetail metaDeliveryDetail;
        int status;
        String strD;
        String deliveryPersonName;
        String refundInitiated;
        String strD2;
        double dQ;
        double dQ2;
        SharedPreferences sharedPreferences;
        int type;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        Iterator it;
        boolean z;
        ArrayList arrayList;
        Iterator it2;
        String line1Text;
        boolean z2;
        String line1Text2;
        Integer historyStatus2;
        int noOfItems = dashOrderDetails.getNoOfItems();
        String strD3 = "";
        if (dashOrderDetails.getStatus() == 15) {
            str = "CANCELLED | ";
        } else {
            str = dashOrderDetails.getStatus() == 14 ? "DELIVERED | " : "";
        }
        in.swiggy.android.mvvm.services.k kVar = this.f40921i;
        this.b.f(com.airbnb.lottie.compose.a.n(str, " ", noOfItems > 1 ? kVar.d(in.swiggy.android.dash.l.item_count_plural, Integer.valueOf(noOfItems)) : kVar.d(in.swiggy.android.dash.l.item_count_singular, Integer.valueOf(noOfItems)), " , ", ((dashOrderDetails.getType() == 1 || dashOrderDetails.getType() == 3) && dashOrderDetails.getPudoAmount() != null) ? defpackage.w.k("₹", dashOrderDetails.getPudoAmount()) : in.swiggy.android.dish.dishviewmodels.s.q(dashOrderDetails.getAmount())));
        c0 c0Var = new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
        ObservableArrayList observableArrayList = this.f40917e;
        observableArrayList.add(c0Var);
        if (dashOrderDetails.getType() == 3) {
            observableArrayList.add(new l(-1, dashOrderDetails.getPickupAddressName(), dashOrderDetails.getPickupAddressString(), "A"));
        } else {
            observableArrayList.add(new l(86, dashOrderDetails.getPickupAddressName(), dashOrderDetails.getPickupAddressString(), null));
        }
        if (dashOrderDetails.getStatus() == 15 || dashOrderDetails.getStatus() == 17) {
            observableArrayList.add(new i());
        } else {
            observableArrayList.add(new j());
        }
        if (dashOrderDetails.getType() == 3) {
            observableArrayList.add(new l(-1, dashOrderDetails.getDropAddressName(), dashOrderDetails.getDropAddressString(), "B"));
        } else {
            int dropAddressType = dashOrderDetails.getDropAddressType();
            if (dropAddressType == 1) {
                i2 = 95;
            } else if (dropAddressType != 2) {
                i2 = dropAddressType != 4 ? 96 : 134;
            } else {
                i2 = 97;
            }
            observableArrayList.add(new l(i2, dashOrderDetails.getDropAddressName(), dashOrderDetails.getDropAddressString(), null));
        }
        observableArrayList.add(new b0());
        int i5 = in.swiggy.android.commonsui.ui.f.blackGrape90;
        if (Intrinsics.e(dashOrderDetails.getRawMetaType(), OrderInfo.JOB_TYPE_INSTAMART)) {
            MetaDeliveryDetail metaDeliveryDetail2 = dashOrderDetails.getMetaDeliveryDetail();
            if (!Intrinsics.e(metaDeliveryDetail2 != null ? metaDeliveryDetail2.getDeliveryType() : null, "SLOTTED") || dashOrderDetails.getStatus() == 14) {
                historyStatus = dashOrderDetails.getHistoryStatus();
                if (historyStatus != null) {
                    i5 = in.swiggy.android.commonsui.ui.f.melonRed100;
                } else if (historyStatus != null) {
                    i5 = in.swiggy.android.commonsui.ui.f.nasty_green;
                } else if (historyStatus != null) {
                    i5 = in.swiggy.android.commonsui.ui.f.charcoalGrey50;
                }
            } else {
                i5 = in.swiggy.android.commonsui.ui.f.charcoalGrey50;
            }
        } else {
            historyStatus = dashOrderDetails.getHistoryStatus();
            if (historyStatus != null && historyStatus.intValue() == 15) {
                i5 = in.swiggy.android.commonsui.ui.f.melonRed100;
            } else if (historyStatus != null && historyStatus.intValue() == 14) {
                i5 = in.swiggy.android.commonsui.ui.f.nasty_green;
            } else if (historyStatus != null && historyStatus.intValue() == 19) {
                i5 = in.swiggy.android.commonsui.ui.f.charcoalGrey50;
            }
        }
        int iA = kVar.a(i5);
        if (dashOrderDetails.getStatus() != 15 && dashOrderDetails.getStatus() != 17) {
            if (Intrinsics.e(dashOrderDetails.getRawMetaType(), OrderInfo.JOB_TYPE_INSTAMART)) {
                MetaDeliveryDetail metaDeliveryDetail3 = dashOrderDetails.getMetaDeliveryDetail();
                if (!Intrinsics.e(metaDeliveryDetail3 != null ? metaDeliveryDetail3.getDeliveryType() : null, "SLOTTED") || dashOrderDetails.getStatus() == 14) {
                    historyStatus2 = dashOrderDetails.getHistoryStatus();
                    if (historyStatus2 == null) {
                        if (historyStatus2 != null) {
                        }
                        i3 = 87;
                    } else {
                        i3 = 7;
                    }
                }
                i4 = 1;
            } else {
                historyStatus2 = dashOrderDetails.getHistoryStatus();
                if (historyStatus2 == null && historyStatus2.intValue() == 14) {
                    i3 = 7;
                } else if (historyStatus2 != null && historyStatus2.intValue() == 19) {
                    i4 = 1;
                } else {
                    i3 = 87;
                }
            }
            orderHistoryDetail = dashOrderDetails.getOrderHistoryDetail();
            if (orderHistoryDetail != null || (line1Text2 = orderHistoryDetail.getLine1Text()) == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(com.google.android.play.core.appupdate.b.v0(line1Text2));
            }
            if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                OrderHistoryDetailItem orderHistoryDetail2 = dashOrderDetails.getOrderHistoryDetail();
                line1Text = orderHistoryDetail2 != null ? orderHistoryDetail2.getLine1Text() : null;
                if (line1Text != null || StringsKt.T(line1Text)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (com.facebook.appevents.j.C(Boolean.valueOf(z2)) || orderHistoryDetail2 == null || (strD = orderHistoryDetail2.getLine1Text()) == null) {
                }
            } else {
                metaDeliveryDetail = dashOrderDetails.getMetaDeliveryDetail();
                if (Intrinsics.e(metaDeliveryDetail != null ? metaDeliveryDetail.getDeliveryType() : null, "SLOTTED")) {
                    strD = kVar.getString(in.swiggy.android.dash.l.slotted_detail_message);
                } else {
                    status = dashOrderDetails.getStatus();
                    if (status != 14) {
                        strD = kVar.d(in.swiggy.android.dash.l.details_delivery_delivered, in.swiggy.android.tejas.utils.d.b(Long.valueOf(dashOrderDetails.getStatusUpdatedTime() / 1000)));
                        deliveryPersonName = dashOrderDetails.getDeliveryPersonName();
                        if (deliveryPersonName != null) {
                            strD = com.airbnb.lottie.compose.a.l(strD, kVar.d(in.swiggy.android.dash.l.delivered_by, deliveryPersonName));
                        }
                    } else if (status != 15) {
                        strD = kVar.d(in.swiggy.android.dash.l.details_cancelled, in.swiggy.android.tejas.utils.d.b(Long.valueOf(dashOrderDetails.getStatusUpdatedTime() / 1000)));
                    } else if (status != 17) {
                        strD = kVar.getString(in.swiggy.android.dash.l.order_received_message);
                    } else {
                        strD = kVar.d(in.swiggy.android.dash.l.details_payment_failed, Double.valueOf(dashOrderDetails.getAmount()));
                    }
                }
            }
            String str2 = strD;
            refundInitiated = dashOrderDetails.getRefundInitiated();
            if (refundInitiated == null) {
                try {
                    if (Double.parseDouble(refundInitiated) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        strD2 = kVar.d(in.swiggy.android.dash.l.refund_initiated, in.swiggy.android.dish.dishviewmodels.s.r(refundInitiated));
                    } else {
                        strD2 = "";
                    }
                } catch (NumberFormatException e2) {
                    in.swiggy.android.commons.utils.w.h("t", e2.getMessage());
                }
            } else {
                strD2 = "";
            }
            dQ = com.facebook.appevents.j.Q(dashOrderDetails.getRefundInitiated(), -1.0d);
            dQ2 = com.facebook.appevents.j.Q(dashOrderDetails.getRefundProcessed(), -1.0d);
            if (dashOrderDetails.getStatus() == 15) {
                if (dQ != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && dQ2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    strD3 = kVar.getString(in.swiggy.android.dash.l.non_refundable_order);
                } else if (dQ2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    strD3 = kVar.d(in.swiggy.android.dash.l.refund_processed, in.swiggy.android.dish.dishviewmodels.s.q(dQ2));
                }
            }
            observableArrayList.add(new r(iA, i4, str2, strD2, strD3, dashOrderDetails.getIsNoRush()));
            sharedPreferences = this.v;
            sharedPreferences.getClass();
            if (com.facebook.appevents.j.O(sharedPreferences.getString("android_dash_refund_status_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false) && dashOrderDetails.getIsRefundInitiated()) {
                this.p = observableArrayList.size();
                observableArrayList.add(this.r);
                String orderId = dashOrderDetails.getOrderId();
                in.swiggy.android.analytics.interfaces.a aVar = this.t;
                aVar.a(aVar.t("order-details", "collapsed-refund-status-view", orderId, 9999));
            }
            type = dashOrderDetails.getType();
            cVar = this.o;
            if (type == 3 && !dashOrderDetails.getAttachmentList().isEmpty()) {
                observableArrayList.add(new p(kVar.getString(in.swiggy.android.dash.l.attachments)));
                List attachmentList = dashOrderDetails.getAttachmentList();
                arrayList = new ArrayList();
                it2 = attachmentList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((DashAttachment) it2.next()).getImageId());
                }
                observableArrayList.add(new c(arrayList, cVar, kVar, this.f40920h));
            }
            observableArrayList.add(new p(kVar.getString(in.swiggy.android.dash.l.details)));
            if (dashOrderDetails.getType() == 3) {
                if (!dashOrderDetails.getPudoItems().isEmpty()) {
                    PudoItemDetails pudoItemDetails = (PudoItemDetails) dashOrderDetails.getPudoItems().get(0);
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp)));
                    observableArrayList.add(new b(pudoItemDetails.getType(), pudoItemDetails.getDetail(), pudoItemDetails.getImages(), this.o, this.f40921i, this.f40920h));
                    observableArrayList.add(new f());
                }
            } else if (!dashOrderDetails.getPickedStructuredItems().isEmpty() && dashOrderDetails.getPickedUnstructuredItems().isEmpty() && dashOrderDetails.getUnpickedStructuredItems().isEmpty() && dashOrderDetails.getUnpickedUnstructuredItems().isEmpty()) {
                if (!dashOrderDetails.getStructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                }
                b(dashOrderDetails.getStructuredItems());
                if (!dashOrderDetails.getUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                }
                c(dashOrderDetails.getUnstructuredItems());
                observableArrayList.add(new f());
            } else {
                if (dashOrderDetails.getPickedStructuredItems().isEmpty() || !dashOrderDetails.getPickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.positive_green)));
                    b(dashOrderDetails.getPickedStructuredItems());
                    if (!dashOrderDetails.getPickedUnstructuredItems().isEmpty()) {
                        observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    }
                    c(dashOrderDetails.getPickedUnstructuredItems());
                }
                if (dashOrderDetails.getUnpickedStructuredItems().isEmpty() || !dashOrderDetails.getUnpickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.not_picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.color_negative)));
                    b(dashOrderDetails.getUnpickedStructuredItems());
                    if (!dashOrderDetails.getUnpickedUnstructuredItems().isEmpty()) {
                        observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                    }
                    c(dashOrderDetails.getUnpickedUnstructuredItems());
                }
                observableArrayList.add(new f());
            }
            observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
            it = dashOrderDetails.getPricingDetails().iterator();
            while (it.hasNext()) {
                observableArrayList.add(new y(cVar, kVar, (DashPricingDetails) it.next()));
            }
            observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp)));
            if (dashOrderDetails.getStatus() != 15 || dashOrderDetails.getStatus() == 14 || dashOrderDetails.getStatus() == 17) {
                z = false;
            } else {
                z = true;
            }
            this.f40916d.f(z);
            this.f40915c.f(kVar.getString(in.swiggy.android.dash.l.track_order_text));
        }
        i3 = 50;
        i4 = i3;
        orderHistoryDetail = dashOrderDetails.getOrderHistoryDetail();
        if (orderHistoryDetail != null) {
            boolValueOf = null;
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            OrderHistoryDetailItem orderHistoryDetail3 = dashOrderDetails.getOrderHistoryDetail();
            if (orderHistoryDetail3 != null) {
            }
            if (line1Text != null) {
                z2 = true;
            } else {
                z2 = true;
            }
            strD = com.facebook.appevents.j.C(Boolean.valueOf(z2)) ? kVar.getString(in.swiggy.android.dash.l.order_received_message) : kVar.getString(in.swiggy.android.dash.l.order_received_message);
        } else {
            metaDeliveryDetail = dashOrderDetails.getMetaDeliveryDetail();
            if (Intrinsics.e(metaDeliveryDetail != null ? metaDeliveryDetail.getDeliveryType() : null, "SLOTTED")) {
                strD = kVar.getString(in.swiggy.android.dash.l.slotted_detail_message);
            } else {
                status = dashOrderDetails.getStatus();
                if (status != 14) {
                    strD = kVar.d(in.swiggy.android.dash.l.details_delivery_delivered, in.swiggy.android.tejas.utils.d.b(Long.valueOf(dashOrderDetails.getStatusUpdatedTime() / 1000)));
                    deliveryPersonName = dashOrderDetails.getDeliveryPersonName();
                    if (deliveryPersonName != null) {
                        strD = com.airbnb.lottie.compose.a.l(strD, kVar.d(in.swiggy.android.dash.l.delivered_by, deliveryPersonName));
                    }
                } else if (status != 15) {
                    strD = kVar.d(in.swiggy.android.dash.l.details_cancelled, in.swiggy.android.tejas.utils.d.b(Long.valueOf(dashOrderDetails.getStatusUpdatedTime() / 1000)));
                } else if (status != 17) {
                    strD = kVar.getString(in.swiggy.android.dash.l.order_received_message);
                } else {
                    strD = kVar.d(in.swiggy.android.dash.l.details_payment_failed, Double.valueOf(dashOrderDetails.getAmount()));
                }
            }
        }
        String str3 = strD;
        refundInitiated = dashOrderDetails.getRefundInitiated();
        if (refundInitiated == null) {
            strD2 = "";
        } else if (Double.parseDouble(refundInitiated) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            strD2 = kVar.d(in.swiggy.android.dash.l.refund_initiated, in.swiggy.android.dish.dishviewmodels.s.r(refundInitiated));
        } else {
            strD2 = "";
        }
        dQ = com.facebook.appevents.j.Q(dashOrderDetails.getRefundInitiated(), -1.0d);
        dQ2 = com.facebook.appevents.j.Q(dashOrderDetails.getRefundProcessed(), -1.0d);
        if (dashOrderDetails.getStatus() == 15) {
            if (dQ != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                if (dQ2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    strD3 = kVar.d(in.swiggy.android.dash.l.refund_processed, in.swiggy.android.dish.dishviewmodels.s.q(dQ2));
                }
            } else if (dQ2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                strD3 = kVar.d(in.swiggy.android.dash.l.refund_processed, in.swiggy.android.dish.dishviewmodels.s.q(dQ2));
            }
        }
        observableArrayList.add(new r(iA, i4, str3, strD2, strD3, dashOrderDetails.getIsNoRush()));
        sharedPreferences = this.v;
        sharedPreferences.getClass();
        if (com.facebook.appevents.j.O(sharedPreferences.getString("android_dash_refund_status_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
            this.p = observableArrayList.size();
            observableArrayList.add(this.r);
            String orderId2 = dashOrderDetails.getOrderId();
            in.swiggy.android.analytics.interfaces.a aVar2 = this.t;
            aVar2.a(aVar2.t("order-details", "collapsed-refund-status-view", orderId2, 9999));
        }
        type = dashOrderDetails.getType();
        cVar = this.o;
        if (type == 3) {
            observableArrayList.add(new p(kVar.getString(in.swiggy.android.dash.l.attachments)));
            List attachmentList2 = dashOrderDetails.getAttachmentList();
            arrayList = new ArrayList();
            it2 = attachmentList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((DashAttachment) it2.next()).getImageId());
            }
            observableArrayList.add(new c(arrayList, cVar, kVar, this.f40920h));
        }
        observableArrayList.add(new p(kVar.getString(in.swiggy.android.dash.l.details)));
        if (dashOrderDetails.getType() == 3) {
            if (!dashOrderDetails.getPudoItems().isEmpty()) {
                PudoItemDetails pudoItemDetails2 = (PudoItemDetails) dashOrderDetails.getPudoItems().get(0);
                observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp)));
                observableArrayList.add(new b(pudoItemDetails2.getType(), pudoItemDetails2.getDetail(), pudoItemDetails2.getImages(), this.o, this.f40921i, this.f40920h));
                observableArrayList.add(new f());
            }
        } else if (!dashOrderDetails.getPickedStructuredItems().isEmpty()) {
            if (dashOrderDetails.getPickedStructuredItems().isEmpty()) {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.positive_green)));
                b(dashOrderDetails.getPickedStructuredItems());
                if (!dashOrderDetails.getPickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getPickedUnstructuredItems());
            } else {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.positive_green)));
                b(dashOrderDetails.getPickedStructuredItems());
                if (!dashOrderDetails.getPickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getPickedUnstructuredItems());
            }
            if (dashOrderDetails.getUnpickedStructuredItems().isEmpty()) {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.not_picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.color_negative)));
                b(dashOrderDetails.getUnpickedStructuredItems());
                if (!dashOrderDetails.getUnpickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getUnpickedUnstructuredItems());
            } else {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.not_picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.color_negative)));
                b(dashOrderDetails.getUnpickedStructuredItems());
                if (!dashOrderDetails.getUnpickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getUnpickedUnstructuredItems());
            }
            observableArrayList.add(new f());
        } else {
            if (dashOrderDetails.getPickedStructuredItems().isEmpty()) {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.positive_green)));
                b(dashOrderDetails.getPickedStructuredItems());
                if (!dashOrderDetails.getPickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getPickedUnstructuredItems());
            } else {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.positive_green)));
                b(dashOrderDetails.getPickedStructuredItems());
                if (!dashOrderDetails.getPickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getPickedUnstructuredItems());
            }
            if (dashOrderDetails.getUnpickedStructuredItems().isEmpty()) {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.not_picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.color_negative)));
                b(dashOrderDetails.getUnpickedStructuredItems());
                if (!dashOrderDetails.getUnpickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getUnpickedUnstructuredItems());
            } else {
                observableArrayList.add(new d(kVar.getString(in.swiggy.android.dash.l.not_picked_up), kVar.a(in.swiggy.android.commonsui.ui.f.color_negative)));
                b(dashOrderDetails.getUnpickedStructuredItems());
                if (!dashOrderDetails.getUnpickedUnstructuredItems().isEmpty()) {
                    observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp)));
                }
                c(dashOrderDetails.getUnpickedUnstructuredItems());
            }
            observableArrayList.add(new f());
        }
        observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
        it = dashOrderDetails.getPricingDetails().iterator();
        while (it.hasNext()) {
            observableArrayList.add(new y(cVar, kVar, (DashPricingDetails) it.next()));
        }
        observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp)));
        if (dashOrderDetails.getStatus() != 15) {
            z = false;
        } else {
            z = false;
        }
        this.f40916d.f(z);
        this.f40915c.f(kVar.getString(in.swiggy.android.dash.l.track_order_text));
    }

    public final void b(List list) {
        in.swiggy.android.mvvm.services.k kVar;
        ObservableArrayList observableArrayList;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            kVar = this.f40921i;
            observableArrayList = this.f40917e;
            if (!zHasNext) {
                break;
            } else {
                observableArrayList.add(new n((DashOrderItemDetails) it.next(), this.f40922j, kVar));
            }
        }
        if (list.isEmpty()) {
            return;
        }
        observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
    }

    public final void c(List list) {
        boolean zIsEmpty = list.isEmpty();
        in.swiggy.android.mvvm.services.k kVar = this.f40921i;
        ObservableArrayList observableArrayList = this.f40917e;
        if (!zIsEmpty) {
            observableArrayList.add(new e());
            observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_6dp)));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            observableArrayList.add(new n((DashOrderItemDetails) it.next(), this.f40922j, kVar));
        }
    }

    public final void d() {
        String str = this.f40924l;
        if (str != null) {
            int i2 = 0;
            new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.d(this.s.a(str).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0), new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.commonsui.ui.arch.c(new in.swiggy.android.dash.orderdetails.refund.b(this.f40921i, this.f40922j, this.f40920h, this.q, this.t, this.v), 22), 18), i2).c(new ConsumerSingleObserver(new in.swiggy.android.commonsui.utils.dls.f(new s(this, i2), 19), new in.swiggy.android.commonsui.utils.dls.f(new s(this, 1), 20)));
        }
    }

    public final void e() {
        int i2;
        this.f40925m.f(false);
        String str = this.f40924l;
        if (str != null) {
            in.swiggy.android.mvvm.services.k kVar = this.f40921i;
            this.f40914a.f(kVar.d(in.swiggy.android.commonsui.ui.n.order_number, str));
            c0 c0Var = new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
            ObservableArrayList observableArrayList = this.f40917e;
            observableArrayList.add(c0Var);
            observableArrayList.add(new k());
            observableArrayList.add(new j());
            observableArrayList.add(new k());
            observableArrayList.add(new b0());
            observableArrayList.add(new q());
            observableArrayList.add(new o());
            observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
            int i3 = 1;
            while (true) {
                i2 = 3;
                if (i3 >= 3) {
                    break;
                }
                observableArrayList.add(new m());
                i3++;
            }
            observableArrayList.add(new f());
            observableArrayList.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
            for (int i4 = 1; i4 < 6; i4++) {
                observableArrayList.add(new x());
            }
            observableArrayList.add(new f());
            observableArrayList.add(new v());
            in.swiggy.android.tejas.feature.orderdetails.a aVar = this.n;
            if (aVar != null) {
                io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(aVar.b(str).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
                ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new in.swiggy.android.commonsui.utils.dls.f(new s(this, 2), 21), new in.swiggy.android.commonsui.utils.dls.f(new s(this, i2), 22));
                dVar.c(consumerSingleObserver);
                this.f40923k.b(consumerSingleObserver);
            }
        }
    }
}
