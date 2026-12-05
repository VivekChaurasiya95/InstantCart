package in.swiggy.android.imCart.halfcard.flashSale;

import android.os.Bundle;
import androidx.appcompat.widget.a1;
import androidx.fragment.app.FragmentManager;
import androidx.work.impl.model.p;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.instamart_base.product.CalloutMedia;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.LpgCallout;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.product.ViewStyling;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.CtaText;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.QuantityThresholdHalfCard;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52346a;
    public final /* synthetic */ com.google.android.gms.dynamic.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f52347c;

    public /* synthetic */ a(com.google.android.gms.dynamic.d dVar, FragmentManager fragmentManager, int i2) {
        this.f52346a = i2;
        this.b = dVar;
        this.f52347c = fragmentManager;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        String halfCardTitleText;
        String halfCardText;
        String str;
        int i2 = this.f52346a;
        FragmentManager fragmentManager = this.f52347c;
        com.google.android.gms.dynamic.d dVar2 = this.b;
        String strH = null;
        switch (i2) {
            case 0:
                in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) obj;
                if (!((in.swiggy.dls.componentkit.tabs.b) dVar2.b).a()) {
                    fragmentManager.getClass();
                    fVar.getClass();
                    if (fragmentManager.findFragmentByTag("ItemQuantityHalfCardBottomSheet") == null) {
                        l lVar = fVar.b;
                        Variation variation = lVar.f52274c;
                        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
                        String str2 = (flashSalePrice == null || (halfCardText = flashSalePrice.getHalfCardText()) == null) ? "" : halfCardText;
                        FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
                        if (flashSalePrice2 != null && (halfCardTitleText = flashSalePrice2.getHalfCardTitleText()) != null) {
                            strH = in.swiggy.android.discovery.b.H(halfCardTitleText);
                        }
                        String str3 = strH;
                        in.swiggy.android.commonapp.navigator.a aVar = ItemQuantityHalfCardBottomSheet.b2;
                        String str4 = lVar.f52273a;
                        String itemId = variation.getItemId();
                        String str5 = fVar.f52423d;
                        com.google.android.gms.dynamic.d.u(in.swiggy.android.commonapp.navigator.a.o(aVar, str2, str4, itemId, str5 == null ? "" : str5, null, str3, 48), fragmentManager);
                    }
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.imCart.operations.f fVar2 = (in.swiggy.android.imCart.operations.f) obj;
                LpgCallout lpgCallout = fVar2.f52429j;
                if (lpgCallout == null) {
                    return Unit.f87273a;
                }
                if (!((in.swiggy.dls.componentkit.tabs.b) dVar2.b).a()) {
                    if (fragmentManager.findFragmentByTag("ItemQuantityHalfCardBottomSheet") != null) {
                        return Unit.f87273a;
                    }
                    in.swiggy.android.commonapp.navigator.a aVar2 = ItemQuantityHalfCardBottomSheet.b2;
                    String title = lpgCallout.getTitle();
                    String subTitle = lpgCallout.getSubTitle();
                    CalloutMedia logo = lpgCallout.getLogo();
                    strH = logo != null ? logo.getCreativeId() : null;
                    ViewStyling imageSize = lpgCallout.getImageSize();
                    String str6 = fVar2.f52421a;
                    String itemId2 = fVar2.b.f52274c.getItemId();
                    String str7 = fVar2.f52423d;
                    str = str7 != null ? str7 : "";
                    aVar2.getClass();
                    str6.getClass();
                    itemId2.getClass();
                    ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = new ItemQuantityHalfCardBottomSheet();
                    Bundle bundleG = a1.g("halfcard_type_key", "KYC_POPUP", "qt_title_key", title);
                    bundleG.putString("flash_sale_redemption_description_text_key", subTitle);
                    bundleG.putString("kyc_image_asset_key", strH);
                    if (imageSize != null) {
                        bundleG.putParcelable("kyc_image_size_key", imageSize);
                    }
                    bundleG.putString("flash_sale_redemption_product_key", str6);
                    bundleG.putString("flash_sale_redemption_variant_key", itemId2);
                    bundleG.putString("flash_sale_redemption_screen_name_key", StringsKt.T(str) ? "-" : str);
                    ItemQuantityHalfCardBottomSheet.L1(itemQuantityHalfCardBottomSheet, bundleG);
                    com.google.android.gms.dynamic.d.u(itemQuantityHalfCardBottomSheet, fragmentManager);
                }
                return Unit.f87273a;
            default:
                h hVar = (h) obj;
                if (!((in.swiggy.dls.componentkit.tabs.b) dVar2.b).a()) {
                    fragmentManager.getClass();
                    hVar.getClass();
                    if (fragmentManager.findFragmentByTag("ItemQuantityHalfCardBottomSheet") == null) {
                        if (hVar instanceof e) {
                            in.swiggy.android.commonapp.navigator.a aVar3 = ItemQuantityHalfCardBottomSheet.b2;
                            e eVar = (e) hVar;
                            String str8 = eVar.f52362d;
                            String str9 = eVar.f52363e;
                            String str10 = eVar.f52360a;
                            String str11 = eVar.b;
                            String str12 = eVar.f52364f;
                            str = str12 != null ? str12 : "";
                            aVar3.getClass();
                            str8.getClass();
                            str9.getClass();
                            str10.getClass();
                            str11.getClass();
                            ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet2 = new ItemQuantityHalfCardBottomSheet();
                            Bundle bundleG2 = a1.g("halfcard_type_key", "PASS_CONFIG", "qt_title_key", str8);
                            bundleG2.putString("flash_sale_redemption_description_text_key", str9);
                            bundleG2.putString("flash_sale_redemption_product_key", str10);
                            bundleG2.putString("flash_sale_redemption_variant_key", str11);
                            bundleG2.putString("flash_sale_redemption_screen_name_key", StringsKt.T(str) ? "-" : str);
                            ItemQuantityHalfCardBottomSheet.L1(itemQuantityHalfCardBottomSheet2, bundleG2);
                            com.google.android.gms.dynamic.d.u(itemQuantityHalfCardBottomSheet2, fragmentManager);
                        } else if (hVar instanceof g) {
                            in.swiggy.android.commonapp.navigator.a aVar4 = ItemQuantityHalfCardBottomSheet.b2;
                            g gVar = (g) hVar;
                            String str13 = gVar.f52366a;
                            String str14 = gVar.b;
                            String str15 = gVar.f52367c;
                            String str16 = gVar.f52368d;
                            str = str16 != null ? str16 : "";
                            aVar4.getClass();
                            str13.getClass();
                            str14.getClass();
                            str15.getClass();
                            ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet3 = new ItemQuantityHalfCardBottomSheet();
                            Bundle bundleG3 = a1.g("halfcard_type_key", "SALE_PRICE", "flash_sale_redemption_description_text_key", str13);
                            bundleG3.putString("flash_sale_redemption_product_key", str14);
                            bundleG3.putString("flash_sale_redemption_variant_key", str15);
                            bundleG3.putString("flash_sale_redemption_screen_name_key", StringsKt.T(str) ? "-" : str);
                            ItemQuantityHalfCardBottomSheet.L1(itemQuantityHalfCardBottomSheet3, bundleG3);
                            com.google.android.gms.dynamic.d.u(itemQuantityHalfCardBottomSheet3, fragmentManager);
                        } else {
                            if (!(hVar instanceof f)) {
                                p.j();
                                return null;
                            }
                            f fVar3 = (f) hVar;
                            l lVar2 = fVar3.f52365a;
                            QuantityThresholdHalfCard quantityThresholdHalfCard = lVar2.n;
                            if (quantityThresholdHalfCard != null) {
                                in.swiggy.android.commonapp.navigator.a aVar5 = ItemQuantityHalfCardBottomSheet.b2;
                                String title2 = quantityThresholdHalfCard.getTitle();
                                if (title2 == null) {
                                    title2 = "";
                                }
                                String thresholdReachedMessage = quantityThresholdHalfCard.getThresholdReachedMessage();
                                if (thresholdReachedMessage == null) {
                                    thresholdReachedMessage = "";
                                }
                                quantityThresholdHalfCard.getImageId();
                                CtaText cta = quantityThresholdHalfCard.getCta();
                                strH = cta != null ? cta.getText() : null;
                                if (strH == null) {
                                    strH = "";
                                }
                                String str17 = lVar2.f52273a;
                                String itemId3 = lVar2.f52274c.getItemId();
                                String str18 = fVar3.b;
                                str = str18 != null ? str18 : "";
                                aVar5.getClass();
                                str17.getClass();
                                itemId3.getClass();
                                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet4 = new ItemQuantityHalfCardBottomSheet();
                                Bundle bundleG4 = a1.g("halfcard_type_key", "QUANTITY_THRESHOLD", "qt_title_key", title2);
                                bundleG4.putString("flash_sale_redemption_description_text_key", thresholdReachedMessage);
                                bundleG4.putString("qt_cta_text_key", strH);
                                bundleG4.putString("flash_sale_redemption_product_key", str17);
                                bundleG4.putString("flash_sale_redemption_variant_key", itemId3);
                                bundleG4.putString("flash_sale_redemption_screen_name_key", StringsKt.T(str) ? "-" : str);
                                ItemQuantityHalfCardBottomSheet.L1(itemQuantityHalfCardBottomSheet4, bundleG4);
                                com.google.android.gms.dynamic.d.u(itemQuantityHalfCardBottomSheet4, fragmentManager);
                            }
                        }
                    }
                }
                return Unit.f87273a;
        }
    }
}
