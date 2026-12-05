package androidx.compose.ui.graphics.layer;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static int a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    public static int b(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    public static void c(RenderNode renderNode, int i2) {
        renderNode.setAmbientShadowColor(i2);
    }

    public static void d(RenderNode renderNode, int i2) {
        renderNode.setSpotShadowColor(i2);
    }
}
