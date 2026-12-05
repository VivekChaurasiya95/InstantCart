package in.swiggy.android.tejas.feature.userConsent.model;

import com.appsflyer.internal.k;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c(0);

    @NotNull
    private final String assetId;
    private final boolean consentProvided;

    public /* synthetic */ d(int i2, String str, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, b.INSTANCE.getDescriptor());
            throw null;
        }
        this.consentProvided = z;
        this.assetId = str;
    }

    public static final /* synthetic */ void b(d dVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.y(serialDescriptor, 0, dVar.consentProvided);
        bVar.z(serialDescriptor, 1, dVar.assetId);
    }

    public final boolean a() {
        return this.consentProvided;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.consentProvided == dVar.consentProvided && Intrinsics.e(this.assetId, dVar.assetId);
    }

    public final int hashCode() {
        return this.assetId.hashCode() + (Boolean.hashCode(this.consentProvided) * 31);
    }

    public final String toString() {
        return k.h("PageDetails(consentProvided=", ", assetId=", this.assetId, this.consentProvided, ")");
    }

    public d(boolean z, String str) {
        str.getClass();
        this.consentProvided = z;
        this.assetId = str;
    }
}
