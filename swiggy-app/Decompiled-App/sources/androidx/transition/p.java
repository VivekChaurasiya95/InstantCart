package androidx.transition;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends androidx.camera.core.impl.utils.executor.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12127e = 1;

    @Override // androidx.transition.q
    public final float a(ViewGroup viewGroup, View view) {
        switch (this.f12127e) {
            case 0:
                return view.getTranslationY() - viewGroup.getHeight();
            default:
                return view.getTranslationY() + viewGroup.getHeight();
        }
    }
}
