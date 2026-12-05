package com.google.android.material.internal;

import android.content.pm.ApplicationInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.genai.common.GenAiException;
import com.oplus.flashbacksdk.FlashViews;
import com.payu.paymentparamhelper.PostData;
import com.payu.paymentparamhelper.SkuDiscountDetails;
import com.payu.paymentparamhelper.siparams.BeneficiaryDetails;
import com.payu.paymentparamhelper.siparams.SIParamsDetails;
import com.payu.paymentparamhelper.siparams.enums.BeneficiaryAccountType;
import com.payu.paymentparamhelper.siparams.enums.BillingCycle;
import com.payu.paymentparamhelper.siparams.enums.BillingLimit;
import com.payu.paymentparamhelper.siparams.enums.BillingRule;
import com.payu.paymentparamhelper.threeDS2Params.SDKEphemParams;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.apputils.AddressSingleStepConfiguration;
import in.swiggy.android.apputils.AddressTwoStepScreen2Configuration;
import in.swiggy.android.apputils.EditAddressFormFieldsConfig;
import in.swiggy.android.apputils.PickLocationConfiguration;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.couponless_offers_kit.data.discount.CTA;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.dochatbot.model.AIBotParams;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.feature.egregiouscart.EgregiousCartFrequencyCapping;
import in.swiggy.android.imPdp.data.SharedViewData;
import in.swiggy.android.instamart_base.offer.PdpOfferData;
import in.swiggy.android.instamart_base.product.EmiInfo;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayBundle;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import in.swiggy.android.mndutils.model.LiteModeConfig;
import in.swiggy.android.nudgeFramework.network.models.NudgeAction;
import in.swiggy.android.referral.faq.FaqModel;
import in.swiggy.android.swiggylynx.model.DeliveryRatingClickEventNavArgs;
import in.swiggy.android.swiggylynx.plugin.payment.walletplugin.WalletPlugin$Companion$ActivityResponseData;
import in.swiggy.android.swiggylynx.plugin.restempathy.RestEmpathySharePayload;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.relay.RelayInfo;
import in.swiggy.android.track.v4.deeplink.model.QuickActionLoaderData;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22190a;

    public /* synthetic */ f(int i2) {
        this.f22190a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        HashMap map = null;
        ArrayList arrayList4 = null;
        switch (this.f22190a) {
            case 0:
                int i2 = parcel.readInt();
                ParcelableSparseIntArray parcelableSparseIntArray = new ParcelableSparseIntArray(i2);
                int[] iArr = new int[i2];
                int[] iArr2 = new int[i2];
                parcel.readIntArray(iArr);
                parcel.readIntArray(iArr2);
                for (int i3 = 0; i3 < i2; i3++) {
                    parcelableSparseIntArray.put(iArr[i3], iArr2[i3]);
                }
                return parcelableSparseIntArray;
            case 1:
                parcel.getClass();
                FlashViews flashViews = new FlashViews();
                flashViews.f25074c = Integer.MAX_VALUE;
                flashViews.f25075d = "common";
                flashViews.b = parcel.readInt();
                Object objCreateFromParcel = ApplicationInfo.CREATOR.createFromParcel(parcel);
                objCreateFromParcel.getClass();
                flashViews.f25073a = (ApplicationInfo) objCreateFromParcel;
                int i4 = parcel.readInt();
                flashViews.f25074c = (i4 <= 0 || i4 > Integer.MAX_VALUE) ? 1 : i4;
                String string = parcel.readString();
                if (string != null) {
                    flashViews.f25075d = string;
                }
                return flashViews;
            case 2:
                PostData postData = new PostData();
                postData.f25162a = parcel.readString();
                postData.b = parcel.readString();
                postData.f25163c = parcel.readInt();
                return postData;
            case 3:
                SkuDiscountDetails skuDiscountDetails = new SkuDiscountDetails();
                skuDiscountDetails.f25168a = parcel.readDouble();
                skuDiscountDetails.b = parcel.readDouble();
                skuDiscountDetails.f25169c = parcel.readDouble();
                return skuDiscountDetails;
            case 4:
                BeneficiaryDetails beneficiaryDetails = new BeneficiaryDetails();
                beneficiaryDetails.f25173a = parcel.readString();
                beneficiaryDetails.b = parcel.readString();
                beneficiaryDetails.f25174c = parcel.readString();
                beneficiaryDetails.f25176e = BeneficiaryAccountType.valueOf(parcel.readString());
                beneficiaryDetails.f25175d = parcel.readString();
                return beneficiaryDetails;
            case 5:
                SIParamsDetails sIParamsDetails = new SIParamsDetails();
                sIParamsDetails.f25185d = "INR";
                sIParamsDetails.b = parcel.readInt();
                sIParamsDetails.f25184c = parcel.readString();
                sIParamsDetails.f25185d = parcel.readString();
                sIParamsDetails.f25186e = parcel.readString();
                sIParamsDetails.f25187f = parcel.readString();
                sIParamsDetails.f25188g = parcel.readString();
                sIParamsDetails.f25183a = BillingCycle.valueOf(parcel.readString());
                sIParamsDetails.f25190i = BillingLimit.valueOf(parcel.readString());
                sIParamsDetails.f25191j = BillingRule.valueOf(parcel.readString());
                sIParamsDetails.f25192k = parcel.readString();
                sIParamsDetails.f25189h = parcel.readInt() == 1;
                return sIParamsDetails;
            case 6:
                SDKEphemParams sDKEphemParams = new SDKEphemParams();
                sDKEphemParams.f25194a = parcel.readString();
                sDKEphemParams.b = parcel.readString();
                sDKEphemParams.f25195c = parcel.readString();
                sDKEphemParams.f25196d = parcel.readString();
                return sDKEphemParams;
            case 7:
                parcel.getClass();
                return new AddressSingleStepConfiguration(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), (SearchedLocationUiDataConfiguration) parcel.readParcelable(AddressSingleStepConfiguration.class.getClassLoader()), parcel.readInt() != 0, parcel.readString(), parcel.readString());
            case 8:
                parcel.getClass();
                return new AddressTwoStepScreen2Configuration(parcel.readInt() != 0, parcel.readString(), parcel.readString(), (SearchedLocationUiDataConfiguration) parcel.readParcelable(AddressTwoStepScreen2Configuration.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, (AddressFormConfiguration) parcel.readParcelable(AddressTwoStepScreen2Configuration.class.getClassLoader()));
            case 9:
                parcel.getClass();
                return new EditAddressFormFieldsConfig((AddressFormConfiguration) parcel.readParcelable(EditAddressFormFieldsConfig.class.getClassLoader()), parcel.readString());
            case 10:
                parcel.getClass();
                return new PickLocationConfiguration(parcel.readInt() != 0, parcel.readString(), (SearchedLocationUiDataConfiguration) parcel.readParcelable(PickLocationConfiguration.class.getClassLoader()), parcel.readString());
            case 11:
                parcel.getClass();
                String string2 = parcel.readString();
                boolean z = parcel.readInt() != 0;
                CustomizeItemWidget customizeItemWidget = (CustomizeItemWidget) parcel.readParcelable(GiftCardCustomizationLaunchParams.class.getClassLoader());
                if (parcel.readInt() != 0) {
                    int i5 = parcel.readInt();
                    ArrayList arrayList5 = new ArrayList(i5);
                    for (int i6 = 0; i6 != i5; i6++) {
                        int i7 = parcel.readInt();
                        HashMap map2 = new HashMap(i7);
                        for (int i8 = 0; i8 != i7; i8++) {
                            map2.put(parcel.readString(), parcel.readString());
                        }
                        arrayList5.add(map2);
                    }
                    arrayList2 = arrayList5;
                }
                return new GiftCardCustomizationLaunchParams(string2, z, customizeItemWidget, arrayList2);
            case 12:
                parcel.getClass();
                if (parcel.readInt() == 0) {
                    linkedHashMap = null;
                } else {
                    int i9 = parcel.readInt();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(i9);
                    for (int i10 = 0; i10 != i9; i10++) {
                        linkedHashMap2.put(StoreType.valueOf(parcel.readString()), parcel.readString());
                    }
                    linkedHashMap = linkedHashMap2;
                }
                return new CouponLessCroutonData(linkedHashMap, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? CTA.CREATOR.createFromParcel(parcel) : null);
            case 13:
                parcel.getClass();
                return new AIBotParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
            case 14:
                parcel.getClass();
                return new Contact(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
            case 15:
                parcel.getClass();
                return new EgregiousCartFrequencyCapping(parcel.readString(), parcel.readLong());
            case 16:
                parcel.getClass();
                return new SharedViewData(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            case 17:
                parcel.getClass();
                EmiInfo emiInfoCreateFromParcel = parcel.readInt() == 0 ? null : EmiInfo.CREATOR.createFromParcel(parcel);
                int i11 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i11);
                int iA = 0;
                while (iA != i11) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(OfferPanel.CREATOR, parcel, arrayList6, iA, 1);
                }
                if (parcel.readInt() != 0) {
                    int i12 = parcel.readInt();
                    ArrayList arrayList7 = new ArrayList(i12);
                    int iA2 = 0;
                    while (iA2 != i12) {
                        iA2 = com.swiggy.gandalf.widgets.v2.h.a(OfferCallout.CREATOR, parcel, arrayList7, iA2, 1);
                    }
                    arrayList4 = arrayList7;
                }
                return new PdpOfferData(emiInfoCreateFromParcel, arrayList6, arrayList4);
            case 18:
                parcel.getClass();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i13 = parcel.readInt();
                    ArrayList arrayList8 = new ArrayList(i13);
                    for (int i14 = 0; i14 != i13; i14++) {
                        int i15 = parcel.readInt();
                        HashMap map3 = new HashMap(i15);
                        for (int i16 = 0; i16 != i15; i16++) {
                            map3.put(parcel.readString(), parcel.readString());
                        }
                        arrayList8.add(map3);
                    }
                    arrayList = arrayList8;
                }
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i17 = parcel.readInt();
                    map = new HashMap(i17);
                    for (int i18 = 0; i18 != i17; i18++) {
                        map.put(parcel.readString(), parcel.readString());
                    }
                }
                return new SplitPageOverlayBundle(string3, string4, string5, string6, string7, string8, arrayList, string9, string10, map);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                parcel.getClass();
                return new InstamartToolTipUrls(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 20:
                parcel.getClass();
                ToolTipType toolTipTypeValueOf = ToolTipType.valueOf(parcel.readString());
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                ToolTipConfig toolTipConfig = (ToolTipConfig) parcel.readParcelable(ToolTipTargetData.class.getClassLoader());
                Function0 function0 = (Function0) parcel.readSerializable();
                Function0 function1 = (Function0) parcel.readSerializable();
                AnalyticsData analyticsData = (AnalyticsData) parcel.readParcelable(ToolTipTargetData.class.getClassLoader());
                if (parcel.readInt() != 0) {
                    int i19 = parcel.readInt();
                    arrayList3 = new ArrayList(i19);
                    for (int i20 = 0; i20 != i19; i20++) {
                        int i21 = parcel.readInt();
                        HashMap map4 = new HashMap(i21);
                        for (int i22 = 0; i22 != i21; i22++) {
                            map4.put(parcel.readString(), parcel.readString());
                        }
                        arrayList3.add(map4);
                    }
                }
                return new ToolTipTargetData(toolTipTypeValueOf, string11, string12, toolTipConfig, function0, function1, analyticsData, arrayList3, parcel.readInt() != 0);
            case 21:
                parcel.getClass();
                return new LocationGPSFragmentDataHolder(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case 22:
                parcel.getClass();
                return new LiteModeConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (Function0) parcel.readSerializable(), parcel.readInt(), (Function0) parcel.readSerializable(), (Function0) parcel.readSerializable());
            case 23:
                parcel.getClass();
                return new NudgeAction(parcel.readString(), parcel.readString(), parcel.readString());
            case 24:
                parcel.getClass();
                return new FaqModel(parcel.readString(), parcel.readString());
            case 25:
                parcel.getClass();
                return new DeliveryRatingClickEventNavArgs(parcel.readString(), parcel.readString(), parcel.readString());
            case 26:
                parcel.getClass();
                return new WalletPlugin$Companion$ActivityResponseData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                parcel.getClass();
                return new RestEmpathySharePayload(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 28:
                parcel.getClass();
                return new RelayInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (AnalyticsData) parcel.readParcelable(RelayInfo.class.getClassLoader()));
            default:
                parcel.getClass();
                return new QuickActionLoaderData(parcel.readInt(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f22190a) {
            case 0:
                return new ParcelableSparseIntArray[i2];
            case 1:
                return new FlashViews[i2];
            case 2:
                return new PostData[i2];
            case 3:
                return new SkuDiscountDetails[i2];
            case 4:
                return new BeneficiaryDetails[i2];
            case 5:
                return new SIParamsDetails[i2];
            case 6:
                return new SDKEphemParams[i2];
            case 7:
                return new AddressSingleStepConfiguration[i2];
            case 8:
                return new AddressTwoStepScreen2Configuration[i2];
            case 9:
                return new EditAddressFormFieldsConfig[i2];
            case 10:
                return new PickLocationConfiguration[i2];
            case 11:
                return new GiftCardCustomizationLaunchParams[i2];
            case 12:
                return new CouponLessCroutonData[i2];
            case 13:
                return new AIBotParams[i2];
            case 14:
                return new Contact[i2];
            case 15:
                return new EgregiousCartFrequencyCapping[i2];
            case 16:
                return new SharedViewData[i2];
            case 17:
                return new PdpOfferData[i2];
            case 18:
                return new SplitPageOverlayBundle[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new InstamartToolTipUrls[i2];
            case 20:
                return new ToolTipTargetData[i2];
            case 21:
                return new LocationGPSFragmentDataHolder[i2];
            case 22:
                return new LiteModeConfig[i2];
            case 23:
                return new NudgeAction[i2];
            case 24:
                return new FaqModel[i2];
            case 25:
                return new DeliveryRatingClickEventNavArgs[i2];
            case 26:
                return new WalletPlugin$Companion$ActivityResponseData[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new RestEmpathySharePayload[i2];
            case 28:
                return new RelayInfo[i2];
            default:
                return new QuickActionLoaderData[i2];
        }
    }
}
