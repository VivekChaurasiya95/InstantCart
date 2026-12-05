package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80342a;
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AddItemButtonV2ToingVariant f80343c;

    public /* synthetic */ b(FrameLayout frameLayout, AddItemButtonV2ToingVariant addItemButtonV2ToingVariant, int i2) {
        this.f80342a = i2;
        this.b = frameLayout;
        this.f80343c = addItemButtonV2ToingVariant;
    }

    public static b a(View view) {
        int i2 = in.swiggy.dls.componentkit.g.add_item_button_toing;
        AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = (AddItemButtonV2ToingVariant) com.facebook.appevents.c.u(view, i2);
        if (addItemButtonV2ToingVariant != null) {
            return new b((FrameLayout) view, addItemButtonV2ToingVariant, 0);
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    public static b b(View view) {
        int i2 = in.swiggy.dls.componentkit.g.horizontal_item_add_button_toing;
        AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = (AddItemButtonV2ToingVariant) com.facebook.appevents.c.u(view, i2);
        if (addItemButtonV2ToingVariant != null) {
            return new b((FrameLayout) view, addItemButtonV2ToingVariant, 1);
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f80342a;
        return this.b;
    }
}
