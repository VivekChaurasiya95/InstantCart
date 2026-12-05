package in.swiggy.android.instamart_base.store;

import androidx.appcompat.widget.a1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Lazy[] f54243j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54244a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f54245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f54246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f54247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ServiceabilityStatus f54248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ServiceabilityType f54249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final StoreType f54250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f54251i;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f54243j = new Lazy[]{null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.instamart_base.product.a(16)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.instamart_base.product.a(17)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.instamart_base.product.a(18)), null};
    }

    public /* synthetic */ l(int i2, String str, int i3, double d2, double d3, c cVar, ServiceabilityStatus serviceabilityStatus, ServiceabilityType serviceabilityType, StoreType storeType, i iVar) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, j.f54242a.getDescriptor());
            throw null;
        }
        this.f54244a = str;
        this.b = i3;
        this.f54245c = d2;
        this.f54246d = d3;
        this.f54247e = cVar;
        if ((i2 & 32) == 0) {
            this.f54248f = ServiceabilityStatus.SERVICEABLE;
        } else {
            this.f54248f = serviceabilityStatus;
        }
        if ((i2 & 64) == 0) {
            this.f54249g = ServiceabilityType.DEFAULT;
        } else {
            this.f54249g = serviceabilityType;
        }
        if ((i2 & 128) == 0) {
            this.f54250h = StoreType.PRIMARY;
        } else {
            this.f54250h = storeType;
        }
        if ((i2 & 256) == 0) {
            this.f54251i = null;
        } else {
            this.f54251i = iVar;
        }
    }

    public final c a() {
        return this.f54247e;
    }

    public final double b() {
        return this.f54246d;
    }

    public final double c() {
        return this.f54245c;
    }

    public final int d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f54244a, lVar.f54244a) && this.b == lVar.b && Double.compare(this.f54245c, lVar.f54245c) == 0 && Double.compare(this.f54246d, lVar.f54246d) == 0 && Intrinsics.e(this.f54247e, lVar.f54247e) && this.f54248f == lVar.f54248f && this.f54249g == lVar.f54249g && this.f54250h == lVar.f54250h && Intrinsics.e(this.f54251i, lVar.f54251i);
    }

    public final int hashCode() {
        int iHashCode = (this.f54250h.hashCode() + ((this.f54249g.hashCode() + ((this.f54248f.hashCode() + ((this.f54247e.hashCode() + a1.b(this.f54246d, a1.b(this.f54245c, androidx.camera.camera2.internal.l.b(this.b, this.f54244a.hashCode() * 31, 31), 31), 31)) * 31)) * 31)) * 31)) * 31;
        i iVar = this.f54251i;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "StoreConfig(storeId=", this.f54244a, ", maxItemsCount=", ", maxCartWeight=");
        sbR.append(this.f54245c);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbR, ", maxCartVolume=", this.f54246d, ", bulkCartConstraints=");
        sbR.append(this.f54247e);
        sbR.append(", serviceabilityStatus=");
        sbR.append(this.f54248f);
        sbR.append(", serviceabilityType=");
        sbR.append(this.f54249g);
        sbR.append(", storeType=");
        sbR.append(this.f54250h);
        sbR.append(", slaDetails=");
        sbR.append(this.f54251i);
        sbR.append(")");
        return sbR.toString();
    }

    public l(String str, int i2, double d2, double d3, c cVar, ServiceabilityStatus serviceabilityStatus, ServiceabilityType serviceabilityType, StoreType storeType, i iVar) {
        str.getClass();
        serviceabilityStatus.getClass();
        serviceabilityType.getClass();
        storeType.getClass();
        this.f54244a = str;
        this.b = i2;
        this.f54245c = d2;
        this.f54246d = d3;
        this.f54247e = cVar;
        this.f54248f = serviceabilityStatus;
        this.f54249g = serviceabilityType;
        this.f54250h = storeType;
        this.f54251i = iVar;
    }

    public /* synthetic */ l(String str, int i2, double d2, double d3, c cVar, StoreType storeType, int i3) {
        this(str, i2, d2, d3, cVar, ServiceabilityStatus.SERVICEABLE, ServiceabilityType.DEFAULT, (i3 & 128) != 0 ? StoreType.PRIMARY : storeType, null);
    }
}
