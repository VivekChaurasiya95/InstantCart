package androidx.customview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.h;
import androidx.core.view.x0;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends h {
    public final /* synthetic */ b b;

    public a(b bVar) {
        this.b = bVar;
    }

    @Override // androidx.core.view.accessibility.h
    public final androidx.core.view.accessibility.e b(int i2) {
        return new androidx.core.view.accessibility.e(AccessibilityNodeInfo.obtain(this.b.i(i2).f9883a));
    }

    @Override // androidx.core.view.accessibility.h
    public final androidx.core.view.accessibility.e c(int i2) {
        b bVar = this.b;
        int i3 = i2 == 2 ? bVar.f10083h : bVar.f10084i;
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        return b(i3);
    }

    @Override // androidx.core.view.accessibility.h
    public final boolean d(int i2, int i3, Bundle bundle) {
        int i4;
        b bVar = this.b;
        View view = bVar.f10081f;
        if (i2 == -1) {
            WeakHashMap weakHashMap = x0.f10008a;
            return view.performAccessibilityAction(i3, bundle);
        }
        if (i3 == 1) {
            return bVar.n(i2);
        }
        if (i3 == 2) {
            return bVar.a(i2);
        }
        if (i3 != 64) {
            if (i3 != 128) {
                return bVar.j(i2, i3, bundle);
            }
            if (bVar.f10083h != i2) {
                return false;
            }
            bVar.f10083h = Integer.MIN_VALUE;
            view.invalidate();
            bVar.o(i2, Streams.DEFAULT_BUFFER_SIZE);
            return true;
        }
        AccessibilityManager accessibilityManager = bVar.f10080e;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i4 = bVar.f10083h) == i2) {
            return false;
        }
        if (i4 != Integer.MIN_VALUE) {
            bVar.f10083h = Integer.MIN_VALUE;
            view.invalidate();
            bVar.o(i4, Streams.DEFAULT_BUFFER_SIZE);
        }
        bVar.f10083h = i2;
        view.invalidate();
        bVar.o(i2, MessageValidator.MAX_MESSAGE_LEN);
        return true;
    }
}
