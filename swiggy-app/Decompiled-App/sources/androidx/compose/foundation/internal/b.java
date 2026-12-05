package androidx.compose.foundation.internal;

import android.content.ClipDescription;
import androidx.compose.ui.platform.b1;
import androidx.compose.ui.platform.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StackTraceElement[] f3512a = new StackTraceElement[0];

    public static final boolean a(b1 b1Var) {
        ClipDescription primaryClipDescription = ((i) b1Var).f8056a.a().getPrimaryClipDescription();
        return primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*");
    }
}
