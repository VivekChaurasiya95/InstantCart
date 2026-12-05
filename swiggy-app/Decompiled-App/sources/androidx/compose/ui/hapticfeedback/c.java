package androidx.compose.ui.hapticfeedback;

import android.view.View;
import androidx.core.view.x0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f7451a;

    public c(View view) {
        this.f7451a = view;
    }

    public final void a(int i2) {
        int i3 = 16;
        if (!b.b(i2, 16)) {
            i3 = 6;
            if (!b.b(i2, 6)) {
                i3 = 13;
                if (!b.b(i2, 13)) {
                    i3 = 23;
                    if (!b.b(i2, 23)) {
                        i3 = 3;
                        if (!b.b(i2, 3)) {
                            i3 = 0;
                            if (!b.b(i2, 0)) {
                                i3 = 17;
                                if (!b.b(i2, 17)) {
                                    i3 = 27;
                                    if (!b.b(i2, 27)) {
                                        i3 = 26;
                                        if (!b.b(i2, 26)) {
                                            i3 = 9;
                                            if (!b.b(i2, 9)) {
                                                i3 = 22;
                                                if (!b.b(i2, 22)) {
                                                    i3 = 21;
                                                    if (!b.b(i2, 21)) {
                                                        i3 = 1;
                                                        if (!b.b(i2, 1)) {
                                                            i3 = -1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        WeakHashMap weakHashMap = x0.f10008a;
        int iQ = in.swiggy.android.dodineoutwidgets.di.a.q(i3);
        if (iQ == -1) {
            return;
        }
        this.f7451a.performHapticFeedback(iQ);
    }
}
