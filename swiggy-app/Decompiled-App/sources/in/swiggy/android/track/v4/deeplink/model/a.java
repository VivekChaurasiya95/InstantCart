package in.swiggy.android.track.v4.deeplink.model;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.trackkit.models.TrackOrderStatusPnData;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.tooltip.DineCashTooltipConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerShape;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AnalyticsDataModel;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTextInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;
import in.swiggy.dls.im.componentkit.items.tooltip.DECXChatTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.MaxsaverrTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.SwitchTooltipConfig;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66824a;

    public /* synthetic */ a(int i2) {
        this.f66824a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ArrayList arrayList;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        Boolean boolValueOf7;
        Boolean boolValueOf8;
        switch (this.f66824a) {
            case 0:
                parcel.getClass();
                return new RatingHalfCardExtraData(parcel.readString());
            case 1:
                parcel.getClass();
                return new TrackOrderStatusPnData(parcel.readInt() != 0, parcel.readString());
            case 2:
                parcel.getClass();
                return new CornerRadius(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()));
            case 3:
                parcel.getClass();
                float f2 = parcel.readFloat();
                float f3 = parcel.readFloat();
                String string = parcel.readString();
                boolean z = parcel.readInt() != 0;
                RectF rectF = (RectF) parcel.readParcelable(DineCashTooltipConfig.class.getClassLoader());
                Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Float fValueOf2 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                if (parcel.readInt() == 0) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
                }
                CornerRadius cornerRadiusCreateFromParcel = parcel.readInt() == 0 ? null : CornerRadius.CREATOR.createFromParcel(parcel);
                Parcelable.Creator<DoTextInfoV2> creator = DoTextInfoV2.CREATOR;
                return new DineCashTooltipConfig(f2, f3, string, z, rectF, fValueOf, numValueOf, boolValueOf, numValueOf2, fValueOf2, boolValueOf2, cornerRadiusCreateFromParcel, creator.createFromParcel(parcel), creator.createFromParcel(parcel), parcel.readString());
            case 4:
                parcel.getClass();
                return new TooltipPointerConfig(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), TooltipPointerShape.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            case 5:
                parcel.getClass();
                return new AnalyticsDataModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 6:
                parcel.getClass();
                return new CtaBlock(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 7:
                parcel.getClass();
                String string2 = parcel.readString();
                ThemeType themeTypeValueOf = ThemeType.valueOf(parcel.readString());
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i2 = parcel.readInt();
                    arrayList = new ArrayList(i2);
                    int iA = 0;
                    while (iA != i2) {
                        iA = h.a(OutletTextInfo.CREATOR, parcel, arrayList, iA, 1);
                    }
                }
                return new OutletTimingData(string2, themeTypeValueOf, arrayList, (Function0) parcel.readSerializable());
            case 8:
                parcel.getClass();
                float f4 = parcel.readFloat();
                float f5 = parcel.readFloat();
                String string3 = parcel.readString();
                boolean z2 = parcel.readInt() != 0;
                RectF rectF2 = (RectF) parcel.readParcelable(DECXChatTooltipConfig.class.getClassLoader());
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                Float fValueOf3 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
                }
                Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Float fValueOf4 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                if (parcel.readInt() == 0) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new DECXChatTooltipConfig(f4, f5, string3, z2, rectF2, string4, string5, fValueOf3, numValueOf3, boolValueOf3, numValueOf4, fValueOf4, boolValueOf4);
            case 9:
                parcel.getClass();
                float f6 = parcel.readFloat();
                float f7 = parcel.readFloat();
                String string6 = parcel.readString();
                boolean z3 = parcel.readInt() != 0;
                RectF rectF3 = (RectF) parcel.readParcelable(MaxsaverrTooltipConfig.class.getClassLoader());
                String string7 = parcel.readString();
                boolean z4 = parcel.readInt() != 0;
                Float fValueOf5 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Integer numValueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
                }
                Integer numValueOf6 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Float fValueOf6 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                if (parcel.readInt() == 0) {
                    boolValueOf6 = null;
                } else {
                    boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new MaxsaverrTooltipConfig(f6, f7, string6, z3, rectF3, string7, z4, fValueOf5, numValueOf5, boolValueOf5, numValueOf6, fValueOf6, boolValueOf6);
            case 10:
                parcel.getClass();
                float f8 = parcel.readFloat();
                float f9 = parcel.readFloat();
                float f10 = parcel.readFloat();
                float f11 = parcel.readFloat();
                float f12 = parcel.readFloat();
                float f13 = parcel.readFloat();
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                float f14 = parcel.readFloat();
                float f15 = parcel.readFloat();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                boolean z5 = parcel.readInt() != 0;
                RectF rectF4 = (RectF) parcel.readParcelable(SwitchTooltipConfig.class.getClassLoader());
                Float fValueOf7 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Integer numValueOf7 = parcel.readInt() == 0 ? boolValueOf8 : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    boolValueOf7 = boolValueOf8;
                } else {
                    boolValueOf7 = Boolean.valueOf(parcel.readInt() != 0);
                }
                Integer numValueOf8 = parcel.readInt() == 0 ? boolValueOf8 : Integer.valueOf(parcel.readInt());
                Float fValueOf8 = parcel.readInt() == 0 ? boolValueOf8 : Float.valueOf(parcel.readFloat());
                if (parcel.readInt() != 0) {
                    boolValueOf8 = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new SwitchTooltipConfig(f8, f9, f10, f11, f12, f13, i3, i4, i5, f14, f15, string8, string9, string10, z5, rectF4, fValueOf7, numValueOf7, boolValueOf7, numValueOf8, fValueOf8, boolValueOf8, (CornerRadius) parcel.readParcelable(SwitchTooltipConfig.class.getClassLoader()));
            default:
                return new m.a(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f66824a) {
            case 0:
                return new RatingHalfCardExtraData[i2];
            case 1:
                return new TrackOrderStatusPnData[i2];
            case 2:
                return new CornerRadius[i2];
            case 3:
                return new DineCashTooltipConfig[i2];
            case 4:
                return new TooltipPointerConfig[i2];
            case 5:
                return new AnalyticsDataModel[i2];
            case 6:
                return new CtaBlock[i2];
            case 7:
                return new OutletTimingData[i2];
            case 8:
                return new DECXChatTooltipConfig[i2];
            case 9:
                return new MaxsaverrTooltipConfig[i2];
            case 10:
                return new SwitchTooltipConfig[i2];
            default:
                return new m.a[i2];
        }
    }
}
