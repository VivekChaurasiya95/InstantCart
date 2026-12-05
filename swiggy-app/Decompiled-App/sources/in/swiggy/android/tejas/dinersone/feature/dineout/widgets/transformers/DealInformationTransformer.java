package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.Deal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Badge;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.ButtonTypeData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineCashPrice;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Status;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BA\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001e¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DealInformationTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/Deal;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/BadgeDataTransformer;", "badgeTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "dineCashPriceTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/BadgeDataTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "status", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Status;", "mapStatus", "(Lcom/swiggy/presentation/food/v2/Deal$Status;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Status;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "button", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/ButtonTypeData;", "mapButtonType", "(Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/ButtonTypeData;", "t", "transform", "(Lcom/swiggy/presentation/food/v2/Deal;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/BadgeDataTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/transformers/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealInformationTransformer implements c {

    @NotNull
    private final BadgeDataTransformer badgeTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c dineCashPriceTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public DealInformationTransformer(@NotNull BadgeDataTransformer badgeDataTransformer, @NotNull c cVar, @NotNull g gVar, @NotNull c cVar2) {
        badgeDataTransformer.getClass();
        cVar.getClass();
        gVar.getClass();
        cVar2.getClass();
        this.badgeTransformer = badgeDataTransformer;
        this.ctaTransformer = cVar;
        this.textInfoV2Transformer = gVar;
        this.dineCashPriceTransformer = cVar2;
    }

    private final ButtonTypeData mapButtonType(Deal.Button.ButtonType button) {
        if (Intrinsics.e(button, Deal.Button.ButtonType.BUTTON_TYPE_SUPER.INSTANCE)) {
            return ButtonTypeData.BUTTON_TYPE_SUPER;
        }
        if (Intrinsics.e(button, Deal.Button.ButtonType.BUTTON_TYPE_ADD.INSTANCE)) {
            return ButtonTypeData.BUTTON_TYPE_ADD;
        }
        if (Intrinsics.e(button, Deal.Button.ButtonType.BUTTON_TYPE_ADD_SMALL.INSTANCE)) {
            return ButtonTypeData.BUTTON_TYPE_ADD_SMALL;
        }
        if (Intrinsics.e(button, Deal.Button.ButtonType.BUTTON_TYPE_ADD_XS.INSTANCE)) {
            return ButtonTypeData.BUTTON_TYPE_ADD_XS;
        }
        return Intrinsics.e(button, Deal.Button.ButtonType.BUTTON_TYPE_GET.INSTANCE) ? ButtonTypeData.BUTTON_TYPE_GET : ButtonTypeData.BUTTON_TYPE_INVALID;
    }

    private final Status mapStatus(Deal.Status status) {
        if (Intrinsics.e(status, Deal.Status.STATUS_OOS.INSTANCE)) {
            return Status.STATUS_OOS;
        }
        if (Intrinsics.e(status, Deal.Status.STATUS_UPCOMING.INSTANCE)) {
            return Status.STATUS_UPCOMING;
        }
        if (Intrinsics.e(status, Deal.Status.STATUS_IN_STOCK.INSTANCE)) {
            return Status.STATUS_IN_STOCK;
        }
        if (Intrinsics.e(status, Deal.Status.STATUS_ACTIVE.INSTANCE)) {
            return Status.STATUS_ACTIVE;
        }
        if (Intrinsics.e(status, Deal.Status.STATUS_REDEEMED.INSTANCE)) {
            return Status.STATUS_REDEEMED;
        }
        if (Intrinsics.e(status, Deal.Status.STATUS_EXPIRED.INSTANCE)) {
            return Status.STATUS_EXPIRED;
        }
        return Intrinsics.e(status, Deal.Status.STATUS_EXPIRING_SOON.INSTANCE) ? Status.STATUS_EXPIRING_SOON : Status.STATUS_INVALID;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DealInformation transform(@NotNull Deal t) {
        Deal.Rule.Inventory inventory;
        Deal.Button.ButtonType type;
        Cta cta;
        TextInfo subtitle;
        TextInfo title;
        t.getClass();
        if (Intrinsics.e(t, new Deal(null, null, null, null, null, null, null, null, null, null, 1023, null))) {
            return null;
        }
        Deal.Badge badge = (Deal.Badge) CollectionsKt.firstOrNull(t.getBadges());
        Badge badgeTransform = badge != null ? this.badgeTransformer.transform(badge) : null;
        Deal.Rule rule = t.getRule();
        if (rule == null || (inventory = rule.getInventory_rule()) == null) {
            inventory = new Deal.Rule.Inventory(0, 0, null, null, null, 31, null);
        }
        String id = t.getId();
        Deal.Price price = t.getPrice();
        Integer numValueOf = Integer.valueOf(price != null ? price.getMrp() : 0);
        Deal.Price price2 = t.getPrice();
        Integer numValueOf2 = Integer.valueOf(price2 != null ? price2.getOffer_price() : 0);
        int min_allowed = inventory.getMin_allowed();
        int max_allowed = inventory.getMax_allowed();
        String min_warning = inventory.getMin_warning();
        String max_warning = inventory.getMax_warning();
        Status statusMapStatus = mapStatus(t.getStatus());
        Deal.Button button = t.getButton();
        if (button == null || (type = button.getType()) == null) {
            type = Deal.Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE;
        }
        ButtonTypeData buttonTypeDataMapButtonType = mapButtonType(type);
        c cVar = this.ctaTransformer;
        Deal.Button button2 = t.getButton();
        if (button2 == null || (cta = button2.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        Deal.TnC tnc = t.getTnc();
        String bg_colour = tnc != null ? tnc.getBg_colour() : null;
        if (bg_colour == null) {
            bg_colour = "";
        }
        String str = bg_colour;
        g gVar = this.textInfoV2Transformer;
        Deal.TnC tnc2 = t.getTnc();
        TextInfoV2 textInfoV2Transform = gVar.transform((tnc2 == null || (title = tnc2.getTitle()) == null) ? new TextInfo(null, null, null, false, null, null, null, 127, null) : title);
        g gVar2 = this.textInfoV2Transformer;
        Deal.TnC tnc3 = t.getTnc();
        TextInfoV2 textInfoV2Transform2 = gVar2.transform((tnc3 == null || (subtitle = tnc3.getSubtitle()) == null) ? new TextInfo(null, null, null, false, null, null, null, 127, null) : subtitle);
        Deal.StatusComm status_comm = t.getStatus_comm();
        String text = status_comm != null ? status_comm.getText() : null;
        Deal.StatusComm status_comm2 = t.getStatus_comm();
        String text_color = status_comm2 != null ? status_comm2.getText_color() : null;
        Deal.StatusComm status_comm3 = t.getStatus_comm();
        String icon = status_comm3 != null ? status_comm3.getIcon() : null;
        c cVar2 = this.dineCashPriceTransformer;
        Deal.DineCashPrice dinecash_price = t.getDinecash_price();
        if (dinecash_price == null) {
            dinecash_price = new Deal.DineCashPrice(null, null, null, null, 15, null);
        }
        return new DealInformation(id, numValueOf, numValueOf2, min_allowed, max_allowed, min_warning, max_warning, badgeTransform, statusMapStatus, buttonTypeDataMapButtonType, cta2, str, textInfoV2Transform, textInfoV2Transform2, text, text_color, icon, (DineCashPrice) cVar2.transform(dinecash_price));
    }
}
