package in.swiggy.android.clusterwidget.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.k;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.dls.im.componentkit.items.AttributesTag;
import in.swiggy.dls.im.componentkit.items.PassPrice;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31140a;
    public final ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f31141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f31142d;

    public /* synthetic */ g(ViewGroup viewGroup, View view, View view2, int i2) {
        this.f31140a = i2;
        this.b = viewGroup;
        this.f31141c = view;
        this.f31142d = view2;
    }

    public static g a(View view) {
        int i2 = k.dlsIconView;
        DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(view, i2);
        if (dlsIcon != null) {
            i2 = k.imageView;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(view, i2);
            if (imageView != null) {
                return new g((FrameLayout) view, dlsIcon, imageView, 3);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    public static g b(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i2 = in.swiggy.dls.im.componentkit.d.playerViewStub;
        ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(view, i2);
        if (viewStub != null) {
            i2 = in.swiggy.dls.im.componentkit.d.restaurant_image;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(view, i2);
            if (appCompatImageView != null) {
                return new g(frameLayout, viewStub, appCompatImageView, 13);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f31140a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                return (FrameLayout) viewGroup;
            case 1:
                return (ConstraintLayout) viewGroup;
            case 2:
                return (ConstraintLayout) viewGroup;
            case 3:
                return (FrameLayout) viewGroup;
            case 4:
                return (LinearLayout) viewGroup;
            case 5:
                return (FrameLayout) viewGroup;
            case 6:
                return (ConstraintLayout) viewGroup;
            case 7:
                return (FrameLayout) viewGroup;
            case 8:
                return (ParentCategoryView) viewGroup;
            case 9:
                return (AttributesTag) viewGroup;
            case 10:
                return (CoordinatorLayout) viewGroup;
            case 11:
                return (FrameLayout) viewGroup;
            case 12:
                return (PassPrice) viewGroup;
            default:
                return (FrameLayout) viewGroup;
        }
    }

    public /* synthetic */ g(FrameLayout frameLayout, View view, FrameLayout frameLayout2, int i2) {
        this.f31140a = i2;
        this.b = frameLayout;
        this.f31142d = view;
        this.f31141c = frameLayout2;
    }
}
