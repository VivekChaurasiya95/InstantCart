package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class p1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80621a;
    public final CardContainer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsIcon f80626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f80627h;

    public p1(ViewGroup viewGroup, CardContainer cardContainer, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, View view, DlsIcon dlsIcon, DlsTextView dlsTextView4) {
        this.f80621a = viewGroup;
        this.b = cardContainer;
        this.f80622c = dlsTextView;
        this.f80623d = dlsTextView2;
        this.f80624e = dlsTextView3;
        this.f80625f = view;
        this.f80626g = dlsIcon;
        this.f80627h = dlsTextView4;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80621a;
    }
}
