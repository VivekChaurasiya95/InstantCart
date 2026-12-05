package androidx.core.view;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9956a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9959e;

    public k0(int i2, Class cls, int i3, int i4, int i5) {
        this.f9959e = i5;
        this.f9956a = i2;
        this.b = cls;
        this.f9958d = i3;
        this.f9957c = i4;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0061. Please report as an issue. */
    public final void a(View view, Object obj) {
        Object tag;
        boolean zEquals;
        boolean z;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = this.f9959e;
        int i4 = this.f9957c;
        if (i2 >= i4) {
            switch (i3) {
                case 0:
                    s0.f(view, ((Boolean) obj).booleanValue());
                    break;
                case 1:
                    s0.e(view, (CharSequence) obj);
                    break;
                case 2:
                    u0.d(view, (CharSequence) obj);
                    break;
                default:
                    s0.d(view, ((Boolean) obj).booleanValue());
                    break;
            }
            return;
        }
        int i5 = Build.VERSION.SDK_INT;
        b bVar = null;
        int i6 = this.f9956a;
        if (i5 >= i4) {
            switch (i3) {
                case 0:
                    tag = Boolean.valueOf(s0.c(view));
                    break;
                case 1:
                    tag = s0.a(view);
                    break;
                case 2:
                    tag = u0.b(view);
                    break;
                default:
                    tag = Boolean.valueOf(s0.b(view));
                    break;
            }
        } else {
            tag = view.getTag(i6);
            if (!this.b.isInstance(tag)) {
                tag = null;
            }
        }
        boolean z2 = false;
        switch (i3) {
            case 0:
                Boolean bool = (Boolean) tag;
                Boolean bool2 = (Boolean) obj;
                if ((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue())) {
                    z2 = true;
                }
                z = !z2;
                break;
            case 1:
                zEquals = TextUtils.equals((CharSequence) tag, (CharSequence) obj);
                z = !zEquals;
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) tag, (CharSequence) obj);
                z = !zEquals;
                break;
            default:
                Boolean bool3 = (Boolean) tag;
                Boolean bool4 = (Boolean) obj;
                if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                    z2 = true;
                }
                z = !z2;
                break;
        }
        if (z) {
            View.AccessibilityDelegate accessibilityDelegateE = x0.e(view);
            if (accessibilityDelegateE != null) {
                bVar = accessibilityDelegateE instanceof a ? ((a) accessibilityDelegateE).f9864a : new b(accessibilityDelegateE);
            }
            if (bVar == null) {
                bVar = new b();
            }
            x0.o(view, bVar);
            view.setTag(i6, obj);
            x0.i(view, this.f9958d);
        }
    }
}
