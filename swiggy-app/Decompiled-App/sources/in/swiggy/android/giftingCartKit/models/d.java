package in.swiggy.android.giftingCartKit.models;

import androidx.camera.camera2.internal.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f51675e = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.food.pmm.g(18)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51676a;
    public final GiftingItemType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51678d;

    public /* synthetic */ d(int i2, GiftingItemType giftingItemType, String str, String str2, String str3) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, b.f51674a.getDescriptor());
            throw null;
        }
        this.f51676a = str;
        this.b = giftingItemType;
        this.f51677c = str2;
        this.f51678d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f51676a, dVar.f51676a) && this.b == dVar.b && Intrinsics.e(this.f51677c, dVar.f51677c) && Intrinsics.e(this.f51678d, dVar.f51678d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f51676a.hashCode() * 31)) * 31;
        String str = this.f51677c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f51678d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiftingLastAddedItem(itemId=");
        sb.append(this.f51676a);
        sb.append(", itemType=");
        sb.append(this.b);
        sb.append(", itemDeepLink=");
        return l.w(sb, this.f51677c, ", couponCode=", this.f51678d, ")");
    }

    public d(String str, GiftingItemType giftingItemType, String str2, String str3) {
        str.getClass();
        giftingItemType.getClass();
        this.f51676a = str;
        this.b = giftingItemType;
        this.f51677c = str2;
        this.f51678d = str3;
    }
}
