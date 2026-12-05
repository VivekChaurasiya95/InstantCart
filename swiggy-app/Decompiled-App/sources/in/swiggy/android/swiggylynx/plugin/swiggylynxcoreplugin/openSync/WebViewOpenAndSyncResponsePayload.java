package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.openSync;

import com.airbnb.lottie.compose.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/openSync/WebViewOpenAndSyncResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class WebViewOpenAndSyncResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65791a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f65792c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/openSync/WebViewOpenAndSyncResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/openSync/WebViewOpenAndSyncResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return WebViewOpenAndSyncResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WebViewOpenAndSyncResponsePayload(int i2, String str, boolean z, l lVar) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, WebViewOpenAndSyncResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65791a = str;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i2 & 4) == 0) {
            this.f65792c = null;
        } else {
            this.f65792c = lVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebViewOpenAndSyncResponsePayload)) {
            return false;
        }
        WebViewOpenAndSyncResponsePayload webViewOpenAndSyncResponsePayload = (WebViewOpenAndSyncResponsePayload) obj;
        return Intrinsics.e(this.f65791a, webViewOpenAndSyncResponsePayload.f65791a) && this.b == webViewOpenAndSyncResponsePayload.b && Intrinsics.e(this.f65792c, webViewOpenAndSyncResponsePayload.f65792c);
    }

    public final int hashCode() {
        int iC = w.c(this.f65791a.hashCode() * 31, 31, this.b);
        l lVar = this.f65792c;
        return iC + (lVar == null ? 0 : lVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = a.r("WebViewOpenAndSyncResponsePayload(source=", this.f65791a, ", closeOnly=", this.b, ", data=");
        sbR.append(this.f65792c);
        sbR.append(")");
        return sbR.toString();
    }

    public WebViewOpenAndSyncResponsePayload(String str, boolean z, l lVar) {
        this.f65791a = str;
        this.b = z;
        this.f65792c = lVar;
    }
}
