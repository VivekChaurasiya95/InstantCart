package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.widget.instamart.item.component.DescriptionContainerV4View;
import in.swiggy.android.widget.instamart.item.component.ImageContainerV4View;
import in.swiggy.android.widget.instamart.item.component.OpenItemV4Component;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OpenItemV4Component f79186a;
    public final AddItemButtonV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DescriptionContainerV4View f79187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageContainerV4View f79188d;

    public q(OpenItemV4Component openItemV4Component, AddItemButtonV2 addItemButtonV2, DescriptionContainerV4View descriptionContainerV4View, ImageContainerV4View imageContainerV4View) {
        this.f79186a = openItemV4Component;
        this.b = addItemButtonV2;
        this.f79187c = descriptionContainerV4View;
        this.f79188d = imageContainerV4View;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79186a;
    }
}
