package in.swiggy.android.widget_instamart_item.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f79238a;
    public final ShapeableImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f79239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageCard f79240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f79241e;

    public w(ViewGroup viewGroup, ShapeableImageView shapeableImageView, ConstraintLayout constraintLayout, ImageCard imageCard, DlsTextView dlsTextView) {
        this.f79238a = viewGroup;
        this.b = shapeableImageView;
        this.f79239c = constraintLayout;
        this.f79240d = imageCard;
        this.f79241e = dlsTextView;
    }

    public static w a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            com.google.gson.internal.c.s("parent");
            return null;
        }
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_recently_browsed_collection_item, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.background_image;
        ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (shapeableImageView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.card_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (constraintLayout != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.image_card_primary;
                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                if (imageCard != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.title;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView != null) {
                        return new w(viewGroup, shapeableImageView, constraintLayout, imageCard, dlsTextView);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79238a;
    }
}
