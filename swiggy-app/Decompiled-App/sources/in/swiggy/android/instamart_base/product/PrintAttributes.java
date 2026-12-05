package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002FEBw\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010B{\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0084\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b+\u0010\u0016J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100J'\u00108\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u00002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b6\u00107R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b;\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b<\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\b>\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\b?\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b@\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\bA\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\bB\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bC\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\bD\u0010\u001e¨\u0006G"}, d2 = {"Lin/swiggy/android/instamart_base/product/PrintAttributes;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "docId", "itemId", "category", "", "noOfPagesPerCopy", "noOfCopies", "subText", "printIcon", "orientation", "sides", "color", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/PrintAttributes;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/PrintAttributes;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getDocId", "getItemId", "getCategory", "I", "getNoOfPagesPerCopy", "getNoOfCopies", "getSubText", "getPrintIcon", "getOrientation", "getSides", "getColor", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PrintAttributes implements Serializable, Parcelable {
    private final String category;
    private final String color;
    private final String docId;
    private final String itemId;
    private final int noOfCopies;
    private final int noOfPagesPerCopy;
    private final String orientation;
    private final String printIcon;
    private final String sides;
    private final String subText;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<PrintAttributes> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/PrintAttributes$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/PrintAttributes;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return PrintAttributes$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<PrintAttributes> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrintAttributes createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PrintAttributes(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrintAttributes[] newArray(int i2) {
            return new PrintAttributes[i2];
        }
    }

    public /* synthetic */ PrintAttributes(int i2, String str, String str2, String str3, int i3, int i4, String str4, String str5, String str6, String str7, String str8, u1 u1Var) {
        if (24 != (i2 & 24)) {
            a2.b(i2, 24, PrintAttributes$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.docId = null;
        } else {
            this.docId = str;
        }
        if ((i2 & 2) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str2;
        }
        if ((i2 & 4) == 0) {
            this.category = null;
        } else {
            this.category = str3;
        }
        this.noOfPagesPerCopy = i3;
        this.noOfCopies = i4;
        if ((i2 & 32) == 0) {
            this.subText = null;
        } else {
            this.subText = str4;
        }
        if ((i2 & 64) == 0) {
            this.printIcon = null;
        } else {
            this.printIcon = str5;
        }
        if ((i2 & 128) == 0) {
            this.orientation = null;
        } else {
            this.orientation = str6;
        }
        if ((i2 & 256) == 0) {
            this.sides = null;
        } else {
            this.sides = str7;
        }
        if ((i2 & 512) == 0) {
            this.color = null;
        } else {
            this.color = str8;
        }
    }

    public static /* synthetic */ PrintAttributes copy$default(PrintAttributes printAttributes, String str, String str2, String str3, int i2, int i3, String str4, String str5, String str6, String str7, String str8, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = printAttributes.docId;
        }
        if ((i4 & 2) != 0) {
            str2 = printAttributes.itemId;
        }
        if ((i4 & 4) != 0) {
            str3 = printAttributes.category;
        }
        if ((i4 & 8) != 0) {
            i2 = printAttributes.noOfPagesPerCopy;
        }
        if ((i4 & 16) != 0) {
            i3 = printAttributes.noOfCopies;
        }
        if ((i4 & 32) != 0) {
            str4 = printAttributes.subText;
        }
        if ((i4 & 64) != 0) {
            str5 = printAttributes.printIcon;
        }
        if ((i4 & 128) != 0) {
            str6 = printAttributes.orientation;
        }
        if ((i4 & 256) != 0) {
            str7 = printAttributes.sides;
        }
        if ((i4 & 512) != 0) {
            str8 = printAttributes.color;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        int i5 = i3;
        String str13 = str4;
        return printAttributes.copy(str, str2, str3, i2, i5, str13, str11, str12, str9, str10);
    }

    public static final /* synthetic */ void write$Self$instamart_base(PrintAttributes self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.docId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.docId);
        }
        if (output.o(serialDesc) || self.itemId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.itemId);
        }
        if (output.o(serialDesc) || self.category != null) {
            output.i(serialDesc, 2, z1.f88597a, self.category);
        }
        output.u(3, self.noOfPagesPerCopy, serialDesc);
        output.u(4, self.noOfCopies, serialDesc);
        if (output.o(serialDesc) || self.subText != null) {
            output.i(serialDesc, 5, z1.f88597a, self.subText);
        }
        if (output.o(serialDesc) || self.printIcon != null) {
            output.i(serialDesc, 6, z1.f88597a, self.printIcon);
        }
        if (output.o(serialDesc) || self.orientation != null) {
            output.i(serialDesc, 7, z1.f88597a, self.orientation);
        }
        if (output.o(serialDesc) || self.sides != null) {
            output.i(serialDesc, 8, z1.f88597a, self.sides);
        }
        if (!output.o(serialDesc) && self.color == null) {
            return;
        }
        output.i(serialDesc, 9, z1.f88597a, self.color);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNoOfPagesPerCopy() {
        return this.noOfPagesPerCopy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getNoOfCopies() {
        return this.noOfCopies;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrintIcon() {
        return this.printIcon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSides() {
        return this.sides;
    }

    @NotNull
    public final PrintAttributes copy(String docId, String itemId, String category, int noOfPagesPerCopy, int noOfCopies, String subText, String printIcon, String orientation, String sides, String color) {
        return new PrintAttributes(docId, itemId, category, noOfPagesPerCopy, noOfCopies, subText, printIcon, orientation, sides, color);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrintAttributes)) {
            return false;
        }
        PrintAttributes printAttributes = (PrintAttributes) other;
        return Intrinsics.e(this.docId, printAttributes.docId) && Intrinsics.e(this.itemId, printAttributes.itemId) && Intrinsics.e(this.category, printAttributes.category) && this.noOfPagesPerCopy == printAttributes.noOfPagesPerCopy && this.noOfCopies == printAttributes.noOfCopies && Intrinsics.e(this.subText, printAttributes.subText) && Intrinsics.e(this.printIcon, printAttributes.printIcon) && Intrinsics.e(this.orientation, printAttributes.orientation) && Intrinsics.e(this.sides, printAttributes.sides) && Intrinsics.e(this.color, printAttributes.color);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final int getNoOfCopies() {
        return this.noOfCopies;
    }

    public final int getNoOfPagesPerCopy() {
        return this.noOfPagesPerCopy;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final String getPrintIcon() {
        return this.printIcon;
    }

    public final String getSides() {
        return this.sides;
    }

    public final String getSubText() {
        return this.subText;
    }

    public int hashCode() {
        String str = this.docId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.category;
        int iB = l.b(this.noOfCopies, l.b(this.noOfPagesPerCopy, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        String str4 = this.subText;
        int iHashCode3 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.printIcon;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.orientation;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sides;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.color;
        return iHashCode6 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.docId;
        String str2 = this.itemId;
        String str3 = this.category;
        int i2 = this.noOfPagesPerCopy;
        int i3 = this.noOfCopies;
        String str4 = this.subText;
        String str5 = this.printIcon;
        String str6 = this.orientation;
        String str7 = this.sides;
        String str8 = this.color;
        StringBuilder sbW = w.w("PrintAttributes(docId=", str, ", itemId=", str2, ", category=");
        androidx.compose.ui.unit.a.y(sbW, str3, ", noOfPagesPerCopy=", i2, ", noOfCopies=");
        androidx.compose.ui.unit.a.x(sbW, i3, ", subText=", str4, ", printIcon=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", orientation=", str6, ", sides=");
        return l.w(sbW, str7, ", color=", str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.docId);
        dest.writeString(this.itemId);
        dest.writeString(this.category);
        dest.writeInt(this.noOfPagesPerCopy);
        dest.writeInt(this.noOfCopies);
        dest.writeString(this.subText);
        dest.writeString(this.printIcon);
        dest.writeString(this.orientation);
        dest.writeString(this.sides);
        dest.writeString(this.color);
    }

    public PrintAttributes(String str, String str2, String str3, int i2, int i3, String str4, String str5, String str6, String str7, String str8) {
        this.docId = str;
        this.itemId = str2;
        this.category = str3;
        this.noOfPagesPerCopy = i2;
        this.noOfCopies = i3;
        this.subText = str4;
        this.printIcon = str5;
        this.orientation = str6;
        this.sides = str7;
        this.color = str8;
    }

    public /* synthetic */ PrintAttributes(String str, String str2, String str3, int i2, int i3, String str4, String str5, String str6, String str7, String str8, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str3, i2, i3, (i4 & 32) != 0 ? null : str4, (i4 & 64) != 0 ? null : str5, (i4 & 128) != 0 ? null : str6, (i4 & 256) != 0 ? null : str7, (i4 & 512) != 0 ? null : str8);
    }
}
