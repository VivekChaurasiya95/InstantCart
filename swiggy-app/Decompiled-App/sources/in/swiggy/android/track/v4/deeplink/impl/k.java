package in.swiggy.android.track.v4.deeplink.impl;

import android.os.Parcelable;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.track.activities.TrackOrderActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackOrderActivity f66810a;
    public final in.swiggy.android.track.v4.repository.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commonsui.ui.arch.navigation.a f66811c;

    public k(TrackOrderActivity trackOrderActivity, in.swiggy.android.track.v4.repository.e eVar) {
        trackOrderActivity.getClass();
        eVar.getClass();
        this.f66810a = trackOrderActivity;
        this.b = eVar;
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        HttpUrl httpUrl = g0Var.b;
        if (anyMessage != null) {
            try {
                ProtoAdapter<DeliveryInstructions> protoAdapter = DeliveryInstructions.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter) != null) {
                    DeliveryInstructions deliveryInstructions = (DeliveryInstructions) anyMessage.unpack(protoAdapter);
                    TrackOrderActivity trackOrderActivity = this.f66810a;
                    trackOrderActivity.getClass();
                    deliveryInstructions.getClass();
                    if (((in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0()).f67851l.getValue() == 0) {
                        ((in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0()).f67851l.setValue(deliveryInstructions);
                    }
                    String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("addressId") : null;
                    if (strQueryParameter == null) {
                        long address_id = deliveryInstructions.getAddress_id();
                        Long lValueOf = Long.valueOf(address_id);
                        if (address_id == 0) {
                            lValueOf = null;
                        }
                        strQueryParameter = lValueOf != null ? String.valueOf(lValueOf.longValue()) : null;
                    }
                    String strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter("orderId") : null;
                    if (strQueryParameter2 == null) {
                        strQueryParameter2 = this.b.f66964a;
                    }
                    if (strQueryParameter != null) {
                        in.swiggy.android.commonsui.ui.arch.navigation.a aVar = this.f66811c;
                        if (aVar != null) {
                            aVar.a(new in.swiggy.android.cappingsdk.data.dao.a(strQueryParameter2, strQueryParameter, 2));
                        } else {
                            Intrinsics.l("navigationDispatcher");
                            throw null;
                        }
                    }
                }
            } catch (Exception e2) {
                w.l("TrackDeliveryInstructionsDeeplinkProcessor", e2);
            }
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        ArrayList arrayList = g0Var.f31973d;
        return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "delivery-instructions");
    }
}
