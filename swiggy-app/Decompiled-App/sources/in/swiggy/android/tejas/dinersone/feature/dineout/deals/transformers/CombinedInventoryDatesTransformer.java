package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.gandalf.widgets.v2.Limiter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.ToggleTextOption;
import com.swiggy.presentation.dinersone.v1.ContentBlock;
import com.swiggy.presentation.dinersone.v1.DealDateInfo;
import com.swiggy.presentation.dinersone.v1.SlotGroup;
import com.swiggy.presentation.dinersone.v1.SlotInfo;
import com.swiggy.presentation.dinersone.v1.Styles;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealDateInfoInternal;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.InventoryTextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotGroups;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotStylesData;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TimeSlot;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/CombinedInventoryDatesTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoInternal;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "slotStyleTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketIdCtxTransformer;", "ticketIdCtxTransformer", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealDateInfoDisplayTypeTransformer;", "combineInventoryDisplayTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketIdCtxTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealDateInfoDisplayTypeTransformer;)V", "date", "", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotGroups;", "getSlotGroups", "(Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;)Ljava/util/List;", "Lcom/swiggy/presentation/dinersone/v1/SlotGroup;", "slotsGroup", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "slotStyles", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TimeSlot;", "getSlotsForGroup", "(Lcom/swiggy/presentation/dinersone/v1/SlotGroup;Lcom/swiggy/presentation/dinersone/v1/Styles;)Ljava/util/List;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoInternal;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotStyleTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/TicketIdCtxTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealDateInfoDisplayTypeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CombinedInventoryDatesTransformer implements c {

    @NotNull
    private final DealDateInfoDisplayTypeTransformer combineInventoryDisplayTypeTransformer;

    @NotNull
    private final SlotStyleTransformer slotStyleTransformer;

    @NotNull
    private final c textInfoV2Transformer;

    @NotNull
    private final TicketIdCtxTransformer ticketIdCtxTransformer;

    public CombinedInventoryDatesTransformer(@NotNull SlotStyleTransformer slotStyleTransformer, @NotNull TicketIdCtxTransformer ticketIdCtxTransformer, @NotNull c cVar, @NotNull DealDateInfoDisplayTypeTransformer dealDateInfoDisplayTypeTransformer) {
        slotStyleTransformer.getClass();
        ticketIdCtxTransformer.getClass();
        cVar.getClass();
        dealDateInfoDisplayTypeTransformer.getClass();
        this.slotStyleTransformer = slotStyleTransformer;
        this.ticketIdCtxTransformer = ticketIdCtxTransformer;
        this.textInfoV2Transformer = cVar;
        this.combineInventoryDisplayTypeTransformer = dealDateInfoDisplayTypeTransformer;
    }

    private final List<SlotGroups> getSlotGroups(DealDateInfo date) {
        TextInfo textInfo;
        TextInfo textInfo2;
        ToggleTextOption collapse_option;
        ToggleTextOption expand_option;
        List<SlotGroup> slot_groups = date.getSlot_groups();
        ArrayList arrayList = new ArrayList(b0.q(slot_groups, 10));
        for (SlotGroup slotGroup : slot_groups) {
            String title = slotGroup.getTitle();
            String subtitle = slotGroup.getSubtitle();
            String icon_url = slotGroup.getIcon_url();
            int id = slotGroup.getId();
            boolean is_slot_group_expanded = slotGroup.getIs_slot_group_expanded();
            int available_inventory_count = slotGroup.getAvailable_inventory_count();
            String available_inventory_text = slotGroup.getAvailable_inventory_text();
            Styles slot_styles = date.getSlot_styles();
            if (slot_styles == null) {
                slot_styles = new Styles(null, null, null, null, 15, null);
            }
            List<TimeSlot> slotsForGroup = getSlotsForGroup(slotGroup, slot_styles);
            Limiter limiter_info = slotGroup.getLimiter_info();
            int max_items = limiter_info != null ? limiter_info.getMax_items() : 0;
            c cVar = this.textInfoV2Transformer;
            Limiter limiter_info2 = slotGroup.getLimiter_info();
            if (limiter_info2 == null || (expand_option = limiter_info2.getExpand_option()) == null || (textInfo = expand_option.getText()) == null) {
                textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(textInfo);
            c cVar2 = this.textInfoV2Transformer;
            Limiter limiter_info3 = slotGroup.getLimiter_info();
            if (limiter_info3 == null || (collapse_option = limiter_info3.getCollapse_option()) == null || (textInfo2 = collapse_option.getText()) == null) {
                textInfo2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            arrayList.add(new SlotGroups(title, subtitle, icon_url, id, is_slot_group_expanded, available_inventory_count, available_inventory_text, slotsForGroup, new TextLimiterInternal(null, max_items, null, textInfoV2, (TextInfoV2) cVar2.transform(textInfo2))));
        }
        return arrayList;
    }

    private final List<TimeSlot> getSlotsForGroup(SlotGroup slotsGroup, Styles slotStyles) {
        String info;
        TextInfo text;
        TextInfo text2;
        List<com.swiggy.presentation.dinersone.v1.TimeSlot> slots = slotsGroup.getSlots();
        ArrayList arrayList = new ArrayList(b0.q(slots, 10));
        for (com.swiggy.presentation.dinersone.v1.TimeSlot timeSlot : slots) {
            Map<String, SlotInfo> ticket_id_ctx = timeSlot.getTicket_id_ctx();
            LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(ticket_id_ctx.size()));
            Iterator<T> it = ticket_id_ctx.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), this.ticketIdCtxTransformer.transform((SlotInfo) entry.getValue()));
            }
            int id = timeSlot.getId();
            String time = timeSlot.getTime();
            String title = slotsGroup.getTitle();
            String strValueOf = String.valueOf(timeSlot.getSlot_time());
            String sub_text = timeSlot.getSub_text();
            int available_inventory_count = timeSlot.getAvailable_inventory_count();
            SlotStylesData slotStylesDataTransform = this.slotStyleTransformer.transform(slotStyles);
            ContentBlock title2 = timeSlot.getTitle();
            if (title2 == null || (text2 = title2.getText()) == null || (info = text2.getInfo()) == null) {
                info = "";
            }
            ContentBlock title3 = timeSlot.getTitle();
            String color = (title3 == null || (text = title3.getText()) == null) ? null : text.getColor();
            arrayList.add(new TimeSlot(id, time, title, strValueOf, sub_text, available_inventory_count, slotStylesDataTransform, new InventoryTextInfo(info, null, null, color == null ? "" : color, null, 22, null), linkedHashMap, timeSlot.getIs_default_selected()));
        }
        return arrayList;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DealDateInfoInternal transform(@NotNull DealDateInfo t) {
        t.getClass();
        if (Intrinsics.e(t, new DealDateInfo(null, null, 0, null, 0L, null, null, null, null, null, null, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null))) {
            return null;
        }
        return new DealDateInfoInternal(t.getDay(), t.getDate(), t.getTime(), t.getSubtext(), t.getAvailable_inventory_count(), getSlotGroups(t), this.combineInventoryDisplayTypeTransformer.transform(t.getDate_display_type()), t.getMonth());
    }
}
