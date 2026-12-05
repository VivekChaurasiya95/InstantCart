package androidx.core.view;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f9889a;

    public c0(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f9889a = new a0(nestedScrollView);
        } else {
            this.f9889a = new in.swiggy.android.discovery.sheets.a(8);
        }
    }
}
