package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class i2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80523a;

    public i2(ViewGroup viewGroup, AppCompatImageView appCompatImageView, DlsTextView dlsTextView) {
        this.f80523a = viewGroup;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80523a;
    }
}
