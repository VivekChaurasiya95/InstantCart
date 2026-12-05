package in.swiggy.android.tejas.feature.voiceDirections.eventsData;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0017\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0019R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u0012\u0004\b\b\u0010\u0006R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\t\u0010\u0004\u0012\u0004\b\n\u0010\u0006R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u0012\u0004\b\f\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\r\u0010\u0004\u0012\u0004\b\u000e\u0010\u0006R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0010\u0010\u0006R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u0012\u0004\b\u0012\u0010\u0006R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u0012\u0004\b\u0014\u0010\u0006R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u0012\u0004\b\u0016\u0010\u0006¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/voiceDirections/eventsData/VoiceDirectionsBaseAnalyticsData;", "Landroid/os/Parcelable;", "", "enableVoiceDirections", "Ljava/lang/String;", "getEnableVoiceDirections$annotations", "()V", "voiceNoteUri", "getVoiceNoteUri$annotations", "widgetSource", "getWidgetSource$annotations", "textNote", "getTextNote$annotations", "addressId", "getAddressId$annotations", "orderId", "getOrderId$annotations", "cartId", "getCartId$annotations", "landing_source", "getLanding_source$annotations", "is_autoplay", "is_autoplay$annotations", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public class VoiceDirectionsBaseAnalyticsData implements Parcelable {
    public String addressId;
    public String cartId;
    public String enableVoiceDirections;
    public String is_autoplay;
    public String landing_source;
    public String orderId;
    public String textNote;
    public String voiceNoteUri;
    public String widgetSource;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<VoiceDirectionsBaseAnalyticsData> CREATOR = new c();

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new VoiceDirectionsBaseAnalyticsData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new VoiceDirectionsBaseAnalyticsData[i2];
        }
    }

    public /* synthetic */ VoiceDirectionsBaseAnalyticsData(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if ((i2 & 1) == 0) {
            this.enableVoiceDirections = "";
        } else {
            this.enableVoiceDirections = str;
        }
        if ((i2 & 2) == 0) {
            this.voiceNoteUri = "";
        } else {
            this.voiceNoteUri = str2;
        }
        if ((i2 & 4) == 0) {
            this.widgetSource = "";
        } else {
            this.widgetSource = str3;
        }
        if ((i2 & 8) == 0) {
            this.textNote = "";
        } else {
            this.textNote = str4;
        }
        if ((i2 & 16) == 0) {
            this.addressId = "";
        } else {
            this.addressId = str5;
        }
        if ((i2 & 32) == 0) {
            this.orderId = "";
        } else {
            this.orderId = str6;
        }
        if ((i2 & 64) == 0) {
            this.cartId = "";
        } else {
            this.cartId = str7;
        }
        if ((i2 & 128) == 0) {
            this.landing_source = null;
        } else {
            this.landing_source = str8;
        }
        if ((i2 & 256) == 0) {
            this.is_autoplay = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        } else {
            this.is_autoplay = str9;
        }
    }

    public static final /* synthetic */ void a(VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData, b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || !Intrinsics.e(voiceDirectionsBaseAnalyticsData.enableVoiceDirections, "")) {
            bVar.i(serialDescriptor, 0, z1.f88597a, voiceDirectionsBaseAnalyticsData.enableVoiceDirections);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(voiceDirectionsBaseAnalyticsData.voiceNoteUri, "")) {
            bVar.i(serialDescriptor, 1, z1.f88597a, voiceDirectionsBaseAnalyticsData.voiceNoteUri);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(voiceDirectionsBaseAnalyticsData.widgetSource, "")) {
            bVar.i(serialDescriptor, 2, z1.f88597a, voiceDirectionsBaseAnalyticsData.widgetSource);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(voiceDirectionsBaseAnalyticsData.textNote, "")) {
            bVar.i(serialDescriptor, 3, z1.f88597a, voiceDirectionsBaseAnalyticsData.textNote);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(voiceDirectionsBaseAnalyticsData.addressId, "")) {
            bVar.i(serialDescriptor, 4, z1.f88597a, voiceDirectionsBaseAnalyticsData.addressId);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(voiceDirectionsBaseAnalyticsData.orderId, "")) {
            bVar.i(serialDescriptor, 5, z1.f88597a, voiceDirectionsBaseAnalyticsData.orderId);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(voiceDirectionsBaseAnalyticsData.cartId, "")) {
            bVar.i(serialDescriptor, 6, z1.f88597a, voiceDirectionsBaseAnalyticsData.cartId);
        }
        if (bVar.o(serialDescriptor) || voiceDirectionsBaseAnalyticsData.landing_source != null) {
            bVar.i(serialDescriptor, 7, z1.f88597a, voiceDirectionsBaseAnalyticsData.landing_source);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(voiceDirectionsBaseAnalyticsData.is_autoplay, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            return;
        }
        bVar.i(serialDescriptor, 8, z1.f88597a, voiceDirectionsBaseAnalyticsData.is_autoplay);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.enableVoiceDirections);
        parcel.writeString(this.voiceNoteUri);
        parcel.writeString(this.widgetSource);
        parcel.writeString(this.textNote);
        parcel.writeString(this.addressId);
        parcel.writeString(this.orderId);
        parcel.writeString(this.cartId);
        parcel.writeString(this.landing_source);
        parcel.writeString(this.is_autoplay);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public VoiceDirectionsBaseAnalyticsData() {
        this(0);
    }

    public VoiceDirectionsBaseAnalyticsData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.enableVoiceDirections = str;
        this.voiceNoteUri = str2;
        this.widgetSource = str3;
        this.textNote = str4;
        this.addressId = str5;
        this.orderId = str6;
        this.cartId = str7;
        this.landing_source = str8;
        this.is_autoplay = str9;
    }

    public /* synthetic */ VoiceDirectionsBaseAnalyticsData(int i2) {
        this("", "", "", "", "", "", "", null, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
    }
}
