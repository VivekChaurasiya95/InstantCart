package in.swiggy.android.tejas.feature.home.transformers.multicreative;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FooterOverlay;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.MuteIcon;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.scenes.grid.transformers.d;
import in.swiggy.android.tejas.feature.scenes.grid.transformers.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.gradient.a gradientStyleTransformer;

    @NotNull
    private final d iconStyleV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaInfoOverlayTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, e eVar, d dVar, in.swiggy.android.tejas.commons.gradient.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.mediaInfoOverlayTransformer = eVar;
        this.iconStyleV2Transformer = dVar;
        this.gradientStyleTransformer = aVar;
        this.ctaTransformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Object info;
        MediaInfoOverlayEntity mediaInfoOverlayEntity;
        Cta cta;
        BottomOverlay bottomOverlay;
        ThemeType theme;
        TextInfo subtitle;
        TextInfo title;
        VideoCardInfo videoCardInfo = (VideoCardInfo) obj;
        videoCardInfo.getClass();
        List<GradientStyle> gradient_config = videoCardInfo.getGradient_config();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = gradient_config.iterator();
        while (true) {
            info = null;
            if (!it.hasNext()) {
                break;
            }
            GradientStyle gradientStyle = (GradientStyle) it.next();
            this.gradientStyleTransformer.getClass();
            in.swiggy.android.tejas.commons.gradient.GradientStyle gradientStyleA = in.swiggy.android.tejas.commons.gradient.a.a(gradientStyle);
            info = gradientStyleA != null ? new Pair(Integer.valueOf(gradientStyleA.getType()), gradientStyleA) : null;
            if (info != null) {
                arrayList.add(info);
            }
        }
        Map mapN = p0.n(arrayList);
        String id = videoCardInfo.getId();
        String thumbnail = videoCardInfo.getThumbnail();
        String video_id = videoCardInfo.getVideo_id();
        String entity_type = videoCardInfo.getEntity_type();
        boolean auto_play = videoCardInfo.getAuto_play();
        boolean mute = videoCardInfo.getMute();
        boolean show_video_mute_button = videoCardInfo.getShow_video_mute_button();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = videoCardInfo.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        int playback_time = videoCardInfo.getPlayback_time();
        boolean repeat = videoCardInfo.getRepeat();
        d dVar = this.iconStyleV2Transformer;
        MuteIcon mute_icon = videoCardInfo.getMute_icon();
        if (mute_icon == null) {
            mute_icon = new MuteIcon(null, null, null, 7, null);
        }
        MuteIconEntity muteIconEntityA = dVar.transform(mute_icon);
        MediaInfoOverlay overlay = videoCardInfo.getOverlay();
        if (overlay != null) {
            mediaInfoOverlayEntity = overlay.equals(new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null)) ? null : (MediaInfoOverlayEntity) this.mediaInfoOverlayTransformer.transform(overlay);
        } else {
            mediaInfoOverlayEntity = null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaTransformer;
        FooterOverlay footer_overlay = videoCardInfo.getFooter_overlay();
        if (footer_overlay == null || (cta = footer_overlay.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        if (cta2 != null) {
            FooterOverlay footer_overlay2 = videoCardInfo.getFooter_overlay();
            if (footer_overlay2 == null || (theme = footer_overlay2.getTheme()) == null) {
                theme = ThemeType.THEME_TYPE_INVALID.INSTANCE;
            }
            in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType = Intrinsics.e(theme, ThemeType.THEME_TYPE_DARK.INSTANCE) ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK : in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT;
            FooterOverlay footer_overlay3 = videoCardInfo.getFooter_overlay();
            String info2 = (footer_overlay3 == null || (title = footer_overlay3.getTitle()) == null) ? null : title.getInfo();
            if (info2 == null) {
                info2 = "";
            }
            FooterOverlay footer_overlay4 = videoCardInfo.getFooter_overlay();
            if (footer_overlay4 != null && (subtitle = footer_overlay4.getSubtitle()) != null) {
                info = subtitle.getInfo();
            }
            bottomOverlay = new BottomOverlay(cta2, themeType, info2, info != null ? info : "");
        } else {
            bottomOverlay = null;
        }
        return new VideoCard(id, thumbnail, video_id, entity_type, auto_play, mute, show_video_mute_button, analyticsData, playback_time, repeat, null, null, null, false, muteIconEntityA, mediaInfoOverlayEntity, mapN, null, bottomOverlay, null, 670720, null);
    }
}
