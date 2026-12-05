package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionLayout f80699a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f80700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f80701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EditText f80702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MotionLayout f80703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f80704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f80705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f80706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f80707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f80708k;

    public s2(MotionLayout motionLayout, View view, ImageView imageView, View view2, EditText editText, MotionLayout motionLayout2, View view3, View view4, View view5, View view6, DlsTextView dlsTextView) {
        this.f80699a = motionLayout;
        this.b = view;
        this.f80700c = imageView;
        this.f80701d = view2;
        this.f80702e = editText;
        this.f80703f = motionLayout2;
        this.f80704g = view3;
        this.f80705h = view4;
        this.f80706i = view5;
        this.f80707j = view6;
        this.f80708k = dlsTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80699a;
    }
}
