package in.swiggy.android.track.v4.viewmodels;

import android.graphics.Color;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.w;
import com.squareup.wire.AnyMessage;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructionType;
import com.swiggy.gandalf.widgets.v2.ActionWidget;
import com.swiggy.gandalf.widgets.v2.ActionableInfoItem;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import com.swiggy.gandalf.widgets.v2.StatusCard;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.referral.y;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.track.v4.network.TrackApis;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1", f = "TrackActionsFragmentViewModel.kt", l = {157, 181}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67349a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f67350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q0 f67351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67352e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67350c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1 trackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1 = new TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1(this.f67350c, dVar);
        trackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1.b = obj;
        return trackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x034b A[PHI: r9
  0x034b: PHI (r9v82 ??) = (r9v56 ??), (r9v84 ??) binds: [B:117:0x0356, B:113:0x0348] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x034e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0359  */
    /* JADX WARN: Code duplicated, block: B:130:0x037d A[PHI: r9
  0x037d: PHI (r9v78 ??) = (r9v61 ??), (r9v80 ??) binds: [B:132:0x0388, B:128:0x037a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:131:0x0380  */
    /* JADX WARN: Code duplicated, block: B:134:0x038b  */
    /* JADX WARN: Code duplicated, block: B:213:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:215:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:301:0x0815  */
    /* JADX WARN: Code duplicated, block: B:328:0x0818 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0839, code lost:
    
        if (r0 == r5) goto L305;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [in.swiggy.android.referral.y] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [in.swiggy.android.track.v4.data.trackactions.c] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r27v10, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r27v11 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4, types: [in.swiggy.android.dls.textview.TextColor] */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v8 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [com.swiggy.pos.service.grpc.v1.DeliveryInstructions] */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4, types: [in.swiggy.android.dls.textview.TextColor] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v4, types: [in.swiggy.android.dls.textview.TextColor] */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r9v56, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v61, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v78 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v81 */
    /* JADX WARN: Type inference failed for: r9v82 */
    /* JADX WARN: Type inference failed for: r9v84 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v98 */
    /* JADX WARN: Type inference failed for: r9v99 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object trackActionsData;
        int i2;
        Object objR3;
        Iterator it;
        Lazy lazy;
        Throwable th;
        boolean z;
        Object jVar;
        Object gVar;
        ArrayList arrayList;
        ?? cVar;
        w b1Var;
        ?? r24;
        Integer numValueOf;
        String str;
        ?? string;
        ?? active_icon_url_id;
        ?? r21;
        ?? inactive_icon_url_id;
        ?? r22;
        String directions_to_reach;
        String directions_to_reach2;
        String str2;
        String str3;
        String text;
        String sub_text;
        i iVar = this.f67350c;
        in.swiggy.android.mvvm.services.k kVar = iVar.f67509j;
        Lazy lazy2 = iVar.C;
        q0 q0Var = iVar.f67511l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f67349a;
        Throwable th2 = null;
        if (i3 == 0) {
            kotlin.l.b(obj);
            q0Var.getClass();
            q0Var.l(null, in.swiggy.android.track.v4.data.trackactions.o.f66784a);
            in.swiggy.android.track.v4.repository.a aVar = iVar.f67503d;
            String str4 = iVar.v;
            TrackOrderType trackOrderType = iVar.w;
            in.swiggy.android.track.v4.repository.f fVar = new in.swiggy.android.track.v4.repository.f((String) null, (String) null, (String) null, 15);
            this.b = null;
            this.f67352e = 0;
            this.f67349a = 1;
            trackActionsData = ((TrackApis) aVar.f66961a).getTrackActionsData(str4, trackOrderType, fVar, this);
            if (trackActionsData != coroutineSingletons) {
                i2 = 0;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            int i4 = this.f67352e;
            kotlin.l.b(obj);
            i2 = i4;
            trackActionsData = obj;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q0Var = this.f67351d;
            kotlin.l.b(obj);
            objR3 = obj;
        }
        q0Var.k(objR3);
        if (!iVar.B) {
            in.swiggy.android.analytics.interfaces.a aVar2 = iVar.f67508i;
            aVar2.a(aVar2.f(9999, "order_info_and_instructions", "impression-actions-page", iVar.v, "-"));
            iVar.B = true;
        }
        return Unit.f87273a;
        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) trackActionsData;
        if (fVar2 instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar2;
            iVar.x = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).h();
            List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listI) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.listing.trackactions.model.a) {
                    arrayList2.add(obj2);
                }
            }
            in.swiggy.android.tejas.feature.listing.trackactions.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.trackactions.model.a) CollectionsKt.firstOrNull(arrayList2);
            if (aVar3 != null) {
                ActionWidget actionWidgetA = aVar3.a();
                String action_image = actionWidgetA.getAction_image();
                String str5 = !StringsKt.T(action_image) ? action_image : null;
                String string2 = StringsKt.u0(actionWidgetA.getText()).toString();
                Cta cta = actionWidgetA.getCta();
                String text2 = cta != null ? cta.getText() : null;
                if (text2 == null) {
                    text2 = "";
                }
                in.swiggy.android.track.v4.data.trackactions.n nVar = new in.swiggy.android.track.v4.data.trackactions.n(null, str5, string2, StringsKt.u0(text2).toString(), new in.swiggy.android.payment.utility.placeorder.e(19, iVar, actionWidgetA));
                q0Var.getClass();
                q0Var.l(null, nVar);
                String text3 = aVar3.a().getText();
                in.swiggy.android.analytics.interfaces.a aVar4 = iVar.f67508i;
                String str6 = iVar.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                LinkedHashMap linkedHashMapI = p0.i(new Pair("message", text3));
                aVar5.getClass();
                aVar4.a(aVar4.f(9999, "order_info_and_instructions", "impression-actions-page-state", str6, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI)));
            } else {
                List listI2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = listI2.iterator();
                while (it2.hasNext()) {
                    ListingCardEntity listingCardEntity = (ListingCardEntity) it2.next();
                    if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.trackactions.model.d) {
                        in.swiggy.android.tejas.feature.listing.trackactions.model.d dVar = (in.swiggy.android.tejas.feature.listing.trackactions.model.d) listingCardEntity;
                        String string3 = StringsKt.u0(dVar.a().getTitle()).toString();
                        if (StringsKt.T(string3)) {
                            string3 = "Order ID";
                        }
                        String string4 = StringsKt.u0(dVar.a().getOrder_id()).toString();
                        th = th2;
                        List<StatusCard.PillItems> pill_items = dVar.a().getPill_items();
                        ArrayList arrayList4 = new ArrayList(b0.q(pill_items, 10));
                        for (StatusCard.PillItems pillItems : pill_items) {
                            arrayList4.add(new in.swiggy.android.track.v4.data.trackactions.h(StringsKt.u0(pillItems.getItem_text()).toString(), new y(13, iVar, pillItems, dVar)));
                            it2 = it2;
                            lazy2 = lazy2;
                        }
                        it = it2;
                        lazy = lazy2;
                        jVar = new in.swiggy.android.track.v4.data.trackactions.k(string3, string4, arrayList4);
                    } else {
                        it = it2;
                        lazy = lazy2;
                        th = th2;
                        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.trackactions.model.e) {
                            List<ActionableInfoItem> actions = ((in.swiggy.android.tejas.feature.listing.trackactions.model.e) listingCardEntity).a().getActions();
                            ArrayList arrayList5 = new ArrayList(b0.q(actions, 10));
                            for (ActionableInfoItem actionableInfoItem : actions) {
                                String start_image_id = actionableInfoItem.getStart_image_id();
                                ?? r20 = !StringsKt.T(start_image_id) ? start_image_id : th;
                                StylizedText stylized_text = actionableInfoItem.getStylized_text();
                                if (stylized_text == null || (text = stylized_text.getBody()) == null) {
                                    text = actionableInfoItem.getText();
                                }
                                String string5 = StringsKt.u0(text).toString();
                                if (string5.length() > 0) {
                                    string5 = Character.toUpperCase(string5.charAt(0)) + string5.substring(1);
                                }
                                String str7 = string5;
                                StylizedText stylized_sub_text = actionableInfoItem.getStylized_sub_text();
                                if (stylized_sub_text == null || (sub_text = stylized_sub_text.getBody()) == null) {
                                    sub_text = actionableInfoItem.getSub_text();
                                }
                                String string6 = StringsKt.u0(sub_text).toString();
                                if (string6.length() > 0) {
                                    string6 = Character.toUpperCase(string6.charAt(0)) + string6.substring(1);
                                }
                                String str8 = string6;
                                in.swiggy.android.track.v4.data.trackactions.i iVarW3 = i.W3(actionableInfoItem.getStylized_text());
                                in.swiggy.android.track.v4.data.trackactions.i iVarW4 = i.W3(actionableInfoItem.getStylized_sub_text());
                                String end_image_text = actionableInfoItem.getEnd_image_text();
                                arrayList5.add(new in.swiggy.android.track.v4.data.trackactions.a(r20, str7, str8, iVarW3, iVarW4, end_image_text != null ? StringsKt.u0(end_image_text).toString() : th, new in.swiggy.android.payment.utility.placeorder.e(20, iVar, actionableInfoItem)));
                            }
                            boolean zIsEmpty = arrayList5.isEmpty();
                            ?? r3 = arrayList5;
                            if (zIsEmpty) {
                                r3 = th;
                            }
                            jVar = r3 != 0 ? new in.swiggy.android.track.v4.data.trackactions.b(r3) : th;
                        } else {
                            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.trackactions.model.c) {
                                in.swiggy.android.tejas.feature.listing.trackactions.model.c cVar2 = (in.swiggy.android.tejas.feature.listing.trackactions.model.c) listingCardEntity;
                                AnyMessage delivery_instructions = cVar2.a().getDelivery_instructions();
                                ?? r2 = delivery_instructions != null ? (DeliveryInstructions) delivery_instructions.unpackOrNull(DeliveryInstructions.ADAPTER) : th;
                                String customer_address_id = cVar2.a().getCustomer_address_id();
                                boolean zT = StringsKt.T(customer_address_id);
                                ?? r4 = customer_address_id;
                                if (zT) {
                                    r4 = th;
                                }
                                iVar.y = r4;
                                Object instructions = r2 != 0 ? r2.getInstructions() : th;
                                if (instructions == null) {
                                    instructions = EmptyList.f87280a;
                                }
                                Iterable<Instruction> iterable = (Iterable) instructions;
                                ArrayList arrayList6 = new ArrayList(b0.q(iterable, 10));
                                for (Instruction instruction : iterable) {
                                    String id = instruction.getId();
                                    g gVar2 = (g) ((Map) lazy.getF87262a()).get(instruction.getId());
                                    if (gVar2 == null || (str3 = gVar2.f67501a) == null) {
                                        active_icon_url_id = instruction.getActive_icon_url_id();
                                        if (StringsKt.T(active_icon_url_id)) {
                                            r21 = th;
                                        } else {
                                            r21 = active_icon_url_id;
                                        }
                                    } else {
                                        boolean zT2 = StringsKt.T(str3);
                                        active_icon_url_id = str3;
                                        if (zT2) {
                                            active_icon_url_id = th;
                                        }
                                        if (active_icon_url_id == 0) {
                                            active_icon_url_id = instruction.getActive_icon_url_id();
                                            if (StringsKt.T(active_icon_url_id)) {
                                                r21 = active_icon_url_id;
                                            } else {
                                                r21 = th;
                                            }
                                        } else {
                                            r21 = active_icon_url_id;
                                        }
                                    }
                                    g gVar3 = (g) ((Map) lazy.getF87262a()).get(instruction.getId());
                                    if (gVar3 == null || (str2 = gVar3.b) == null) {
                                        inactive_icon_url_id = instruction.getInactive_icon_url_id();
                                        if (StringsKt.T(inactive_icon_url_id)) {
                                            r22 = th;
                                        } else {
                                            r22 = inactive_icon_url_id;
                                        }
                                    } else {
                                        boolean zT3 = StringsKt.T(str2);
                                        inactive_icon_url_id = str2;
                                        if (zT3) {
                                            inactive_icon_url_id = th;
                                        }
                                        if (inactive_icon_url_id == 0) {
                                            inactive_icon_url_id = instruction.getInactive_icon_url_id();
                                            if (StringsKt.T(inactive_icon_url_id)) {
                                                r22 = inactive_icon_url_id;
                                            } else {
                                                r22 = th;
                                            }
                                        } else {
                                            r22 = inactive_icon_url_id;
                                        }
                                    }
                                    String string7 = StringsKt.u0(instruction.getTitle()).toString();
                                    InstructionType type = instruction.getType();
                                    InstructionType.INSTRUCTION_TYPE_REACH instruction_type_reach = InstructionType.INSTRUCTION_TYPE_REACH.INSTANCE;
                                    arrayList6.add(new in.swiggy.android.track.v4.data.trackactions.e(id, r21, r22, string7, Intrinsics.e(type, instruction_type_reach) ? (r2 == 0 || (directions_to_reach2 = r2.getDirections_to_reach()) == null || !(StringsKt.T(directions_to_reach2) ^ true)) ? false : true : instruction.getSelected(), instruction.getEligible(), instruction.getIncompatible_instruction_ids(), Intrinsics.e(instruction.getType(), instruction_type_reach) ? new d(iVar, 0) : th, Intrinsics.e(instruction.getType(), instruction_type_reach) ? new androidx.compose.foundation.contextmenu.j(iVar, (r2 == 0 || (directions_to_reach = r2.getDirections_to_reach()) == null || !(StringsKt.T(directions_to_reach) ^ true)) ? false : true, 11) : new in.swiggy.android.payment.utility.placeorder.e(21, iVar, instruction)));
                                }
                                List listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(16), arrayList6);
                                ArrayList<in.swiggy.android.track.v4.data.trackactions.e> arrayList7 = new ArrayList();
                                for (Object obj3 : listS0) {
                                    if (((in.swiggy.android.track.v4.data.trackactions.e) obj3).f66721h == null) {
                                        arrayList7.add(obj3);
                                    }
                                }
                                int iA = o0.a(b0.q(arrayList7, 10));
                                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                                for (in.swiggy.android.track.v4.data.trackactions.e eVar : arrayList7) {
                                    linkedHashMap.put(eVar.f66715a, Boolean.valueOf(eVar.f66718e));
                                }
                                iVar.z = linkedHashMap;
                                String start_image_id2 = cVar2.a().getStart_image_id();
                                ?? r23 = !StringsKt.T(start_image_id2) ? start_image_id2 : th;
                                String string8 = StringsKt.u0(cVar2.a().getSubtitle()).toString();
                                String string9 = StringsKt.u0(cVar2.a().getTitle()).toString();
                                String string10 = StringsKt.u0(cVar2.a().getFooter_text()).toString();
                                ?? r25 = !StringsKt.T(string10) ? string10 : th;
                                List<StatusCard.PillItems> pill_items2 = cVar2.a().getPill_items();
                                ArrayList arrayList8 = new ArrayList(b0.q(pill_items2, 10));
                                for (StatusCard.PillItems pillItems2 : pill_items2) {
                                    arrayList8.add(new in.swiggy.android.track.v4.data.trackactions.h(StringsKt.u0(pillItems2.getItem_text()).toString(), new in.swiggy.android.payment.utility.placeorder.e(22, iVar, pillItems2)));
                                }
                                jVar = new in.swiggy.android.track.v4.data.trackactions.j(r23, string8, string9, arrayList8, listS0, r25, new in.swiggy.android.payment.utility.placeorder.e(23, iVar, cVar2));
                            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.trackactions.model.b) {
                                in.swiggy.android.track.v4.data.trackactions.model.e eVar2 = (in.swiggy.android.track.v4.data.trackactions.model.e) iVar.f67505f.transform(((in.swiggy.android.tejas.feature.listing.trackactions.model.b) listingCardEntity).a());
                                if (eVar2 != null) {
                                    String string11 = StringsKt.u0(eVar2.f66773a).toString();
                                    String string12 = StringsKt.u0(eVar2.b).toString();
                                    String str9 = eVar2.f66774c;
                                    ?? string13 = str9 != null ? StringsKt.u0(str9).toString() : th;
                                    ArrayList<in.swiggy.android.track.v4.data.trackactions.model.d> arrayList9 = eVar2.f66777f;
                                    ArrayList arrayList10 = new ArrayList(b0.q(arrayList9, 10));
                                    for (in.swiggy.android.track.v4.data.trackactions.model.d dVar2 : arrayList9) {
                                        VegClassifier vegClassifier = dVar2.f66769a;
                                        if (Intrinsics.e(vegClassifier, VegClassifier.VEG_CLASSIFIER_VEG.INSTANCE)) {
                                            numValueOf = Integer.valueOf(in.swiggy.android.dls.i.dls_ic_veg_16dp);
                                        } else if (Intrinsics.e(vegClassifier, VegClassifier.VEG_CLASSIFIER_NONVEG.INSTANCE)) {
                                            numValueOf = Integer.valueOf(in.swiggy.android.dls.i.dls_ic_non_veg_16dp);
                                        } else {
                                            if (Intrinsics.e(vegClassifier, VegClassifier.VEG_CLASSIFIER_EGG.INSTANCE)) {
                                                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.dls_ic_egg_16dp);
                                            } else {
                                                r24 = th;
                                            }
                                            String string14 = StringsKt.u0(dVar2.b).toString();
                                            int i5 = dVar2.f66770c;
                                            String string15 = StringsKt.u0(dVar2.f66771d).toString();
                                            str = dVar2.f66772e;
                                            if (str != null) {
                                                string = StringsKt.u0(str).toString();
                                            } else {
                                                string = th;
                                            }
                                            arrayList10.add(new in.swiggy.android.track.v4.data.trackactions.f(r24, string14, i5, string15, string));
                                        }
                                        r24 = numValueOf;
                                        String string16 = StringsKt.u0(dVar2.b).toString();
                                        int i6 = dVar2.f66770c;
                                        String string17 = StringsKt.u0(dVar2.f66771d).toString();
                                        str = dVar2.f66772e;
                                        if (str != null) {
                                            string = StringsKt.u0(str).toString();
                                        } else {
                                            string = th;
                                        }
                                        arrayList10.add(new in.swiggy.android.track.v4.data.trackactions.f(r24, string16, i6, string17, string));
                                    }
                                    String string18 = StringsKt.u0(eVar2.f66778g).toString();
                                    in.swiggy.android.track.v4.data.trackactions.model.a aVar6 = eVar2.f66779h;
                                    if (aVar6 != null) {
                                        ArrayList<in.swiggy.android.track.v4.data.trackactions.model.b> arrayList11 = aVar6.f66753a;
                                        ArrayList arrayList12 = new ArrayList(b0.q(arrayList11, 10));
                                        for (in.swiggy.android.track.v4.data.trackactions.model.b bVar : arrayList11) {
                                            String string19 = StringsKt.u0(bVar.f66756a).toString();
                                            String str10 = bVar.b;
                                            ?? C = (str10 == null || StringsKt.T(str10)) ? th : in.swiggy.android.dlsutils.e.c(str10, "text_color_high_emphasis");
                                            String string20 = StringsKt.u0(bVar.f66759e).toString();
                                            String str11 = bVar.f66760f;
                                            ?? C2 = (str11 == null || StringsKt.T(str11)) ? th : in.swiggy.android.dlsutils.e.c(str11, "text_color_high_emphasis");
                                            String str12 = bVar.f66763i;
                                            ?? string21 = str12 != null ? StringsKt.u0(str12).toString() : th;
                                            String str13 = bVar.f66764j;
                                            arrayList12.add(new in.swiggy.android.track.v4.data.trackactions.d(string19, C, string20, C2, string21, (str13 == null || StringsKt.T(str13)) ? th : in.swiggy.android.dlsutils.e.c(str13, "text_color_high_emphasis"), bVar.f66758d, bVar.f66766l, bVar.f66762h, bVar.f66757c, bVar.f66765k, bVar.f66761g));
                                            arrayList10 = arrayList10;
                                        }
                                        arrayList = arrayList10;
                                        String str14 = aVar6.b;
                                        ?? string22 = str14 != null ? StringsKt.u0(str14).toString() : th;
                                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(aVar6.f66754c, "color_positive");
                                        in.swiggy.android.track.v4.data.trackactions.model.c cVar3 = aVar6.f66755d;
                                        long j2 = 4293458162L;
                                        if (cVar3 != null) {
                                            List list = cVar3.f66767a;
                                            if (list.isEmpty()) {
                                                b1Var = new b1(i0.c(4293458162L));
                                            } else {
                                                List list2 = list;
                                                ArrayList arrayList13 = new ArrayList(b0.q(list2, 10));
                                                Iterator it3 = list2.iterator();
                                                int i7 = 0;
                                                while (it3.hasNext()) {
                                                    Object next = it3.next();
                                                    int i8 = i7 + 1;
                                                    if (i7 < 0) {
                                                        a0.p();
                                                        throw th;
                                                    }
                                                    String str15 = (String) next;
                                                    long jC = i0.c(j2);
                                                    try {
                                                        jC = i0.b(Color.parseColor(str15));
                                                    } catch (IllegalArgumentException unused) {
                                                    }
                                                    Iterator it4 = it3;
                                                    long j3 = j2;
                                                    long j4 = jC;
                                                    Float f2 = (Float) CollectionsKt.W(i7, cVar3.b);
                                                    arrayList13.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(f2 != null ? f2.floatValue() : 1.0f, j4, 14)));
                                                    it3 = it4;
                                                    i7 = i8;
                                                    j2 = j3;
                                                }
                                                GradientDirection gradientDirection = cVar3.f66768c;
                                                if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_TOP_TO_BOTTOM.INSTANCE)) {
                                                    b1Var = com.moengage.pushbase.a.W(arrayList13, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                                } else if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_TO_TOP.INSTANCE)) {
                                                    b1Var = com.moengage.pushbase.a.W(CollectionsKt.n0(arrayList13), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                                } else if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_LEFT_TO_RIGHT.INSTANCE)) {
                                                    b1Var = com.moengage.pushbase.a.z(arrayList13, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                                } else if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_RIGHT_TO_LEFT.INSTANCE)) {
                                                    b1Var = com.moengage.pushbase.a.z(CollectionsKt.n0(arrayList13), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                                } else if (!Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT.INSTANCE) && Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE)) {
                                                    b1Var = new m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(arrayList13));
                                                } else {
                                                    m0 m0Var = new m0(0, 0L, 9187343241974906880L, null, arrayList13);
                                                    b1Var = m0Var;
                                                }
                                            }
                                        } else {
                                            b1Var = new b1(i0.c(4293458162L));
                                        }
                                        cVar = new in.swiggy.android.track.v4.data.trackactions.c(arrayList12, string22, textColorC, b1Var);
                                    } else {
                                        arrayList = arrayList10;
                                        cVar = th;
                                    }
                                    String str16 = eVar2.f66775d;
                                    z = false;
                                    gVar = new in.swiggy.android.track.v4.data.trackactions.g(string11, string12, string13, str16 != null ? new y(iVar, eVar2, str16, 14) : th, arrayList, string18, cVar, new in.swiggy.android.track.v4.service.a0(2), new c(iVar, eVar2, 0), new c(eVar2, iVar, 1), new c(eVar2, iVar, 2), new c(iVar, eVar2, 3), new in.swiggy.android.orderdetails.viewmodel.account.c(28, iVar, eVar2));
                                } else {
                                    z = false;
                                    gVar = th;
                                }
                                jVar = gVar;
                            } else {
                                z = false;
                                jVar = th;
                            }
                            if (jVar != null) {
                                arrayList3.add(jVar);
                            }
                            it2 = it;
                            th2 = th;
                            lazy2 = lazy;
                        }
                    }
                    z = false;
                    if (jVar != null) {
                        arrayList3.add(jVar);
                    }
                    it2 = it;
                    th2 = th;
                    lazy2 = lazy;
                }
                in.swiggy.android.track.v4.data.trackactions.m mVar = new in.swiggy.android.track.v4.data.trackactions.m(arrayList3);
                this.b = th2;
                this.f67351d = q0Var;
                this.f67352e = i2;
                this.f67349a = 2;
                objR3 = i.R3(iVar, mVar, this);
            }
        } else {
            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.analytics.interfaces.a aVar7 = iVar.f67508i;
            String str17 = iVar.v;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            LinkedHashMap linkedHashMapI2 = p0.i(new Pair("error_type", "api_failure"));
            aVar8.getClass();
            aVar7.a(aVar7.f(9999, "order_info_and_instructions", "impression-actions-page-api-failure", str17, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI2)));
            in.swiggy.android.track.v4.data.trackactions.n nVar2 = new in.swiggy.android.track.v4.data.trackactions.n(new Integer(in.swiggy.dls.componentkit.f.ic_warning_triangle_filled), null, kVar.getString(in.swiggy.android.track.n.track_actions_error_message), kVar.getString(in.swiggy.android.track.n.track_actions_error_reload), new h(iVar));
            q0Var.getClass();
            q0Var.l(null, nVar2);
        }
        return Unit.f87273a;
    }
}
