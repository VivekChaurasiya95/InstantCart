package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJX\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010)\u0012\u0004\b.\u0010,\u001a\u0004\b-\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b0\u0010,\u001a\u0004\b/\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b2\u0010,\u001a\u0004\b1\u0010\u001aR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010)\u0012\u0004\b4\u0010,\u001a\u0004\b3\u0010\u001aR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010)\u0012\u0004\b6\u0010,\u001a\u0004\b5\u0010\u001a¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomisationDetails;", "", "", "recipientNumber", "message", "themeId", "recipientName", "recipientType", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomisationDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomisationDetails;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRecipientNumber", "getRecipientNumber$annotations", "()V", "getMessage", "getMessage$annotations", "getThemeId", "getThemeId$annotations", "getRecipientName", "getRecipientName$annotations", "getRecipientType", "getRecipientType$annotations", "getImageUrl", "getImageUrl$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemCustomisationDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("image_url")
    private final String imageUrl;

    @SerializedName("message")
    private final String message;

    @SerializedName("recipient_name")
    private final String recipientName;

    @SerializedName("recipient_number")
    private final String recipientNumber;

    @SerializedName("recipient_type")
    private final String recipientType;

    @SerializedName("theme_id")
    private final String themeId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomisationDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomisationDetails;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemCustomisationDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItemCustomisationDetails(int i2, String str, String str2, String str3, String str4, String str5, String str6, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.recipientNumber = null;
        } else {
            this.recipientNumber = str;
        }
        if ((i2 & 2) == 0) {
            this.message = null;
        } else {
            this.message = str2;
        }
        if ((i2 & 4) == 0) {
            this.themeId = null;
        } else {
            this.themeId = str3;
        }
        if ((i2 & 8) == 0) {
            this.recipientName = null;
        } else {
            this.recipientName = str4;
        }
        if ((i2 & 16) == 0) {
            this.recipientType = null;
        } else {
            this.recipientType = str5;
        }
        if ((i2 & 32) == 0) {
            this.imageUrl = null;
        } else {
            this.imageUrl = str6;
        }
    }

    public static /* synthetic */ InstamartItemCustomisationDetails copy$default(InstamartItemCustomisationDetails instamartItemCustomisationDetails, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instamartItemCustomisationDetails.recipientNumber;
        }
        if ((i2 & 2) != 0) {
            str2 = instamartItemCustomisationDetails.message;
        }
        if ((i2 & 4) != 0) {
            str3 = instamartItemCustomisationDetails.themeId;
        }
        if ((i2 & 8) != 0) {
            str4 = instamartItemCustomisationDetails.recipientName;
        }
        if ((i2 & 16) != 0) {
            str5 = instamartItemCustomisationDetails.recipientType;
        }
        if ((i2 & 32) != 0) {
            str6 = instamartItemCustomisationDetails.imageUrl;
        }
        String str7 = str5;
        String str8 = str6;
        return instamartItemCustomisationDetails.copy(str, str2, str3, str4, str7, str8);
    }

    public static /* synthetic */ void getImageUrl$annotations() {
    }

    public static /* synthetic */ void getMessage$annotations() {
    }

    public static /* synthetic */ void getRecipientName$annotations() {
    }

    public static /* synthetic */ void getRecipientNumber$annotations() {
    }

    public static /* synthetic */ void getRecipientType$annotations() {
    }

    public static /* synthetic */ void getThemeId$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemCustomisationDetails self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.recipientNumber != null) {
            output.i(serialDesc, 0, z1.f88597a, self.recipientNumber);
        }
        if (output.o(serialDesc) || self.message != null) {
            output.i(serialDesc, 1, z1.f88597a, self.message);
        }
        if (output.o(serialDesc) || self.themeId != null) {
            output.i(serialDesc, 2, z1.f88597a, self.themeId);
        }
        if (output.o(serialDesc) || self.recipientName != null) {
            output.i(serialDesc, 3, z1.f88597a, self.recipientName);
        }
        if (output.o(serialDesc) || self.recipientType != null) {
            output.i(serialDesc, 4, z1.f88597a, self.recipientType);
        }
        if (!output.o(serialDesc) && self.imageUrl == null) {
            return;
        }
        output.i(serialDesc, 5, z1.f88597a, self.imageUrl);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecipientNumber() {
        return this.recipientNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRecipientName() {
        return this.recipientName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecipientType() {
        return this.recipientType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final InstamartItemCustomisationDetails copy(String recipientNumber, String message, String themeId, String recipientName, String recipientType, String imageUrl) {
        return new InstamartItemCustomisationDetails(recipientNumber, message, themeId, recipientName, recipientType, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemCustomisationDetails)) {
            return false;
        }
        InstamartItemCustomisationDetails instamartItemCustomisationDetails = (InstamartItemCustomisationDetails) other;
        return Intrinsics.e(this.recipientNumber, instamartItemCustomisationDetails.recipientNumber) && Intrinsics.e(this.message, instamartItemCustomisationDetails.message) && Intrinsics.e(this.themeId, instamartItemCustomisationDetails.themeId) && Intrinsics.e(this.recipientName, instamartItemCustomisationDetails.recipientName) && Intrinsics.e(this.recipientType, instamartItemCustomisationDetails.recipientType) && Intrinsics.e(this.imageUrl, instamartItemCustomisationDetails.imageUrl);
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRecipientName() {
        return this.recipientName;
    }

    public final String getRecipientNumber() {
        return this.recipientNumber;
    }

    public final String getRecipientType() {
        return this.recipientType;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        String str = this.recipientNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.themeId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.recipientName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.recipientType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageUrl;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.recipientNumber;
        String str2 = this.message;
        String str3 = this.themeId;
        String str4 = this.recipientName;
        String str5 = this.recipientType;
        String str6 = this.imageUrl;
        StringBuilder sbW = w.w("InstamartItemCustomisationDetails(recipientNumber=", str, ", message=", str2, ", themeId=");
        a.z(sbW, str3, ", recipientName=", str4, ", recipientType=");
        return l.w(sbW, str5, ", imageUrl=", str6, ")");
    }

    public InstamartItemCustomisationDetails() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public InstamartItemCustomisationDetails(String str, String str2, String str3, String str4, String str5, String str6) {
        this.recipientNumber = str;
        this.message = str2;
        this.themeId = str3;
        this.recipientName = str4;
        this.recipientType = str5;
        this.imageUrl = str6;
    }

    public /* synthetic */ InstamartItemCustomisationDetails(String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6);
    }
}
