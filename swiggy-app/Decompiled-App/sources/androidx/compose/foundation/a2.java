package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a2 f2966a = new a2();

    @Override // androidx.compose.foundation.y1
    public final boolean a() {
        return false;
    }

    @Override // androidx.compose.foundation.y1
    public final x1 b(View view, androidx.compose.ui.unit.d dVar) {
        return new z1(new Magnifier(view));
    }
}
