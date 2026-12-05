package in.swiggy.android.widget.instamart.item.component;

import android.view.View;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f74118a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f74119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageCard f74120d;

    public y(View view) {
        view.getClass();
        this.f74118a = view;
        View viewFindViewById = view.findViewById(in.swiggy.dls.im.componentkit.d.background);
        viewFindViewById.getClass();
        this.b = viewFindViewById;
        View viewFindViewById2 = view.findViewById(in.swiggy.dls.im.componentkit.d.new_badge_text);
        viewFindViewById2.getClass();
        this.f74119c = (DlsTextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(in.swiggy.dls.im.componentkit.d.badgeIC);
        viewFindViewById3.getClass();
        this.f74120d = (ImageCard) viewFindViewById3;
    }
}
