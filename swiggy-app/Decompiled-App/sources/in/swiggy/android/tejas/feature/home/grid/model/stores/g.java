package in.swiggy.android.tejas.feature.home.grid.model.stores;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final boolean active;

    @NotNull
    private final String address;

    @NotNull
    private final String description;
    private final b discountInfo;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;
    private final boolean isPartner;
    private final boolean isVerified;

    @NotNull
    private final String latLong;

    @NotNull
    private final String locality;

    @NotNull
    private final String name;
    private final e orderability;

    @NotNull
    private final String phoneNumbers;
    private final d storeDocument;
    private final long storeId;

    public g(String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, d dVar, e eVar, b bVar) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.u(str6, str7, str8);
        this.id = str;
        this.storeId = j2;
        this.name = str2;
        this.address = str3;
        this.phoneNumbers = str4;
        this.locality = str5;
        this.latLong = str6;
        this.description = str7;
        this.imageId = str8;
        this.isPartner = z;
        this.active = z2;
        this.isVerified = z3;
        this.storeDocument = dVar;
        this.orderability = eVar;
        this.discountInfo = bVar;
    }

    public final String a() {
        return this.description;
    }

    public final b b() {
        return this.discountInfo;
    }

    public final String c() {
        return this.id;
    }

    public final String d() {
        return this.imageId;
    }

    public final String e() {
        return this.locality;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.id, gVar.id) && this.storeId == gVar.storeId && Intrinsics.e(this.name, gVar.name) && Intrinsics.e(this.address, gVar.address) && Intrinsics.e(this.phoneNumbers, gVar.phoneNumbers) && Intrinsics.e(this.locality, gVar.locality) && Intrinsics.e(this.latLong, gVar.latLong) && Intrinsics.e(this.description, gVar.description) && Intrinsics.e(this.imageId, gVar.imageId) && this.isPartner == gVar.isPartner && this.active == gVar.active && this.isVerified == gVar.isVerified && Intrinsics.e(this.storeDocument, gVar.storeDocument) && Intrinsics.e(this.orderability, gVar.orderability) && Intrinsics.e(this.discountInfo, gVar.discountInfo);
    }

    public final String f() {
        return this.name;
    }

    public final e g() {
        return this.orderability;
    }

    public final int hashCode() {
        int iC = w.c(w.c(w.c(w.b(w.b(w.b(w.b(w.b(w.b(w.b(l.c(this.id.hashCode() * 31, 31, this.storeId), 31, this.name), 31, this.address), 31, this.phoneNumbers), 31, this.locality), 31, this.latLong), 31, this.description), 31, this.imageId), 31, this.isPartner), 31, this.active), 31, this.isVerified);
        d dVar = this.storeDocument;
        int iHashCode = (iC + (dVar == null ? 0 : dVar.hashCode())) * 31;
        e eVar = this.orderability;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        b bVar = this.discountInfo;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        long j2 = this.storeId;
        String str2 = this.name;
        String str3 = this.address;
        String str4 = this.phoneNumbers;
        String str5 = this.locality;
        String str6 = this.latLong;
        String str7 = this.description;
        String str8 = this.imageId;
        boolean z = this.isPartner;
        boolean z2 = this.active;
        boolean z3 = this.isVerified;
        d dVar = this.storeDocument;
        e eVar = this.orderability;
        b bVar = this.discountInfo;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(j2, "Stores(id=", str, ", storeId=");
        androidx.compose.ui.unit.a.z(sbO, ", name=", str2, ", address=", str3);
        androidx.compose.ui.unit.a.z(sbO, ", phoneNumbers=", str4, ", locality=", str5);
        androidx.compose.ui.unit.a.z(sbO, ", latLong=", str6, ", description=", str7);
        sbO.append(", imageId=");
        sbO.append(str8);
        sbO.append(", isPartner=");
        sbO.append(z);
        sbO.append(", active=");
        sbO.append(z2);
        sbO.append(", isVerified=");
        sbO.append(z3);
        sbO.append(", storeDocument=");
        sbO.append(dVar);
        sbO.append(", orderability=");
        sbO.append(eVar);
        sbO.append(", discountInfo=");
        sbO.append(bVar);
        sbO.append(")");
        return sbO.toString();
    }
}
