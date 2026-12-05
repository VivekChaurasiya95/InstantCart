package in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response;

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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/PostContext;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PostContext {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65300a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65302d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/PostContext$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/PostContext;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return PostContext$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PostContext(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, PostContext$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65300a = str;
        this.b = str2;
        this.f65301c = str3;
        this.f65302d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostContext)) {
            return false;
        }
        PostContext postContext = (PostContext) obj;
        return Intrinsics.e(this.f65300a, postContext.f65300a) && Intrinsics.e(this.b, postContext.b) && Intrinsics.e(this.f65301c, postContext.f65301c) && Intrinsics.e(this.f65302d, postContext.f65302d);
    }

    public final int hashCode() {
        return this.f65302d.hashCode() + w.b(w.b(this.f65300a.hashCode() * 31, 31, this.b), 31, this.f65301c);
    }

    public final String toString() {
        return l.w(w.w("PostContext(referenceId=", this.f65300a, ", machineTerminalId=", this.b, ", partnerName="), this.f65301c, ", isScanToPayTransaction=", this.f65302d, ")");
    }
}
