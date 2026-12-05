package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class k2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80564a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsStrikethroughTextView f80566d;

    public /* synthetic */ k2(ConstraintLayout constraintLayout, DlsTextView dlsTextView, DlsStrikethroughTextView dlsStrikethroughTextView, int i2) {
        this.f80564a = i2;
        this.b = constraintLayout;
        this.f80565c = dlsTextView;
        this.f80566d = dlsStrikethroughTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f80564a;
        return this.b;
    }
}
