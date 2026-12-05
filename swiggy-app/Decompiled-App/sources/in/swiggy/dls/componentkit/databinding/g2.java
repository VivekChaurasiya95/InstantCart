package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;

/* JADX INFO: loaded from: classes.dex */
public final class g2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80489a;
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsIcon f80490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsIcon f80491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SearchQueryHintLayout f80492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AppCompatImageView f80494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsIcon f80495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Group f80496i;

    public g2(ViewGroup viewGroup, FrameLayout frameLayout, DlsIcon dlsIcon, DlsIcon dlsIcon2, SearchQueryHintLayout searchQueryHintLayout, View view, AppCompatImageView appCompatImageView, DlsIcon dlsIcon3, Group group) {
        this.f80489a = viewGroup;
        this.b = frameLayout;
        this.f80490c = dlsIcon;
        this.f80491d = dlsIcon2;
        this.f80492e = searchQueryHintLayout;
        this.f80493f = view;
        this.f80494g = appCompatImageView;
        this.f80495h = dlsIcon3;
        this.f80496i = group;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80489a;
    }
}
