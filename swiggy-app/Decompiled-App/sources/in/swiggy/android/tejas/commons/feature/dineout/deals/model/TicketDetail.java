package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.MinMaxCover;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0012HÆ\u0003J\t\u00106\u001a\u00020\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0097\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0012HÖ\u0001J\t\u0010>\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001b¨\u0006?"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/TicketDetail;", "", "offer", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DineoutOffer;", "viewMenu", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "inventoryDetails", "menuImageList", "", "", "displayFee", "strikethroughFee", "minMaxCover", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/MinMaxCover;", "dealCategory", "dealNote", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealNote;", "discountPercentage", "", "ticketId", "secondarySubtext", "reminderNote", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DineoutOffer;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/MinMaxCover;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealNote;IILin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;)V", "getOffer", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DineoutOffer;", "getViewMenu", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "getInventoryDetails", "getMenuImageList", "()Ljava/util/List;", "getDisplayFee", "()Ljava/lang/String;", "getStrikethroughFee", "getMinMaxCover", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/MinMaxCover;", "getDealCategory", "getDealNote", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealNote;", "getDiscountPercentage", "()I", "getTicketId", "getSecondarySubtext", "getReminderNote", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TicketDetail {

    @NotNull
    private final String dealCategory;

    @NotNull
    private final DealNote dealNote;
    private final int discountPercentage;

    @NotNull
    private final String displayFee;

    @NotNull
    private final InventoryTextInfo inventoryDetails;
    private final List<String> menuImageList;

    @NotNull
    private final MinMaxCover minMaxCover;

    @NotNull
    private final DineoutOffer offer;
    private final InventoryTextInfo reminderNote;
    private final InventoryTextInfo secondarySubtext;

    @NotNull
    private final String strikethroughFee;
    private final int ticketId;

    @NotNull
    private final InventoryTextInfo viewMenu;

    public TicketDetail(@NotNull DineoutOffer dineoutOffer, @NotNull InventoryTextInfo inventoryTextInfo, @NotNull InventoryTextInfo inventoryTextInfo2, List<String> list, @NotNull String str, @NotNull String str2, @NotNull MinMaxCover minMaxCover, @NotNull String str3, @NotNull DealNote dealNote, int i2, int i3, InventoryTextInfo inventoryTextInfo3, InventoryTextInfo inventoryTextInfo4) {
        dineoutOffer.getClass();
        inventoryTextInfo.getClass();
        inventoryTextInfo2.getClass();
        str.getClass();
        str2.getClass();
        minMaxCover.getClass();
        str3.getClass();
        dealNote.getClass();
        this.offer = dineoutOffer;
        this.viewMenu = inventoryTextInfo;
        this.inventoryDetails = inventoryTextInfo2;
        this.menuImageList = list;
        this.displayFee = str;
        this.strikethroughFee = str2;
        this.minMaxCover = minMaxCover;
        this.dealCategory = str3;
        this.dealNote = dealNote;
        this.discountPercentage = i2;
        this.ticketId = i3;
        this.secondarySubtext = inventoryTextInfo3;
        this.reminderNote = inventoryTextInfo4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TicketDetail copy$default(TicketDetail ticketDetail, DineoutOffer dineoutOffer, InventoryTextInfo inventoryTextInfo, InventoryTextInfo inventoryTextInfo2, List list, String str, String str2, MinMaxCover minMaxCover, String str3, DealNote dealNote, int i2, int i3, InventoryTextInfo inventoryTextInfo3, InventoryTextInfo inventoryTextInfo4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            dineoutOffer = ticketDetail.offer;
        }
        return ticketDetail.copy(dineoutOffer, (i4 & 2) != 0 ? ticketDetail.viewMenu : inventoryTextInfo, (i4 & 4) != 0 ? ticketDetail.inventoryDetails : inventoryTextInfo2, (i4 & 8) != 0 ? ticketDetail.menuImageList : list, (i4 & 16) != 0 ? ticketDetail.displayFee : str, (i4 & 32) != 0 ? ticketDetail.strikethroughFee : str2, (i4 & 64) != 0 ? ticketDetail.minMaxCover : minMaxCover, (i4 & 128) != 0 ? ticketDetail.dealCategory : str3, (i4 & 256) != 0 ? ticketDetail.dealNote : dealNote, (i4 & 512) != 0 ? ticketDetail.discountPercentage : i2, (i4 & 1024) != 0 ? ticketDetail.ticketId : i3, (i4 & Barcode.FORMAT_PDF417) != 0 ? ticketDetail.secondarySubtext : inventoryTextInfo3, (i4 & 4096) != 0 ? ticketDetail.reminderNote : inventoryTextInfo4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DineoutOffer getOffer() {
        return this.offer;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getDiscountPercentage() {
        return this.discountPercentage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getTicketId() {
        return this.ticketId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final InventoryTextInfo getSecondarySubtext() {
        return this.secondarySubtext;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final InventoryTextInfo getReminderNote() {
        return this.reminderNote;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InventoryTextInfo getViewMenu() {
        return this.viewMenu;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InventoryTextInfo getInventoryDetails() {
        return this.inventoryDetails;
    }

    public final List<String> component4() {
        return this.menuImageList;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayFee() {
        return this.displayFee;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStrikethroughFee() {
        return this.strikethroughFee;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MinMaxCover getMinMaxCover() {
        return this.minMaxCover;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DealNote getDealNote() {
        return this.dealNote;
    }

    @NotNull
    public final TicketDetail copy(@NotNull DineoutOffer offer, @NotNull InventoryTextInfo viewMenu, @NotNull InventoryTextInfo inventoryDetails, List<String> menuImageList, @NotNull String displayFee, @NotNull String strikethroughFee, @NotNull MinMaxCover minMaxCover, @NotNull String dealCategory, @NotNull DealNote dealNote, int discountPercentage, int ticketId, InventoryTextInfo secondarySubtext, InventoryTextInfo reminderNote) {
        offer.getClass();
        viewMenu.getClass();
        inventoryDetails.getClass();
        displayFee.getClass();
        strikethroughFee.getClass();
        minMaxCover.getClass();
        dealCategory.getClass();
        dealNote.getClass();
        return new TicketDetail(offer, viewMenu, inventoryDetails, menuImageList, displayFee, strikethroughFee, minMaxCover, dealCategory, dealNote, discountPercentage, ticketId, secondarySubtext, reminderNote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketDetail)) {
            return false;
        }
        TicketDetail ticketDetail = (TicketDetail) other;
        return Intrinsics.e(this.offer, ticketDetail.offer) && Intrinsics.e(this.viewMenu, ticketDetail.viewMenu) && Intrinsics.e(this.inventoryDetails, ticketDetail.inventoryDetails) && Intrinsics.e(this.menuImageList, ticketDetail.menuImageList) && Intrinsics.e(this.displayFee, ticketDetail.displayFee) && Intrinsics.e(this.strikethroughFee, ticketDetail.strikethroughFee) && Intrinsics.e(this.minMaxCover, ticketDetail.minMaxCover) && Intrinsics.e(this.dealCategory, ticketDetail.dealCategory) && Intrinsics.e(this.dealNote, ticketDetail.dealNote) && this.discountPercentage == ticketDetail.discountPercentage && this.ticketId == ticketDetail.ticketId && Intrinsics.e(this.secondarySubtext, ticketDetail.secondarySubtext) && Intrinsics.e(this.reminderNote, ticketDetail.reminderNote);
    }

    @NotNull
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    public final DealNote getDealNote() {
        return this.dealNote;
    }

    public final int getDiscountPercentage() {
        return this.discountPercentage;
    }

    @NotNull
    public final String getDisplayFee() {
        return this.displayFee;
    }

    @NotNull
    public final InventoryTextInfo getInventoryDetails() {
        return this.inventoryDetails;
    }

    public final List<String> getMenuImageList() {
        return this.menuImageList;
    }

    @NotNull
    public final MinMaxCover getMinMaxCover() {
        return this.minMaxCover;
    }

    @NotNull
    public final DineoutOffer getOffer() {
        return this.offer;
    }

    public final InventoryTextInfo getReminderNote() {
        return this.reminderNote;
    }

    public final InventoryTextInfo getSecondarySubtext() {
        return this.secondarySubtext;
    }

    @NotNull
    public final String getStrikethroughFee() {
        return this.strikethroughFee;
    }

    public final int getTicketId() {
        return this.ticketId;
    }

    @NotNull
    public final InventoryTextInfo getViewMenu() {
        return this.viewMenu;
    }

    public int hashCode() {
        int iHashCode = (this.inventoryDetails.hashCode() + ((this.viewMenu.hashCode() + (this.offer.hashCode() * 31)) * 31)) * 31;
        List<String> list = this.menuImageList;
        int iB = l.b(this.ticketId, l.b(this.discountPercentage, (this.dealNote.hashCode() + w.b((this.minMaxCover.hashCode() + w.b(w.b((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.displayFee), 31, this.strikethroughFee)) * 31, 31, this.dealCategory)) * 31, 31), 31);
        InventoryTextInfo inventoryTextInfo = this.secondarySubtext;
        int iHashCode2 = (iB + (inventoryTextInfo == null ? 0 : inventoryTextInfo.hashCode())) * 31;
        InventoryTextInfo inventoryTextInfo2 = this.reminderNote;
        return iHashCode2 + (inventoryTextInfo2 != null ? inventoryTextInfo2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        DineoutOffer dineoutOffer = this.offer;
        InventoryTextInfo inventoryTextInfo = this.viewMenu;
        InventoryTextInfo inventoryTextInfo2 = this.inventoryDetails;
        List<String> list = this.menuImageList;
        String str = this.displayFee;
        String str2 = this.strikethroughFee;
        MinMaxCover minMaxCover = this.minMaxCover;
        String str3 = this.dealCategory;
        DealNote dealNote = this.dealNote;
        int i2 = this.discountPercentage;
        int i3 = this.ticketId;
        InventoryTextInfo inventoryTextInfo3 = this.secondarySubtext;
        InventoryTextInfo inventoryTextInfo4 = this.reminderNote;
        StringBuilder sb = new StringBuilder("TicketDetail(offer=");
        sb.append(dineoutOffer);
        sb.append(", viewMenu=");
        sb.append(inventoryTextInfo);
        sb.append(", inventoryDetails=");
        sb.append(inventoryTextInfo2);
        sb.append(", menuImageList=");
        sb.append(list);
        sb.append(", displayFee=");
        a.z(sb, str, ", strikethroughFee=", str2, ", minMaxCover=");
        sb.append(minMaxCover);
        sb.append(", dealCategory=");
        sb.append(str3);
        sb.append(", dealNote=");
        sb.append(dealNote);
        sb.append(", discountPercentage=");
        sb.append(i2);
        sb.append(", ticketId=");
        sb.append(i3);
        sb.append(", secondarySubtext=");
        sb.append(inventoryTextInfo3);
        sb.append(", reminderNote=");
        sb.append(inventoryTextInfo4);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ TicketDetail(DineoutOffer dineoutOffer, InventoryTextInfo inventoryTextInfo, InventoryTextInfo inventoryTextInfo2, List list, String str, String str2, MinMaxCover minMaxCover, String str3, DealNote dealNote, int i2, int i3, InventoryTextInfo inventoryTextInfo3, InventoryTextInfo inventoryTextInfo4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(dineoutOffer, inventoryTextInfo, inventoryTextInfo2, list, str, str2, minMaxCover, str3, dealNote, i2, i3, inventoryTextInfo3, (i4 & 4096) != 0 ? null : inventoryTextInfo4);
    }
}
