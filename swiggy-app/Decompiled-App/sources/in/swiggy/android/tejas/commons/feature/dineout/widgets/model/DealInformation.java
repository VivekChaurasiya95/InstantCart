package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010\u001fJ\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010'J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010'J\u0012\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010'J\u0012\u00108\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b:\u00109J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010'J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010'J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010'J\u0012\u0010>\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b>\u0010?Jà\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bB\u0010'J\u0010\u0010C\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bC\u0010\u001fJ\u001a\u0010G\u001a\u00020F2\b\u0010E\u001a\u0004\u0018\u00010DHÖ\u0003¢\u0006\u0004\bG\u0010HR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010K\u001a\u0004\bL\u0010)R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010K\u001a\u0004\bM\u0010)R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010N\u001a\u0004\bO\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010N\u001a\u0004\bP\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bQ\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010I\u001a\u0004\bR\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010S\u001a\u0004\bT\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010U\u001a\u0004\bV\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010W\u001a\u0004\bX\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010Y\u001a\u0004\bZ\u00106R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010I\u001a\u0004\b[\u0010'R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\\\u001a\u0004\b]\u00109R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\\\u001a\u0004\b^\u00109R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010I\u001a\u0004\b_\u0010'R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\b`\u0010'R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010I\u001a\u0004\ba\u0010'R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010b\u001a\u0004\bc\u0010?¨\u0006d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;", "Landroid/os/Parcelable;", "", "dealId", "", "mrp", "offerPrice", "minAllowed", "maxAllowed", "minWarning", "maxWarning", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;", "badge", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Status;", "status", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/ButtonTypeData;", "buttonType", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "buttonCTA", "tncBackgroundColor", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "tncTitle", "tncSubTitle", "statusCommText", "statusCommTextColor", "statusCommIcon", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "dinecashPrice", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;IILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Status;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/ButtonTypeData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;", "component9", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Status;", "component10", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/ButtonTypeData;", "component11", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component12", "component13", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component14", "component15", "component16", "component17", "component18", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;IILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Status;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/ButtonTypeData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDealId", "Ljava/lang/Integer;", "getMrp", "getOfferPrice", "I", "getMinAllowed", "getMaxAllowed", "getMinWarning", "getMaxWarning", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;", "getBadge", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Status;", "getStatus", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/ButtonTypeData;", "getButtonType", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getButtonCTA", "getTncBackgroundColor", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getTncTitle", "getTncSubTitle", "getStatusCommText", "getStatusCommTextColor", "getStatusCommIcon", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "getDinecashPrice", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealInformation implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DealInformation> CREATOR = new Creator();
    private final Badge badge;
    private final CTA buttonCTA;
    private final ButtonTypeData buttonType;
    private final String dealId;
    private final DineCashPrice dinecashPrice;
    private final int maxAllowed;

    @NotNull
    private final String maxWarning;
    private final int minAllowed;

    @NotNull
    private final String minWarning;
    private final Integer mrp;
    private final Integer offerPrice;
    private final Status status;
    private final String statusCommIcon;
    private final String statusCommText;
    private final String statusCommTextColor;
    private final String tncBackgroundColor;
    private final TextInfoV2 tncSubTitle;
    private final TextInfoV2 tncTitle;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<DealInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final DealInformation createFromParcel(Parcel parcel) {
            Integer numValueOf;
            ButtonTypeData buttonTypeData;
            parcel.getClass();
            String string = parcel.readString();
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                numValueOf = null;
                buttonTypeData = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
                buttonTypeData = null;
            }
            ButtonTypeData buttonTypeData2 = buttonTypeData;
            return new DealInformation(string, numValueOf2, numValueOf, parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), (Badge) (parcel.readInt() == 0 ? buttonTypeData2 : Badge.CREATOR.createFromParcel(parcel)), parcel.readInt() == 0 ? buttonTypeData2 : Status.valueOf(parcel.readString()), parcel.readInt() == 0 ? buttonTypeData2 : ButtonTypeData.valueOf(parcel.readString()), (CTA) (parcel.readInt() == 0 ? buttonTypeData2 : CTA.CREATOR.createFromParcel(parcel)), parcel.readString(), (TextInfoV2) parcel.readSerializable(), (TextInfoV2) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), (DineCashPrice) (parcel.readInt() == 0 ? buttonTypeData2 : DineCashPrice.CREATOR.createFromParcel(parcel)));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DealInformation[] newArray(int i2) {
            return new DealInformation[i2];
        }
    }

    public /* synthetic */ DealInformation(String str, Integer num, Integer num2, int i2, int i3, String str2, String str3, Badge badge, Status status, ButtonTypeData buttonTypeData, CTA cta, String str4, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str5, String str6, String str7, DineCashPrice dineCashPrice, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, num2, i2, i3, str2, str3, badge, status, buttonTypeData, cta, str4, textInfoV2, textInfoV3, (i4 & 16384) != 0 ? null : str5, (32768 & i4) != 0 ? null : str6, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str7, dineCashPrice);
    }

    public static /* synthetic */ DealInformation copy$default(DealInformation dealInformation, String str, Integer num, Integer num2, int i2, int i3, String str2, String str3, Badge badge, Status status, ButtonTypeData buttonTypeData, CTA cta, String str4, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str5, String str6, String str7, DineCashPrice dineCashPrice, int i4, Object obj) {
        DineCashPrice dineCashPrice2;
        String str8;
        String str9 = (i4 & 1) != 0 ? dealInformation.dealId : str;
        Integer num3 = (i4 & 2) != 0 ? dealInformation.mrp : num;
        Integer num4 = (i4 & 4) != 0 ? dealInformation.offerPrice : num2;
        int i5 = (i4 & 8) != 0 ? dealInformation.minAllowed : i2;
        int i6 = (i4 & 16) != 0 ? dealInformation.maxAllowed : i3;
        String str10 = (i4 & 32) != 0 ? dealInformation.minWarning : str2;
        String str11 = (i4 & 64) != 0 ? dealInformation.maxWarning : str3;
        Badge badge2 = (i4 & 128) != 0 ? dealInformation.badge : badge;
        Status status2 = (i4 & 256) != 0 ? dealInformation.status : status;
        ButtonTypeData buttonTypeData2 = (i4 & 512) != 0 ? dealInformation.buttonType : buttonTypeData;
        CTA cta2 = (i4 & 1024) != 0 ? dealInformation.buttonCTA : cta;
        String str12 = (i4 & Barcode.FORMAT_PDF417) != 0 ? dealInformation.tncBackgroundColor : str4;
        TextInfoV2 textInfoV4 = (i4 & 4096) != 0 ? dealInformation.tncTitle : textInfoV2;
        TextInfoV2 textInfoV5 = (i4 & 8192) != 0 ? dealInformation.tncSubTitle : textInfoV3;
        String str13 = str9;
        String str14 = (i4 & 16384) != 0 ? dealInformation.statusCommText : str5;
        String str15 = (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? dealInformation.statusCommTextColor : str6;
        String str16 = (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? dealInformation.statusCommIcon : str7;
        if ((i4 & 131072) != 0) {
            str8 = str16;
            dineCashPrice2 = dealInformation.dinecashPrice;
        } else {
            dineCashPrice2 = dineCashPrice;
            str8 = str16;
        }
        return dealInformation.copy(str13, num3, num4, i5, i6, str10, str11, badge2, status2, buttonTypeData2, cta2, str12, textInfoV4, textInfoV5, str14, str15, str8, dineCashPrice2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDealId() {
        return this.dealId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ButtonTypeData getButtonType() {
        return this.buttonType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CTA getButtonCTA() {
        return this.buttonCTA;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTncBackgroundColor() {
        return this.tncBackgroundColor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextInfoV2 getTncTitle() {
        return this.tncTitle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextInfoV2 getTncSubTitle() {
        return this.tncSubTitle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getStatusCommText() {
        return this.statusCommText;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getStatusCommTextColor() {
        return this.statusCommTextColor;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getStatusCommIcon() {
        return this.statusCommIcon;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final DineCashPrice getDinecashPrice() {
        return this.dinecashPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMrp() {
        return this.mrp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getOfferPrice() {
        return this.offerPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMinAllowed() {
        return this.minAllowed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxAllowed() {
        return this.maxAllowed;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinWarning() {
        return this.minWarning;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMaxWarning() {
        return this.maxWarning;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final DealInformation copy(String dealId, Integer mrp, Integer offerPrice, int minAllowed, int maxAllowed, @NotNull String minWarning, @NotNull String maxWarning, Badge badge, Status status, ButtonTypeData buttonType, CTA buttonCTA, String tncBackgroundColor, TextInfoV2 tncTitle, TextInfoV2 tncSubTitle, String statusCommText, String statusCommTextColor, String statusCommIcon, DineCashPrice dinecashPrice) {
        minWarning.getClass();
        maxWarning.getClass();
        return new DealInformation(dealId, mrp, offerPrice, minAllowed, maxAllowed, minWarning, maxWarning, badge, status, buttonType, buttonCTA, tncBackgroundColor, tncTitle, tncSubTitle, statusCommText, statusCommTextColor, statusCommIcon, dinecashPrice);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealInformation)) {
            return false;
        }
        DealInformation dealInformation = (DealInformation) other;
        return Intrinsics.e(this.dealId, dealInformation.dealId) && Intrinsics.e(this.mrp, dealInformation.mrp) && Intrinsics.e(this.offerPrice, dealInformation.offerPrice) && this.minAllowed == dealInformation.minAllowed && this.maxAllowed == dealInformation.maxAllowed && Intrinsics.e(this.minWarning, dealInformation.minWarning) && Intrinsics.e(this.maxWarning, dealInformation.maxWarning) && Intrinsics.e(this.badge, dealInformation.badge) && this.status == dealInformation.status && this.buttonType == dealInformation.buttonType && Intrinsics.e(this.buttonCTA, dealInformation.buttonCTA) && Intrinsics.e(this.tncBackgroundColor, dealInformation.tncBackgroundColor) && Intrinsics.e(this.tncTitle, dealInformation.tncTitle) && Intrinsics.e(this.tncSubTitle, dealInformation.tncSubTitle) && Intrinsics.e(this.statusCommText, dealInformation.statusCommText) && Intrinsics.e(this.statusCommTextColor, dealInformation.statusCommTextColor) && Intrinsics.e(this.statusCommIcon, dealInformation.statusCommIcon) && Intrinsics.e(this.dinecashPrice, dealInformation.dinecashPrice);
    }

    public final Badge getBadge() {
        return this.badge;
    }

    public final CTA getButtonCTA() {
        return this.buttonCTA;
    }

    public final ButtonTypeData getButtonType() {
        return this.buttonType;
    }

    public final String getDealId() {
        return this.dealId;
    }

    public final DineCashPrice getDinecashPrice() {
        return this.dinecashPrice;
    }

    public final int getMaxAllowed() {
        return this.maxAllowed;
    }

    @NotNull
    public final String getMaxWarning() {
        return this.maxWarning;
    }

    public final int getMinAllowed() {
        return this.minAllowed;
    }

    @NotNull
    public final String getMinWarning() {
        return this.minWarning;
    }

    public final Integer getMrp() {
        return this.mrp;
    }

    public final Integer getOfferPrice() {
        return this.offerPrice;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getStatusCommIcon() {
        return this.statusCommIcon;
    }

    public final String getStatusCommText() {
        return this.statusCommText;
    }

    public final String getStatusCommTextColor() {
        return this.statusCommTextColor;
    }

    public final String getTncBackgroundColor() {
        return this.tncBackgroundColor;
    }

    public final TextInfoV2 getTncSubTitle() {
        return this.tncSubTitle;
    }

    public final TextInfoV2 getTncTitle() {
        return this.tncTitle;
    }

    public int hashCode() {
        String str = this.dealId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.mrp;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.offerPrice;
        int iB = w.b(w.b(l.b(this.maxAllowed, l.b(this.minAllowed, (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31), 31), 31, this.minWarning), 31, this.maxWarning);
        Badge badge = this.badge;
        int iHashCode3 = (iB + (badge == null ? 0 : badge.hashCode())) * 31;
        Status status = this.status;
        int iHashCode4 = (iHashCode3 + (status == null ? 0 : status.hashCode())) * 31;
        ButtonTypeData buttonTypeData = this.buttonType;
        int iHashCode5 = (iHashCode4 + (buttonTypeData == null ? 0 : buttonTypeData.hashCode())) * 31;
        CTA cta = this.buttonCTA;
        int iHashCode6 = (iHashCode5 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str2 = this.tncBackgroundColor;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.tncTitle;
        int iHashCode8 = (iHashCode7 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.tncSubTitle;
        int iHashCode9 = (iHashCode8 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        String str3 = this.statusCommText;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.statusCommTextColor;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.statusCommIcon;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        DineCashPrice dineCashPrice = this.dinecashPrice;
        return iHashCode12 + (dineCashPrice != null ? dineCashPrice.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.dealId;
        Integer num = this.mrp;
        Integer num2 = this.offerPrice;
        int i2 = this.minAllowed;
        int i3 = this.maxAllowed;
        String str2 = this.minWarning;
        String str3 = this.maxWarning;
        Badge badge = this.badge;
        Status status = this.status;
        ButtonTypeData buttonTypeData = this.buttonType;
        CTA cta = this.buttonCTA;
        String str4 = this.tncBackgroundColor;
        TextInfoV2 textInfoV2 = this.tncTitle;
        TextInfoV2 textInfoV3 = this.tncSubTitle;
        String str5 = this.statusCommText;
        String str6 = this.statusCommTextColor;
        String str7 = this.statusCommIcon;
        DineCashPrice dineCashPrice = this.dinecashPrice;
        StringBuilder sbM = k.m("DealInformation(dealId=", str, ", mrp=", ", offerPrice=", num);
        sbM.append(num2);
        sbM.append(", minAllowed=");
        sbM.append(i2);
        sbM.append(", maxAllowed=");
        a.x(sbM, i3, ", minWarning=", str2, ", maxWarning=");
        sbM.append(str3);
        sbM.append(", badge=");
        sbM.append(badge);
        sbM.append(", status=");
        sbM.append(status);
        sbM.append(", buttonType=");
        sbM.append(buttonTypeData);
        sbM.append(", buttonCTA=");
        sbM.append(cta);
        sbM.append(", tncBackgroundColor=");
        sbM.append(str4);
        sbM.append(", tncTitle=");
        sbM.append(textInfoV2);
        sbM.append(", tncSubTitle=");
        sbM.append(textInfoV3);
        sbM.append(", statusCommText=");
        a.z(sbM, str5, ", statusCommTextColor=", str6, ", statusCommIcon=");
        sbM.append(str7);
        sbM.append(", dinecashPrice=");
        sbM.append(dineCashPrice);
        sbM.append(")");
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.dealId);
        Integer num = this.mrp;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        Integer num2 = this.offerPrice;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num2);
        }
        dest.writeInt(this.minAllowed);
        dest.writeInt(this.maxAllowed);
        dest.writeString(this.minWarning);
        dest.writeString(this.maxWarning);
        Badge badge = this.badge;
        if (badge == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            badge.writeToParcel(dest, flags);
        }
        Status status = this.status;
        if (status == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(status.name());
        }
        ButtonTypeData buttonTypeData = this.buttonType;
        if (buttonTypeData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(buttonTypeData.name());
        }
        CTA cta = this.buttonCTA;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        dest.writeString(this.tncBackgroundColor);
        dest.writeSerializable(this.tncTitle);
        dest.writeSerializable(this.tncSubTitle);
        dest.writeString(this.statusCommText);
        dest.writeString(this.statusCommTextColor);
        dest.writeString(this.statusCommIcon);
        DineCashPrice dineCashPrice = this.dinecashPrice;
        if (dineCashPrice == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dineCashPrice.writeToParcel(dest, flags);
        }
    }

    public DealInformation(String str, Integer num, Integer num2, int i2, int i3, @NotNull String str2, @NotNull String str3, Badge badge, Status status, ButtonTypeData buttonTypeData, CTA cta, String str4, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str5, String str6, String str7, DineCashPrice dineCashPrice) {
        str2.getClass();
        str3.getClass();
        this.dealId = str;
        this.mrp = num;
        this.offerPrice = num2;
        this.minAllowed = i2;
        this.maxAllowed = i3;
        this.minWarning = str2;
        this.maxWarning = str3;
        this.badge = badge;
        this.status = status;
        this.buttonType = buttonTypeData;
        this.buttonCTA = cta;
        this.tncBackgroundColor = str4;
        this.tncTitle = textInfoV2;
        this.tncSubTitle = textInfoV3;
        this.statusCommText = str5;
        this.statusCommTextColor = str6;
        this.statusCommIcon = str7;
        this.dinecashPrice = dineCashPrice;
    }
}
