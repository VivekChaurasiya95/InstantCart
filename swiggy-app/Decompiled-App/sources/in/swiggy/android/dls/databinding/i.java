package in.swiggy.android.dls.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.utils.AsyncViewStub;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f44997a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f44998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewStub f44999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AsyncViewStub f45000e;

    public i(ViewGroup viewGroup, ImageView imageView, LinearLayout linearLayout, ViewStub viewStub, AsyncViewStub asyncViewStub) {
        this.f44997a = viewGroup;
        this.b = imageView;
        this.f44998c = linearLayout;
        this.f44999d = viewStub;
        this.f45000e = asyncViewStub;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f44997a;
    }
}
