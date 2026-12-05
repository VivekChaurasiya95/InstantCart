package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c2 f2978a = new c2();

    @Override // androidx.compose.foundation.y1
    public final boolean a() {
        return true;
    }

    @Override // androidx.compose.foundation.y1
    public final x1 b(View view, androidx.compose.ui.unit.d dVar) {
        return new b2(new Magnifier(view));
    }
}
