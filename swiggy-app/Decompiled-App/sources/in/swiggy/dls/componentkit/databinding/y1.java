package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.ui.PlayerView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class y1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80805a;
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsIcon f80806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsIcon f80809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageCard f80810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsIcon f80811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f80812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewPager2 f80813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PlayerView f80814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f80815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f80816m;
    public final SeekBar n;
    public final DlsIcon o;
    public final View p;
    public final DlsTextView q;
    public final ImageCard r;
    public final View s;

    public y1(ViewGroup viewGroup, FrameLayout frameLayout, DlsIcon dlsIcon, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsIcon dlsIcon2, ImageCard imageCard, DlsIcon dlsIcon3, DlsTextView dlsTextView3, ViewPager2 viewPager2, PlayerView playerView, DlsTextView dlsTextView4, ImageView imageView, SeekBar seekBar, DlsIcon dlsIcon4, View view, DlsTextView dlsTextView5, ImageCard imageCard2, View view2) {
        this.f80805a = viewGroup;
        this.b = frameLayout;
        this.f80806c = dlsIcon;
        this.f80807d = dlsTextView;
        this.f80808e = dlsTextView2;
        this.f80809f = dlsIcon2;
        this.f80810g = imageCard;
        this.f80811h = dlsIcon3;
        this.f80812i = dlsTextView3;
        this.f80813j = viewPager2;
        this.f80814k = playerView;
        this.f80815l = dlsTextView4;
        this.f80816m = imageView;
        this.n = seekBar;
        this.o = dlsIcon4;
        this.p = view;
        this.q = dlsTextView5;
        this.r = imageCard2;
        this.s = view2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80805a;
    }
}
