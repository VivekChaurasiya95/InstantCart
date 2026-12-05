package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import in.swiggy.android.widget.instamart.item.component.DescriptionContainerV4View;
import in.swiggy.android.widget.instamart.item.component.ImageContainerV4View;
import in.swiggy.android.widget.instamart.item.component.ItemPassComponent;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ItemPassComponent f79134a;
    public final SelectableButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DescriptionContainerV4View f79135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageContainerV4View f79136d;

    public k(ItemPassComponent itemPassComponent, SelectableButton selectableButton, DescriptionContainerV4View descriptionContainerV4View, ImageContainerV4View imageContainerV4View) {
        this.f79134a = itemPassComponent;
        this.b = selectableButton;
        this.f79135c = descriptionContainerV4View;
        this.f79136d = imageContainerV4View;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79134a;
    }
}
