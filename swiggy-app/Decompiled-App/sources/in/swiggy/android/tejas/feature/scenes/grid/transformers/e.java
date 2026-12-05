package in.swiggy.android.tejas.feature.scenes.grid.transformers;

import com.swiggy.gandalf.widgets.v2.CountdownTimer;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountdownTimerEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.TitleRenderType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c countdownTimerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar, b bVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
        this.countdownTimerTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TitleRenderType titleRenderType;
        List<String> colours;
        MediaInfoOverlay mediaInfoOverlay = (MediaInfoOverlay) obj;
        mediaInfoOverlay.getClass();
        if (Intrinsics.e(mediaInfoOverlay, new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        MediaInfoOverlay.RenderType title_render_type = mediaInfoOverlay.getTitle_render_type();
        if (Intrinsics.e(title_render_type, MediaInfoOverlay.RenderType.RENDER_TYPE_OVERLAY.INSTANCE)) {
            titleRenderType = TitleRenderType.TITLE_RENDER_TYPE_OVERLAY;
        } else {
            titleRenderType = Intrinsics.e(title_render_type, MediaInfoOverlay.RenderType.RENDER_TYPE_BOTTOM.INSTANCE) ? TitleRenderType.TITLE_RENDER_TYPE_BOTTOM : TitleRenderType.TITLE_RENDER_TYPE_INVALID;
        }
        TitleRenderType titleRenderType2 = titleRenderType;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo title = mediaInfoOverlay.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(title);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textInfoTransformer;
        TextInfo subtitle = mediaInfoOverlay.getSubtitle();
        if (subtitle == null) {
            subtitle = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV3 = (TextInfoV2) cVar2.transform(subtitle);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.textInfoTransformer;
        TextInfo description = mediaInfoOverlay.getDescription();
        if (description == null) {
            description = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV4 = (TextInfoV2) cVar3.transform(description);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.countdownTimerTransformer;
        CountdownTimer countdown = mediaInfoOverlay.getCountdown();
        if (countdown == null) {
            countdown = new CountdownTimer(0L, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 0L, null, null, 255, null);
        }
        CountdownTimerEntity countdownTimerEntity = (CountdownTimerEntity) cVar4.transform(countdown);
        GradientStyle gradient = mediaInfoOverlay.getGradient();
        if (gradient == null || (colours = gradient.getColours()) == null) {
            colours = EmptyList.f87280a;
        }
        List<String> list = colours;
        GradientStyle gradient2 = mediaInfoOverlay.getGradient();
        return new MediaInfoOverlayEntity(textInfoV2, textInfoV3, textInfoV4, countdownTimerEntity, new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle(list, gradient2 != null ? gradient2.getGradient_angle() : 0, null, 0, 0, 28, null), titleRenderType2);
    }
}
