package in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.HeaderAction;
import com.swiggy.presentation.food.v2.HeaderStyling;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.rig.model.ContainerStyling;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c headerStylingTransformer;

    @NotNull
    private final c textInfoV2Transformer;

    public a(b bVar, c cVar) {
        cVar.getClass();
        this.headerStylingTransformer = bVar;
        this.textInfoV2Transformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HeaderAction headerAction = (HeaderAction) obj;
        headerAction.getClass();
        c cVar = this.headerStylingTransformer;
        HeaderStyling header_styling = headerAction.getHeader_styling();
        if (header_styling == null) {
            header_styling = new HeaderStyling(null, null, 0, null, 15, null);
        }
        ContainerStyling containerStyling = (ContainerStyling) cVar.transform(header_styling);
        c cVar2 = this.textInfoV2Transformer;
        TextInfo title_info = headerAction.getTitle_info();
        if (title_info == null) {
            title_info = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction((TextInfoV2) cVar2.transform(title_info), containerStyling);
    }
}
