package in.swiggy.android.trackkit.models;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.primaryfilters.vegmode.VegModeState;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipChromeConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerConfig;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AnalyticsDataModel;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.ContentBlockV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.HalfCardDisplayType;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTextInfo;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.dialog.OfferAlertConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.OrderInfoTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.ValueSaverTooltipConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67913a;

    public /* synthetic */ a(int i2) {
        this.f67913a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        int iA = 0;
        Boolean boolValueOf4 = null;
        Boolean boolValueOf5 = null;
        Boolean boolValueOf6 = null;
        switch (this.f67913a) {
            case 0:
                parcel.getClass();
                return new TrackFTUEToolTipData(parcel.readString(), parcel.readInt(), FTUEType.valueOf(parcel.readString()));
            case 1:
                parcel.getClass();
                return new VegModeState(VegModeToggleState.valueOf(parcel.readString()), parcel.readString(), parcel.readInt(), parcel.readInt());
            case 2:
                parcel.getClass();
                return new DoTextInfoV2(parcel.readString(), TextColor.valueOf(parcel.readString()), parcel.readInt() != 0 ? TextStyleV2.valueOf(parcel.readString()) : null, parcel.readInt() != 0);
            case 3:
                parcel.getClass();
                return new TooltipChromeConfig(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : TooltipPointerConfig.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null);
            case 4:
                parcel.getClass();
                DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) parcel.readParcelable(AdditionalInfo.class.getClassLoader());
                DoTextInfoV2 doTextInfoV3 = (DoTextInfoV2) parcel.readParcelable(AdditionalInfo.class.getClassLoader());
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i2 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i2);
                    while (iA != i2) {
                        iA = h.a(ContentBlockV2.CREATOR, parcel, arrayList2, iA, 1);
                    }
                    arrayList = arrayList2;
                }
                return new AdditionalInfo(doTextInfoV2, doTextInfoV3, arrayList, parcel.readInt() == 0 ? null : HalfCardDisplayType.valueOf(parcel.readString()), ThemeType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : AnalyticsDataModel.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? CtaBlock.CREATOR.createFromParcel(parcel) : null, parcel.readString());
            case 5:
                parcel.getClass();
                DoTextInfoV2 doTextInfoV4 = (DoTextInfoV2) parcel.readParcelable(ContentBlockV2.class.getClassLoader());
                DoTextInfoV2 doTextInfoV5 = (DoTextInfoV2) parcel.readParcelable(ContentBlockV2.class.getClassLoader());
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                while (iA != i3) {
                    arrayList3.add(parcel.readParcelable(ContentBlockV2.class.getClassLoader()));
                    iA++;
                }
                return new ContentBlockV2(doTextInfoV4, doTextInfoV5, arrayList3, parcel.readInt() != 0 ? CtaBlock.CREATOR.createFromParcel(parcel) : null);
            case 6:
                parcel.getClass();
                return new OutletTextInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 7:
                parcel.getClass();
                return new OfferAlertConfig(parcel.readString(), parcel.readString(), parcel.readString());
            case 8:
                parcel.getClass();
                float f2 = parcel.readFloat();
                float f3 = parcel.readFloat();
                String string = parcel.readString();
                boolean z = parcel.readInt() != 0;
                CornerRadius cornerRadius = (CornerRadius) parcel.readParcelable(ImageTooltipConfig.class.getClassLoader());
                RectF rectF = (RectF) parcel.readParcelable(ImageTooltipConfig.class.getClassLoader());
                Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Float fValueOf2 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                if (parcel.readInt() != 0) {
                    boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new ImageTooltipConfig(f2, f3, string, z, cornerRadius, rectF, fValueOf, numValueOf, boolValueOf, numValueOf2, fValueOf2, boolValueOf6);
            case 9:
                parcel.getClass();
                float f4 = parcel.readFloat();
                float f5 = parcel.readFloat();
                String string2 = parcel.readString();
                boolean z2 = parcel.readInt() != 0;
                RectF rectF2 = (RectF) parcel.readParcelable(OrderInfoTooltipConfig.class.getClassLoader());
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Float fValueOf3 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
                }
                Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Float fValueOf4 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                if (parcel.readInt() != 0) {
                    boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new OrderInfoTooltipConfig(f4, f5, string2, z2, rectF2, string3, string4, fValueOf3, numValueOf3, boolValueOf2, numValueOf4, fValueOf4, boolValueOf5, (CornerRadius) parcel.readParcelable(OrderInfoTooltipConfig.class.getClassLoader()));
            default:
                parcel.getClass();
                float f6 = parcel.readFloat();
                float f7 = parcel.readFloat();
                String string5 = parcel.readString();
                boolean z3 = parcel.readInt() != 0;
                RectF rectF3 = (RectF) parcel.readParcelable(ValueSaverTooltipConfig.class.getClassLoader());
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                TextColor textColorValueOf = TextColor.valueOf(parcel.readString());
                Float fValueOf5 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Integer numValueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
                }
                Integer numValueOf6 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Float fValueOf6 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                if (parcel.readInt() != 0) {
                    boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new ValueSaverTooltipConfig(f6, f7, string5, z3, rectF3, string6, string7, textColorValueOf, fValueOf5, numValueOf5, boolValueOf3, numValueOf6, fValueOf6, boolValueOf4);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f67913a) {
            case 0:
                return new TrackFTUEToolTipData[i2];
            case 1:
                return new VegModeState[i2];
            case 2:
                return new DoTextInfoV2[i2];
            case 3:
                return new TooltipChromeConfig[i2];
            case 4:
                return new AdditionalInfo[i2];
            case 5:
                return new ContentBlockV2[i2];
            case 6:
                return new OutletTextInfo[i2];
            case 7:
                return new OfferAlertConfig[i2];
            case 8:
                return new ImageTooltipConfig[i2];
            case 9:
                return new OrderInfoTooltipConfig[i2];
            default:
                return new ValueSaverTooltipConfig[i2];
        }
    }
}
