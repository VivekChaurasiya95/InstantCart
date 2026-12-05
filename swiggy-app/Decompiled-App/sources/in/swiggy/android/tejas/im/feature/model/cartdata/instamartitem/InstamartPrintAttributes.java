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
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002IHBu\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fB{\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0082\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'J'\u00100\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b.\u0010/R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00101\u0012\u0004\b3\u00104\u001a\u0004\b2\u0010\u0015R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00101\u0012\u0004\b6\u00104\u001a\u0004\b5\u0010\u0015R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00107\u0012\u0004\b9\u00104\u001a\u0004\b8\u0010\u0018R \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00107\u0012\u0004\b;\u00104\u001a\u0004\b:\u0010\u0018R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00101\u0012\u0004\b=\u00104\u001a\u0004\b<\u0010\u0015R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00101\u0012\u0004\b?\u00104\u001a\u0004\b>\u0010\u0015R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00101\u0012\u0004\bA\u00104\u001a\u0004\b@\u0010\u0015R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00101\u0012\u0004\bC\u00104\u001a\u0004\bB\u0010\u0015R\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00101\u0012\u0004\bE\u00104\u001a\u0004\bD\u0010\u0015R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u00101\u0012\u0004\bG\u00104\u001a\u0004\bF\u0010\u0015¨\u0006J"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "", "", "docId", "category", "", "noOfPagesPerCopy", "noOfCopies", "printIcon", "itemId", "subText", "orientation", "printSides", "printColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getDocId", "getDocId$annotations", "()V", "getCategory", "getCategory$annotations", "I", "getNoOfPagesPerCopy", "getNoOfPagesPerCopy$annotations", "getNoOfCopies", "getNoOfCopies$annotations", "getPrintIcon", "getPrintIcon$annotations", "getItemId", "getItemId$annotations", "getSubText", "getSubText$annotations", "getOrientation", "getOrientation$annotations", "getPrintSides", "getPrintSides$annotations", "getPrintColor", "getPrintColor$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartPrintAttributes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("category")
    @NotNull
    private final String category;

    @SerializedName("doc_id")
    private final String docId;

    @SerializedName("item_id")
    private final String itemId;

    @SerializedName("no_of_copies")
    private final int noOfCopies;

    @SerializedName("no_of_pages_per_copy")
    private final int noOfPagesPerCopy;

    @SerializedName("orientation")
    private final String orientation;

    @SerializedName("color")
    private final String printColor;

    @SerializedName("print_icon")
    private final String printIcon;

    @SerializedName("sides")
    private final String printSides;

    @SerializedName("subtext")
    private final String subText;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartPrintAttributes$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartPrintAttributes(int i2, String str, String str2, int i3, int i4, String str3, String str4, String str5, String str6, String str7, String str8, u1 u1Var) {
        if (12 != (i2 & 12)) {
            a2.b(i2, 12, InstamartPrintAttributes$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.docId = null;
        } else {
            this.docId = str;
        }
        if ((i2 & 2) == 0) {
            this.category = "PRINT";
        } else {
            this.category = str2;
        }
        this.noOfPagesPerCopy = i3;
        this.noOfCopies = i4;
        if ((i2 & 16) == 0) {
            this.printIcon = null;
        } else {
            this.printIcon = str3;
        }
        if ((i2 & 32) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str4;
        }
        if ((i2 & 64) == 0) {
            this.subText = null;
        } else {
            this.subText = str5;
        }
        if ((i2 & 128) == 0) {
            this.orientation = null;
        } else {
            this.orientation = str6;
        }
        if ((i2 & 256) == 0) {
            this.printSides = null;
        } else {
            this.printSides = str7;
        }
        if ((i2 & 512) == 0) {
            this.printColor = null;
        } else {
            this.printColor = str8;
        }
    }

    public static /* synthetic */ InstamartPrintAttributes copy$default(InstamartPrintAttributes instamartPrintAttributes, String str, String str2, int i2, int i3, String str3, String str4, String str5, String str6, String str7, String str8, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = instamartPrintAttributes.docId;
        }
        if ((i4 & 2) != 0) {
            str2 = instamartPrintAttributes.category;
        }
        if ((i4 & 4) != 0) {
            i2 = instamartPrintAttributes.noOfPagesPerCopy;
        }
        if ((i4 & 8) != 0) {
            i3 = instamartPrintAttributes.noOfCopies;
        }
        if ((i4 & 16) != 0) {
            str3 = instamartPrintAttributes.printIcon;
        }
        if ((i4 & 32) != 0) {
            str4 = instamartPrintAttributes.itemId;
        }
        if ((i4 & 64) != 0) {
            str5 = instamartPrintAttributes.subText;
        }
        if ((i4 & 128) != 0) {
            str6 = instamartPrintAttributes.orientation;
        }
        if ((i4 & 256) != 0) {
            str7 = instamartPrintAttributes.printSides;
        }
        if ((i4 & 512) != 0) {
            str8 = instamartPrintAttributes.printColor;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str3;
        String str14 = str4;
        return instamartPrintAttributes.copy(str, str2, i2, i3, str13, str14, str11, str12, str9, str10);
    }

    public static /* synthetic */ void getCategory$annotations() {
    }

    public static /* synthetic */ void getDocId$annotations() {
    }

    public static /* synthetic */ void getItemId$annotations() {
    }

    public static /* synthetic */ void getNoOfCopies$annotations() {
    }

    public static /* synthetic */ void getNoOfPagesPerCopy$annotations() {
    }

    public static /* synthetic */ void getOrientation$annotations() {
    }

    public static /* synthetic */ void getPrintColor$annotations() {
    }

    public static /* synthetic */ void getPrintIcon$annotations() {
    }

    public static /* synthetic */ void getPrintSides$annotations() {
    }

    public static /* synthetic */ void getSubText$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartPrintAttributes self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.docId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.docId);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.category, "PRINT")) {
            output.z(serialDesc, 1, self.category);
        }
        output.u(2, self.noOfPagesPerCopy, serialDesc);
        output.u(3, self.noOfCopies, serialDesc);
        if (output.o(serialDesc) || self.printIcon != null) {
            output.i(serialDesc, 4, z1.f88597a, self.printIcon);
        }
        if (output.o(serialDesc) || self.itemId != null) {
            output.i(serialDesc, 5, z1.f88597a, self.itemId);
        }
        if (output.o(serialDesc) || self.subText != null) {
            output.i(serialDesc, 6, z1.f88597a, self.subText);
        }
        if (output.o(serialDesc) || self.orientation != null) {
            output.i(serialDesc, 7, z1.f88597a, self.orientation);
        }
        if (output.o(serialDesc) || self.printSides != null) {
            output.i(serialDesc, 8, z1.f88597a, self.printSides);
        }
        if (!output.o(serialDesc) && self.printColor == null) {
            return;
        }
        output.i(serialDesc, 9, z1.f88597a, self.printColor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrintColor() {
        return this.printColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNoOfPagesPerCopy() {
        return this.noOfPagesPerCopy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNoOfCopies() {
        return this.noOfCopies;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrintIcon() {
        return this.printIcon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPrintSides() {
        return this.printSides;
    }

    @NotNull
    public final InstamartPrintAttributes copy(String docId, @NotNull String category, int noOfPagesPerCopy, int noOfCopies, String printIcon, String itemId, String subText, String orientation, String printSides, String printColor) {
        category.getClass();
        return new InstamartPrintAttributes(docId, category, noOfPagesPerCopy, noOfCopies, printIcon, itemId, subText, orientation, printSides, printColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartPrintAttributes)) {
            return false;
        }
        InstamartPrintAttributes instamartPrintAttributes = (InstamartPrintAttributes) other;
        return Intrinsics.e(this.docId, instamartPrintAttributes.docId) && Intrinsics.e(this.category, instamartPrintAttributes.category) && this.noOfPagesPerCopy == instamartPrintAttributes.noOfPagesPerCopy && this.noOfCopies == instamartPrintAttributes.noOfCopies && Intrinsics.e(this.printIcon, instamartPrintAttributes.printIcon) && Intrinsics.e(this.itemId, instamartPrintAttributes.itemId) && Intrinsics.e(this.subText, instamartPrintAttributes.subText) && Intrinsics.e(this.orientation, instamartPrintAttributes.orientation) && Intrinsics.e(this.printSides, instamartPrintAttributes.printSides) && Intrinsics.e(this.printColor, instamartPrintAttributes.printColor);
    }

    @NotNull
    public final String getCategory() {
        return this.category;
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

    public final String getPrintColor() {
        return this.printColor;
    }

    public final String getPrintIcon() {
        return this.printIcon;
    }

    public final String getPrintSides() {
        return this.printSides;
    }

    public final String getSubText() {
        return this.subText;
    }

    public int hashCode() {
        String str = this.docId;
        int iB = l.b(this.noOfCopies, l.b(this.noOfPagesPerCopy, w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.category), 31), 31);
        String str2 = this.printIcon;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subText;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.orientation;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.printSides;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.printColor;
        return iHashCode5 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.docId;
        String str2 = this.category;
        int i2 = this.noOfPagesPerCopy;
        int i3 = this.noOfCopies;
        String str3 = this.printIcon;
        String str4 = this.itemId;
        String str5 = this.subText;
        String str6 = this.orientation;
        String str7 = this.printSides;
        String str8 = this.printColor;
        StringBuilder sbW = w.w("InstamartPrintAttributes(docId=", str, ", category=", str2, ", noOfPagesPerCopy=");
        l.B(i2, i3, ", noOfCopies=", ", printIcon=", sbW);
        a.z(sbW, str3, ", itemId=", str4, ", subText=");
        a.z(sbW, str5, ", orientation=", str6, ", printSides=");
        return l.w(sbW, str7, ", printColor=", str8, ")");
    }

    public InstamartPrintAttributes(String str, @NotNull String str2, int i2, int i3, String str3, String str4, String str5, String str6, String str7, String str8) {
        str2.getClass();
        this.docId = str;
        this.category = str2;
        this.noOfPagesPerCopy = i2;
        this.noOfCopies = i3;
        this.printIcon = str3;
        this.itemId = str4;
        this.subText = str5;
        this.orientation = str6;
        this.printSides = str7;
        this.printColor = str8;
    }

    public /* synthetic */ InstamartPrintAttributes(String str, String str2, int i2, int i3, String str3, String str4, String str5, String str6, String str7, String str8, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? "PRINT" : str2, i2, i3, (i4 & 16) != 0 ? null : str3, (i4 & 32) != 0 ? null : str4, (i4 & 64) != 0 ? null : str5, (i4 & 128) != 0 ? null : str6, (i4 & 256) != 0 ? null : str7, (i4 & 512) != 0 ? null : str8);
    }
}
