package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/DownloadFilePayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class DownloadFilePayload extends com.swiggy.lynx.model.request.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65696a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65697c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/DownloadFilePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/DownloadFilePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return DownloadFilePayload$$serializer.INSTANCE;
        }
    }

    public DownloadFilePayload(int i2, String str, String str2, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, DownloadFilePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65696a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f65697c = false;
        } else {
            this.f65697c = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadFilePayload)) {
            return false;
        }
        DownloadFilePayload downloadFilePayload = (DownloadFilePayload) obj;
        return Intrinsics.e(this.f65696a, downloadFilePayload.f65696a) && Intrinsics.e(this.b, downloadFilePayload.b) && this.f65697c == downloadFilePayload.f65697c;
    }

    public final int hashCode() {
        int iHashCode = this.f65696a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f65697c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return w.q(w.w("DownloadFilePayload(url=", this.f65696a, ", fileNameWithExtension=", this.b, ", isSignedURL="), this.f65697c, ")");
    }
}
