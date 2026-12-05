package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.dls.toing.componentkit.unavailableButton.UnavailableItemButtonToingVariant;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80414a;
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UnavailableItemButtonToingVariant f80415c;

    public /* synthetic */ d0(FrameLayout frameLayout, UnavailableItemButtonToingVariant unavailableItemButtonToingVariant, int i2) {
        this.f80414a = i2;
        this.b = frameLayout;
        this.f80415c = unavailableItemButtonToingVariant;
    }

    public static d0 a(View view) {
        int i2 = in.swiggy.dls.componentkit.g.horizontal_item_unavailable_button_toing;
        UnavailableItemButtonToingVariant unavailableItemButtonToingVariant = (UnavailableItemButtonToingVariant) com.facebook.appevents.c.u(view, i2);
        if (unavailableItemButtonToingVariant != null) {
            return new d0((FrameLayout) view, unavailableItemButtonToingVariant, 0);
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    public static d0 b(View view) {
        int i2 = in.swiggy.dls.componentkit.g.unavailable_item_button;
        UnavailableItemButtonToingVariant unavailableItemButtonToingVariant = (UnavailableItemButtonToingVariant) com.facebook.appevents.c.u(view, i2);
        if (unavailableItemButtonToingVariant != null) {
            return new d0((FrameLayout) view, unavailableItemButtonToingVariant, 1);
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        switch (this.f80414a) {
            case 0:
                break;
        }
        return this.b;
    }
}
