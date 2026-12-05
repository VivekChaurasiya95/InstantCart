package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.userinfo;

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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/InternationalUserInfo;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InternationalUserInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65873a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65874c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/InternationalUserInfo$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/InternationalUserInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return InternationalUserInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InternationalUserInfo(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, InternationalUserInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65873a = str;
        this.b = str2;
        this.f65874c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternationalUserInfo)) {
            return false;
        }
        InternationalUserInfo internationalUserInfo = (InternationalUserInfo) obj;
        return Intrinsics.e(this.f65873a, internationalUserInfo.f65873a) && Intrinsics.e(this.b, internationalUserInfo.b) && Intrinsics.e(this.f65874c, internationalUserInfo.f65874c);
    }

    public final int hashCode() {
        return this.f65874c.hashCode() + w.b(this.f65873a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("InternationalUserInfo(unMaskedNumber=", this.f65873a, ", maskedNumber=", this.b, ", countryCode="), this.f65874c, ")");
    }

    public InternationalUserInfo(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.f65873a = str;
        this.b = str2;
        this.f65874c = str3;
    }
}
