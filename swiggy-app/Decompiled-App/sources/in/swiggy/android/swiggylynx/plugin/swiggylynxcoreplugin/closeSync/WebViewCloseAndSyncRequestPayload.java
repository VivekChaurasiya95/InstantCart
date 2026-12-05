package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.closeSync;

import com.airbnb.lottie.compose.a;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/closeSync/WebViewCloseAndSyncRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class WebViewCloseAndSyncRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65725a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f65726c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/closeSync/WebViewCloseAndSyncRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/closeSync/WebViewCloseAndSyncRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return WebViewCloseAndSyncRequestPayload$$serializer.INSTANCE;
        }
    }

    public WebViewCloseAndSyncRequestPayload(int i2, String str, boolean z, l lVar) {
        this.f65725a = (i2 & 1) == 0 ? "" : str;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i2 & 4) == 0) {
            this.f65726c = null;
        } else {
            this.f65726c = lVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebViewCloseAndSyncRequestPayload)) {
            return false;
        }
        WebViewCloseAndSyncRequestPayload webViewCloseAndSyncRequestPayload = (WebViewCloseAndSyncRequestPayload) obj;
        return Intrinsics.e(this.f65725a, webViewCloseAndSyncRequestPayload.f65725a) && this.b == webViewCloseAndSyncRequestPayload.b && Intrinsics.e(this.f65726c, webViewCloseAndSyncRequestPayload.f65726c);
    }

    public final int hashCode() {
        int iC = w.c(this.f65725a.hashCode() * 31, 31, this.b);
        l lVar = this.f65726c;
        return iC + (lVar == null ? 0 : lVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = a.r("WebViewCloseAndSyncRequestPayload(source=", this.f65725a, ", closeOnly=", this.b, ", data=");
        sbR.append(this.f65726c);
        sbR.append(")");
        return sbR.toString();
    }

    public WebViewCloseAndSyncRequestPayload() {
        this.f65725a = "";
        this.b = false;
        this.f65726c = null;
    }
}
