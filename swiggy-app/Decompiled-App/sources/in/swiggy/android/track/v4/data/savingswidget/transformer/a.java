package in.swiggy.android.track.v4.data.savingswidget.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TextInfoWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.track.v4.data.savingswidget.model.b;
import in.swiggy.android.track.v4.data.savingswidget.model.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f66593a;
    public final c b;

    public a(c cVar, c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.f66593a = cVar;
        this.b = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        b bVar;
        String info;
        b bVar2;
        String info2;
        TextInfoWidget textInfoWidget = (TextInfoWidget) obj;
        textInfoWidget.getClass();
        if (!textInfoWidget.equals(new TextInfoWidget(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 4194303, null))) {
            List<TextInfo> titles = textInfoWidget.getTitles();
            ArrayList arrayList = new ArrayList();
            for (TextInfo textInfo : titles) {
                if (textInfo == null || (info2 = textInfo.getInfo()) == null) {
                    bVar2 = null;
                } else {
                    if (StringsKt.T(info2)) {
                        info2 = null;
                    }
                    if (info2 == null) {
                        bVar2 = null;
                    } else {
                        bVar2 = new b(info2, textInfo.getColor());
                    }
                }
                if (bVar2 != null) {
                    arrayList.add(bVar2);
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            List listK = arrayList;
            if (zIsEmpty) {
                TextInfo title = textInfoWidget.getTitle();
                if (title == null || (info = title.getInfo()) == null) {
                    bVar = null;
                } else {
                    if (StringsKt.T(info)) {
                        info = null;
                    }
                    if (info == null) {
                        bVar = null;
                    } else {
                        bVar = new b(info, title.getColor());
                    }
                }
                listK = a0.k(bVar);
            }
            List list = listK;
            if (!list.isEmpty()) {
                b bVar3 = (b) CollectionsKt.U(list);
                String id = textInfoWidget.getId();
                String str = bVar3.f66582a;
                String str2 = bVar3.b;
                AnimationConfig animation_config = textInfoWidget.getAnimation_config();
                in.swiggy.android.track.v4.data.savingswidget.model.a aVar = (animation_config == null || animation_config.equals(new AnimationConfig(null, 0, 0, null, 0, null, 63, null))) ? null : new in.swiggy.android.track.v4.data.savingswidget.model.a(animation_config.getType().getF26884a(), animation_config.getFrequency_capping(), animation_config.getStart_delay(), animation_config.getDuration());
                String icon_url = textInfoWidget.getIcon_url();
                String trailing_icon_id = textInfoWidget.getTrailing_icon_id();
                String image_url = textInfoWidget.getImage_url();
                Cta cta = textInfoWidget.getCta();
                if (cta == null) {
                    cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                }
                CTA cta2 = (CTA) this.f66593a.transform(cta);
                Analytics analytics = textInfoWidget.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                return new d(new in.swiggy.android.track.v4.data.savingswidget.model.c(id, str, str2, list, aVar, icon_url, trailing_icon_id, image_url, cta2, (AnalyticsData) this.b.transform(analytics)));
            }
        }
        return null;
    }
}
