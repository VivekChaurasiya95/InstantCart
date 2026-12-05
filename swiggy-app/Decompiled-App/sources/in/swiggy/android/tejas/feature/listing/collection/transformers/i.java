package in.swiggy.android.tejas.feature.listing.collection.transformers;

import android.graphics.Color;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.RxDishGroupDynamicCollection;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.collection.model.RestaurantCollectionCtaEntity;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {
    private static final int BUTTON_COLOR;

    @NotNull
    public static final h Companion = new h(0);

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    static {
        int color = 0;
        try {
            color = Color.parseColor("#e46d47");
        } catch (Exception unused) {
        }
        BUTTON_COLOR = color;
    }

    public i(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        rxDishGroupDynamicCollection.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = rxDishGroupDynamicCollection.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        RestaurantCollectionCtaEntity restaurantCollectionCtaEntity = null;
        restaurantCollectionCtaEntity = null;
        restaurantCollectionCtaEntity = null;
        restaurantCollectionCtaEntity = null;
        restaurantCollectionCtaEntity = null;
        if (cta2 != null) {
            Cta cta3 = rxDishGroupDynamicCollection.getCta();
            String text = cta3 != null ? cta3.getText() : null;
            if (text != null && !StringsKt.T(text)) {
                Cta cta4 = rxDishGroupDynamicCollection.getCta();
                String type = cta4 != null ? cta4.getType() : null;
                if (type != null && !StringsKt.T(type)) {
                    Cta cta5 = rxDishGroupDynamicCollection.getCta();
                    String text2 = cta5 != null ? cta5.getText() : null;
                    if (text2 == null) {
                        text2 = "";
                    }
                    LabelFont labelFont = LabelFont.ExtraBold;
                    LabelAlignment labelAlignment = LabelAlignment.CenterAlignment;
                    int i2 = BUTTON_COLOR;
                    restaurantCollectionCtaEntity = new RestaurantCollectionCtaEntity(new SearchLabel(text2, -1, "", 20, labelFont, labelAlignment, 0, i2, "", 4.0f, 0, new LabelSpacing(16.0f, 16.0f, 16.0f, 32.0f), new LabelSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, 18.0f), -1, "", i2, "", cta2, 1, null, null, false, false, null, null, null, null, null, 267911168, null), rxDishGroupDynamicCollection.getId(), rxDishGroupDynamicCollection.getTheme());
                    String widget_id = rxDishGroupDynamicCollection.getWidget_id();
                    restaurantCollectionCtaEntity.setWidgetId((widget_id == null || StringsKt.T(widget_id)) ? "null" : rxDishGroupDynamicCollection.getWidget_id());
                }
            }
        }
        return restaurantCollectionCtaEntity;
    }
}
