package androidx.compose.ui.platform;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityManager f8054a;

    public h(Context context) {
        Object systemService = context.getSystemService("accessibility");
        systemService.getClass();
        this.f8054a = (AccessibilityManager) systemService;
    }
}
