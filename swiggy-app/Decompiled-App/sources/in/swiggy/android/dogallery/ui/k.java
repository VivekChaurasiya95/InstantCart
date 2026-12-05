package in.swiggy.android.dogallery.ui;

import android.view.View;
import androidx.recyclerview.widget.w1;
import com.github.chrisbanes.photoview.PhotoView;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends w1 {
    public final PhotoView u;
    public final ExoPlayerCustomVideoView v;

    public k(View view) {
        super(view);
        View viewFindViewById = view.findViewById(in.swiggy.android.dogallery.e.menu_image);
        viewFindViewById.getClass();
        this.u = (PhotoView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(in.swiggy.android.dogallery.e.customVideoView);
        viewFindViewById2.getClass();
        this.v = (ExoPlayerCustomVideoView) viewFindViewById2;
    }
}
