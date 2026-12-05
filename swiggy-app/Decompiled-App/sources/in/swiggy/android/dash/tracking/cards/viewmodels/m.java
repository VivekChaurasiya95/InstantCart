package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaVideoCard;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MediaVideoCard f41259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ExoPlayerCustomVideoModel f41260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f41261l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MediaVideoCard mediaVideoCard, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, boolean z, boolean z2, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar) {
        super(mediaVideoCard, aVar, cVar, kVar, z, z2, aVar2, i2, sharedPreferences);
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        this.f41259j = mediaVideoCard;
        d(mediaVideoCard.getId());
        String thumbnailId = mediaVideoCard.getThumbnailId();
        if (thumbnailId == null || StringsKt.T(thumbnailId)) {
            in.swiggy.android.analytics.newrelic.d.c(bVar, "media_video_card", mediaVideoCard.getCreativeId(), null, null, null, mediaVideoCard.getId());
        }
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = new ExoPlayerCustomVideoModel(mediaVideoCard.getCreativeId(), mediaVideoCard.getThumbnailId(), false, true, true, false, 0L, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, false, false, true, 0, null, 57188, null);
        this.f41260k = exoPlayerCustomVideoModel;
        this.f41261l = new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
        exoPlayerCustomVideoModel.setFullScreenClickAction(new l(0, aVar, this));
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final Card a() {
        return this.f41259j;
    }
}
