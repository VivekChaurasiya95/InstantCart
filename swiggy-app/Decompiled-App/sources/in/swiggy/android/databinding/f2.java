package in.swiggy.android.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.textview.MaterialTextView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.view.quickfilter.QuickFilterChip;
import in.swiggy.android.dish.pdp.views.PdpFooterView;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.filterchip.active.ActiveChip;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.android.dls.filterchip.inline.InlineChip;
import in.swiggy.android.dls.filterchip.inline.MoreFilterChip;
import in.swiggy.android.dls.filterchip.inline.RecInlineChip;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Badge;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.ButtonTypeData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Category;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineCashPrice;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Status;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextIconData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VegClassifier;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VendorInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.bot.AIReviewSummaryEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemV2;
import in.swiggy.dls.do_component_kit.aireviewsummary.ui.AIReviewSummaryWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealGuestCountWidgetV2;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealTncWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidgetV2;
import in.swiggy.dls.do_component_kit.dineout.edp.ui.TicketPurchaseWidget;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.DineoutRestaurantHighlightWidget;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.DineoutRestaurantHighlightWidgetV2;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.TextInfoWidget;
import in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.GuestAndDateDropDownWidget;
import in.swiggy.dls.do_component_kit.pagesection.ui.PageSectionNavigatorWidget;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DineCashVoucherCardView;
import in.swiggy.dls.do_component_kit.vouchercard.ui.VoucherCardView;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;
import in.swiggy.dls.toing.componentkit.unavailableButton.UnavailableItemButtonToingVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 extends androidx.databinding.z {
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(androidx.databinding.g gVar, View view, int i2) {
        super(1, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                MaterialTextView materialTextView = (MaterialTextView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = materialTextView;
                this.x = -1L;
                materialTextView.setTag(null);
                K(view);
                t();
                break;
            case 2:
                AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = (AddItemButtonV2ToingVariant) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = addItemButtonV2ToingVariant;
                this.x = -1L;
                addItemButtonV2ToingVariant.setTag(null);
                K(view);
                t();
                break;
            case 3:
                DlsTextView dlsTextView = (DlsTextView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = dlsTextView;
                this.x = -1L;
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            case 4:
                PdpFooterView pdpFooterView = (PdpFooterView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = pdpFooterView;
                this.x = -1L;
                pdpFooterView.setTag(null);
                K(view);
                t();
                break;
            case 5:
                UnavailableItemButtonToingVariant unavailableItemButtonToingVariant = (UnavailableItemButtonToingVariant) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = unavailableItemButtonToingVariant;
                this.x = -1L;
                unavailableItemButtonToingVariant.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
                HorizontalMenuItemV2 horizontalMenuItemV2 = (HorizontalMenuItemV2) objArrX[1];
                LinearLayout linearLayout = (LinearLayout) objArrX[0];
                super(2, view, gVar);
                this.y = horizontalMenuItemV2;
                this.x = -1L;
                horizontalMenuItemV2.setTag(null);
                linearLayout.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 2, null, null);
                HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) objArrX2[1];
                LinearLayout linearLayout2 = (LinearLayout) objArrX2[0];
                super(2, view, gVar);
                this.y = horizontalMenuItem;
                this.x = -1L;
                horizontalMenuItem.setTag(null);
                linearLayout2.setTag(null);
                K(view);
                t();
                break;
            case 8:
                DlsTextView dlsTextView2 = (DlsTextView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = dlsTextView2;
                this.x = -1L;
                dlsTextView2.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                ComposeView composeView = (ComposeView) objArrX3[0];
                this.z = composeView;
                composeView.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX4 = androidx.databinding.z.x(gVar, view, 2, null, null);
                FrameLayout frameLayout = (FrameLayout) objArrX4[0];
                BuyDealDateSlotWidgetV2 buyDealDateSlotWidgetV2 = (BuyDealDateSlotWidgetV2) objArrX4[1];
                super(1, view, gVar);
                this.y = buyDealDateSlotWidgetV2;
                this.x = -1L;
                frameLayout.setTag(null);
                buyDealDateSlotWidgetV2.setTag(null);
                K(view);
                t();
                break;
            case 11:
                BuyDealTncWidget buyDealTncWidget = (BuyDealTncWidget) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = buyDealTncWidget;
                this.x = -1L;
                buyDealTncWidget.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX5 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                GuestAndDateDropDownWidget guestAndDateDropDownWidget = (GuestAndDateDropDownWidget) objArrX5[0];
                this.z = guestAndDateDropDownWidget;
                guestAndDateDropDownWidget.setTag(null);
                K(view);
                t();
                break;
            case 13:
                Object[] objArrX6 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                BuyDealGuestCountWidgetV2 buyDealGuestCountWidgetV2 = (BuyDealGuestCountWidgetV2) objArrX6[0];
                this.z = buyDealGuestCountWidgetV2;
                buyDealGuestCountWidgetV2.setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX7 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                AIReviewSummaryWidget aIReviewSummaryWidget = (AIReviewSummaryWidget) objArrX7[0];
                this.z = aIReviewSummaryWidget;
                aIReviewSummaryWidget.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX8 = androidx.databinding.z.x(gVar, view, 2, null, null);
                PageSectionNavigatorWidget pageSectionNavigatorWidget = (PageSectionNavigatorWidget) objArrX8[1];
                super(2, view, gVar);
                this.y = pageSectionNavigatorWidget;
                this.x = -1L;
                ((FrameLayout) objArrX8[0]).setTag(null);
                pageSectionNavigatorWidget.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX9 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                DineoutRestaurantHighlightWidgetV2 dineoutRestaurantHighlightWidgetV2 = (DineoutRestaurantHighlightWidgetV2) objArrX9[0];
                this.z = dineoutRestaurantHighlightWidgetV2;
                dineoutRestaurantHighlightWidgetV2.setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX10 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                DineoutRestaurantHighlightWidget dineoutRestaurantHighlightWidget = (DineoutRestaurantHighlightWidget) objArrX10[0];
                this.z = dineoutRestaurantHighlightWidget;
                dineoutRestaurantHighlightWidget.setTag(null);
                K(view);
                t();
                break;
            case 18:
                Object[] objArrX11 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                TextInfoWidget textInfoWidget = (TextInfoWidget) objArrX11[0];
                this.z = textInfoWidget;
                textInfoWidget.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX12 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(2, view, gVar);
                this.x = -1L;
                TicketPurchaseWidget ticketPurchaseWidget = (TicketPurchaseWidget) objArrX12[0];
                this.z = ticketPurchaseWidget;
                ticketPurchaseWidget.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX13 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                DineCashVoucherCardView dineCashVoucherCardView = (DineCashVoucherCardView) objArrX13[0];
                this.z = dineCashVoucherCardView;
                dineCashVoucherCardView.setTag(null);
                K(view);
                t();
                break;
            case 21:
                Object[] objArrX14 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                VoucherCardView voucherCardView = (VoucherCardView) objArrX14[0];
                this.z = voucherCardView;
                voucherCardView.setTag(null);
                K(view);
                t();
                break;
            case 22:
                Object[] objArrX15 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ActiveChip activeChip = (ActiveChip) objArrX15[0];
                this.z = activeChip;
                activeChip.setTag(null);
                K(view);
                t();
                break;
            case 23:
                Object[] objArrX16 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ActiveChip activeChip2 = (ActiveChip) objArrX16[0];
                this.z = activeChip2;
                activeChip2.setTag(null);
                K(view);
                t();
                break;
            case 24:
                Object[] objArrX17 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                InlineChip inlineChip = (InlineChip) objArrX17[0];
                this.z = inlineChip;
                inlineChip.setTag(null);
                K(view);
                t();
                break;
            case 25:
                MoreFilterChip moreFilterChip = (MoreFilterChip) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = moreFilterChip;
                this.x = -1L;
                moreFilterChip.setTag(null);
                K(view);
                t();
                break;
            case 26:
                Object[] objArrX18 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                RecInlineChip recInlineChip = (RecInlineChip) objArrX18[0];
                this.z = recInlineChip;
                recInlineChip.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object[] objArrX19 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                DropdownChip dropdownChip = (DropdownChip) objArrX19[0];
                this.z = dropdownChip;
                dropdownChip.setTag(null);
                K(view);
                t();
                break;
            case 28:
                Object[] objArrX20 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                QuickFilterChip quickFilterChip = (QuickFilterChip) objArrX20[0];
                this.z = quickFilterChip;
                quickFilterChip.setTag(null);
                K(view);
                t();
                break;
            case 29:
                Object[] objArrX21 = androidx.databinding.z.x(gVar, view, 2, null, null);
                ComposeView composeView2 = (ComposeView) objArrX21[1];
                super(0, view, gVar);
                this.y = composeView2;
                this.x = -1L;
                composeView2.setTag(null);
                ((FrameLayout) objArrX21[0]).setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX22 = androidx.databinding.z.x(gVar, view, 1, null, null);
                this.x = -1L;
                RecyclerView recyclerView = (RecyclerView) objArrX22[0];
                this.z = recyclerView;
                recyclerView.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:67:0x012e  */
    private final void Z() {
        long j2;
        int i2;
        in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.b bVar;
        int rows;
        int i3;
        CornerRadius cornerRadius;
        Padding widgetPadding;
        WidgetBorderStyle borderStyle;
        WidgetBorder top;
        WidgetBorderStyle borderStyle2;
        WidgetBorder top2;
        boolean z;
        boolean z2;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c cVar;
        int i4;
        int iD;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c cVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c) this.y;
        int i5 = ((j2 & 3) > 0L ? 1 : ((j2 & 3) == 0L ? 0 : -1));
        if (i5 == 0 || cVar2 == null) {
            i2 = i5;
            bVar = null;
        } else {
            RestaurantHighlightsData restaurantHighlightsData = cVar2.f46869a;
            List<TextIconData> contents = restaurantHighlightsData.getContents();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(contents, 10));
            for (TextIconData textIconData : contents) {
                FavouriteItemStyle iconDimension = textIconData.getIconDimension();
                in.swiggy.android.listingkit.utils.c cVar3 = new in.swiggy.android.listingkit.utils.c(cVar2.F0(), iconDimension != null ? iconDimension.getWidth() : null, iconDimension != null ? iconDimension.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                String info = textIconData.getInfo();
                String icon = textIconData.getIcon();
                in.swiggy.android.commonsui.utils.dls.j jVar = cVar2.f46870c;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                BusinessLine businessLine = cVar2.b;
                BusinessLine businessLine2 = BusinessLine.Dineout;
                int iC = 0;
                if (businessLine != businessLine2) {
                    z = false;
                } else {
                    in.swiggy.android.apputils.d0 d0Var = cVar2.f46873f;
                    if (d0Var == null) {
                        Intrinsics.l("themeManager");
                        throw null;
                    }
                    if (d0Var.i()) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (cVar2.b != businessLine2) {
                    z2 = false;
                } else {
                    in.swiggy.android.apputils.d0 d0Var2 = cVar2.f46873f;
                    if (d0Var2 == null) {
                        Intrinsics.l("themeManager");
                        throw null;
                    }
                    if (d0Var2.i()) {
                        in.swiggy.android.apputils.d0 d0Var3 = cVar2.f46873f;
                        if (d0Var3 == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        if (d0Var3.h()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                }
                in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, null, null, z, z2, 190);
                in.swiggy.android.commonsui.utils.dls.i iVar = cVar2.f46871d;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                icon.getClass();
                try {
                    if (StringsKt.K(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        cVar = cVar2;
                        try {
                            i4 = i5;
                            try {
                                icon = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            i4 = i5;
                        }
                        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(icon, aVarA, gVarC);
                        DoTextInfoV2 doTextInfoV2C = in.swiggy.android.apputils.g0.c(textIconData.getTitle());
                        DoTextInfoV2 doTextInfoV2C2 = in.swiggy.android.apputils.g0.c(textIconData.getSubtitle());
                        if (cVar3.d() < 0) {
                            iD = 0;
                        } else {
                            iD = cVar3.d();
                        }
                        if (cVar3.c() < 0) {
                            iC = cVar3.c();
                        }
                        arrayList.add(new in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.d(info, eVar, doTextInfoV2C, doTextInfoV2C2, new in.swiggy.dls.common_component_kit.model.g(iD, iC)));
                        cVar2 = cVar;
                        i5 = i4;
                    } else {
                        cVar = cVar2;
                    }
                } catch (Exception unused3) {
                }
                i4 = i5;
                in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(icon, aVarA, gVarC);
                DoTextInfoV2 doTextInfoV2C3 = in.swiggy.android.apputils.g0.c(textIconData.getTitle());
                DoTextInfoV2 doTextInfoV2C4 = in.swiggy.android.apputils.g0.c(textIconData.getSubtitle());
                if (cVar3.d() < 0) {
                    iD = 0;
                } else {
                    iD = cVar3.d();
                }
                if (cVar3.c() < 0) {
                    iC = cVar3.c();
                }
                arrayList.add(new in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.d(info, eVar2, doTextInfoV2C3, doTextInfoV2C4, new in.swiggy.dls.common_component_kit.model.g(iD, iC)));
                cVar2 = cVar;
                i5 = i4;
            }
            in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c cVar4 = cVar2;
            i2 = i5;
            GridLayout layout = restaurantHighlightsData.getLayout();
            if (layout != null) {
                rows = layout.getRows();
                if (rows == 0) {
                    rows = 1;
                }
            } else {
                rows = 2;
            }
            GridLayout layout2 = restaurantHighlightsData.getLayout();
            if (layout2 != null) {
                int columns = layout2.getColumns();
                i3 = columns == 0 ? 1 : columns;
            } else {
                i3 = 3;
            }
            GridLayout layout3 = restaurantHighlightsData.getLayout();
            CardThemeColor cardThemeColorA = in.swiggy.android.dlsutils.a.a(layout3 != null ? layout3.getBackgroundColor() : null, CardThemeColor.COLOR_BACKGROUND_SECONDARY_ALPHA);
            GridLayout layout4 = restaurantHighlightsData.getLayout();
            CardThemeColor cardThemeColorA2 = in.swiggy.android.dlsutils.a.a((layout4 == null || (borderStyle2 = layout4.getBorderStyle()) == null || (top2 = borderStyle2.getTop()) == null) ? null : top2.getColor(), CardThemeColor.COLOR_BACKGROUND_DISABLED);
            GridLayout layout5 = restaurantHighlightsData.getLayout();
            int iB = kotlin.math.c.b(in.swiggy.android.utils.k.d((layout5 == null || (borderStyle = layout5.getBorderStyle()) == null || (top = borderStyle.getTop()) == null) ? 0.0f : top.getHeight(), cVar4.F0()));
            GridLayout layout6 = restaurantHighlightsData.getLayout();
            in.swiggy.dls.common_component_kit.model.l lVar = (layout6 == null || (widgetPadding = layout6.getWidgetPadding()) == null) ? new in.swiggy.dls.common_component_kit.model.l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15) : new in.swiggy.dls.common_component_kit.model.l(in.swiggy.android.utils.k.d(widgetPadding.getLeft(), cVar4.F0()), in.swiggy.android.utils.k.d(widgetPadding.getTop(), cVar4.F0()), in.swiggy.android.utils.k.d(widgetPadding.getRight(), cVar4.F0()), in.swiggy.android.utils.k.d(widgetPadding.getBottom(), cVar4.F0()));
            GridLayout layout7 = restaurantHighlightsData.getLayout();
            bVar = new in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.b(arrayList, rows, i3, cardThemeColorA, cardThemeColorA2, iB, lVar, (layout7 == null || (cornerRadius = layout7.getCornerRadius()) == null) ? new in.swiggy.dls.common_component_kit.model.CornerRadius(null, null, null, null) : new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(in.swiggy.android.utils.k.d(cornerRadius.getTopLeft(), cVar4.F0())), Float.valueOf(in.swiggy.android.utils.k.d(cornerRadius.getTopRight(), cVar4.F0())), Float.valueOf(in.swiggy.android.utils.k.d(cornerRadius.getBottomLeft(), cVar4.F0())), Float.valueOf(in.swiggy.android.utils.k.d(cornerRadius.getBottomRight(), cVar4.F0()))));
        }
        if (i2 != 0) {
            ((DineoutRestaurantHighlightWidgetV2) this.z).setDataModel(bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018b  */
    /* JADX WARN: Code duplicated, block: B:101:0x018e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0191  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v3, types: [in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [in.swiggy.dls.componentkit.dineout.rdp.datamodel.a] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r24v0, types: [in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c] */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Float] */
    private final void a0() throws Throwable {
        long j2;
        in.swiggy.dls.componentkit.dineout.rdp.datamodel.b bVar;
        Throwable th;
        ArrayList arrayList;
        int iT;
        int iM0;
        int i2;
        ThemeInfo defaultMode;
        Object objE;
        ThemeType themeType;
        in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c cVar;
        ?? r24;
        ?? ValueOf;
        ?? ValueOf2;
        ?? ValueOf3;
        ?? ValueOf4;
        int iT2;
        int i3;
        ThemeInfo darkMode;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        ?? r0 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e) this.y;
        int i4 = ((j2 & 3) > 0L ? 1 : ((j2 & 3) == 0L ? 0 : -1));
        if (i4 == 0 || r0 == 0) {
            i4 = i4;
            bVar = null;
        } else {
            BusinessLine businessLine = r0.f46877d;
            TextInfoWidgetData textInfoWidgetData = r0.f46875a;
            in.swiggy.android.apputils.d0 d0Var = r0.f46886m;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            ThemeType themeTypeE = d0Var.e(businessLine, null, r0.f46878e);
            boolean z = businessLine == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(themeTypeE);
            DoTextInfoV2 doTextInfoV2A = in.swiggy.android.doutils.f.a(textInfoWidgetData.getDescription());
            DoTextInfoV2 doTextInfoV2A2 = in.swiggy.android.doutils.f.a(textInfoWidgetData.getTitle());
            in.swiggy.android.dls.imageloading.e eVarF0 = r0.F0(textInfoWidgetData.getImageUrl());
            CTA cta = textInfoWidgetData.getCta();
            String link = cta != null ? cta.getLink() : null;
            in.swiggy.android.dls.imageloading.e eVarF1 = r0.F0(textInfoWidgetData.getIconUrl());
            List<TextLimiterInternal> textContainers = textInfoWidgetData.getTextContainers();
            if (textContainers != null) {
                List<TextLimiterInternal> list = textContainers;
                th = null;
                arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(in.swiggy.android.apputils.g0.i((TextLimiterInternal) it.next()));
                }
            } else {
                th = null;
                arrayList = null;
            }
            HashMap<String, String> metaInfoMap = textInfoWidgetData.getMetaInfoMap();
            boolean hideSeparator = textInfoWidgetData.getHideSeparator();
            if (in.swiggy.android.menu.header.s.w(themeTypeE)) {
                WidgetTheme widgetTheme = textInfoWidgetData.getWidgetTheme();
                ?? backgroundColor = (widgetTheme == null || (darkMode = widgetTheme.getDarkMode()) == null) ? th : darkMode.getBackgroundColor();
                if (businessLine == BusinessLine.Dineout) {
                    in.swiggy.android.mvvm.services.k kVarI0 = r0.I0();
                    int i5 = in.swiggy.android.dls.f.canvasSecondary;
                    int i6 = themeTypeE == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeE.ordinal()];
                    if (i6 == 1) {
                        i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                    } else if (i6 != 2) {
                        i3 = i6 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        i3 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    }
                    iT2 = kVarI0.t(i5, i3);
                } else {
                    i4 = i4;
                    iT2 = -16777216;
                }
                iM0 = r0.M0(themeTypeE, backgroundColor, iT2);
            } else {
                i4 = i4;
                WidgetTheme widgetTheme2 = textInfoWidgetData.getWidgetTheme();
                ?? backgroundColor2 = (widgetTheme2 == null || (defaultMode = widgetTheme2.getDefaultMode()) == null) ? th : defaultMode.getBackgroundColor();
                if (businessLine == BusinessLine.Dineout) {
                    in.swiggy.android.mvvm.services.k kVarI1 = r0.I0();
                    int i7 = in.swiggy.android.dls.f.canvasSecondary;
                    int i8 = themeTypeE == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeE.ordinal()];
                    if (i8 == 1) {
                        i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                    } else if (i8 != 2) {
                        i2 = i8 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    }
                    iT = kVarI1.t(i7, i2);
                } else {
                    iT = -1;
                }
                iM0 = r0.M0(themeTypeE, backgroundColor2, iT);
            }
            AdditionalInfoData additionalInfo = textInfoWidgetData.getAdditionalInfo();
            if (additionalInfo != null) {
                in.swiggy.android.commonsui.utils.dls.j jVar = r0.f46880g;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw th;
                }
                objE = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.E(additionalInfo, jVar, new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.d(r0, 0));
            } else {
                objE = th;
            }
            if (in.swiggy.android.menu.header.s.w(themeTypeE)) {
                WidgetTheme widgetTheme3 = textInfoWidgetData.getWidgetTheme();
                ?? darkMode2 = widgetTheme3 != null ? widgetTheme3.getDarkMode() : th;
                ?? themeType2 = darkMode2 != 0 ? darkMode2.getThemeType() : th;
                int i9 = themeType2 != 0 ? in.swiggy.android.dlsutils.g.f45339a[themeType2.ordinal()] : -1;
                if (i9 == 1) {
                    themeType = ThemeType.LIGHT;
                } else if (i9 != 2) {
                    themeType = ThemeType.DEFAULT;
                } else {
                    themeType = ThemeType.DARK;
                }
            } else {
                WidgetTheme widgetTheme4 = textInfoWidgetData.getWidgetTheme();
                ?? defaultMode2 = widgetTheme4 != null ? widgetTheme4.getDefaultMode() : th;
                ?? themeType3 = defaultMode2 != 0 ? defaultMode2.getThemeType() : th;
                int i10 = themeType3 != 0 ? in.swiggy.android.dlsutils.g.f45339a[themeType3.ordinal()] : -1;
                if (i10 == 1) {
                    themeType = ThemeType.LIGHT;
                } else if (i10 != 2) {
                    themeType = ThemeType.DEFAULT;
                } else {
                    themeType = ThemeType.DARK;
                }
            }
            ThemeType themeType4 = themeType;
            TextLimiterInternal descriptionWithLimiter = textInfoWidgetData.getDescriptionWithLimiter();
            ?? I = descriptionWithLimiter != null ? in.swiggy.android.apputils.g0.i(descriptionWithLimiter) : th;
            if (textInfoWidgetData.getHasPadding()) {
                PaddingInfo padding = textInfoWidgetData.getPadding();
                if (padding != null) {
                    Float top = padding.getTop();
                    if (top != null) {
                        float fFloatValue = top.floatValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = r0.f46884k;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw th;
                        }
                        ValueOf = Float.valueOf(in.swiggy.android.utils.k.d(fFloatValue, cVar2));
                    } else {
                        ValueOf = th;
                    }
                    Float bottom = padding.getBottom();
                    if (bottom != null) {
                        float fFloatValue2 = bottom.floatValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = r0.f46884k;
                        if (cVar3 == null) {
                            Intrinsics.l("contextService");
                            throw th;
                        }
                        ValueOf2 = Float.valueOf(in.swiggy.android.utils.k.d(fFloatValue2, cVar3));
                    } else {
                        ValueOf2 = th;
                    }
                    Float start = padding.getStart();
                    if (start != null) {
                        float fFloatValue3 = start.floatValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = r0.f46884k;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw th;
                        }
                        ValueOf3 = Float.valueOf(in.swiggy.android.utils.k.d(fFloatValue3, cVar4));
                    } else {
                        ValueOf3 = th;
                    }
                    Float end = padding.getEnd();
                    if (end != null) {
                        float fFloatValue4 = end.floatValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = r0.f46884k;
                        if (cVar5 == null) {
                            Intrinsics.l("contextService");
                            throw th;
                        }
                        ValueOf4 = Float.valueOf(in.swiggy.android.utils.k.d(fFloatValue4, cVar5));
                    } else {
                        ValueOf4 = th;
                    }
                    cVar = new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c(ValueOf, ValueOf2, ValueOf3, ValueOf4);
                } else {
                    r24 = th;
                }
                bVar = new in.swiggy.dls.componentkit.dineout.rdp.datamodel.b(eVarF0, eVarF1, doTextInfoV2A, doTextInfoV2A2, link, arrayList, metaInfoMap, hideSeparator, iM0, objE, new in.swiggy.android.dodigitalmenu.navigator.b(r0, 6), themeType4, I, r24, new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.d(r0, 1), z);
            } else {
                float fN = r0.I0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                cVar = new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c(Float.valueOf(r0.I0().n(in.swiggy.android.commonsui.ui.g.dimen_40dp)), Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), Float.valueOf(fN), Float.valueOf(fN));
            }
            r24 = cVar;
            bVar = new in.swiggy.dls.componentkit.dineout.rdp.datamodel.b(eVarF0, eVarF1, doTextInfoV2A, doTextInfoV2A2, link, arrayList, metaInfoMap, hideSeparator, iM0, objE, new in.swiggy.android.dodigitalmenu.navigator.b(r0, 6), themeType4, I, r24, new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.d(r0, 1), z);
        }
        if (i4 != 0) {
            ((TextInfoWidget) this.z).setDataModel(bVar);
        }
    }

    private final void c0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.events.c cVar = (in.swiggy.android.dodineoutwidgets.viewmodels.events.c) this.y;
        int iF = 0;
        in.swiggy.dls.do_component_kit.dineout.edp.datamodel.h hVar = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) != 0) {
                ObservableField observableField = cVar != null ? cVar.f46744f : null;
                R(0, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = cVar != null ? cVar.f46745g : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    hVar = (in.swiggy.dls.do_component_kit.dineout.edp.datamodel.h) observableField2.e();
                }
            }
        }
        if ((j2 & 14) != 0) {
            ((TicketPurchaseWidget) this.z).setDataModel(hVar);
        }
        if ((j2 & 13) != 0) {
            ((TicketPurchaseWidget) this.z).setPaddingBottom(iF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:178:0x023e  */
    private final void d0() {
        long j2;
        int iIntValue;
        int iIntValue2;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.a aVar;
        boolean z;
        in.swiggy.android.nux.loginlimit.h cVar;
        String strQ;
        Integer offerPrice;
        Integer mrp;
        String strQ2;
        DoTextInfoV2 doTextInfoV2;
        CTA buttonCTA;
        String text;
        Integer mrp2;
        String statusCommText;
        Rating skuRating;
        String value;
        Badge badge;
        Badge badge2;
        Media media;
        Badge badge3;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dovoucher.viewmodels.f fVar = (in.swiggy.android.dovoucher.viewmodels.f) this.y;
        int i2 = ((j2 & 3) > 0L ? 1 : ((j2 & 3) == 0L ? 0 : -1));
        if (i2 == 0 || fVar == null) {
            i2 = i2;
            iIntValue = 0;
            iIntValue2 = 0;
            aVar = null;
        } else {
            SkuInfoData info = fVar.f47511a.getInfo();
            DealInformation deal = info != null ? info.getDeal() : null;
            int iIntValue3 = ((Number) fVar.v.getF87262a()).intValue();
            in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.q;
            if (cVar2 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            int iQ = iIntValue3 - com.google.android.play.core.appupdate.b.Q(8.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a);
            int i3 = (int) (((double) iQ) / 1.25d);
            DoTextInfoV2 doTextInfoV2C = in.swiggy.android.apputils.g0.c((deal == null || (badge3 = deal.getBadge()) == null) ? null : badge3.getBadgeText());
            in.swiggy.android.apputils.d0 d0Var = fVar.s;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            int i4 = in.swiggy.android.menu.header.s.w(d0Var.e(BusinessLine.Dineout, null, fVar.b)) ? in.swiggy.dls.do_component_kit.e.dls_ck_dinecash_detail_placeholder_dark : in.swiggy.android.commonsui.ui.h.red_placeholder;
            in.swiggy.android.dls.imageloading.e eVarP0 = fVar.P0(i4, (info == null || (media = info.getMedia()) == null) ? null : media.getUrl());
            in.swiggy.dls.common_component_kit.model.g gVar = new in.swiggy.dls.common_component_kit.model.g(iQ, i3);
            in.swiggy.android.dls.imageloading.e eVarP1 = fVar.P0(0, info != null ? info.getIcon() : null);
            ExpiryTimerDataModel expiryTimerDataModel = (ExpiryTimerDataModel) fVar.x.getF87262a();
            DoTextInfoV2 doTextInfoV3 = doTextInfoV2C.f79603d ? doTextInfoV2C : null;
            String backgroundColor = (deal == null || (badge2 = deal.getBadge()) == null) ? null : badge2.getBackgroundColor();
            in.swiggy.android.dls.imageloading.e eVarP2 = fVar.P0(0, (deal == null || (badge = deal.getBadge()) == null) ? null : badge.getIcon());
            DoTextInfoV2 doTextInfoV2C2 = in.swiggy.android.apputils.g0.c(info != null ? info.getTitle() : null);
            DoTextInfoV2 doTextInfoV4 = doTextInfoV2C2.f79603d ? doTextInfoV2C2 : null;
            String str = (info == null || (skuRating = info.getSkuRating()) == null || (value = skuRating.getValue()) == null || StringsKt.T(value)) ? null : value;
            DoTextInfoV2 doTextInfoV2C3 = in.swiggy.android.apputils.g0.c(info != null ? info.getDishName() : null);
            DoTextInfoV2 doTextInfoV5 = doTextInfoV2C3.f79603d ? doTextInfoV2C3 : null;
            DoTextInfoV2 doTextInfoV2C4 = in.swiggy.android.apputils.g0.c(info != null ? info.getSubtitle() : null);
            DoTextInfoV2 doTextInfoV6 = doTextInfoV2C4.f79603d ? doTextInfoV2C4 : null;
            Status status = deal != null ? deal.getStatus() : null;
            int i5 = status == null ? -1 : in.swiggy.android.dovoucher.viewmodels.e.f47525a[status.ordinal()];
            boolean z2 = i5 == 1 || i5 == 2 || i5 == 3;
            int i6 = -1;
            if (info != null) {
                z = info.getShowSeparator();
                i6 = -1;
            } else {
                z = false;
            }
            Status status2 = deal != null ? deal.getStatus() : null;
            if (status2 != null) {
                i6 = in.swiggy.android.dovoucher.viewmodels.e.f47525a[status2.ordinal()];
            }
            if (i6 == 1 || i6 == 2 || i6 == 3 || (deal != null && (statusCommText = deal.getStatusCommText()) != null && (!StringsKt.T(statusCommText)) && deal.getButtonType() == ButtonTypeData.BUTTON_TYPE_INVALID)) {
                i2 = i2;
                i4 = i4;
                cVar = new in.swiggy.dls.do_component_kit.vouchercard.datamodel.c(fVar.P0(0, deal != null ? deal.getStatusCommIcon() : null), in.swiggy.android.dlsutils.e.c(deal != null ? deal.getStatusCommTextColor() : null, "text_color_high_emphasis"), deal != null ? deal.getStatusCommText() : null);
            } else {
                DineCashPrice dinecashPrice = deal != null ? deal.getDinecashPrice() : null;
                DoTextInfoV2 doTextInfoV2C5 = in.swiggy.android.apputils.g0.c(dinecashPrice != null ? dinecashPrice.getTextInfo() : null);
                boolean z3 = doTextInfoV2C5.f79603d;
                boolean z4 = (deal != null ? deal.getButtonType() : null) == ButtonTypeData.BUTTON_TYPE_GET;
                if (dinecashPrice == null || (mrp2 = dinecashPrice.getMrp()) == null) {
                    strQ = null;
                } else {
                    if (mrp2.intValue() <= 0) {
                        mrp2 = null;
                    }
                    if (mrp2 != null) {
                        int iIntValue4 = mrp2.intValue();
                        Integer offerPrice2 = dinecashPrice.getOfferPrice();
                        if (offerPrice2 == null) {
                            strQ = null;
                        } else {
                            if (offerPrice2.intValue() <= 0) {
                                offerPrice2 = null;
                            }
                            if (offerPrice2 != null) {
                                strQ = in.swiggy.android.dish.dishviewmodels.s.q(iIntValue4);
                            } else {
                                strQ = null;
                            }
                        }
                    } else {
                        strQ = null;
                    }
                }
                String str2 = !z3 ? strQ : null;
                if (dinecashPrice == null || (offerPrice = dinecashPrice.getOfferPrice()) == null || offerPrice.intValue() <= 0) {
                    offerPrice = null;
                }
                if (dinecashPrice == null || (mrp = dinecashPrice.getMrp()) == null || mrp.intValue() <= 0) {
                    mrp = null;
                }
                if (offerPrice != null) {
                    strQ2 = String.valueOf(offerPrice.intValue());
                } else {
                    strQ2 = mrp != null ? in.swiggy.android.dish.dishviewmodels.s.q(mrp.intValue()) : null;
                }
                if (strQ2 == null) {
                    doTextInfoV2 = null;
                } else {
                    if (StringsKt.T(strQ2)) {
                        strQ2 = null;
                    }
                    if (strQ2 != null) {
                        doTextInfoV2 = new DoTextInfoV2(strQ2, TextColor.SUB_BRANDS_DINE_CASH_PRIMARY, (TextStyleV2) null, true);
                    } else {
                        doTextInfoV2 = null;
                    }
                }
                cVar = new in.swiggy.dls.do_component_kit.vouchercard.datamodel.b(str2, !z3 ? doTextInfoV2 : null, fVar.P0(0, dinecashPrice != null ? dinecashPrice.getIcon() : null), z3 ? doTextInfoV2C5 : null, z4 && !z3, (deal == null || (buttonCTA = deal.getButtonCTA()) == null || (text = buttonCTA.getText()) == null || StringsKt.T(text)) ? null : text);
            }
            aVar = new in.swiggy.dls.do_component_kit.vouchercard.datamodel.a(eVarP0, gVar, eVarP1, expiryTimerDataModel, doTextInfoV3, backgroundColor, eVarP2, doTextInfoV4, str, doTextInfoV5, doTextInfoV6, z2, z, cVar, info != null ? info.getBackgroundColor() : null, new in.swiggy.android.dovoucher.viewmodels.c(fVar, 0), new in.swiggy.android.dovoucher.viewmodels.c(fVar, 1), i4);
            iIntValue = ((Number) fVar.w.getF87262a()).intValue();
            iIntValue2 = ((Number) fVar.v.getF87262a()).intValue();
        }
        if (i2 != 0) {
            com.facebook.appevents.c.l0((DineCashVoucherCardView) this.z, iIntValue2);
            com.facebook.appevents.c.k0((DineCashVoucherCardView) this.z, iIntValue);
            ((DineCashVoucherCardView) this.z).setDataModel(aVar);
        }
    }

    private final void e0() {
        long j2;
        int iIntValue;
        int iIntValue2;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar;
        in.swiggy.android.dls.imageloading.e eVarQ0;
        Rating skuRating;
        Badge badge;
        Badge badge2;
        Media media;
        Rating rating;
        Integer offerPrice;
        Integer mrp;
        String vendorLogo;
        Badge badge3;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dovoucher.viewmodels.j jVar = (in.swiggy.android.dovoucher.viewmodels.j) this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || jVar == null) {
            iIntValue = 0;
            iIntValue2 = 0;
            dVar = null;
        } else {
            SkuInfoData info = jVar.f47511a.getInfo();
            DealInformation deal = info != null ? info.getDeal() : null;
            VendorInfo vendorInfo = info != null ? info.getVendorInfo() : null;
            Category category = info != null ? info.getCategory() : null;
            int iIntValue3 = ((Number) jVar.w.getF87262a()).intValue();
            in.swiggy.android.commons.utils.contextservice.c cVar = jVar.q;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            int iQ = iIntValue3 - com.google.android.play.core.appupdate.b.Q(8.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            int i2 = (int) (((double) iQ) / 1.138d);
            DoTextInfoV2 doTextInfoV2C = in.swiggy.android.apputils.g0.c((deal == null || (badge3 = deal.getBadge()) == null) ? null : badge3.getBadgeText());
            if (vendorInfo == null || (vendorLogo = vendorInfo.getVendorLogo()) == null || vendorLogo.length() != 0) {
                eVarQ0 = jVar.Q0(0, vendorInfo != null ? vendorInfo.getVendorLogo() : null);
            } else {
                eVarQ0 = null;
            }
            boolean z = deal == null || deal.getStatus() == Status.STATUS_OOS;
            double dIntValue = (deal == null || (mrp = deal.getMrp()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : mrp.intValue() / 100.0f;
            double dIntValue2 = (deal == null || (offerPrice = deal.getOfferPrice()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : offerPrice.intValue() / 100.0f;
            DoTextInfoV2 doTextInfoV2C2 = in.swiggy.android.apputils.g0.c(vendorInfo != null ? vendorInfo.getVendorName() : null);
            DoTextInfoV2 doTextInfoV2C3 = in.swiggy.android.apputils.g0.c(vendorInfo != null ? vendorInfo.getDisplayAddress() : null);
            DoTextInfoV2 doTextInfoV2C4 = in.swiggy.android.apputils.g0.c(info != null ? info.getDishName() : null);
            String value = (vendorInfo == null || (rating = vendorInfo.getRating()) == null) ? null : rating.getValue();
            String url = (info == null || (media = info.getMedia()) == null) ? null : media.getUrl();
            in.swiggy.android.apputils.d0 d0Var = jVar.t;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            in.swiggy.android.dls.imageloading.e eVarQ1 = jVar.Q0(in.swiggy.android.menu.header.s.w(d0Var.e(BusinessLine.Dineout, null, jVar.b)) ? in.swiggy.dls.do_component_kit.e.dls_ck_dinecash_detail_placeholder_dark : in.swiggy.android.commonsui.ui.h.red_placeholder, url);
            in.swiggy.dls.common_component_kit.model.g gVar = new in.swiggy.dls.common_component_kit.model.g(iQ, i2);
            ExpiryTimerDataModel expiryTimerDataModel = (ExpiryTimerDataModel) jVar.y.getF87262a();
            boolean z2 = (category != null ? category.getVegClassifier() : null) == VegClassifier.VEG_CLASSIFIER_PURE_VEG;
            boolean z3 = (category != null ? category.getVegClassifier() : null) == VegClassifier.VEG_CLASSIFIER_PURE_NONVEG;
            DoTextInfoV2 doTextInfoV2 = doTextInfoV2C.f79603d ? doTextInfoV2C : null;
            String backgroundColor = (deal == null || (badge2 = deal.getBadge()) == null) ? null : badge2.getBackgroundColor();
            in.swiggy.android.dls.imageloading.e eVarQ2 = jVar.Q0(0, (deal == null || (badge = deal.getBadge()) == null) ? null : badge.getIcon());
            if (jVar.f47513d == null) {
                Intrinsics.l("voucherUseCase");
                throw null;
            }
            in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar2 = new in.swiggy.dls.do_component_kit.vouchercard.datamodel.d(Boolean.valueOf(z), dIntValue, dIntValue2, doTextInfoV2C2, doTextInfoV2C3, info != null ? Boolean.valueOf(info.getShowSeparator()) : null, doTextInfoV2C4, value, eVarQ1, gVar, eVarQ0, new in.swiggy.android.dovoucher.viewmodels.i(jVar, deal, 0), new in.swiggy.android.dovoucher.viewmodels.i(jVar, deal, 1), new in.swiggy.android.dochatbot.viewmodels.f(21), new in.swiggy.android.dovoucher.viewmodels.h(jVar, 2), jVar.f47516g, jVar.f47517h, jVar.f47518i, jVar.f47519j, in.swiggy.android.dovoucher.usecase.f.R3(deal != null ? deal.getButtonType() : null), (deal != null ? deal.getButtonType() : null) == ButtonTypeData.BUTTON_TYPE_INVALID, deal != null ? deal.getStatusCommText() : null, expiryTimerDataModel, Boolean.valueOf(z2), Boolean.valueOf(z3), doTextInfoV2, backgroundColor, eVarQ2, (info == null || (skuRating = info.getSkuRating()) == null) ? null : skuRating.getValue(), new in.swiggy.android.dovoucher.viewmodels.h(jVar, 3));
            iIntValue = ((Number) jVar.x.getF87262a()).intValue();
            dVar = dVar2;
            iIntValue2 = ((Number) jVar.w.getF87262a()).intValue();
        }
        if (j3 != 0) {
            com.facebook.appevents.c.l0((VoucherCardView) this.z, iIntValue2);
            com.facebook.appevents.c.k0((VoucherCardView) this.z, iIntValue);
            ((VoucherCardView) this.z).setDataModel(dVar);
        }
    }

    private final void f0() {
        long j2;
        in.swiggy.android.dls.filterchip.active.c cVar;
        String str;
        Function0 function0;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.view.filtergroup.n nVar = (in.swiggy.android.view.filtergroup.n) this.y;
        long j3 = j2 & 3;
        Function0 function1 = null;
        if (j3 != 0) {
            if (nVar != null) {
                cVar = nVar.f68217a;
                function0 = nVar.f68219d;
            } else {
                cVar = null;
                function0 = null;
            }
            Function0 function2 = function0;
            str = cVar != null ? cVar.f45032a : null;
            function1 = function2;
        } else {
            cVar = null;
            str = null;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0((ActiveChip) this.z, function1);
            ((ActiveChip) this.z).setDataModel(cVar);
            if (androidx.databinding.z.p >= 4) {
                ((ActiveChip) this.z).setContentDescription(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    private final void i0() {
        long j2;
        in.swiggy.android.dls.filterchip.inline.p pVar;
        Function0 function0;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.view.filtergroup.k kVar = (in.swiggy.android.view.filtergroup.k) this.y;
        long j3 = 7 & j2;
        boolean z = false;
        String str = null;
        if (j3 == 0) {
            pVar = null;
            function0 = null;
        } else {
            ObservableField observableField = kVar != null ? kVar.f68240d : null;
            R(0, observableField);
            if (observableField != null && observableField.e() != null) {
                defpackage.e.c();
                return;
            }
            if ((j2 & 6) == 0 || kVar == null) {
                pVar = null;
                function0 = null;
            } else {
                z = kVar.b;
                in.swiggy.android.dls.filterchip.inline.p pVar2 = kVar.f68238a;
                String strD = kVar.d();
                function0 = kVar.f68239c;
                pVar = pVar2;
                str = strD;
            }
        }
        if ((j2 & 6) != 0) {
            if (androidx.databinding.z.p >= 4) {
                ((InlineChip) this.z).setContentDescription(str);
            }
            in.swiggy.android.utils.toolargetool.d.F((InlineChip) this.z, z);
            com.facebook.appevents.c.o0((InlineChip) this.z, function0);
            ((InlineChip) this.z).setDataModel(pVar);
        }
        if (j3 != 0) {
            ((InlineChip) this.z).getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    private final void j0() {
        long j2;
        String str;
        in.swiggy.android.dls.filterchip.inline.p pVar;
        Function0<Unit> function0;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.view.filtergroup.l lVar = (in.swiggy.android.view.filtergroup.l) this.z;
        long j3 = 7 & j2;
        boolean z = false;
        Function0<Unit> function1 = null;
        if (j3 == 0) {
            str = null;
            pVar = null;
        } else {
            ObservableField observableField = lVar != null ? lVar.f68240d : null;
            R(0, observableField);
            if (observableField != null && observableField.e() != null) {
                defpackage.e.c();
                return;
            }
            if ((j2 & 6) != 0) {
                if (lVar != null) {
                    z = lVar.b;
                    pVar = lVar.f68238a;
                    function0 = lVar.f68239c;
                } else {
                    function0 = null;
                    pVar = null;
                }
                function1 = function0;
                str = pVar != null ? pVar.b : null;
            } else {
                str = null;
                pVar = null;
            }
        }
        if ((j2 & 6) != 0) {
            ((MoreFilterChip) this.y).setChecked(z);
            MoreFilterChip moreFilterChip = (MoreFilterChip) this.y;
            WeakHashMap weakHashMap = in.swiggy.android.g.f51602a;
            moreFilterChip.getClass();
            moreFilterChip.setOnClickChip(function1);
            ((MoreFilterChip) this.y).setDataModel(pVar);
            if (androidx.databinding.z.p >= 4) {
                ((MoreFilterChip) this.y).setContentDescription(str);
            }
        }
        if (j3 != 0) {
            MoreFilterChip moreFilterChip2 = (MoreFilterChip) this.y;
            WeakHashMap weakHashMap2 = in.swiggy.android.g.f51602a;
            moreFilterChip2.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    private final void l0() {
        long j2;
        String str;
        in.swiggy.android.dls.filterchip.inline.p pVar;
        Function0 function0;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.view.filtergroup.p pVar2 = (in.swiggy.android.view.filtergroup.p) this.y;
        long j3 = 7 & j2;
        boolean z = false;
        Function0 function1 = null;
        if (j3 == 0) {
            str = null;
            pVar = null;
        } else {
            ObservableField observableField = pVar2 != null ? pVar2.f68240d : null;
            R(0, observableField);
            if (observableField != null && observableField.e() != null) {
                defpackage.e.c();
                return;
            }
            if ((j2 & 6) != 0) {
                if (pVar2 != null) {
                    z = pVar2.b;
                    pVar = pVar2.f68238a;
                    function0 = pVar2.f68239c;
                } else {
                    function0 = null;
                    pVar = null;
                }
                function1 = function0;
                str = pVar != null ? pVar.b : null;
            } else {
                str = null;
                pVar = null;
            }
        }
        if ((j2 & 6) != 0) {
            in.swiggy.android.utils.toolargetool.d.F((RecInlineChip) this.z, z);
            com.facebook.appevents.c.o0((RecInlineChip) this.z, function1);
            ((RecInlineChip) this.z).setDataModel(pVar);
            if (androidx.databinding.z.p >= 4) {
                ((RecInlineChip) this.z).setContentDescription(str);
            }
        }
        if (j3 != 0) {
            ((RecInlineChip) this.z).getClass();
        }
    }

    private final void m0() {
        long j2;
        in.swiggy.android.dls.filterchip.dropdown.k kVar;
        String strD;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.view.filtergroup.o oVar = (in.swiggy.android.view.filtergroup.o) this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || oVar == null) {
            kVar = null;
            strD = null;
        } else {
            kVar = oVar.f68237a;
            strD = oVar.d();
        }
        if (j3 != 0) {
            if (androidx.databinding.z.p >= 4) {
                ((DropdownChip) this.z).setContentDescription(strD);
            }
            ((DropdownChip) this.z).setDataModel(kVar);
        }
    }

    private final void n0() {
        long j2;
        in.swiggy.android.commonsui.ui.view.quickfilter.c cVar;
        String str;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.view.filtergroup.m mVar = (in.swiggy.android.view.filtergroup.m) this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || mVar == null) {
            cVar = null;
            str = null;
        } else {
            cVar = mVar.b;
            str = mVar.f68245a;
        }
        if (j3 != 0) {
            if (androidx.databinding.z.p >= 4) {
                ((QuickFilterChip) this.z).setContentDescription(str);
            }
            ((QuickFilterChip) this.z).setDataModel(cVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                return false;
            case 4:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 5:
                return false;
            case 6:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 8:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 9:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 10:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 11:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 12:
                return false;
            case 13:
                return false;
            case 14:
                return false;
            case 15:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 16:
                return false;
            case 17:
                return false;
            case 18:
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 20:
                return false;
            case 21:
                return false;
            case 22:
                return false;
            case 23:
                return false;
            case 24:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 25:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 26:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return false;
            case 28:
                return false;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.searchlanding.recents.e) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.dishviewmodels.q) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.dishviewmodels.i0) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.dishviewmodels.g) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (66 != i2) {
                    return false;
                }
                in.swiggy.android.dish.pdp.views.b bVar = (in.swiggy.android.dish.pdp.views.b) obj;
                R(0, bVar);
                this.z = bVar;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(66);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.dishviewmodels.c0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.reorder.b) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.reorder.d) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.dish.customisation.viewmodels.t tVar = (in.swiggy.android.dish.customisation.viewmodels.t) obj;
                R(0, tVar);
                this.z = tVar;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (35 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dish.customisation.utils.a) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(35);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (129 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(129);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dodineoutwidgets.viewmodels.bot.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dodineoutwidgets.viewmodels.events.c) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dovoucher.viewmodels.f) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dovoucher.viewmodels.j) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.view.filtergroup.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.view.filtergroup.n) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.view.filtergroup.k) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.view.filtergroup.l) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.view.filtergroup.p) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.view.filtergroup.o) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.view.filtergroup.m) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.imshoppinglist.viewmodels.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x026b  */
    /* JADX WARN: Code duplicated, block: B:305:0x0580  */
    /* JADX WARN: Code duplicated, block: B:315:0x0599  */
    /* JADX WARN: Code duplicated, block: B:423:0x06de  */
    /* JADX WARN: Code duplicated, block: B:433:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:447:0x071e  */
    /* JADX WARN: Code duplicated, block: B:450:0x072b  */
    /* JADX WARN: Code duplicated, block: B:453:0x0738  */
    /* JADX WARN: Code duplicated, block: B:472:0x076c  */
    /* JADX WARN: Code duplicated, block: B:482:0x0785  */
    /* JADX WARN: Code duplicated, block: B:535:0x0834  */
    /* JADX WARN: Code duplicated, block: B:598:0x0902  */
    /* JADX WARN: Code duplicated, block: B:600:0x090b  */
    /* JADX WARN: Code duplicated, block: B:636:0x0969  */
    /* JADX WARN: Code duplicated, block: B:762:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        in.swiggy.android.listingkit.c cVar;
        androidx.databinding.q qVar;
        long j3;
        String str;
        boolean z;
        boolean z2;
        long j4;
        in.swiggy.android.dls.addbutton.g gVar;
        int i2;
        long j5;
        TextStyle textStyle;
        String str2;
        boolean z3;
        boolean z4;
        boolean z5;
        long j6;
        int i3;
        long j7;
        String str3;
        boolean zBooleanValue;
        long j8;
        in.swiggy.dls.componentkit.menuitem.j jVar;
        int i4;
        boolean z6;
        boolean z7;
        long j9;
        boolean z8;
        int i5;
        in.swiggy.dls.componentkit.menuitem.j jVar2;
        boolean z9;
        long j10;
        long j11;
        kotlinx.coroutines.flow.q0 q0Var;
        long j12;
        int i6;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e eVarM0;
        in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.c cVar2;
        long j13;
        in.swiggy.dls.common_component_kit.model.f fVar;
        boolean z10;
        in.swiggy.dls.common_component_kit.model.f fVar2;
        in.swiggy.dls.common_component_kit.model.f fVar3;
        boolean z11;
        long j14;
        in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar;
        boolean z12;
        in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.c cVar3;
        long j15;
        long j16;
        int i7;
        in.swiggy.dls.do_component_kit.aireviewsummary.model.a aVar2;
        AIReviewSummaryEntity aIReviewSummaryEntity;
        in.swiggy.dls.do_component_kit.aireviewsummary.model.e eVar;
        Iterator it;
        in.swiggy.android.dls.imageloading.e eVar2;
        String str4;
        long j17;
        int i8;
        in.swiggy.dls.do_component_kit.pagesection.model.b bVarF0;
        in.swiggy.android.dls.compose.filterchip.c cVar4;
        long j18;
        int i9;
        in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.a aVar3;
        int iQ;
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        boolean z13;
        int i10;
        long j19;
        String str5;
        in.swiggy.android.dls.filterchip.active.c cVar5;
        Function0 function0;
        long j20;
        boolean z14 = true;
        int i11 = 0;
        Throwable th = null;
        aVar = null;
        in.swiggy.android.composer.dls.a aVar4 = null;
        Function0 function1 = null;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.searchlanding.recents.e eVar3 = (in.swiggy.android.searchlanding.recents.e) this.y;
                long j21 = j2 & 7;
                if (j21 != 0) {
                    in.swiggy.android.listingkit.c cVar6 = ((j2 & 6) == 0 || eVar3 == null) ? null : eVar3.f63745f;
                    androidx.databinding.q qVar2 = eVar3 != null ? eVar3.f63743d : null;
                    T(0, qVar2);
                    in.swiggy.android.listingkit.c cVar7 = cVar6;
                    qVar = qVar2;
                    cVar = cVar7;
                } else {
                    cVar = null;
                    qVar = null;
                }
                long j22 = j2 & 4;
                HashMap map = j22 != 0 ? (HashMap) in.swiggy.android.feature.search.h0.f50385a.getF87262a() : null;
                if (j21 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.z, qVar);
                }
                if ((j2 & 6) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.x0((RecyclerView) this.z, cVar);
                }
                if (j22 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.K0((RecyclerView) this.z, map, true, false, null, null, 0, 0, null, false, null);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.dishviewmodels.q qVar3 = (in.swiggy.android.dish.dishviewmodels.q) this.z;
                long j23 = j3 & 7;
                if (j23 != 0) {
                    z = qVar3 != null ? qVar3.f43661l : false;
                    if (j23 != 0) {
                        j3 = z ? j3 | 16 : j3 | 8;
                    }
                    str = ((j3 & 6) == 0 || qVar3 == null) ? null : qVar3.f43658i;
                } else {
                    str = null;
                    z = false;
                }
                if ((j3 & 16) != 0) {
                    ObservableField observableField = qVar3 != null ? qVar3.B : null;
                    R(0, observableField);
                    z2 = (observableField != null ? (DealRushOfferDataModel) observableField.e() : null) == null;
                }
                long j24 = j3 & 7;
                boolean z15 = j24 != 0 ? z ? z2 : false : false;
                if ((j3 & 6) != 0) {
                    com.bumptech.glide.d.y0((MaterialTextView) this.y, str);
                }
                if (j24 != 0) {
                    com.facebook.appevents.c.z0((MaterialTextView) this.y, z15);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.dishviewmodels.i0 i0Var = (in.swiggy.android.dish.dishviewmodels.i0) this.z;
                long j25 = j4 & 7;
                if (j25 != 0) {
                    gVar = ((j4 & 6) == 0 || i0Var == null) ? null : (in.swiggy.android.dls.addbutton.g) i0Var.c1.getF87262a();
                    ObservableField observableField2 = i0Var != null ? i0Var.P : null;
                    R(0, observableField2);
                    in.swiggy.dls.componentkit.menuitem.i0 i0Var2 = observableField2 != null ? (in.swiggy.dls.componentkit.menuitem.i0) observableField2.e() : null;
                    i2 = i0Var2 != null ? i0Var2.f81074a : 0;
                    if ((j4 & 6) != 0) {
                        ((AddItemButtonV2ToingVariant) this.y).setDataModel(gVar);
                    }
                    if (j25 != 0) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.v0((AddItemButtonV2ToingVariant) this.y, i2);
                        return;
                    }
                    return;
                }
                gVar = null;
                if ((j4 & 6) != 0) {
                    ((AddItemButtonV2ToingVariant) this.y).setDataModel(gVar);
                }
                if (j25 != 0) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.v0((AddItemButtonV2ToingVariant) this.y, i2);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j5 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.dishviewmodels.g gVar2 = (in.swiggy.android.dish.dishviewmodels.g) this.z;
                long j26 = j5 & 3;
                if (j26 != 0) {
                    if (gVar2 != null) {
                        str2 = gVar2.f43560a;
                        boolean z16 = gVar2.f43561c;
                        z4 = gVar2.b;
                        z5 = z16;
                    } else {
                        str2 = null;
                        z4 = false;
                        z5 = false;
                    }
                    if (j26 != 0) {
                        j5 = z5 ? j5 | 8 : j5 | 4;
                    }
                    z3 = z4;
                    textStyle = z5 ? TextStyle.BODY2_REGULAR : TextStyle.BODY1_REGULAR;
                } else {
                    textStyle = null;
                    str2 = null;
                    z3 = false;
                }
                if ((j5 & 3) != 0) {
                    if (androidx.databinding.z.p >= 4) {
                        ((DlsTextView) this.y).setContentDescription(str2);
                    }
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str2);
                    com.facebook.appevents.c.z0((DlsTextView) this.y, z3);
                    ((DlsTextView) this.y).setTextStyle(textStyle);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.pdp.views.b bVar = (in.swiggy.android.dish.pdp.views.b) this.z;
                long j27 = j6 & 7;
                if (j27 == 0) {
                    i3 = 0;
                } else {
                    ObservableInt observableInt = bVar != null ? bVar.f43790j : null;
                    R(1, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j6 & 5) != 0) {
                    ((PdpFooterView) this.y).setDataModel(bVar);
                }
                if (j27 != 0) {
                    ((PdpFooterView) this.y).setItemCount(i3);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) this.z;
                long j28 = j7 & 3;
                if (j28 == 0 || c0Var == null) {
                    str3 = null;
                    zBooleanValue = false;
                } else {
                    zBooleanValue = ((Boolean) c0Var.a2.getF87262a()).booleanValue();
                    str3 = c0Var.s;
                }
                if (j28 != 0) {
                    ((UnavailableItemButtonToingVariant) this.y).setLabel(str3);
                    com.facebook.appevents.c.z0((UnavailableItemButtonToingVariant) this.y, zBooleanValue);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j8 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.reorder.b bVar2 = (in.swiggy.android.dish.reorder.b) this.z;
                if ((j8 & 15) != 0) {
                    if ((j8 & 13) == 0) {
                        i4 = 0;
                    } else {
                        ObservableInt observableInt2 = bVar2 != null ? bVar2.x : null;
                        R(0, observableInt2);
                        if (observableInt2 != null) {
                            i4 = observableInt2.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j8 & 14) == 0) {
                        z7 = false;
                    } else {
                        ObservableBoolean observableBoolean = bVar2 != null ? bVar2.B3 : null;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j8 & 12) == 0 || bVar2 == null) {
                        jVar = null;
                    } else {
                        in.swiggy.dls.componentkit.menuitem.j jVar3 = bVar2.u3;
                        if (jVar3 == null) {
                            Intrinsics.l("dataModel");
                            throw null;
                        }
                        jVar = jVar3;
                    }
                    z6 = z7;
                } else {
                    jVar = null;
                    i4 = 0;
                    z6 = false;
                }
                if ((j8 & 12) != 0) {
                    ((HorizontalMenuItemV2) this.y).setDataModel(jVar);
                }
                if ((j8 & 14) != 0) {
                    ((HorizontalMenuItemV2) this.y).setOfferUnLockedState(z6);
                }
                if ((j8 & 13) != 0) {
                    ((HorizontalMenuItemV2) this.y).setQuantity(i4);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j9 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.reorder.d dVar = (in.swiggy.android.dish.reorder.d) this.z;
                if ((j9 & 15) != 0) {
                    if ((j9 & 13) == 0) {
                        i5 = 0;
                    } else {
                        ObservableInt observableInt3 = dVar != null ? dVar.x : null;
                        R(0, observableInt3);
                        if (observableInt3 != null) {
                            i5 = observableInt3.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j9 & 14) == 0) {
                        z9 = false;
                    } else {
                        ObservableBoolean observableBoolean2 = dVar != null ? dVar.s3 : null;
                        R(1, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z9 = observableBoolean2.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j9 & 12) == 0 || dVar == null) {
                        z8 = z9;
                    } else {
                        in.swiggy.dls.componentkit.menuitem.j jVar4 = dVar.u3;
                        if (jVar4 == null) {
                            Intrinsics.l("dataModel");
                            throw null;
                        }
                        jVar2 = jVar4;
                        z8 = z9;
                    }
                    if ((j9 & 12) != 0) {
                        ((HorizontalMenuItem) this.y).setDataModel(jVar2);
                    }
                    if ((j9 & 13) != 0) {
                        ((HorizontalMenuItem) this.y).setQuantity(i5);
                    }
                    if ((j9 & 14) != 0) {
                        HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) this.y;
                        horizontalMenuItem.getClass();
                        horizontalMenuItem.setPlayPriceComparisonStrip(z8);
                        return;
                    }
                    return;
                }
                z8 = false;
                i5 = 0;
                jVar2 = null;
                if ((j9 & 12) != 0) {
                    ((HorizontalMenuItem) this.y).setDataModel(jVar2);
                }
                if ((j9 & 13) != 0) {
                    ((HorizontalMenuItem) this.y).setQuantity(i5);
                }
                if ((j9 & 14) != 0) {
                    HorizontalMenuItem horizontalMenuItem2 = (HorizontalMenuItem) this.y;
                    horizontalMenuItem2.getClass();
                    horizontalMenuItem2.setPlayPriceComparisonStrip(z8);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    j10 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.customisation.viewmodels.t tVar = (in.swiggy.android.dish.customisation.viewmodels.t) this.z;
                long j29 = j10 & 3;
                String string = j29 != 0 ? ((DlsTextView) this.y).getResources().getString(in.swiggy.android.dish.j.more_item_text, Integer.valueOf(tVar != null ? tVar.f43495f : 0)) : null;
                if (j29 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, string);
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j11 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.customisation.utils.a aVar5 = (in.swiggy.android.dish.customisation.utils.a) this.y;
                long j30 = j11 & 7;
                if (j30 != 0) {
                    q0Var = aVar5 != null ? aVar5.f43396c : null;
                    androidx.databinding.b0.a(this, 0, q0Var);
                    if (q0Var != null) {
                    }
                } else {
                    q0Var = null;
                }
                if (j30 != 0) {
                    in.swiggy.android.widget.multisizemxn.item.n.J((ComposeView) this.z, q0Var);
                    return;
                }
                return;
            case 10:
                synchronized (this) {
                    j12 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f fVar4 = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) this.z;
                long j31 = j12 & 7;
                if (j31 != 0) {
                    if ((j12 & 6) == 0 || fVar4 == null) {
                        eVarM0 = null;
                        cVar2 = null;
                    } else {
                        eVarM0 = fVar4.M0();
                        cVar2 = fVar4.o;
                    }
                    ObservableBoolean observableBoolean3 = fVar4 != null ? fVar4.f45782l : null;
                    R(0, observableBoolean3);
                    boolean z17 = observableBoolean3 != null ? observableBoolean3.b : false;
                    if (j31 != 0) {
                        j12 = z17 ? j12 | 16 : j12 | 8;
                    }
                    i6 = z17 ? 0 : 8;
                } else {
                    i6 = 0;
                    eVarM0 = null;
                    cVar2 = null;
                }
                if ((j12 & 7) != 0) {
                    kotlin.jvm.internal.m.d((BuyDealDateSlotWidgetV2) this.y, i6);
                }
                if ((j12 & 6) != 0) {
                    ((BuyDealDateSlotWidgetV2) this.y).setDataModel(eVarM0);
                    ((BuyDealDateSlotWidgetV2) this.y).setAnalyticsImpressionDelegate(cVar2);
                    return;
                }
                return;
            case 11:
                synchronized (this) {
                    j13 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i iVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i) this.z;
                if ((j13 & 15) != 0) {
                    if ((j13 & 13) == 0) {
                        fVar3 = null;
                    } else {
                        ObservableField observableField3 = iVar != null ? iVar.f45799h : null;
                        R(0, observableField3);
                        if (observableField3 != null) {
                            fVar3 = (in.swiggy.dls.common_component_kit.model.f) observableField3.e();
                        } else {
                            fVar3 = null;
                        }
                    }
                    if ((j13 & 14) == 0) {
                        z11 = false;
                    } else {
                        ObservableBoolean observableBoolean4 = iVar != null ? iVar.f45800i : null;
                        R(1, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z11 = observableBoolean4.b;
                        } else {
                            z11 = false;
                        }
                    }
                    if ((j13 & 12) == 0 || iVar == null) {
                        fVar2 = fVar3;
                        z10 = z11;
                        fVar = null;
                    } else {
                        fVar = iVar.f45795d;
                        fVar2 = fVar3;
                        z10 = z11;
                    }
                } else {
                    fVar = null;
                    z10 = false;
                    fVar2 = null;
                }
                if ((j13 & 14) != 0) {
                    com.facebook.appevents.c.z0((BuyDealTncWidget) this.y, z10);
                }
                if ((j13 & 13) != 0) {
                    BuyDealTncWidget buyDealTncWidget = (BuyDealTncWidget) this.y;
                    if (fVar2 != null) {
                        buyDealTncWidget.setDataModel(fVar2);
                    } else {
                        buyDealTncWidget.getClass();
                    }
                }
                if ((j13 & 12) != 0) {
                    ((BuyDealTncWidget) this.y).setDataModel(fVar);
                    return;
                }
                return;
            case 12:
                synchronized (this) {
                    j14 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d dVar2 = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d) this.y;
                long j32 = j14 & 3;
                if (j32 == 0 || dVar2 == null) {
                    aVar = null;
                    z12 = false;
                    cVar3 = null;
                } else {
                    aVar = new in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a(((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j) dVar2.f45771l.getF87262a()).M0(), ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) dVar2.f45772m.getF87262a()).M0(), null, 4);
                    in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.a.I0(dVar2, in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d.M0(dVar2), 0, "guest-counter-dropdown-view", "buy-deal", 2);
                    cVar3 = dVar2.f45770k;
                    z12 = ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j) dVar2.f45771l.getF87262a()).M0().f82499f == CombinedInventoryDisplayType.DISPLAY_TYPE_DROPDOWN;
                }
                if (j32 != 0) {
                    ((GuestAndDateDropDownWidget) this.z).setAnalyticsImpressionDelegate(cVar3);
                    com.facebook.appevents.c.z0((GuestAndDateDropDownWidget) this.z, z12);
                    ((GuestAndDateDropDownWidget) this.z).setDataModel(aVar);
                    return;
                }
                return;
            case 13:
                synchronized (this) {
                    j15 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j jVar5 = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j) this.y;
                long j33 = j15 & 3;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVarM0 = (j33 == 0 || jVar5 == null) ? null : jVar5.M0();
                if (j33 != 0) {
                    ((BuyDealGuestCountWidgetV2) this.z).setDataModel(aVarM0);
                    return;
                }
                return;
            case 14:
                synchronized (this) {
                    j16 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dodineoutwidgets.viewmodels.bot.a aVar6 = (in.swiggy.android.dodineoutwidgets.viewmodels.bot.a) this.y;
                int i12 = ((j16 & 3) > 0L ? 1 : ((j16 & 3) == 0L ? 0 : -1));
                if (i12 == 0 || aVar6 == null) {
                    i7 = i12;
                    aVar2 = null;
                } else {
                    AIReviewSummaryEntity aIReviewSummaryEntity2 = aVar6.f46700d;
                    String title = aIReviewSummaryEntity2.getData().getTitle();
                    String titleLogo = aIReviewSummaryEntity2.getData().getTitleLogo();
                    String summary = aIReviewSummaryEntity2.getData().getSummary();
                    MediaCardEntity mediaCard = aIReviewSummaryEntity2.getData().getMediaCard();
                    if (mediaCard != null) {
                        String title2 = mediaCard.getData().getTitle();
                        String countDescription = mediaCard.getData().getCountDescription();
                        int autoPlayDuration = mediaCard.getData().getAutoPlayDuration();
                        List<Media> mediaFiles = mediaCard.getData().getMediaFiles();
                        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(mediaFiles, 10));
                        Iterator it2 = mediaFiles.iterator();
                        while (it2.hasNext()) {
                            Media media = (Media) it2.next();
                            String type = media.getType();
                            String url = media.getUrl();
                            String url2 = media.getUrl();
                            if (url2 != null) {
                                try {
                                    if (StringsKt.K(url2, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                        it = it2;
                                        try {
                                            try {
                                                str4 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(url2, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                            } catch (Exception unused) {
                                                str4 = url2;
                                            }
                                            break;
                                        } catch (Exception unused2) {
                                        }
                                        eVar2 = new in.swiggy.android.dls.imageloading.e(str4, in.swiggy.android.commonsui.utils.dls.j.b(aVar6.f46702f, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(aVar6.f46703g, 0, false, null, false, 31));
                                    } else {
                                        it = it2;
                                    }
                                } catch (Exception unused3) {
                                }
                                str4 = url2;
                                eVar2 = new in.swiggy.android.dls.imageloading.e(str4, in.swiggy.android.commonsui.utils.dls.j.b(aVar6.f46702f, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(aVar6.f46703g, 0, false, null, false, 31));
                            } else {
                                it = it2;
                                eVar2 = null;
                            }
                            arrayList.add(new in.swiggy.dls.do_component_kit.aireviewsummary.model.f(type, url, eVar2));
                            aIReviewSummaryEntity2 = aIReviewSummaryEntity2;
                            it2 = it;
                            i12 = i12;
                        }
                        i7 = i12;
                        aIReviewSummaryEntity = aIReviewSummaryEntity2;
                        eVar = new in.swiggy.dls.do_component_kit.aireviewsummary.model.e(autoPlayDuration, title2, countDescription, arrayList);
                    } else {
                        i7 = i12;
                        aIReviewSummaryEntity = aIReviewSummaryEntity2;
                        eVar = null;
                    }
                    ItemStyle itemStyle = aIReviewSummaryEntity.getData().getItemStyle();
                    in.swiggy.android.listingkit.utils.c cVar8 = new in.swiggy.android.listingkit.utils.c(aVar6.f46701e, itemStyle != null ? itemStyle.getWidth() : null, itemStyle != null ? itemStyle.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 64);
                    in.swiggy.dls.do_component_kit.aireviewsummary.model.c cVar9 = new in.swiggy.dls.do_component_kit.aireviewsummary.model.c((itemStyle != null ? itemStyle.getWidth() : null) != null ? cVar8.d() : 0, (itemStyle != null ? itemStyle.getHeight() : null) != null ? cVar8.c() : 0);
                    CTA cta = aIReviewSummaryEntity.getData().getCta();
                    in.swiggy.dls.do_component_kit.aireviewsummary.model.b bVar3 = cta != null ? new in.swiggy.dls.do_component_kit.aireviewsummary.model.b(cta.getText(), cta.getLink(), cta.getType(), new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(aVar6, 4)) : null;
                    in.swiggy.android.tejas.commons.gradient.b backgroundGradient = aIReviewSummaryEntity.getData().getBackgroundGradient();
                    in.swiggy.dls.do_component_kit.aireviewsummary.model.d dVar3 = backgroundGradient != null ? new in.swiggy.dls.do_component_kit.aireviewsummary.model.d(backgroundGradient.a(), in.swiggy.android.tejas.commons.gradient.c.a(backgroundGradient.b())) : null;
                    in.swiggy.android.tejas.commons.gradient.b ctaGradient = aIReviewSummaryEntity.getData().getCtaGradient();
                    in.swiggy.dls.do_component_kit.aireviewsummary.model.d dVar4 = ctaGradient != null ? new in.swiggy.dls.do_component_kit.aireviewsummary.model.d(ctaGradient.a(), in.swiggy.android.tejas.commons.gradient.c.a(ctaGradient.b())) : null;
                    List<String> titleLogosList = aIReviewSummaryEntity.getData().getTitleLogosList();
                    titleLogosList.getClass();
                    aVar2 = new in.swiggy.dls.do_component_kit.aireviewsummary.model.a(title, titleLogo, summary, eVar, cVar9, bVar3, dVar3, dVar4, new in.swiggy.dls.do_component_kit.aireviewsummary.model.g(titleLogosList), aVar6.f46702f, aVar6.f46703g);
                }
                if (i7 != 0) {
                    ((AIReviewSummaryWidget) this.z).setDataModel(aVar2);
                    return;
                }
                return;
            case 15:
                synchronized (this) {
                    j17 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dodineoutwidgets.viewmodels.listing.a aVar7 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) this.z;
                if ((j17 & 15) != 0) {
                    if ((j17 & 12) == 0 || aVar7 == null) {
                        bVarF0 = null;
                        cVar4 = null;
                    } else {
                        bVarF0 = aVar7.F0();
                        cVar4 = aVar7.f46812k;
                    }
                    if ((j17 & 13) == 0) {
                        i8 = 0;
                    } else {
                        ObservableInt observableInt4 = aVar7 != null ? aVar7.f46808g : null;
                        R(0, observableInt4);
                        if (observableInt4 != null) {
                            i8 = observableInt4.b;
                        } else {
                            i8 = 0;
                        }
                    }
                    if ((j17 & 14) != 0) {
                        ObservableInt observableInt5 = aVar7 != null ? aVar7.f46809h : null;
                        R(1, observableInt5);
                        if (observableInt5 != null) {
                            i11 = observableInt5.b;
                        }
                    }
                } else {
                    i8 = 0;
                    bVarF0 = null;
                    cVar4 = null;
                }
                if ((j17 & 12) != 0) {
                    ((PageSectionNavigatorWidget) this.y).setDataModel(bVarF0);
                    ((PageSectionNavigatorWidget) this.y).setScrollListener(cVar4);
                }
                if ((j17 & 14) != 0) {
                    ((PageSectionNavigatorWidget) this.y).setSelectedTabPos(i11);
                }
                if ((j17 & 13) != 0) {
                    ((PageSectionNavigatorWidget) this.y).setTabScrollX(i8);
                    return;
                }
                return;
            case 16:
                Z();
                return;
            case 17:
                synchronized (this) {
                    j18 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b bVar4 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b) this.y;
                int i13 = ((j18 & 3) > 0L ? 1 : ((j18 & 3) == 0L ? 0 : -1));
                if (i13 == 0 || bVar4 == null) {
                    i9 = i13;
                    aVar3 = null;
                } else {
                    RestaurantHighlightsData restaurantHighlightsData = bVar4.f46865a;
                    String title3 = restaurantHighlightsData.getTitle();
                    List<TextIconData> contents = restaurantHighlightsData.getContents();
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(contents, 10));
                    for (TextIconData textIconData : contents) {
                        String info = textIconData.getInfo();
                        String icon = textIconData.getIcon();
                        in.swiggy.android.commonsui.utils.dls.j jVar6 = bVar4.f46867d;
                        if (jVar6 == null) {
                            Throwable th2 = th;
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw th2;
                        }
                        BusinessLine businessLine = BusinessLine.Dineout;
                        in.swiggy.android.apputils.d0 d0Var = bVar4.f46866c;
                        if (d0Var == null) {
                            Throwable th3 = th;
                            Intrinsics.l("themeManager");
                            throw th3;
                        }
                        boolean zI = d0Var.i();
                        in.swiggy.android.apputils.d0 d0Var2 = bVar4.f46866c;
                        if (d0Var2 == null) {
                            Throwable th4 = th;
                            Intrinsics.l("themeManager");
                            throw th4;
                        }
                        if (d0Var2.i()) {
                            in.swiggy.android.apputils.d0 d0Var3 = bVar4.f46866c;
                            if (d0Var3 == null) {
                                Intrinsics.l("themeManager");
                                throw th;
                            }
                            if (d0Var3.h()) {
                                z13 = z14;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z13 = false;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar6, businessLine, null, null, zI, z13, 190);
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar4.f46868e;
                        if (iVar2 == null) {
                            Throwable th5 = th;
                            Intrinsics.l("dlsImageLoader");
                            throw th5;
                        }
                        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        Throwable th6 = th;
                        icon.getClass();
                        try {
                            if (StringsKt.K(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                i10 = i13;
                                try {
                                    icon = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                } catch (Exception unused4) {
                                }
                            } else {
                                i10 = i13;
                            }
                        } catch (Exception unused5) {
                        }
                        arrayList2.add(new in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.c(new in.swiggy.android.dls.imageloading.e(icon, aVarA, gVarC), info));
                        i13 = i10;
                        th = th6;
                        z14 = true;
                    }
                    i9 = i13;
                    Throwable th7 = th;
                    int rowCount = restaurantHighlightsData.getRowCount();
                    int colCount = restaurantHighlightsData.getColCount();
                    GridLayout layout = restaurantHighlightsData.getLayout();
                    String backgroundColor = (layout == null || (widgetTheme = layout.getWidgetTheme()) == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? th7 : defaultMode.getBackgroundColor();
                    if (backgroundColor == 0 || StringsKt.T(backgroundColor)) {
                        in.swiggy.android.mvvm.services.k kVar = bVar4.b;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw th7;
                        }
                        int i14 = in.swiggy.android.dls.f.canvasSecondary;
                        in.swiggy.android.apputils.d0 d0Var4 = bVar4.f46866c;
                        if (d0Var4 == null) {
                            Intrinsics.l("themeManager");
                            throw th7;
                        }
                        int iT = kVar.t(i14, d0Var4.b());
                        GridLayout layout2 = restaurantHighlightsData.getLayout();
                        iQ = com.facebook.appevents.internal.e.Q(layout2 != null ? layout2.getBackgroundColor() : th7, iT);
                    } else {
                        iQ = com.facebook.appevents.internal.e.Q(backgroundColor, -1);
                    }
                    aVar3 = new in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.a(rowCount, colCount, iQ, title3, arrayList2);
                }
                if (i9 != 0) {
                    ((DineoutRestaurantHighlightWidget) this.z).setDataModel(aVar3);
                    return;
                }
                return;
            case 18:
                a0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                c0();
                return;
            case 20:
                d0();
                return;
            case 21:
                e0();
                return;
            case 22:
                synchronized (this) {
                    j19 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.view.filtergroup.e eVar4 = (in.swiggy.android.view.filtergroup.e) this.y;
                long j34 = j19 & 3;
                if (j34 != 0) {
                    if (eVar4 != null) {
                        cVar5 = eVar4.f68217a;
                        function0 = eVar4.f68219d;
                    } else {
                        function0 = null;
                        cVar5 = null;
                    }
                    function1 = function0;
                    str5 = cVar5 != null ? cVar5.f45032a : null;
                } else {
                    str5 = null;
                    cVar5 = null;
                }
                if (j34 != 0) {
                    com.facebook.appevents.c.o0((ActiveChip) this.z, function1);
                    ((ActiveChip) this.z).setDataModel(cVar5);
                    if (androidx.databinding.z.p >= 4) {
                        ((ActiveChip) this.z).setContentDescription(str5);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                f0();
                return;
            case 24:
                i0();
                return;
            case 25:
                j0();
                return;
            case 26:
                l0();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                m0();
                return;
            case 28:
                n0();
                return;
            default:
                synchronized (this) {
                    j20 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.imshoppinglist.viewmodels.a aVar8 = (in.swiggy.android.imshoppinglist.viewmodels.a) this.z;
                long j35 = j20 & 3;
                if (j35 != 0 && aVar8 != null) {
                    aVar4 = aVar8.f53364a;
                }
                if (j35 != 0) {
                    ComposeView composeView = (ComposeView) this.y;
                    composeView.getClass();
                    if (aVar4 != null) {
                        composeView.setViewCompositionStrategy(n2.f8101a);
                        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.imshoppinglist.a(aVar4, 0), true, -1694833208));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th30) {
                        throw th30;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
        }
    }
}
