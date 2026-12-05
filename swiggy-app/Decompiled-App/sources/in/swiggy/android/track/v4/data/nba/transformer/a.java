package in.swiggy.android.track.v4.data.nba.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.NBAWidget;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.SuperButton;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.transformer.a f66523a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridPaddingTransformer f66524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f66525d;

    public a(in.swiggy.android.tejas.feature.superbutton.transformer.a aVar, d dVar, GridPaddingTransformer gridPaddingTransformer, c cVar) {
        cVar.getClass();
        this.f66523a = aVar;
        this.b = dVar;
        this.f66524c = gridPaddingTransformer;
        this.f66525d = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NBAWidget nBAWidget = (NBAWidget) obj;
        nBAWidget.getClass();
        if (nBAWidget.equals(new NBAWidget(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 262143, null))) {
            return null;
        }
        List<NBAWidget.DishItem> items = nBAWidget.getItems();
        String id = nBAWidget.getId();
        String bg_color = nBAWidget.getBg_color();
        String title = nBAWidget.getTitle();
        String title_text_color = nBAWidget.getTitle_text_color();
        String subtitle = nBAWidget.getSubtitle();
        String subtitle_text_color = nBAWidget.getSubtitle_text_color();
        SuperButton primary_button = nBAWidget.getPrimary_button();
        if (primary_button == null) {
            primary_button = new SuperButton(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.feature.superbutton.transformer.a aVar = this.f66523a;
        in.swiggy.android.tejas.feature.superbutton.model.a aVarTransform = aVar.transform(primary_button);
        SuperButton secondary_button = nBAWidget.getSecondary_button();
        if (secondary_button == null) {
            secondary_button = new SuperButton(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.feature.superbutton.model.a aVarTransform2 = aVar.transform(secondary_button);
        LotteInfoLayoutCard.LotteCardInfo lottie_info = nBAWidget.getLottie_info();
        if (lottie_info == null) {
            lottie_info = new LotteInfoLayoutCard.LotteCardInfo(null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, -1, 1, null);
        }
        RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) this.b.transform(lottie_info);
        RemoteLottieItem data = remoteLottieEntity != null ? remoteLottieEntity.getData() : null;
        String otp = nBAWidget.getOtp();
        String otp_bg_color = nBAWidget.getOtp_bg_color();
        String image_id = nBAWidget.getImage_id();
        if (image_id == null) {
            image_id = "";
        }
        String str = image_id;
        Padding widget_padding = nBAWidget.getWidget_padding();
        if (widget_padding == null) {
            widget_padding = new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding paddingTransform = this.f66524c.transform(widget_padding);
        Analytics analytics = nBAWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.track.v4.data.nba.model.b(new in.swiggy.android.track.v4.data.nba.model.a(id, bg_color, title, title_text_color, subtitle, subtitle_text_color, items, otp, otp_bg_color, aVarTransform, aVarTransform2, data, str, paddingTransform, (AnalyticsData) this.f66525d.transform(analytics), nBAWidget.getShakeable()));
    }
}
