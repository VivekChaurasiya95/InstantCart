package in.swiggy.dls.componentkit.reels;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.ui.PlayerView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.y1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ReelView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, y1> {
    public static final ReelView$binding$1 b = new ReelView$binding$1(2, y1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkReelViewBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_reel_view, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.bottom_view;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (frameLayout != null) {
            i2 = in.swiggy.dls.componentkit.g.chevron;
            DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
            if (dlsIcon != null) {
                i2 = in.swiggy.dls.componentkit.g.cost_and_category;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.componentkit.g.cta_text;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.dls.componentkit.g.fav_icon;
                        DlsIcon dlsIcon2 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                        if (dlsIcon2 != null) {
                            i2 = in.swiggy.dls.componentkit.g.logo_view;
                            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                            if (imageCard != null) {
                                i2 = in.swiggy.dls.componentkit.g.mute_icon;
                                DlsIcon dlsIcon3 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsIcon3 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.my_reels_view;
                                    if (((FrameLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                        i2 = in.swiggy.dls.componentkit.g.name;
                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView3 != null) {
                                            i2 = in.swiggy.dls.componentkit.g.offer_viewpager;
                                            ViewPager2 viewPager2 = (ViewPager2) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (viewPager2 != null) {
                                                i2 = in.swiggy.dls.componentkit.g.player_view;
                                                PlayerView playerView = (PlayerView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (playerView != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.rating_count;
                                                    DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView4 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.rating_icon;
                                                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (imageView != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.reels_progress_bar;
                                                            SeekBar seekBar = (SeekBar) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (seekBar != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.share_icon;
                                                                DlsIcon dlsIcon4 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsIcon4 != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.spacer_view))) != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.subtitle;
                                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsTextView5 != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.thumbnail_view;
                                                                        ImageCard imageCard2 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (imageCard2 != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.transparent_view))) != null) {
                                                                            return new y1(viewGroup, frameLayout, dlsIcon, dlsTextView, dlsTextView2, dlsIcon2, imageCard, dlsIcon3, dlsTextView3, viewPager2, playerView, dlsTextView4, imageView, seekBar, dlsIcon4, viewU, dlsTextView5, imageCard2, viewU2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
