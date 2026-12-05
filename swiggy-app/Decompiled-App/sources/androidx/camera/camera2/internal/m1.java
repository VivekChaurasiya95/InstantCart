package androidx.camera.camera2.internal;

import android.content.ClipData;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ContentInfo;
import android.view.ScrollCaptureTarget;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class m1 {
    public static /* synthetic */ ContentInfo.Builder a(ClipData clipData, int i2) {
        return new ContentInfo.Builder(clipData, i2);
    }

    public static /* synthetic */ ScrollCaptureTarget b(androidx.compose.ui.platform.u uVar, Rect rect, Point point, androidx.compose.ui.scrollcapture.a aVar) {
        return new ScrollCaptureTarget(uVar, rect, point, aVar);
    }

    public static /* synthetic */ void c() {
    }
}
