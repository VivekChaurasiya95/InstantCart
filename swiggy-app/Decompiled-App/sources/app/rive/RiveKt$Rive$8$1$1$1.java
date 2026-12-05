package app.rive;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import androidx.work.impl.utils.c;
import app.rive.core.CommandQueue;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.e;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"app/rive/RiveKt$Rive$8$1$1$1", "Landroid/view/TextureView$SurfaceTextureListener;", "onSurfaceTextureAvailable", "", "newSurfaceTexture", "Landroid/graphics/SurfaceTexture;", ComposeSessionReplayConstants.CSS.WIDTH, "", ComposeSessionReplayConstants.CSS.HEIGHT, "onSurfaceTextureDestroyed", "", "destroyedSurfaceTexture", "onSurfaceTextureSizeChanged", "surfaceTexture", "onSurfaceTextureUpdated", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RiveKt$Rive$8$1$1$1 implements TextureView.SurfaceTextureListener {
    final /* synthetic */ h1 $bitmapCallbackSent$delegate;
    final /* synthetic */ y2 $currentOnBitmapAvailable$delegate;
    final /* synthetic */ CommandQueue $riveWorker;
    final /* synthetic */ h1 $surface$delegate;
    final /* synthetic */ g1 $surfaceHeight$delegate;
    final /* synthetic */ g1 $surfaceWidth$delegate;
    final /* synthetic */ TextureView $this_apply;

    public RiveKt$Rive$8$1$1$1(CommandQueue commandQueue, h1 h1Var, g1 g1Var, g1 g1Var2, h1 h1Var2, TextureView textureView, y2 y2Var) {
        this.$riveWorker = commandQueue;
        this.$surface$delegate = h1Var;
        this.$surfaceWidth$delegate = g1Var;
        this.$surfaceHeight$delegate = g1Var2;
        this.$bitmapCallbackSent$delegate = h1Var2;
        this.$this_apply = textureView;
        this.$currentOnBitmapAvailable$delegate = y2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSurfaceTextureUpdated$lambda$0(y2 y2Var, final TextureView textureView) {
        y2Var.getClass();
        textureView.getClass();
        Function1 function1Rive$lambda$12 = RiveKt.Rive$lambda$12(y2Var);
        if (function1Rive$lambda$12 != null) {
            function1Rive$lambda$12.invoke(new Function0<Bitmap>() { // from class: app.rive.RiveKt$Rive$8$1$1$1$onSurfaceTextureUpdated$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Bitmap invoke() {
                    Bitmap bitmap = textureView.getBitmap();
                    if (bitmap != null) {
                        return bitmap;
                    }
                    e.f("Bitmap no longer available; surface may have been destroyed");
                    return null;
                }
            });
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NotNull SurfaceTexture newSurfaceTexture, final int width, final int height) {
        newSurfaceTexture.getClass();
        RiveLog.INSTANCE.getLogger().d("Rive/UI", new Function0<String>() { // from class: app.rive.RiveKt$Rive$8$1$1$1$onSurfaceTextureAvailable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return w.l("Surface texture available (", " x ", width, height, ")");
            }
        });
        this.$surface$delegate.setValue(this.$riveWorker.createRiveSurface(newSurfaceTexture));
        RiveKt.Rive$lambda$8(this.$surfaceWidth$delegate, width);
        RiveKt.Rive$lambda$11(this.$surfaceHeight$delegate, height);
        RiveKt.Rive$lambda$15(this.$bitmapCallbackSent$delegate, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture destroyedSurfaceTexture) {
        destroyedSurfaceTexture.getClass();
        RiveLog.INSTANCE.getLogger().d("Rive/UI", new Function0<String>() { // from class: app.rive.RiveKt$Rive$8$1$1$1$onSurfaceTextureDestroyed$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Surface texture destroyed (final release deferred to RenderContext disposal)";
            }
        });
        this.$surface$delegate.setValue(null);
        RiveKt.Rive$lambda$15(this.$bitmapCallbackSent$delegate, false);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture surfaceTexture, final int width, final int height) {
        surfaceTexture.getClass();
        RiveLog.INSTANCE.getLogger().d("Rive/UI", new Function0<String>() { // from class: app.rive.RiveKt$Rive$8$1$1$1$onSurfaceTextureSizeChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return w.l("Surface texture size changed (", " x ", width, height, ")");
            }
        });
        RiveKt.Rive$lambda$8(this.$surfaceWidth$delegate, width);
        RiveKt.Rive$lambda$11(this.$surfaceHeight$delegate, height);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NotNull SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
        if (RiveKt.Rive$lambda$14(this.$bitmapCallbackSent$delegate) || this.$this_apply.getBitmap() == null) {
            return;
        }
        RiveKt.Rive$lambda$15(this.$bitmapCallbackSent$delegate, true);
        TextureView textureView = this.$this_apply;
        textureView.post(new c(2, this.$currentOnBitmapAvailable$delegate, textureView));
    }
}
