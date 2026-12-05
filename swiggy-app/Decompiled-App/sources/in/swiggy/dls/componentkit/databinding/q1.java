package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80649a;
    public final ComposeView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f80650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f80651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f80653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CardContainer f80654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f80655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f80656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f80658k;

    public q1(ViewGroup viewGroup, ComposeView composeView, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, LinearLayout linearLayout, CardContainer cardContainer, DlsTextView dlsTextView4, View view, DlsTextView dlsTextView5, DlsTextView dlsTextView6) {
        this.f80649a = viewGroup;
        this.b = composeView;
        this.f80650c = dlsTextView;
        this.f80651d = dlsTextView2;
        this.f80652e = dlsTextView3;
        this.f80653f = linearLayout;
        this.f80654g = cardContainer;
        this.f80655h = dlsTextView4;
        this.f80656i = view;
        this.f80657j = dlsTextView5;
        this.f80658k = dlsTextView6;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80649a;
    }
}
