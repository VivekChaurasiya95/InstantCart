package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeProvider f9886a;

    public h() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f9886a = new g(this);
        } else {
            this.f9886a = new f(this);
        }
    }

    public void a(int i2, e eVar, String str, Bundle bundle) {
    }

    public e b(int i2) {
        return null;
    }

    public e c(int i2) {
        return null;
    }

    public boolean d(int i2, int i3, Bundle bundle) {
        return false;
    }

    public h(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f9886a = accessibilityNodeProvider;
    }
}
