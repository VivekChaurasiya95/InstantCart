package in.swiggy.android.mxn.bindingadapters;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f58343a;
    public final /* synthetic */ AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f58345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f58346e;

    public p(View view, AppCompatImageView appCompatImageView, String str, boolean z, boolean z2) {
        this.f58343a = view;
        this.b = appCompatImageView;
        this.f58344c = str;
        this.f58345d = z;
        this.f58346e = z2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        int i10 = w.f58362a;
        w.a(this.f58343a, this.b, this.f58344c, this.f58345d, this.f58346e);
    }
}
