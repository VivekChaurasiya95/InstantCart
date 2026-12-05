package in.swiggy.android.tejas.feature.menu.itemcategory.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.label.transformer.d;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final d labelTransformer;

    public a(d dVar) {
        this.labelTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final FooterEntity transform(Footer footer) {
        String text;
        footer.getClass();
        AnyMessage label_wrapper = footer.getLabel_wrapper();
        Label label = label_wrapper != null ? (Label) label_wrapper.unpackOrNull(Label.ADAPTER) : null;
        if (label != null) {
            LabelEntity labelEntityTransform = this.labelTransformer.transform(label);
            CTA cta = labelEntityTransform.getData().getCta();
            if (cta != null && (text = cta.getText()) != null && (!StringsKt.T(text))) {
                return new FooterEntity(labelEntityTransform, "", null, null, "", null, null, null, 192, null);
            }
        }
        return null;
    }
}
