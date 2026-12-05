package in.swiggy.android.instamartcommons.imReels.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import com.facebook.appevents.c;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.ui.q;
import in.swiggy.android.commonsui.ui.databinding.j;
import in.swiggy.android.instamart_widgets.databinding.w;
import in.swiggy.android.instamart_widgets.f;
import in.swiggy.android.instamartcommons.d;
import in.swiggy.android.instamartcommons.e;
import in.swiggy.android.instamartcommons.imReels.model.ReelItemState;
import in.swiggy.android.mxn.databinding.x;
import in.swiggy.android.mxn.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ImReelItemView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f55241a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelItemView(Context context, AttributeSet attributeSet) {
        View viewU;
        View viewU2;
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(e.view_im_reel_item, this);
        int i2 = d.buffering_loader;
        ProgressBar progressBar = (ProgressBar) c.u(this, i2);
        if (progressBar != null) {
            i2 = d.player_view;
            StyledPlayerView styledPlayerView = (StyledPlayerView) c.u(this, i2);
            if (styledPlayerView != null && (viewU = c.u(this, (i2 = d.reel_grid))) != null) {
                int i3 = x.K;
                DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                x xVar = (x) z.e(l.grid_card_widget_dls, viewU, null);
                i2 = d.thumbnail;
                ImageView imageView = (ImageView) c.u(this, i2);
                if (imageView != null && (viewU2 = c.u(this, (i2 = d.video_header))) != null) {
                    int i4 = w.A;
                    this.f55241a = new j(this, progressBar, styledPlayerView, xVar, imageView, (w) z.e(f.widget_header, viewU2, null), 1);
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    public final void setNavigationBarSpacing(int i2) {
        j jVar = this.f55241a;
        View view = ((x) jVar.f32422e).f10142e;
        view.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) ((StyledPlayerView) jVar.f32421d).findViewById(q.exo_content_frame);
        aspectRatioFrameLayout.setResizeMode(1);
        ViewGroup.LayoutParams layoutParams = aspectRatioFrameLayout.getLayoutParams();
        layoutParams.getClass();
        ((FrameLayout.LayoutParams) layoutParams).gravity = 48;
        aspectRatioFrameLayout.requestLayout();
    }

    public final void setReelItemState(@NotNull ReelItemState reelItemState) {
        reelItemState.getClass();
        j jVar = this.f55241a;
        ImageView imageView = (ImageView) jVar.f32423f;
        ReelItemState reelItemState2 = ReelItemState.THUMBNAIL;
        imageView.setVisibility(reelItemState == reelItemState2 ? 0 : 8);
        ((ProgressBar) jVar.f32420c).setVisibility(reelItemState == ReelItemState.BUFFER ? 0 : 8);
        if (Build.VERSION.SDK_INT < 29) {
            ((StyledPlayerView) jVar.f32421d).setVisibility(reelItemState == reelItemState2 ? 4 : 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImReelItemView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ImReelItemView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
