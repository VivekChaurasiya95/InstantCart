package app.rive.runtime.kotlin.core;

import android.content.Context;
import androidx.camera.core.b0;
import com.android.volley.VolleyError;
import com.android.volley.i;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lapp/rive/runtime/kotlin/core/CDNAssetLoader;", "Lapp/rive/runtime/kotlin/core/FileAssetLoader;", "Landroid/content/Context;", LogCategory.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Lapp/rive/runtime/kotlin/core/FileAsset;", "asset", "", "inBandBytes", "", "loadContents", "(Lapp/rive/runtime/kotlin/core/FileAsset;[B)Z", "", "kotlin.jvm.PlatformType", "tag", "Ljava/lang/String;", "Lcom/android/volley/i;", "queue$delegate", "Lkotlin/Lazy;", "getQueue", "()Lcom/android/volley/i;", "queue", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public class CDNAssetLoader extends FileAssetLoader {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: queue$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy queue;
    private final String tag;

    public CDNAssetLoader(@NotNull final Context context) {
        context.getClass();
        this.tag = getClass().getSimpleName();
        this.queue = LazyKt.lazy(new Function0<i>() { // from class: app.rive.runtime.kotlin.core.CDNAssetLoader$queue$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final i invoke() {
                return h.z(context);
            }
        });
    }

    private final i getQueue() {
        return (i) this.queue.getF87262a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContents$lambda$0(CDNAssetLoader cDNAssetLoader, VolleyError volleyError) {
        cDNAssetLoader.getClass();
        LogInstrumentation.e(cDNAssetLoader.tag, "onAssetLoaded: loading image failed.");
        volleyError.printStackTrace();
    }

    @Override // app.rive.runtime.kotlin.core.FileAssetLoader
    public boolean loadContents(@NotNull final FileAsset asset, @NotNull byte[] inBandBytes) {
        asset.getClass();
        inBandBytes.getClass();
        String cdnUrl = asset.getCdnUrl();
        if (cdnUrl.length() == 0) {
            return false;
        }
        getQueue().a(new BytesRequest(cdnUrl, new Function1<byte[], Unit>() { // from class: app.rive.runtime.kotlin.core.CDNAssetLoader$loadContents$request$1
            {
                super(1);
            }

            public final void invoke(@NotNull byte[] bArr) {
                bArr.getClass();
                asset.decode(bArr);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((byte[]) obj);
                return Unit.f87273a;
            }
        }, new b0(this, 12)));
        return true;
    }
}
