package androidx.compose.ui.platform;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f8017a = new d0();

    public final boolean onClearTranslation(View view) {
        view.getClass();
        ((u) view).getContentCaptureManager$ui().g();
        return true;
    }

    public final boolean onHideTranslation(View view) {
        view.getClass();
        ((u) view).getContentCaptureManager$ui().h();
        return true;
    }

    public final boolean onShowTranslation(View view) {
        view.getClass();
        ((u) view).getContentCaptureManager$ui().i();
        return true;
    }
}
