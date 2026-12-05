package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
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
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 62\u00020\u00012\u00020\u0002:\u000276B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010&J<\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b*\u0010&J\u0010\u0010+\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b+\u0010\u001bJ\u001a\u0010.\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b1\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b\u0006\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b5\u0010&¨\u00068"}, d2 = {"Lin/swiggy/android/instamart_base/product/ItemCustomization;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lin/swiggy/android/instamart_base/product/CustomizationItemType;", "itemType", "", "isEnabled", "", "ctaText", "ctaLink", "<init>", "(Lin/swiggy/android/instamart_base/product/CustomizationItemType;ZLjava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/instamart_base/product/CustomizationItemType;ZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/ItemCustomization;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/instamart_base/product/CustomizationItemType;", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "copy", "(Lin/swiggy/android/instamart_base/product/CustomizationItemType;ZLjava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/ItemCustomization;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/instamart_base/product/CustomizationItemType;", "getItemType", "Z", "Ljava/lang/String;", "getCtaText", "getCtaLink", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ItemCustomization implements Serializable, Parcelable {
    private final String ctaLink;
    private final String ctaText;
    private final boolean isEnabled;

    @NotNull
    private final CustomizationItemType itemType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<ItemCustomization> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(21)), null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/ItemCustomization$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/ItemCustomization;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ItemCustomization$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ItemCustomization> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ItemCustomization createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ItemCustomization(CustomizationItemType.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ItemCustomization[] newArray(int i2) {
            return new ItemCustomization[i2];
        }
    }

    public /* synthetic */ ItemCustomization(int i2, CustomizationItemType customizationItemType, boolean z, String str, String str2, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, ItemCustomization$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.itemType = customizationItemType;
        this.isEnabled = z;
        if ((i2 & 4) == 0) {
            this.ctaText = null;
        } else {
            this.ctaText = str;
        }
        if ((i2 & 8) == 0) {
            this.ctaLink = null;
        } else {
            this.ctaLink = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        CustomizationItemType[] customizationItemTypeArrValues = CustomizationItemType.values();
        customizationItemTypeArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.CustomizationItemType", customizationItemTypeArrValues);
    }

    public static /* synthetic */ ItemCustomization copy$default(ItemCustomization itemCustomization, CustomizationItemType customizationItemType, boolean z, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            customizationItemType = itemCustomization.itemType;
        }
        if ((i2 & 2) != 0) {
            z = itemCustomization.isEnabled;
        }
        if ((i2 & 4) != 0) {
            str = itemCustomization.ctaText;
        }
        if ((i2 & 8) != 0) {
            str2 = itemCustomization.ctaLink;
        }
        return itemCustomization.copy(customizationItemType, z, str, str2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(ItemCustomization self, b output, SerialDescriptor serialDesc) {
        output.C(serialDesc, 0, $childSerializers[0].getF87262a(), self.itemType);
        output.y(serialDesc, 1, self.isEnabled);
        if (output.o(serialDesc) || self.ctaText != null) {
            output.i(serialDesc, 2, z1.f88597a, self.ctaText);
        }
        if (!output.o(serialDesc) && self.ctaLink == null) {
            return;
        }
        output.i(serialDesc, 3, z1.f88597a, self.ctaLink);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CustomizationItemType getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCtaLink() {
        return this.ctaLink;
    }

    @NotNull
    public final ItemCustomization copy(@NotNull CustomizationItemType itemType, boolean isEnabled, String ctaText, String ctaLink) {
        itemType.getClass();
        return new ItemCustomization(itemType, isEnabled, ctaText, ctaLink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemCustomization)) {
            return false;
        }
        ItemCustomization itemCustomization = (ItemCustomization) other;
        return this.itemType == itemCustomization.itemType && this.isEnabled == itemCustomization.isEnabled && Intrinsics.e(this.ctaText, itemCustomization.ctaText) && Intrinsics.e(this.ctaLink, itemCustomization.ctaLink);
    }

    public final String getCtaLink() {
        return this.ctaLink;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final CustomizationItemType getItemType() {
        return this.itemType;
    }

    public int hashCode() {
        int iC = w.c(this.itemType.hashCode() * 31, 31, this.isEnabled);
        String str = this.ctaText;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ctaLink;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        CustomizationItemType customizationItemType = this.itemType;
        boolean z = this.isEnabled;
        String str = this.ctaText;
        String str2 = this.ctaLink;
        StringBuilder sb = new StringBuilder("ItemCustomization(itemType=");
        sb.append(customizationItemType);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", ctaText=");
        return l.w(sb, str, ", ctaLink=", str2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        this.itemType.writeToParcel(dest, flags);
        dest.writeInt(this.isEnabled ? 1 : 0);
        dest.writeString(this.ctaText);
        dest.writeString(this.ctaLink);
    }

    public ItemCustomization(@NotNull CustomizationItemType customizationItemType, boolean z, String str, String str2) {
        customizationItemType.getClass();
        this.itemType = customizationItemType;
        this.isEnabled = z;
        this.ctaText = str;
        this.ctaLink = str2;
    }

    public /* synthetic */ ItemCustomization(CustomizationItemType customizationItemType, boolean z, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(customizationItemType, z, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2);
    }
}
