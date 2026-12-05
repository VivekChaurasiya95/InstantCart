package in.swiggy.android.swiggylynx.plugin.payment.upiplugin.allUpiIntentAvailableMethods;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/allUpiIntentAvailableMethods/UpiIntentInfo;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpiIntentInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65627a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65628c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/allUpiIntentAvailableMethods/UpiIntentInfo$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/allUpiIntentAvailableMethods/UpiIntentInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpiIntentInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UpiIntentInfo(int i2, String str, String str2, String str3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, UpiIntentInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65627a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f65628c = "";
        } else {
            this.f65628c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpiIntentInfo)) {
            return false;
        }
        UpiIntentInfo upiIntentInfo = (UpiIntentInfo) obj;
        return Intrinsics.e(this.f65627a, upiIntentInfo.f65627a) && Intrinsics.e(this.b, upiIntentInfo.b) && Intrinsics.e(this.f65628c, upiIntentInfo.f65628c);
    }

    public final int hashCode() {
        return this.f65628c.hashCode() + w.b(this.f65627a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("UpiIntentInfo(packageName=", this.f65627a, ", displayName=", this.b, ", iconUrl="), this.f65628c, ")");
    }

    public UpiIntentInfo(String str, String str2, String str3) {
        str2.getClass();
        this.f65627a = str;
        this.b = str2;
        this.f65628c = str3;
    }
}
