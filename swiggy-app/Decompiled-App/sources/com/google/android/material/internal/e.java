package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.pushbase.model.action.NavigationAction;
import com.payu.paymentparamhelper.PaymentParams;
import com.payu.paymentparamhelper.Sku;
import com.payu.paymentparamhelper.TokenizedCardAdditionalParam;
import com.payu.paymentparamhelper.siparams.BeneficiaryDetails;
import com.payu.paymentparamhelper.siparams.SIParams;
import com.payu.paymentparamhelper.siparams.SIParamsDetails;
import com.payu.paymentparamhelper.threeDS2Params.SDKDeviceRenderOptions;
import com.payu.paymentparamhelper.threeDS2Params.SDKEphemParams;
import com.payu.paymentparamhelper.threeDS2Params.SDKInfo;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.apputils.DummyMapAddressConfiguration;
import in.swiggy.android.apputils.OFOAddressFormFieldsConfig;
import in.swiggy.android.apputils.models.ExplicitSignalConfigDetails;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.couponless_offers_kit.data.discount.CTA;
import in.swiggy.android.dash.timeline.list.model.ItemDetailRowModel;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetConfig;
import in.swiggy.android.feature.address.alertDialog.AddressDialogData;
import in.swiggy.android.feature.offerPopup.OfferPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel;
import in.swiggy.android.instamartcommons.imReels.model.ImReelsFragmentBundle;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.mndutils.datamodel.ValueSaverToolTipAssetUrls;
import in.swiggy.android.mndutils.model.FtuePopupDataItem;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.NudgePriority;
import in.swiggy.android.nudgeFramework.NudgeTargetScreen;
import in.swiggy.android.nudgeFramework.NudgeType;
import in.swiggy.android.nudgeFramework.network.models.NudgeAction;
import in.swiggy.android.nudgeFramework.network.models.NudgeCta;
import in.swiggy.android.referral.faq.FaqModel;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import in.swiggy.android.swiggylynx.model.DeliveryRatingContextData;
import in.swiggy.android.swiggylynx.plugin.restempathy.RestEmpathyResponsePayload;
import in.swiggy.android.swiggylynx.plugin.restempathy.RestEmpathySharePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.ShareRequestPayload;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo;
import in.swiggy.android.track.remindNudge.HalfCardInfoData;
import java.util.ArrayList;
import java.util.HashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22189a;

    public /* synthetic */ e(int i2) {
        this.f22189a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        int iA = 0;
        switch (this.f22189a) {
            case 0:
                int i2 = parcel.readInt();
                ParcelableSparseBooleanArray parcelableSparseBooleanArray = new ParcelableSparseBooleanArray(i2);
                int[] iArr = new int[i2];
                boolean[] zArr = new boolean[i2];
                parcel.readIntArray(iArr);
                parcel.readBooleanArray(zArr);
                for (int i3 = 0; i3 < i2; i3++) {
                    parcelableSparseBooleanArray.put(iArr[i3], zArr[i3]);
                }
                return parcelableSparseBooleanArray;
            case 1:
                return new NavigationAction(parcel);
            case 2:
                PaymentParams paymentParams = new PaymentParams();
                paymentParams.f25150a = parcel.readString();
                paymentParams.b = parcel.readString();
                paymentParams.f25151c = parcel.readString();
                paymentParams.f25152d = parcel.readString();
                paymentParams.n = parcel.readString();
                paymentParams.o = parcel.readString();
                paymentParams.p = parcel.readString();
                paymentParams.f25161m = parcel.readString();
                paymentParams.f25153e = parcel.readString();
                paymentParams.f25154f = parcel.readString();
                paymentParams.f25155g = parcel.readString();
                paymentParams.s = parcel.readString();
                paymentParams.t = parcel.readString();
                paymentParams.u = parcel.readString();
                paymentParams.v = parcel.readString();
                paymentParams.w = parcel.readString();
                paymentParams.x = parcel.readString();
                paymentParams.y = parcel.readString();
                paymentParams.z = parcel.readString();
                paymentParams.A = parcel.readString();
                paymentParams.f25156h = parcel.readString();
                paymentParams.f25157i = parcel.readString();
                paymentParams.f25158j = parcel.readString();
                paymentParams.f25159k = parcel.readString();
                paymentParams.f25160l = parcel.readString();
                paymentParams.B = parcel.readString();
                paymentParams.C = parcel.readString();
                paymentParams.D = parcel.readString();
                paymentParams.E = parcel.readString();
                paymentParams.F = parcel.readString();
                paymentParams.G = parcel.readString();
                paymentParams.H = parcel.readString();
                paymentParams.I = parcel.readString();
                paymentParams.J = parcel.readString();
                paymentParams.K = parcel.readString();
                paymentParams.L = parcel.readString();
                paymentParams.M = parcel.readString();
                paymentParams.N = parcel.readString();
                paymentParams.O = parcel.readString();
                paymentParams.q = parcel.readString();
                paymentParams.r = parcel.readString();
                paymentParams.P = parcel.readInt();
                paymentParams.Q = parcel.readInt();
                paymentParams.R = parcel.readString();
                paymentParams.S = parcel.readString();
                paymentParams.T = parcel.readString();
                paymentParams.U = parcel.readString();
                paymentParams.V = parcel.readString();
                paymentParams.W = parcel.readString();
                paymentParams.X = parcel.readString();
                paymentParams.Y = parcel.readString();
                paymentParams.p0 = parcel.readString();
                paymentParams.A0 = parcel.readString();
                paymentParams.C0 = parcel.readString();
                paymentParams.c1 = parcel.readString();
                paymentParams.V1 = parcel.readString();
                paymentParams.e1 = parcel.readString();
                paymentParams.g1 = parcel.readString();
                paymentParams.p1 = (SIParams) parcel.readParcelable(SIParams.class.getClassLoader());
                paymentParams.x1 = parcel.readString();
                paymentParams.Z = parcel.readInt();
                paymentParams.c0 = (TokenizedCardAdditionalParam) parcel.readParcelable(TokenizedCardAdditionalParam.class.getClassLoader());
                paymentParams.y1 = parcel.readString();
                paymentParams.A1 = parcel.readInt();
                paymentParams.C1 = parcel.readString();
                paymentParams.T1 = parcel.readString();
                paymentParams.U1 = parcel.readString();
                paymentParams.W1 = parcel.readString();
                paymentParams.X1 = parcel.readString();
                paymentParams.Y1 = parcel.readString();
                paymentParams.g2 = (SDKInfo) parcel.readParcelable(SDKInfo.class.getClassLoader());
                paymentParams.h2 = parcel.readString();
                paymentParams.i2 = parcel.readString();
                paymentParams.j2 = parcel.readString();
                paymentParams.k2 = parcel.readString();
                paymentParams.Z1 = parcel.readString();
                paymentParams.a2 = parcel.readString();
                paymentParams.b2 = parcel.readString();
                paymentParams.c2 = parcel.readString();
                paymentParams.l2 = parcel.readInt() == 1;
                paymentParams.m2 = parcel.readString();
                paymentParams.d2 = parcel.readString();
                paymentParams.n2 = parcel.readString();
                paymentParams.e2 = parcel.readString();
                paymentParams.f2 = parcel.readString();
                paymentParams.o2 = parcel.readString();
                paymentParams.p2 = parcel.readString();
                paymentParams.q2 = parcel.readString();
                paymentParams.r2 = parcel.readString();
                paymentParams.s2 = parcel.readString();
                paymentParams.t2 = parcel.readString();
                paymentParams.u2 = parcel.createStringArrayList();
                paymentParams.v2 = parcel.readString();
                paymentParams.w2 = parcel.readString();
                return paymentParams;
            case 3:
                Sku sku = new Sku();
                sku.f25164a = parcel.readString();
                sku.b = parcel.readString();
                sku.f25165c = parcel.readInt();
                sku.f25166d = parcel.readByte() != 0;
                sku.f25167e = parcel.readString();
                return sku;
            case 4:
                TokenizedCardAdditionalParam tokenizedCardAdditionalParam = new TokenizedCardAdditionalParam();
                tokenizedCardAdditionalParam.f25170a = parcel.readString();
                tokenizedCardAdditionalParam.b = parcel.readString();
                tokenizedCardAdditionalParam.f25171c = parcel.readString();
                tokenizedCardAdditionalParam.f25172d = parcel.readString();
                return tokenizedCardAdditionalParam;
            case 5:
                SIParams sIParams = new SIParams();
                sIParams.f25177a = null;
                sIParams.b = "1";
                sIParams.f25177a = parcel.readString();
                sIParams.b = parcel.readString();
                sIParams.f25178c = parcel.readByte() != 0;
                sIParams.f25179d = (SIParamsDetails) parcel.readParcelable(SIParamsDetails.class.getClassLoader());
                sIParams.f25182g = (BeneficiaryDetails) parcel.readParcelable(BeneficiaryDetails.class.getClassLoader());
                sIParams.f25180e = parcel.readString();
                sIParams.f25181f = parcel.readString();
                return sIParams;
            case 6:
                SDKDeviceRenderOptions sDKDeviceRenderOptions = new SDKDeviceRenderOptions();
                sDKDeviceRenderOptions.f25193a = parcel.readString();
                sDKDeviceRenderOptions.b = parcel.createStringArrayList();
                return sDKDeviceRenderOptions;
            case 7:
                SDKInfo sDKInfo = new SDKInfo();
                sDKInfo.f25197a = parcel.readString();
                sDKInfo.b = parcel.readString();
                sDKInfo.f25198c = parcel.readString();
                sDKInfo.f25199d = parcel.readString();
                sDKInfo.f25200e = parcel.readString();
                sDKInfo.f25201f = (SDKEphemParams) parcel.readParcelable(SDKEphemParams.class.getClassLoader());
                sDKInfo.f25202g = (SDKDeviceRenderOptions) parcel.readParcelable(SDKDeviceRenderOptions.class.getClassLoader());
                return sDKInfo;
            case 8:
                parcel.getClass();
                return new AddressTwoStepScreen1Configuration(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), (SearchedLocationUiDataConfiguration) parcel.readParcelable(AddressTwoStepScreen1Configuration.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, parcel.readString(), (AddressFormConfiguration) parcel.readParcelable(AddressTwoStepScreen1Configuration.class.getClassLoader()));
            case 9:
                parcel.getClass();
                return new DummyMapAddressConfiguration(parcel.readInt() != 0);
            case 10:
                parcel.getClass();
                AddressFormConfiguration addressFormConfiguration = (AddressFormConfiguration) parcel.readParcelable(OFOAddressFormFieldsConfig.class.getClassLoader());
                String string = parcel.readString();
                SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration2 = (SearchedLocationUiDataConfiguration) parcel.readParcelable(OFOAddressFormFieldsConfig.class.getClassLoader());
                if (parcel.readInt() != 0) {
                    searchedLocationUiDataConfiguration = searchedLocationUiDataConfiguration2;
                    z = true;
                } else {
                    z = false;
                    searchedLocationUiDataConfiguration = searchedLocationUiDataConfiguration2;
                }
                return new OFOAddressFormFieldsConfig(addressFormConfiguration, string, searchedLocationUiDataConfiguration, z, parcel.readInt() != 0 ? AddressFormFocusField.valueOf(parcel.readString()) : null);
            case 11:
                parcel.getClass();
                return new ExplicitSignalConfigDetails(parcel.readString(), parcel.readString());
            case 12:
                parcel.getClass();
                return new CTA(parcel.readString(), parcel.readString());
            case 13:
                parcel.getClass();
                return new ItemDetailRowModel(parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readString(), (PaymentDetailUnit) parcel.readParcelable(ItemDetailRowModel.class.getClassLoader()));
            case 14:
                parcel.getClass();
                return new DineoutOfferDetailsBottomSheetConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), BusinessLine.valueOf(parcel.readString()), (AnalyticsData) parcel.readParcelable(DineoutOfferDetailsBottomSheetConfig.class.getClassLoader()));
            case 15:
                parcel.getClass();
                return new AddressDialogData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 16:
                parcel.getClass();
                return new OfferPopup((PopupInfo) parcel.readParcelable(OfferPopup.class.getClassLoader()), parcel.readString(), parcel.readString());
            case 17:
                parcel.getClass();
                String string2 = parcel.readString();
                int i4 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i4);
                while (iA != i4) {
                    arrayList3.add(parcel.readParcelable(UpdateShoppingListModel.class.getClassLoader()));
                    iA++;
                }
                return new UpdateShoppingListModel(string2, arrayList3, parcel.createStringArrayList());
            case 18:
                parcel.getClass();
                return new in.swiggy.android.instamart_base.store.data.CTA(parcel.readString(), parcel.readString());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                parcel.getClass();
                if (parcel.readInt() != 0) {
                    int i5 = parcel.readInt();
                    arrayList2 = new ArrayList(i5);
                    for (int i6 = 0; i6 != i5; i6++) {
                        int i7 = parcel.readInt();
                        HashMap map = new HashMap(i7);
                        for (int i8 = 0; i8 != i7; i8++) {
                            map.put(parcel.readString(), parcel.readString());
                        }
                        arrayList2.add(map);
                    }
                }
                return new ImReelsFragmentBundle(parcel.readString(), arrayList2);
            case 20:
                parcel.getClass();
                return new LabelViewAttributes(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            case 21:
                parcel.getClass();
                return new ValueSaverToolTipAssetUrls(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 22:
                parcel.getClass();
                return new FtuePopupDataItem(parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            case 23:
                parcel.getClass();
                return new Nudge(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), NudgeType.valueOf(parcel.readString()), NudgeTargetScreen.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() != 0 ? NudgeCta.CREATOR.createFromParcel(parcel) : null, NudgePriority.valueOf(parcel.readString()));
            case 24:
                parcel.getClass();
                String string3 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i9 = parcel.readInt();
                    ArrayList arrayList4 = new ArrayList(i9);
                    while (iA != i9) {
                        iA = com.swiggy.gandalf.widgets.v2.h.a(NudgeAction.CREATOR, parcel, arrayList4, iA, 1);
                    }
                    arrayList = arrayList4;
                }
                return new NudgeCta(string3, arrayList);
            case 25:
                parcel.getClass();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                int i10 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i10);
                while (iA != i10) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(FaqModel.CREATOR, parcel, arrayList5, iA, 1);
                }
                return new ReferralFaqModel(string4, string5, arrayList5);
            case 26:
                parcel.getClass();
                return new DeliveryRatingContextData(parcel.readString(), parcel.readString());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                parcel.getClass();
                return new RestEmpathyResponsePayload(parcel.readString(), parcel.readString(), parcel.readString(), RestEmpathySharePayload.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString());
            case 28:
                parcel.getClass();
                return new ShareRequestPayload(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            default:
                parcel.getClass();
                return new HalfCardInfoData((HalfCardSectionInfo) parcel.readParcelable(HalfCardInfoData.class.getClassLoader()), (SubHeaderInfo) parcel.readParcelable(HalfCardInfoData.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f22189a) {
            case 0:
                return new ParcelableSparseBooleanArray[i2];
            case 1:
                return new NavigationAction[i2];
            case 2:
                return new PaymentParams[i2];
            case 3:
                return new Sku[i2];
            case 4:
                return new TokenizedCardAdditionalParam[i2];
            case 5:
                return new SIParams[i2];
            case 6:
                return new SDKDeviceRenderOptions[i2];
            case 7:
                return new SDKInfo[i2];
            case 8:
                return new AddressTwoStepScreen1Configuration[i2];
            case 9:
                return new DummyMapAddressConfiguration[i2];
            case 10:
                return new OFOAddressFormFieldsConfig[i2];
            case 11:
                return new ExplicitSignalConfigDetails[i2];
            case 12:
                return new CTA[i2];
            case 13:
                return new ItemDetailRowModel[i2];
            case 14:
                return new DineoutOfferDetailsBottomSheetConfig[i2];
            case 15:
                return new AddressDialogData[i2];
            case 16:
                return new OfferPopup[i2];
            case 17:
                return new UpdateShoppingListModel[i2];
            case 18:
                return new in.swiggy.android.instamart_base.store.data.CTA[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new ImReelsFragmentBundle[i2];
            case 20:
                return new LabelViewAttributes[i2];
            case 21:
                return new ValueSaverToolTipAssetUrls[i2];
            case 22:
                return new FtuePopupDataItem[i2];
            case 23:
                return new Nudge[i2];
            case 24:
                return new NudgeCta[i2];
            case 25:
                return new ReferralFaqModel[i2];
            case 26:
                return new DeliveryRatingContextData[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new RestEmpathyResponsePayload[i2];
            case 28:
                return new ShareRequestPayload[i2];
            default:
                return new HalfCardInfoData[i2];
        }
    }
}
