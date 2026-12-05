package in.swiggy.android.tejas.print.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 32\u00020\u0001:\u0002\u001c\u001fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006R \u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u0012\u0004\b\u001d\u0010\b\u001a\u0004\b\u001c\u0010\u0019R*\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u0004\u0012\u0004\b\"\u0010\b\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010!R*\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010\u0004\u0012\u0004\b&\u0010\b\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010!R*\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010\u0004\u0012\u0004\b*\u0010\b\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010!R(\u0010,\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b2\u0010\b\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "Landroid/os/Parcelable;", "", "name", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getName$annotations", "()V", "", "size", "J", "i", "()J", "getSize$annotations", "type", "l", "getType$annotations", "thumbnailPath", "j", "getThumbnailPath$annotations", "", "pageCount", "I", "f", "()I", "getPageCount$annotations", "copies", "a", "getCopies$annotations", "docId", "b", "m", "(Ljava/lang/String;)V", "getDocId$annotations", "orientation", "e", "setOrientation", "getOrientation$annotations", "printColor", "h", "setPrintColor", "getPrintColor$annotations", "", "printBothSides", "Z", "g", "()Z", "setPrintBothSides", "(Z)V", "getPrintBothSides$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class DocumentMetaInfo implements Parcelable {
    private final int copies;
    private String docId;

    @NotNull
    private final String name;
    private String orientation;
    private final int pageCount;
    private boolean printBothSides;
    private String printColor;
    private final long size;
    private final String thumbnailPath;

    @NotNull
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<DocumentMetaInfo> CREATOR = new c();

    public static final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.print.data.DocumentMetaInfo", aVar, 10);
            l1Var.k("name", false);
            l1Var.k("size", false);
            l1Var.k("type", false);
            l1Var.k("thumbnailPath", false);
            l1Var.k("pageCount", false);
            l1Var.k("copies", true);
            l1Var.k("docId", true);
            l1Var.k("orientation", true);
            l1Var.k("printColor", true);
            l1Var.k("printBothSides", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
            KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
            KSerializer kSerializerX3 = com.facebook.appevents.j.x(z1Var);
            KSerializer kSerializerX4 = com.facebook.appevents.j.x(z1Var);
            o0 o0Var = o0.f88561a;
            return new KSerializer[]{z1Var, v0.f88578a, z1Var, kSerializerX, o0Var, o0Var, kSerializerX2, kSerializerX3, kSerializerX4, kotlinx.serialization.internal.h.f88527a};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            long jG = 0;
            String str = null;
            boolean z = true;
            String str2 = null;
            String str3 = null;
            int i2 = 0;
            int iK = 0;
            int iK2 = 0;
            String strM = null;
            String strM2 = null;
            String str4 = null;
            boolean z2 = false;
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
                        jG = aVarB.g(serialDescriptor, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        strM2 = aVarB.m(serialDescriptor, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                        i2 |= 8;
                        break;
                    case 4:
                        iK = aVarB.k(serialDescriptor, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        iK2 = aVarB.k(serialDescriptor, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        str2 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str2);
                        i2 |= 64;
                        break;
                    case 7:
                        str3 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str3);
                        i2 |= 128;
                        break;
                    case 8:
                        str = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str);
                        i2 |= 256;
                        break;
                    case 9:
                        z2 = aVarB.z(serialDescriptor, 9);
                        i2 |= 512;
                        break;
                    default:
                        com.google.gson.internal.c.f(iO);
                        return null;
                }
            }
            aVarB.c(serialDescriptor);
            return new DocumentMetaInfo(i2, iK, iK2, jG, strM, strM2, str4, str2, str3, str, z2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            DocumentMetaInfo documentMetaInfo = (DocumentMetaInfo) obj;
            documentMetaInfo.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            DocumentMetaInfo.n(documentMetaInfo, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            return new DocumentMetaInfo(parcel.readInt(), parcel.readInt(), parcel.readLong(), string, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DocumentMetaInfo[i2];
        }
    }

    public /* synthetic */ DocumentMetaInfo(int i2, int i3, int i4, long j2, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.name = str;
        this.size = j2;
        this.type = str2;
        this.thumbnailPath = str3;
        this.pageCount = i3;
        if ((i2 & 32) == 0) {
            this.copies = 1;
        } else {
            this.copies = i4;
        }
        if ((i2 & 64) == 0) {
            this.docId = null;
        } else {
            this.docId = str4;
        }
        if ((i2 & 128) == 0) {
            this.orientation = "";
        } else {
            this.orientation = str5;
        }
        if ((i2 & 256) == 0) {
            this.printColor = "";
        } else {
            this.printColor = str6;
        }
        if ((i2 & 512) == 0) {
            this.printBothSides = false;
        } else {
            this.printBothSides = z;
        }
    }

    public static final /* synthetic */ void n(DocumentMetaInfo documentMetaInfo, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, documentMetaInfo.name);
        bVar.F(serialDescriptor, 1, documentMetaInfo.size);
        bVar.z(serialDescriptor, 2, documentMetaInfo.type);
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 3, z1Var, documentMetaInfo.thumbnailPath);
        bVar.u(4, documentMetaInfo.pageCount, serialDescriptor);
        if (bVar.o(serialDescriptor) || documentMetaInfo.copies != 1) {
            bVar.u(5, documentMetaInfo.copies, serialDescriptor);
        }
        if (bVar.o(serialDescriptor) || documentMetaInfo.docId != null) {
            bVar.i(serialDescriptor, 6, z1Var, documentMetaInfo.docId);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(documentMetaInfo.orientation, "")) {
            bVar.i(serialDescriptor, 7, z1Var, documentMetaInfo.orientation);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(documentMetaInfo.printColor, "")) {
            bVar.i(serialDescriptor, 8, z1Var, documentMetaInfo.printColor);
        }
        if (bVar.o(serialDescriptor) || documentMetaInfo.printBothSides) {
            bVar.y(serialDescriptor, 9, documentMetaInfo.printBothSides);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCopies() {
        return this.copies;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOrientation() {
        return this.orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentMetaInfo)) {
            return false;
        }
        DocumentMetaInfo documentMetaInfo = (DocumentMetaInfo) obj;
        return Intrinsics.e(this.name, documentMetaInfo.name) && this.size == documentMetaInfo.size && Intrinsics.e(this.type, documentMetaInfo.type) && Intrinsics.e(this.thumbnailPath, documentMetaInfo.thumbnailPath) && this.pageCount == documentMetaInfo.pageCount && this.copies == documentMetaInfo.copies && Intrinsics.e(this.docId, documentMetaInfo.docId) && Intrinsics.e(this.orientation, documentMetaInfo.orientation) && Intrinsics.e(this.printColor, documentMetaInfo.printColor) && this.printBothSides == documentMetaInfo.printBothSides;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getPrintBothSides() {
        return this.printBothSides;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPrintColor() {
        return this.printColor;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(this.name.hashCode() * 31, 31, this.size), 31, this.type);
        String str = this.thumbnailPath;
        int iB2 = androidx.camera.camera2.internal.l.b(this.copies, androidx.camera.camera2.internal.l.b(this.pageCount, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.docId;
        int iHashCode = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orientation;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.printColor;
        return Boolean.hashCode(this.printBothSides) + ((iHashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final void m(String str) {
        this.docId = str;
    }

    public final String toString() {
        String str = this.name;
        long j2 = this.size;
        String str2 = this.type;
        String str3 = this.thumbnailPath;
        int i2 = this.pageCount;
        int i3 = this.copies;
        String str4 = this.docId;
        String str5 = this.orientation;
        String str6 = this.printColor;
        boolean z = this.printBothSides;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(j2, "DocumentMetaInfo(name=", str, ", size=");
        androidx.compose.ui.unit.a.z(sbO, ", type=", str2, ", thumbnailPath=", str3);
        androidx.compose.ui.unit.a.r(i2, i3, ", pageCount=", ", copies=", sbO);
        androidx.compose.ui.unit.a.z(sbO, ", docId=", str4, ", orientation=", str5);
        sbO.append(", printColor=");
        sbO.append(str6);
        sbO.append(", printBothSides=");
        sbO.append(z);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.name);
        parcel.writeLong(this.size);
        parcel.writeString(this.type);
        parcel.writeString(this.thumbnailPath);
        parcel.writeInt(this.pageCount);
        parcel.writeInt(this.copies);
        parcel.writeString(this.docId);
        parcel.writeString(this.orientation);
        parcel.writeString(this.printColor);
        parcel.writeInt(this.printBothSides ? 1 : 0);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.print.data.DocumentMetaInfo$b, reason: from kotlin metadata */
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

    public DocumentMetaInfo(int i2, int i3, long j2, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.size = j2;
        this.type = str2;
        this.thumbnailPath = str3;
        this.pageCount = i2;
        this.copies = i3;
        this.docId = str4;
        this.orientation = str5;
        this.printColor = str6;
        this.printBothSides = z;
    }
}
