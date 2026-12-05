package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.collection.p0 f8011a;

    static {
        long[] jArr = androidx.collection.w0.f2204a;
        f8011a = new androidx.collection.p0();
    }

    public static final androidx.compose.runtime.q a(View view) {
        Object tag = view.getTag(androidx.compose.ui.s.androidx_compose_ui_view_composition_context);
        if (tag instanceof androidx.compose.runtime.q) {
            return (androidx.compose.runtime.q) tag;
        }
        return null;
    }
}
