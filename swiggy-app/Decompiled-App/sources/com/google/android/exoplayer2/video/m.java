package com.google.android.exoplayer2.video;

import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static void a(Surface surface, float f2) {
        try {
            surface.setFrameRate(f2, f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : 1);
        } catch (IllegalStateException e2) {
            com.google.android.exoplayer2.util.b.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e2);
        }
    }
}
