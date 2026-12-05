package in.swiggy.android.swiggylynx.plugin.cart.quickcheckout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/quickcheckout/QuickCheckoutData;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class QuickCheckoutData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f65091a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f65092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65093d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/quickcheckout/QuickCheckoutData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/quickcheckout/QuickCheckoutData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return QuickCheckoutData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuickCheckoutData(int i2, l lVar, String str, l lVar2, String str2) {
        if ((i2 & 1) == 0) {
            this.f65091a = null;
        } else {
            this.f65091a = lVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f65092c = null;
        } else {
            this.f65092c = lVar2;
        }
        if ((i2 & 8) == 0) {
            this.f65093d = null;
        } else {
            this.f65093d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuickCheckoutData)) {
            return false;
        }
        QuickCheckoutData quickCheckoutData = (QuickCheckoutData) obj;
        return Intrinsics.e(this.f65091a, quickCheckoutData.f65091a) && Intrinsics.e(this.b, quickCheckoutData.b) && Intrinsics.e(this.f65092c, quickCheckoutData.f65092c) && Intrinsics.e(this.f65093d, quickCheckoutData.f65093d);
    }

    public final int hashCode() {
        l lVar = this.f65091a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        l lVar2 = this.f65092c;
        int iHashCode3 = (iHashCode2 + (lVar2 == null ? 0 : lVar2.hashCode())) * 31;
        String str2 = this.f65093d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "QuickCheckoutData(localCart=" + this.f65091a + ", cartUpdateStatus=" + this.b + ", cartResponse=" + this.f65092c + ", lastUpdatedTimestamp=" + this.f65093d + ")";
    }

    public QuickCheckoutData(l lVar, String str, l lVar2, String str2) {
        this.f65091a = lVar;
        this.b = str;
        this.f65092c = lVar2;
        this.f65093d = str2;
    }
}
