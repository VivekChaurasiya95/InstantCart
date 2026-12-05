package androidx.work.impl.constraints;

import androidx.work.impl.model.s;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.presentation.food.v2.InstamartFeedbackCard;
import com.swiggy.sf.foundation.gateway.v1.OverlayResponse;
import com.swiggy.ugc.rnr.v1.OrderItem;
import in.swiggy.android.overlays.groupOrderCrouton.store.ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12549a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12550c;

    public /* synthetic */ k(int i2, Object obj, Object obj2) {
        this.f12549a = i2;
        this.b = obj;
        this.f12550c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1 imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1;
        ArrayList arrayList;
        InstamartFeedbackCard instamartFeedbackCard;
        int i2 = this.f12549a;
        Object obj2 = this.b;
        Object obj3 = this.f12550c;
        switch (i2) {
            case 0:
                ((g) obj2).e((s) obj3, (c) obj);
                return Unit.f87273a;
            default:
                in.swiggy.android.overlays.groupOrderCrouton.store.e eVar = (in.swiggy.android.overlays.groupOrderCrouton.store.e) obj3;
                if (dVar instanceof ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1) {
                    imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1 = (ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1) dVar;
                    int i3 = imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1 = new ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1(this, dVar);
                    }
                } else {
                    imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1 = new ImRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1(this, dVar);
                }
                Object obj4 = imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1.f61357a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj4);
                    kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) obj2;
                    in.swiggy.android.overlays.network.h hVar2 = (in.swiggy.android.overlays.network.h) obj;
                    if (hVar2 != null) {
                        if (hVar2 instanceof in.swiggy.android.overlays.network.g) {
                            List list = ((in.swiggy.android.overlays.network.g) hVar2).f61432a;
                            if (CollectionsKt.firstOrNull(list) != null) {
                                List<OverlayResponse.Overlay> overlays = ((OverlayResponse.PageOverlay) CollectionsKt.U(list)).getOverlays();
                                eVar.getClass();
                                ArrayList<InstamartFeedbackCard> arrayList2 = new ArrayList();
                                for (OverlayResponse.Overlay overlay : overlays) {
                                    if (Intrinsics.e(overlay.getName(), OverlayResponse.OverlayName.OVERLAY_NAME_FEEDBACK.INSTANCE)) {
                                        Iterator<T> it = overlay.getCards().iterator();
                                        while (it.hasNext()) {
                                            AnyMessage card = ((Card) it.next()).getCard();
                                            if (card != null && (instamartFeedbackCard = (InstamartFeedbackCard) card.unpackOrNull(InstamartFeedbackCard.ADAPTER)) != null) {
                                                arrayList2.add(instamartFeedbackCard);
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(b0.q(arrayList2, 10));
                                for (InstamartFeedbackCard instamartFeedbackCard2 : arrayList2) {
                                    instamartFeedbackCard2.getClass();
                                    ArrayList arrayList3 = new ArrayList();
                                    List<OrderItem> order_items = instamartFeedbackCard2.getOrder_items();
                                    String str = "";
                                    if (order_items != null && !order_items.isEmpty()) {
                                        for (OrderItem orderItem : order_items) {
                                            String spin_id = orderItem.getSpin_id();
                                            if (spin_id == null) {
                                                spin_id = "";
                                            }
                                            String image = orderItem.getImage();
                                            if (image == null) {
                                                image = "";
                                            }
                                            String name = orderItem.getName();
                                            String str2 = name == null ? "" : name;
                                            String product_id = orderItem.getProduct_id();
                                            if (product_id == null) {
                                                product_id = "";
                                            }
                                            arrayList3.add(new in.swiggy.android.tejas.feature.launch.model.consumable.b(spin_id, product_id, image, str2));
                                        }
                                    }
                                    String order_id = instamartFeedbackCard2.getOrder_id();
                                    if (order_id == null) {
                                        order_id = "";
                                    }
                                    String title = instamartFeedbackCard2.getTitle();
                                    if (title != null) {
                                        str = title;
                                    }
                                    arrayList.add(new in.swiggy.android.tejas.feature.launch.model.consumable.a(order_id, str, arrayList3));
                                }
                            } else {
                                arrayList = null;
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            eVar.getClass();
                            in.swiggy.android.tejas.feature.launch.model.consumable.a aVar = (in.swiggy.android.tejas.feature.launch.model.consumable.a) CollectionsKt.firstOrNull(arrayList);
                            imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1.b = 1;
                            if (hVar.emit(aVar, imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1.b = 2;
                            if (hVar.emit(null, imRatingStoreImpl$getImRatingCrouton$$inlined$transform$1$1$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                } else {
                    if (i4 != 1 && i4 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj4);
                }
                return Unit.f87273a;
        }
    }
}
