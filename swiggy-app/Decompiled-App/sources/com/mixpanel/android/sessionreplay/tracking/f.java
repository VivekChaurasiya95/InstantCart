package com.mixpanel.android.sessionreplay.tracking;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import androidx.camera.camera2.internal.l;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements PixelCopy.OnPixelCopyFinishedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f23806a;
    public final /* synthetic */ Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f23807c;

    public f(m mVar, Bitmap bitmap, d dVar) {
        this.f23806a = mVar;
        this.b = bitmap;
        this.f23807c = dVar;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i2) {
        m mVar = this.f23806a;
        if (i2 == 0) {
            k kVar = Result.b;
            mVar.resumeWith(new e(this.b, this.f23807c));
            return;
        }
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, l.i(i2, "PixelCopy failed with result: "));
        k kVar2 = Result.b;
        mVar.resumeWith(null);
    }
}
