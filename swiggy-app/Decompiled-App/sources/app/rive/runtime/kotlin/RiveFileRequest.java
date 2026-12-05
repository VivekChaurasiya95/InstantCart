package app.rive.runtime.kotlin;

import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.FileAssetLoader;
import app.rive.runtime.kotlin.core.RendererType;
import com.android.volley.ParseError;
import com.android.volley.e;
import com.android.volley.h;
import com.android.volley.j;
import com.android.volley.k;
import com.android.volley.l;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019¨\u0006\u001a"}, d2 = {"Lapp/rive/runtime/kotlin/RiveFileRequest;", "Lcom/android/volley/h;", "Lapp/rive/runtime/kotlin/core/File;", "", PaymentConstants.URL, "Lapp/rive/runtime/kotlin/core/RendererType;", "rendererType", "Lcom/android/volley/k;", "listener", "Lcom/android/volley/j;", "errorListener", "Lapp/rive/runtime/kotlin/core/FileAssetLoader;", "assetLoader", "<init>", "(Ljava/lang/String;Lapp/rive/runtime/kotlin/core/RendererType;Lcom/android/volley/k;Lcom/android/volley/j;Lapp/rive/runtime/kotlin/core/FileAssetLoader;)V", "response", "", "deliverResponse", "(Lapp/rive/runtime/kotlin/core/File;)V", "Lcom/android/volley/e;", "Lcom/android/volley/l;", "parseNetworkResponse", "(Lcom/android/volley/e;)Lcom/android/volley/l;", "Lapp/rive/runtime/kotlin/core/RendererType;", "Lcom/android/volley/k;", "Lapp/rive/runtime/kotlin/core/FileAssetLoader;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RiveFileRequest extends h {
    public static final int $stable = 8;
    private final FileAssetLoader assetLoader;

    @NotNull
    private final k listener;

    @NotNull
    private final RendererType rendererType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiveFileRequest(@NotNull String str, @NotNull RendererType rendererType, @NotNull k kVar, @NotNull j jVar, FileAssetLoader fileAssetLoader) {
        super(str, jVar);
        str.getClass();
        rendererType.getClass();
        kVar.getClass();
        jVar.getClass();
        this.rendererType = rendererType;
        this.listener = kVar;
        this.assetLoader = fileAssetLoader;
    }

    @Override // com.android.volley.h
    public void deliverResponse(@NotNull File response) {
        response.getClass();
        RiveAnimationView.loadFromNetwork$lambda$4(((a) this.listener).b, response);
    }

    @Override // com.android.volley.h
    @NotNull
    public l parseNetworkResponse(e response) {
        byte[] bArr;
        if (response != null) {
            try {
                bArr = response.f14897a;
            } catch (UnsupportedEncodingException e2) {
                return new l(new ParseError(e2));
            }
        } else {
            bArr = null;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new l(new File(bArr, this.rendererType, this.assetLoader), in.swiggy.android.widgetlist.menufooter.di.a.J(response));
    }

    public /* synthetic */ RiveFileRequest(String str, RendererType rendererType, k kVar, j jVar, FileAssetLoader fileAssetLoader, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, rendererType, kVar, jVar, (i2 & 16) != 0 ? null : fileAssetLoader);
    }
}
