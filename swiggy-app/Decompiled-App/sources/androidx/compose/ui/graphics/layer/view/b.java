package androidx.compose.ui.graphics.layer.view;

import android.content.Context;
import android.graphics.Canvas;
import androidx.compose.ui.graphics.s0;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a {
    public b(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        setTag(s0.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    public final void dispatchGetDisplayList() {
    }
}
