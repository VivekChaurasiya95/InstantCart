package in.swiggy.android.tejas.im.userPrefrence;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0002\u000f\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0005\u001a\u0004\b\u0012\u0010\u0007R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/UpdateShoppingListItem;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "productId", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "spinId", "g", "imageId", "c", "", "cartQuantity", "I", "a", "()I", "quantityDescription", "f", "displayName", "b", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class UpdateShoppingListItem implements Serializable, Parcelable {
    private final int cartQuantity;
    private final String displayName;
    private final String imageId;

    @NotNull
    private final String productId;
    private final String quantityDescription;

    @NotNull
    private final String spinId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<UpdateShoppingListItem> CREATOR = new c();

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.im.userPrefrence.UpdateShoppingListItem", aVar, 6);
            l1Var.k("productId", false);
            l1Var.k("spinId", false);
            l1Var.k("imageId", true);
            l1Var.k("cartQuantity", false);
            l1Var.k("quantityDescription", true);
            l1Var.k("displayName", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{z1Var, z1Var, com.facebook.appevents.j.x(z1Var), o0.f88561a, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            int iK = 0;
            String strM = null;
            String strM2 = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                switch (iO) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strM = aVarB.m(serialDescriptor, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        strM2 = aVarB.m(serialDescriptor, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                        i2 |= 4;
                        break;
                    case 3:
                        iK = aVarB.k(serialDescriptor, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        str2 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str2);
                        i2 |= 16;
                        break;
                    case 5:
                        str3 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str3);
                        i2 |= 32;
                        break;
                    default:
                        com.google.gson.internal.c.f(iO);
                        return null;
                }
            }
            aVarB.c(serialDescriptor);
            return new UpdateShoppingListItem(i2, iK, strM, strM2, str, str2, str3);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            UpdateShoppingListItem updateShoppingListItem = (UpdateShoppingListItem) obj;
            updateShoppingListItem.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            UpdateShoppingListItem.h(updateShoppingListItem, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new UpdateShoppingListItem(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new UpdateShoppingListItem[i2];
        }
    }

    public /* synthetic */ UpdateShoppingListItem(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        if (11 != (i2 & 11)) {
            a2.b(i2, 11, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.productId = str;
        this.spinId = str2;
        if ((i2 & 4) == 0) {
            this.imageId = null;
        } else {
            this.imageId = str3;
        }
        this.cartQuantity = i3;
        if ((i2 & 16) == 0) {
            this.quantityDescription = null;
        } else {
            this.quantityDescription = str4;
        }
        if ((i2 & 32) == 0) {
            this.displayName = null;
        } else {
            this.displayName = str5;
        }
    }

    public static final /* synthetic */ void h(UpdateShoppingListItem updateShoppingListItem, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, updateShoppingListItem.productId);
        bVar.z(serialDescriptor, 1, updateShoppingListItem.spinId);
        if (bVar.o(serialDescriptor) || updateShoppingListItem.imageId != null) {
            bVar.i(serialDescriptor, 2, z1.f88597a, updateShoppingListItem.imageId);
        }
        bVar.u(3, updateShoppingListItem.cartQuantity, serialDescriptor);
        if (bVar.o(serialDescriptor) || updateShoppingListItem.quantityDescription != null) {
            bVar.i(serialDescriptor, 4, z1.f88597a, updateShoppingListItem.quantityDescription);
        }
        if (!bVar.o(serialDescriptor) && updateShoppingListItem.displayName == null) {
            return;
        }
        bVar.i(serialDescriptor, 5, z1.f88597a, updateShoppingListItem.displayName);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCartQuantity() {
        return this.cartQuantity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateShoppingListItem)) {
            return false;
        }
        UpdateShoppingListItem updateShoppingListItem = (UpdateShoppingListItem) obj;
        return Intrinsics.e(this.productId, updateShoppingListItem.productId) && Intrinsics.e(this.spinId, updateShoppingListItem.spinId) && Intrinsics.e(this.imageId, updateShoppingListItem.imageId) && this.cartQuantity == updateShoppingListItem.cartQuantity && Intrinsics.e(this.quantityDescription, updateShoppingListItem.quantityDescription) && Intrinsics.e(this.displayName, updateShoppingListItem.displayName);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getQuantityDescription() {
        return this.quantityDescription;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSpinId() {
        return this.spinId;
    }

    public final int hashCode() {
        int iB = w.b(this.productId.hashCode() * 31, 31, this.spinId);
        String str = this.imageId;
        int iB2 = androidx.camera.camera2.internal.l.b(this.cartQuantity, (iB + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.quantityDescription;
        int iHashCode = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.productId;
        String str2 = this.spinId;
        String str3 = this.imageId;
        int i2 = this.cartQuantity;
        String str4 = this.quantityDescription;
        String str5 = this.displayName;
        StringBuilder sbW = w.w("UpdateShoppingListItem(productId=", str, ", spinId=", str2, ", imageId=");
        androidx.compose.ui.unit.a.y(sbW, str3, ", cartQuantity=", i2, ", quantityDescription=");
        return androidx.camera.camera2.internal.l.w(sbW, str4, ", displayName=", str5, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.productId);
        parcel.writeString(this.spinId);
        parcel.writeString(this.imageId);
        parcel.writeInt(this.cartQuantity);
        parcel.writeString(this.quantityDescription);
        parcel.writeString(this.displayName);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.im.userPrefrence.UpdateShoppingListItem$b, reason: from kotlin metadata */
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

    public UpdateShoppingListItem(int i2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.productId = str;
        this.spinId = str2;
        this.imageId = str3;
        this.cartQuantity = i2;
        this.quantityDescription = str4;
        this.displayName = str5;
    }
}
