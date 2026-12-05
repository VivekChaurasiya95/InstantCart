package in.swiggy.android.screenshotcapture.internal.capture;

import android.view.PixelCopy;
import kotlin.Result;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements PixelCopy.OnPixelCopyFinishedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f63050a;

    public k(m mVar) {
        this.f63050a = mVar;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i2) {
        m mVar = this.f63050a;
        if (mVar.x()) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(Boolean.valueOf(i2 == 0));
        }
    }
}
