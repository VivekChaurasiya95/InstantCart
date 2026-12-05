package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import com.swiggy.presentation.food.v2.PriceComparisonCommElement;
import com.swiggy.presentation.food.v2.PriceComparisonComms;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final FontTransformer fontTransformer;

    public s(FontTransformer fontTransformer) {
        this.fontTransformer = fontTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PriceComparisonComms priceComparisonComms = (PriceComparisonComms) obj;
        priceComparisonComms.getClass();
        if (priceComparisonComms.equals(new PriceComparisonComms(null, false, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 63, null)) || priceComparisonComms.getComs().isEmpty()) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms priceComparisonComms2 = new in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms();
        priceComparisonComms2.c(priceComparisonComms.getIs_animation_enabled());
        priceComparisonComms2.d(priceComparisonComms.getLottie_text());
        priceComparisonComms2.f(priceComparisonComms.getShow_reinforcement_lottie());
        priceComparisonComms2.e(priceComparisonComms.getSavings());
        for (PriceComparisonCommElement priceComparisonCommElement : priceComparisonComms.getComs()) {
            PriceComparisonCommsItem priceComparisonCommsItem = new PriceComparisonCommsItem();
            priceComparisonCommsItem.f(priceComparisonCommElement.getAsset_id());
            PriceComparisonCommElement.AssetType asset_type = priceComparisonCommElement.getAsset_type();
            String str = "";
            if (asset_type != null) {
                if (asset_type instanceof PriceComparisonCommElement.AssetType.ASSET_TYPE_IMAGE) {
                    str = "ASSET_TYPE_IMAGE";
                } else if (asset_type instanceof PriceComparisonCommElement.AssetType.ASSET_TYPE_LOTTIE) {
                    str = "ASSET_TYPE_LOTTIE";
                } else if (!(asset_type instanceof PriceComparisonCommElement.AssetType.ASSET_TYPE_INVALID) && !(asset_type instanceof PriceComparisonCommElement.AssetType.Unrecognized)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
            }
            priceComparisonCommsItem.g(str);
            priceComparisonCommsItem.i(priceComparisonCommElement.getShow_tool_tip());
            priceComparisonCommsItem.h(priceComparisonCommElement.getIdentifier());
            TextBoxV2 textbox = priceComparisonCommElement.getTextbox();
            if (textbox != null && !textbox.equals(new TextBoxV2(null, null, null, null, null, 31, null))) {
                PriceComparisonTextBox priceComparisonTextBox = new PriceComparisonTextBox();
                priceComparisonTextBox.d(textbox.getText());
                TextBoxV2.TextStyle header_styling = textbox.getHeader_styling();
                if (header_styling != null && !header_styling.equals(new TextBoxV2.TextStyle(0, null, null, 0, null, null, false, null, 255, null))) {
                    PriceComparisonHeaderStyling priceComparisonHeaderStyling = new PriceComparisonHeaderStyling();
                    priceComparisonHeaderStyling.h(header_styling.getText_size());
                    priceComparisonHeaderStyling.f(header_styling.getText_color());
                    ProtoAdapter<FontName> protoAdapter = FontName.ADAPTER;
                    priceComparisonHeaderStyling.g(this.fontTransformer.transform(in.swiggy.android.tejas.commons.extensions.a.a(header_styling.getText_font_name().toString())));
                    priceComparisonHeaderStyling.e(header_styling.getMax_lines());
                    priceComparisonTextBox.c(priceComparisonHeaderStyling);
                }
                priceComparisonCommsItem.j(priceComparisonTextBox);
            }
            priceComparisonComms2.getData().add(priceComparisonCommsItem);
        }
        return priceComparisonComms2;
    }
}
