package in.swiggy.android.tejas.feature.blpathways;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidgetItem;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final c gridMediaCardTransformer;

    public a(in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b bVar, c cVar) {
        cVar.getClass();
        this.gridMediaCardTransformer = bVar;
        this.frequencyCappingTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnyMessage info_with_style;
        MediaInfoLayoutCard mediaInfoLayoutCard;
        AnyMessage info_with_style2;
        MediaInfoLayoutCard mediaInfoLayoutCard2;
        BlPathwaysWidget blPathwaysWidget = (BlPathwaysWidget) obj;
        blPathwaysWidget.getClass();
        List<BlPathwaysWidgetItem> items = blPathwaysWidget.getItems();
        ArrayList arrayList = new ArrayList(b0.q(items, 10));
        int i2 = 0;
        for (Object obj2 : items) {
            int i3 = i2 + 1;
            FrequencyCapping frequencyCapping = null;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            BlPathwaysWidgetItem blPathwaysWidgetItem = (BlPathwaysWidgetItem) obj2;
            GridElements prefix_asset = blPathwaysWidgetItem.getPrefix_asset();
            GridMediaSection gridMediaSection = (prefix_asset == null || (info_with_style2 = prefix_asset.getInfo_with_style()) == null || (mediaInfoLayoutCard2 = (MediaInfoLayoutCard) info_with_style2.unpackOrNull(MediaInfoLayoutCard.ADAPTER)) == null) ? null : (GridMediaSection) this.gridMediaCardTransformer.transform(mediaInfoLayoutCard2);
            GridElements suffix_asset = blPathwaysWidgetItem.getSuffix_asset();
            GridMediaSection gridMediaSection2 = (suffix_asset == null || (info_with_style = suffix_asset.getInfo_with_style()) == null || (mediaInfoLayoutCard = (MediaInfoLayoutCard) info_with_style.unpackOrNull(MediaInfoLayoutCard.ADAPTER)) == null) ? null : (GridMediaSection) this.gridMediaCardTransformer.transform(mediaInfoLayoutCard);
            String banner_id = blPathwaysWidgetItem.getBanner_id();
            String title = blPathwaysWidgetItem.getTitle();
            String tab_id = blPathwaysWidgetItem.getTab_id();
            Cta cta = blPathwaysWidgetItem.getCta();
            String link = cta != null ? cta.getLink() : null;
            if (link == null) {
                link = "";
            }
            String str = link;
            String entity_type = blPathwaysWidgetItem.getEntity_type();
            com.swiggy.gandalf.widgets.v2.FrequencyCapping frequency_capping = blPathwaysWidgetItem.getFrequency_capping();
            if (frequency_capping != null) {
                frequencyCapping = (FrequencyCapping) this.frequencyCappingTransformer.transform(frequency_capping);
            }
            arrayList.add(new in.swiggy.android.tejas.feature.blpathways.model.c(banner_id, title, tab_id, gridMediaSection, gridMediaSection2, str, i3, entity_type, frequencyCapping, blPathwaysWidgetItem.getContains_badge(), blPathwaysWidgetItem.getCollapsed_text(), blPathwaysWidgetItem.getTab_type(), blPathwaysWidget.getWidget_id()));
            i2 = i3;
        }
        BlPathwaysWidget.ViewType view_type = blPathwaysWidget.getView_type();
        BlPathwaysWidget.ViewType viewType = BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE;
        if (!Intrinsics.e(view_type, viewType)) {
            viewType = BlPathwaysWidget.ViewType.VIEW_TYPE_HORIZONTAL.INSTANCE;
        }
        return new in.swiggy.android.tejas.feature.blpathways.model.a(new in.swiggy.android.tejas.feature.blpathways.model.b(blPathwaysWidget.getWidget_id(), arrayList, blPathwaysWidget.getMax_text_length(), blPathwaysWidget.getMin_tabs_count(), viewType, blPathwaysWidget.getDefault_landing()));
    }
}
