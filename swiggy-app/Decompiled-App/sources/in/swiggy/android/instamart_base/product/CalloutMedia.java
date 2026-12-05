package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 52\u00020\u00012\u00020\u0002:\u000265B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010!J8\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b)\u0010\u001aJ\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010!R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b1\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010$R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b4\u0010!¨\u00067"}, d2 = {"Lin/swiggy/android/instamart_base/product/CalloutMedia;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "creativeId", "thumbnailId", "Lin/swiggy/android/instamart_base/product/CalloutMediaType;", "mediaType", "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CalloutMediaType;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CalloutMediaType;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/CalloutMedia;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lin/swiggy/android/instamart_base/product/CalloutMediaType;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CalloutMediaType;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/CalloutMedia;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCreativeId", "getThumbnailId", "Lin/swiggy/android/instamart_base/product/CalloutMediaType;", "getMediaType", "getDeeplink", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CalloutMedia implements Serializable, Parcelable {

    @NotNull
    private final String creativeId;

    @NotNull
    private final String deeplink;

    @NotNull
    private final CalloutMediaType mediaType;

    @NotNull
    private final String thumbnailId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<CalloutMedia> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(14)), null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/CalloutMedia$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/CalloutMedia;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CalloutMedia$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CalloutMedia> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CalloutMedia createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CalloutMedia(parcel.readString(), parcel.readString(), CalloutMediaType.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CalloutMedia[] newArray(int i2) {
            return new CalloutMedia[i2];
        }
    }

    public /* synthetic */ CalloutMedia(int i2, String str, String str2, CalloutMediaType calloutMediaType, String str3, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, CalloutMedia$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.creativeId = str;
        this.thumbnailId = str2;
        this.mediaType = calloutMediaType;
        this.deeplink = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        CalloutMediaType[] calloutMediaTypeArrValues = CalloutMediaType.values();
        calloutMediaTypeArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.CalloutMediaType", calloutMediaTypeArrValues);
    }

    public static /* synthetic */ CalloutMedia copy$default(CalloutMedia calloutMedia, String str, String str2, CalloutMediaType calloutMediaType, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = calloutMedia.creativeId;
        }
        if ((i2 & 2) != 0) {
            str2 = calloutMedia.thumbnailId;
        }
        if ((i2 & 4) != 0) {
            calloutMediaType = calloutMedia.mediaType;
        }
        if ((i2 & 8) != 0) {
            str3 = calloutMedia.deeplink;
        }
        return calloutMedia.copy(str, str2, calloutMediaType, str3);
    }

    public static final /* synthetic */ void write$Self$instamart_base(CalloutMedia self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.creativeId);
        output.z(serialDesc, 1, self.thumbnailId);
        output.C(serialDesc, 2, lazyArr[2].getF87262a(), self.mediaType);
        output.z(serialDesc, 3, self.deeplink);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CalloutMediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final CalloutMedia copy(@NotNull String creativeId, @NotNull String thumbnailId, @NotNull CalloutMediaType mediaType, @NotNull String deeplink) {
        creativeId.getClass();
        thumbnailId.getClass();
        mediaType.getClass();
        deeplink.getClass();
        return new CalloutMedia(creativeId, thumbnailId, mediaType, deeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalloutMedia)) {
            return false;
        }
        CalloutMedia calloutMedia = (CalloutMedia) other;
        return Intrinsics.e(this.creativeId, calloutMedia.creativeId) && Intrinsics.e(this.thumbnailId, calloutMedia.thumbnailId) && this.mediaType == calloutMedia.mediaType && Intrinsics.e(this.deeplink, calloutMedia.deeplink);
    }

    @NotNull
    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final CalloutMediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    public int hashCode() {
        return this.deeplink.hashCode() + ((this.mediaType.hashCode() + w.b(this.creativeId.hashCode() * 31, 31, this.thumbnailId)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.creativeId;
        String str2 = this.thumbnailId;
        CalloutMediaType calloutMediaType = this.mediaType;
        String str3 = this.deeplink;
        StringBuilder sbW = w.w("CalloutMedia(creativeId=", str, ", thumbnailId=", str2, ", mediaType=");
        sbW.append(calloutMediaType);
        sbW.append(", deeplink=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.creativeId);
        dest.writeString(this.thumbnailId);
        this.mediaType.writeToParcel(dest, flags);
        dest.writeString(this.deeplink);
    }

    public CalloutMedia(@NotNull String str, @NotNull String str2, @NotNull CalloutMediaType calloutMediaType, @NotNull String str3) {
        str.getClass();
        str2.getClass();
        calloutMediaType.getClass();
        str3.getClass();
        this.creativeId = str;
        this.thumbnailId = str2;
        this.mediaType = calloutMediaType;
        this.deeplink = str3;
    }
}
