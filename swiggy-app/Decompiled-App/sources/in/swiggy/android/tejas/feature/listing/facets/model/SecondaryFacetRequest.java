package in.swiggy.android.tejas.feature.listing.facets.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u0012\u0004\b\t\u0010\n\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/facets/model/SecondaryFacetRequest;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", "getTitle$annotations", "()V", "operator", "getOperator", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class SecondaryFacetRequest implements Parcelable {

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("operator")
    private final String operator;

    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<SecondaryFacetRequest> CREATOR = new c();

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.listing.facets.model.SecondaryFacetRequest", aVar, 3);
            l1Var.k("id", false);
            l1Var.k(Constants.ScionAnalytics.PARAM_LABEL, true);
            l1Var.k("operator", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{z1Var, z1Var, com.facebook.appevents.j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            String strM = null;
            String strM2 = null;
            String str = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iO == 1) {
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new SecondaryFacetRequest(i2, strM, strM2, str);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            SecondaryFacetRequest secondaryFacetRequest = (SecondaryFacetRequest) obj;
            secondaryFacetRequest.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            SecondaryFacetRequest.a(secondaryFacetRequest, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SecondaryFacetRequest(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new SecondaryFacetRequest[i2];
        }
    }

    public /* synthetic */ SecondaryFacetRequest(int i2, String str, String str2, String str3) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        if ((i2 & 2) == 0) {
            this.title = "";
        } else {
            this.title = str2;
        }
        if ((i2 & 4) == 0) {
            this.operator = null;
        } else {
            this.operator = str3;
        }
    }

    public static final /* synthetic */ void a(SecondaryFacetRequest secondaryFacetRequest, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, secondaryFacetRequest.id);
        if (bVar.o(serialDescriptor) || !Intrinsics.e(secondaryFacetRequest.title, "")) {
            bVar.z(serialDescriptor, 1, secondaryFacetRequest.title);
        }
        if (!bVar.o(serialDescriptor) && secondaryFacetRequest.operator == null) {
            return;
        }
        bVar.i(serialDescriptor, 2, z1.f88597a, secondaryFacetRequest.operator);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecondaryFacetRequest)) {
            return false;
        }
        SecondaryFacetRequest secondaryFacetRequest = (SecondaryFacetRequest) obj;
        return Intrinsics.e(this.id, secondaryFacetRequest.id) && Intrinsics.e(this.title, secondaryFacetRequest.title) && Intrinsics.e(this.operator, secondaryFacetRequest.operator);
    }

    public final int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.title);
        String str = this.operator;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        return androidx.camera.camera2.internal.l.v(w.w("SecondaryFacetRequest(id=", str, ", title=", str2, ", operator="), this.operator, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.operator);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.listing.facets.model.SecondaryFacetRequest$b, reason: from kotlin metadata */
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

    public SecondaryFacetRequest(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.title = str2;
        this.operator = str3;
    }
}
