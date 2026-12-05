package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Group;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class p2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80628a;
    public final DlsIcon b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f80629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f80630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CardContainer f80632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Group f80633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f80634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f80635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80636j;

    public p2(ViewGroup viewGroup, DlsIcon dlsIcon, View view, View view2, DlsTextView dlsTextView, CardContainer cardContainer, Group group, View view3, ImageView imageView, DlsTextView dlsTextView2) {
        this.f80628a = viewGroup;
        this.b = dlsIcon;
        this.f80629c = view;
        this.f80630d = view2;
        this.f80631e = dlsTextView;
        this.f80632f = cardContainer;
        this.f80633g = group;
        this.f80634h = view3;
        this.f80635i = imageView;
        this.f80636j = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80628a;
    }
}
