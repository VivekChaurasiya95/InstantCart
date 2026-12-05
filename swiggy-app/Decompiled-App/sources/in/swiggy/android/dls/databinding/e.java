package in.swiggy.android.dls.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ui.PlayerView;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageTab;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44983a;
    public final ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f44984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f44985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f44986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f44987f;

    public e(LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, NestedScrollView nestedScrollView, LinearLayout linearLayout2) {
        this.f44983a = 0;
        this.b = linearLayout;
        this.f44985d = frameLayout;
        this.f44986e = imageView;
        this.f44987f = nestedScrollView;
        this.f44984c = linearLayout2;
    }

    public static e a(View view) {
        int i2 = in.swiggy.dls.do_component_kit.f.dropdown_arrow;
        if (((AppCompatImageView) com.facebook.appevents.c.u(view, i2)) != null) {
            i2 = in.swiggy.dls.do_component_kit.f.dropdown_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(view, i2);
            if (constraintLayout != null) {
                i2 = in.swiggy.dls.do_component_kit.f.dropdown_header;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.do_component_kit.f.text_badge;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.dls.do_component_kit.f.text_main;
                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(view, i2);
                        if (dlsTextView3 != null) {
                            return new e((LinearLayout) view, constraintLayout, dlsTextView, dlsTextView2, dlsTextView3, 6);
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    public static e b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(in.swiggy.android.dls.m.bottom_half_card_right_pane, viewGroup, false);
        int i2 = in.swiggy.android.dls.k.bottom_sheet_content;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i2);
        if (frameLayout != null) {
            i2 = in.swiggy.android.dls.k.close_halfcard;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewInflate, i2);
            if (imageView != null) {
                i2 = in.swiggy.android.dls.k.nestedScrollView;
                NestedScrollView nestedScrollView = (NestedScrollView) com.facebook.appevents.c.u(viewInflate, i2);
                if (nestedScrollView != null) {
                    i2 = in.swiggy.android.dls.k.parent_container;
                    LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewInflate, i2);
                    if (linearLayout != null) {
                        return new e((LinearLayout) viewInflate, frameLayout, imageView, nestedScrollView, linearLayout);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f44983a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                return (LinearLayout) viewGroup;
            case 1:
                return (LinearLayout) viewGroup;
            case 2:
                return (LinearLayout) viewGroup;
            case 3:
                return (ConstraintLayout) viewGroup;
            case 4:
                return (ConstraintLayout) viewGroup;
            case 5:
                return (ConstraintLayout) viewGroup;
            case 6:
                return (LinearLayout) viewGroup;
            case 7:
                return (ConstraintLayout) viewGroup;
            default:
                return (StackedWidgetImageTab) viewGroup;
        }
    }

    public /* synthetic */ e(ViewGroup viewGroup, View view, View view2, View view3, View view4, int i2) {
        this.f44983a = i2;
        this.b = viewGroup;
        this.f44984c = view;
        this.f44985d = view2;
        this.f44986e = view3;
        this.f44987f = view4;
    }

    public e(ConstraintLayout constraintLayout, FrameLayout frameLayout, PlayerView playerView, in.swiggy.android.blpathways.databinding.g gVar, ImageButton imageButton) {
        this.f44983a = 7;
        this.b = constraintLayout;
        this.f44985d = frameLayout;
        this.f44984c = playerView;
        this.f44986e = gVar;
        this.f44987f = imageButton;
    }

    public e(LinearLayout linearLayout, TextButton textButton, View view, View view2, RecyclerView recyclerView, RadioGroup radioGroup, LinearLayout linearLayout2) {
        this.f44983a = 1;
        this.b = linearLayout;
        this.f44984c = textButton;
        this.f44985d = view;
        this.f44986e = view2;
        this.f44987f = radioGroup;
    }
}
