package in.swiggy.android.overlays.utils;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import com.swiggy.presentation.food.v2.TrackCrouton;
import com.swiggy.presentation.food.v2.TrackCroutonWidget;
import com.swiggy.sf.foundation.gateway.v1.OverlayResponse;
import in.swiggy.android.overlays.network.g;
import in.swiggy.android.overlays.network.h;
import in.swiggy.android.overlays.network.i;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.gradient.b;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.overlays.utils.OverlayCroutonUtil$getTrackingCroutons$2", f = "OverlayCroutonUtil.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/overlays/trackCrouton/dataSource/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class OverlayCroutonUtil$getTrackingCroutons$2 extends SuspendLambda implements Function2<d0, d<? super List<in.swiggy.android.overlays.trackCrouton.dataSource.a>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f61582a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayCroutonUtil$getTrackingCroutons$2(h hVar, d dVar) {
        super(2, dVar);
        this.f61582a = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new OverlayCroutonUtil$getTrackingCroutons$2(this.f61582a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OverlayCroutonUtil$getTrackingCroutons$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OverlayResponse.PageOverlay pageOverlay;
        in.swiggy.android.tejas.commons.gradient.d dVar;
        Iterator it;
        Iterator it2;
        LinearGradientWithOrientation linearGradientWithOrientation;
        i iVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.tejas.commons.gradient.d dVar2 = new in.swiggy.android.tejas.commons.gradient.d();
        ArrayList arrayList = new ArrayList();
        h hVar = this.f61582a;
        hVar.getClass();
        boolean z = hVar instanceof g;
        CroutonSource croutonSource = (!z || (iVar = ((g) hVar).b) == null) ? null : iVar.f61433a;
        if (z && (pageOverlay = (OverlayResponse.PageOverlay) CollectionsKt.firstOrNull(((g) hVar).f61432a)) != null) {
            Iterator it3 = pageOverlay.getOverlays().iterator();
            while (it3.hasNext()) {
                OverlayResponse.Overlay overlay = (OverlayResponse.Overlay) it3.next();
                if (Intrinsics.e(overlay.getName(), OverlayResponse.OverlayName.OVERLAY_NAME_TRACK.INSTANCE)) {
                    Iterator it4 = overlay.getCards().iterator();
                    while (it4.hasNext()) {
                        Card card = (Card) it4.next();
                        AnyMessage card2 = card.getCard();
                        if ((card2 != null ? (TrackCroutonWidget) card2.unpackOrNull(TrackCroutonWidget.ADAPTER) : null) != null) {
                            AnyMessage card3 = card.getCard();
                            card3.getClass();
                            List<TrackCrouton> track = ((TrackCroutonWidget) card3.unpack(TrackCroutonWidget.ADAPTER)).getTrack();
                            ArrayList arrayList2 = new ArrayList(b0.q(track, 10));
                            for (TrackCrouton trackCrouton : track) {
                                trackCrouton.getClass();
                                String order_id = trackCrouton.getOrder_id();
                                String header_ = trackCrouton.getHeader_();
                                String title = trackCrouton.getTitle();
                                String subtitle = trackCrouton.getSubtitle();
                                String eta_text = trackCrouton.getEta_text();
                                String icon = trackCrouton.getIcon();
                                CroutonOrderStatus croutonOrderStatus = CroutonOrderStatus.ACTIVE;
                                BusinessLine business_line = trackCrouton.getBusiness_line();
                                BusinessLine businessLine = business_line == null ? new BusinessLine(null, null, null, null, 15, null) : business_line;
                                CroutonSource croutonSource2 = CroutonSource.OVERLAYS;
                                String order_status = trackCrouton.getOrder_status();
                                Duration polling_duration = trackCrouton.getPolling_duration();
                                Iterator it5 = it3;
                                long seconds = polling_duration != null ? polling_duration.getSeconds() : 0L;
                                LinearGradient eta_pill_background_color = trackCrouton.getEta_pill_background_color();
                                if (eta_pill_background_color != null) {
                                    b bVar = (b) dVar2.transform(eta_pill_background_color);
                                    linearGradientWithOrientation = bVar != null ? new LinearGradientWithOrientation(bVar.a(), in.swiggy.android.tejas.commons.gradient.c.a(bVar.b())) : null;
                                } else {
                                    it4 = it4;
                                    linearGradientWithOrientation = null;
                                }
                                String title_trailing_icon = trackCrouton.getTitle_trailing_icon();
                                String str = title_trailing_icon.length() == 0 ? null : title_trailing_icon;
                                String return_id = trackCrouton.getReturn_id();
                                String str2 = return_id.length() == 0 ? null : return_id;
                                order_id.getClass();
                                title.getClass();
                                subtitle.getClass();
                                croutonOrderStatus.getClass();
                                croutonSource2.getClass();
                                order_status.getClass();
                                CroutonOrderStatus croutonOrderStatus2 = (order_status.equalsIgnoreCase(Order.ORDER_STATUS_DELIVERED) || order_status.equalsIgnoreCase("cancelled") || order_status.equalsIgnoreCase("delivered_return") || order_status.equalsIgnoreCase("delivered_replacement")) ? CroutonOrderStatus.INACTIVE : croutonOrderStatus;
                                CroutonSource croutonSource3 = croutonSource == null ? croutonSource2 : croutonSource;
                                if ((16223 & 32) == 0) {
                                    croutonOrderStatus = croutonOrderStatus2;
                                }
                                CroutonSource croutonSource4 = (16223 & 128) != 0 ? croutonSource2 : croutonSource3;
                                croutonOrderStatus.getClass();
                                arrayList2.add(new in.swiggy.android.overlays.trackCrouton.dataSource.a(order_id, title, subtitle, eta_text, icon, croutonOrderStatus, businessLine, croutonSource4, order_status, seconds, header_, linearGradientWithOrientation, str, str2));
                                it3 = it5;
                                dVar2 = dVar2;
                                it4 = it4;
                            }
                            dVar = dVar2;
                            it = it3;
                            it2 = it4;
                            arrayList.addAll(arrayList2);
                        } else {
                            dVar = dVar2;
                            it = it3;
                            it2 = it4;
                        }
                        it3 = it;
                        dVar2 = dVar;
                        it4 = it2;
                    }
                }
                it3 = it3;
                dVar2 = dVar2;
            }
        }
        return arrayList;
    }
}
