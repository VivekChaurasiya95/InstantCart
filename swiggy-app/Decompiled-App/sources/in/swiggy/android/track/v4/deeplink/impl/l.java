package in.swiggy.android.track.v4.deeplink.impl;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwnerKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.gandalf.widgets.v2.TrackOrderItemsSummary;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.track.remindNudge.HalfCardInfoData;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66812a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f66812a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f66812a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj2;
                in.swiggy.android.tejas.feature.irctc.b bVar = (in.swiggy.android.tejas.feature.irctc.b) obj;
                if (bVar != null) {
                    in.swiggy.android.track.v4.repository.e eVar = mVar.f66813a;
                    kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(new q(mVar.f66817f.b(new in.swiggy.android.tejas.deliveryInstructions.e(eVar.f66964a, new in.swiggy.android.tejas.deliveryInstructions.c(null, null, null, new in.swiggy.android.tejas.deliveryInstructions.h(bVar.getPhoneNo(), bVar.getCoach(), bVar.getBerth()), null, null, null, 112), "bl_details_update")), new TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1(mVar, null), 3), new TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$2(mVar, null), 1), new TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$3(mVar, null), 0), LifecycleOwnerKt.getLifecycleScope(mVar.b));
                    String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("seat", w.m(bVar.getCoach(), "-", bVar.getBerth())), new Pair(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, bVar.getPhoneNo()))));
                    string.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar = mVar.f66818g;
                    aVar.a(aVar.f(9999, "track_v4", "irctc-check-details-successful-edit", eVar.f66964a, string));
                }
                return Unit.f87273a;
            case 1:
                Serializable serializable = (TrackOrderItemsSummary) obj2;
                androidx.navigation.q qVar = (androidx.navigation.q) obj;
                qVar.getClass();
                int i3 = in.swiggy.android.track.j.launchTrackOrderItemSummaryHalfCardFragment;
                Bundle bundle = new Bundle();
                if (Parcelable.class.isAssignableFrom(TrackOrderItemsSummary.class)) {
                    bundle.putParcelable("orderItemSummary", (Parcelable) serializable);
                } else {
                    if (!Serializable.class.isAssignableFrom(TrackOrderItemsSummary.class)) {
                        kotlinx.io.a.y(TrackOrderItemsSummary.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                        return null;
                    }
                    bundle.putSerializable("orderItemSummary", serializable);
                }
                qVar.b(i3, bundle, null);
                return Unit.f87273a;
            default:
                Parcelable parcelable = (HalfCardInfoData) obj2;
                androidx.navigation.q qVar2 = (androidx.navigation.q) obj;
                qVar2.getClass();
                int i4 = in.swiggy.android.track.j.launchRemindNudgeHalfCardFragment;
                Bundle bundle2 = new Bundle();
                if (Parcelable.class.isAssignableFrom(HalfCardInfoData.class)) {
                    bundle2.putParcelable("cardInfo", parcelable);
                } else {
                    if (!Serializable.class.isAssignableFrom(HalfCardInfoData.class)) {
                        kotlinx.io.a.y(HalfCardInfoData.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                        return null;
                    }
                    bundle2.putSerializable("cardInfo", (Serializable) parcelable);
                }
                qVar2.b(i4, bundle2, null);
                return Unit.f87273a;
        }
    }
}
