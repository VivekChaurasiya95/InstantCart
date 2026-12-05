package in.swiggy.android.track.v4.deeplink.impl;

import android.os.Parcelable;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.HalfCardInfo;
import com.swiggy.gandalf.widgets.v2.RatingHalfCardInfo;
import com.swiggy.gandalf.widgets.v2.TrackOrderItemsSummary;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.track.remindNudge.HalfCardInfoData;
import in.swiggy.android.track.v4.deeplink.model.RatingHalfCardExtraData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66795a;
    public in.swiggy.android.commonsui.ui.arch.navigation.a b;

    public /* synthetic */ c(int i2) {
        this.f66795a = i2;
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        switch (this.f66795a) {
            case 0:
                if (anyMessage != null) {
                    try {
                        ProtoAdapter<TrackOrderItemsSummary> protoAdapter = TrackOrderItemsSummary.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter) != null) {
                            TrackOrderItemsSummary trackOrderItemsSummary = (TrackOrderItemsSummary) anyMessage.unpack(protoAdapter);
                            in.swiggy.android.commonsui.ui.arch.navigation.a aVar = this.b;
                            if (aVar != null) {
                                aVar.a(new l(trackOrderItemsSummary, 1));
                                return;
                            } else {
                                Intrinsics.l("navigationDispatcher");
                                throw null;
                            }
                        }
                        return;
                    } catch (Exception e2) {
                        w.l("OrderItemSummaryHalfCardDeeplink", e2);
                        return;
                    }
                }
                return;
            case 1:
                if (anyMessage != null) {
                    try {
                        ProtoAdapter<RatingHalfCardInfo> protoAdapter2 = RatingHalfCardInfo.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter2) != null) {
                            RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) anyMessage.unpack(protoAdapter2);
                            RatingHalfCardExtraData ratingHalfCardExtraData = parcelable instanceof RatingHalfCardExtraData ? (RatingHalfCardExtraData) parcelable : null;
                            String str = ratingHalfCardExtraData != null ? ratingHalfCardExtraData.f66823a : null;
                            if (str == null) {
                                str = "";
                            }
                            in.swiggy.android.commonsui.ui.arch.navigation.a aVar2 = this.b;
                            if (aVar2 != null) {
                                aVar2.a(new in.swiggy.android.orderdetails.viewmodel.account.c(24, ratingHalfCardInfo, str));
                                return;
                            } else {
                                Intrinsics.l("navigationDispatcher");
                                throw null;
                            }
                        }
                        return;
                    } catch (Exception e3) {
                        w.l("RatingHalfCardDeeplinkProcessor", e3);
                        return;
                    }
                }
                return;
            case 2:
                if (anyMessage != null) {
                    try {
                        ProtoAdapter<HalfCardInfo> protoAdapter3 = HalfCardInfo.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter3) != null) {
                            HalfCardInfo halfCardInfo = (HalfCardInfo) anyMessage.unpack(protoAdapter3);
                            in.swiggy.android.commonsui.ui.arch.navigation.a aVar3 = this.b;
                            if (aVar3 != null) {
                                aVar3.a(new in.swiggy.android.orderdetails.viewmodel.account.c(25, halfCardInfo, parcelable));
                                return;
                            } else {
                                Intrinsics.l("navigationDispatcher");
                                throw null;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        w.l("TrackQuickActionHalfCardDeeplinkProcessor", e4);
                        return;
                    }
                }
                return;
            default:
                try {
                    HalfCardInfoData halfCardInfoData = parcelable instanceof HalfCardInfoData ? (HalfCardInfoData) parcelable : null;
                    if (halfCardInfoData != null) {
                        in.swiggy.android.commonsui.ui.arch.navigation.a aVar4 = this.b;
                        if (aVar4 != null) {
                            aVar4.a(new l(halfCardInfoData, 2));
                            return;
                        } else {
                            Intrinsics.l("navigationDispatcher");
                            throw null;
                        }
                    }
                    return;
                } catch (Exception e5) {
                    w.l("TrackRemindNudgeHalfCardDeeplinkProcessor", e5);
                    return;
                }
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        switch (this.f66795a) {
            case 0:
                ArrayList arrayList = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "order-item-summary");
            case 1:
                ArrayList arrayList2 = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList2) && Intrinsics.e(arrayList2.get(1), "rating-half-card");
            case 2:
                ArrayList arrayList3 = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList3) && Intrinsics.e(arrayList3.get(1), "quick-action");
            default:
                ArrayList arrayList4 = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList4) && Intrinsics.e(arrayList4.get(1), "cbcc-remind-nudge");
        }
    }
}
