package in.swiggy.android.widget.instamart.item.component.reels;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.widget_instamart_item.databinding.c0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class VideoReelItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, c0> {
    public static final VideoReelItemComponent$binding$1 b = new VideoReelItemComponent$binding$1(2, c0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkVideoReelItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_video_reel_item, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.reel_play_button;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (imageView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.video_player_container;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (frameLayout != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.video_reel_card;
                MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(viewGroup, i2);
                if (materialCardView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.video_thumbnail;
                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                    if (imageCard != null) {
                        return new c0(viewGroup, imageView, frameLayout, materialCardView, imageCard);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
