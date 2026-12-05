package in.swiggy.android.dls.titleBar.delegate;

import android.view.View;
import android.widget.ImageView;
import in.swiggy.android.dls.icon.DlsIcon;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f45289a;
    public final DlsIcon b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f45290c;

    public d(View view, DlsIcon dlsIcon, ImageView imageView) {
        this.f45289a = view;
        this.b = dlsIcon;
        this.f45290c = imageView;
    }

    public final void a() {
        DlsIcon dlsIcon = this.b;
        dlsIcon.setOnClickListener(null);
        dlsIcon.setOnLongClickListener(null);
        ImageView imageView = this.f45290c;
        imageView.setOnClickListener(null);
        imageView.setOnLongClickListener(null);
    }

    public final void b() {
        this.f45289a.setVisibility(8);
        in.swiggy.android.widget.instamart.item.kit.marker.c.E(this.b, false);
        in.swiggy.android.widget.instamart.item.kit.marker.c.E(this.f45290c, false);
    }

    public final void c() {
        View view = this.f45289a;
        view.setVisibility(4);
        view.setClickable(false);
        view.setFocusable(false);
        view.setImportantForAccessibility(2);
        DlsIcon dlsIcon = this.b;
        dlsIcon.setOnClickListener(null);
        dlsIcon.setOnLongClickListener(null);
        ImageView imageView = this.f45290c;
        imageView.setOnClickListener(null);
        imageView.setOnLongClickListener(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f45289a.equals(dVar.f45289a) && this.b == dVar.b && this.f45290c.equals(dVar.f45290c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f45290c.hashCode() + ((this.b.hashCode() + (this.f45289a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "IconViewHolder(containerView=" + this.f45289a + ", dlsIcon=" + this.b + ", imageView=" + this.f45290c + ")";
    }
}
