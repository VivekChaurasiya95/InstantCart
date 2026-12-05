package in.swiggy.android.tejas.feature.listing.marketplace.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u0000 \t2\u00020\u0001:\u0002\b\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "Landroid/os/Parcelable;", "", "marketplaceId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "businessLineId", "a", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MarketPlace implements Parcelable {

    @SerializedName("businessLineId")
    @NotNull
    private final String businessLineId;

    @SerializedName("marketplaceId")
    @NotNull
    private final String marketplaceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<MarketPlace> CREATOR = new c();

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace", aVar, 2);
            l1Var.k("marketplaceId", false);
            l1Var.k("businessLineId", false);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{z1Var, z1Var};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            String strM = null;
            String strM2 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new MarketPlace(i2, strM, strM2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            MarketPlace marketPlace = (MarketPlace) obj;
            marketPlace.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            b bVarB = encoder.b(serialDescriptor);
            MarketPlace.c(marketPlace, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MarketPlace(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new MarketPlace[i2];
        }
    }

    public /* synthetic */ MarketPlace(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.marketplaceId = str;
        this.businessLineId = str2;
    }

    public static final /* synthetic */ void c(MarketPlace marketPlace, b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, marketPlace.marketplaceId);
        bVar.z(serialDescriptor, 1, marketPlace.businessLineId);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBusinessLineId() {
        return this.businessLineId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarketPlace)) {
            return false;
        }
        MarketPlace marketPlace = (MarketPlace) obj;
        return Intrinsics.e(this.marketplaceId, marketPlace.marketplaceId) && Intrinsics.e(this.businessLineId, marketPlace.businessLineId);
    }

    public final int hashCode() {
        return this.businessLineId.hashCode() + (this.marketplaceId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("MarketPlace(marketplaceId=", this.marketplaceId, ", businessLineId=", this.businessLineId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.marketplaceId);
        parcel.writeString(this.businessLineId);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace$b, reason: from kotlin metadata */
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

    public MarketPlace(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.marketplaceId = str;
        this.businessLineId = str2;
    }
}
