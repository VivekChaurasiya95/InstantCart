package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.SectionIntro;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final i Companion = new i(0);

    @NotNull
    private static final Dimension DEFAULT_SECTION_INTRO_BADGE_HEIGHT;

    @NotNull
    private static final Dimension DEFAULT_SECTION_INTRO_BADGE_WIDTH;

    @NotNull
    private static final Dimension DEFAULT_SECTION_INTRO_HEIGHT;

    @NotNull
    private static final Dimension DEFAULT_SECTION_INTRO_WIDTH;

    @NotNull
    private final f paddingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.g textInfoV2Transformer;

    static {
        DimensionType dimensionType = DimensionType.TYPE_ABSOLUTE;
        DimensionReference dimensionReference = DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH;
        DEFAULT_SECTION_INTRO_WIDTH = new Dimension(dimensionType, 171.0f, dimensionReference);
        DimensionReference dimensionReference2 = DimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT;
        DEFAULT_SECTION_INTRO_HEIGHT = new Dimension(dimensionType, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dimensionReference2);
        DEFAULT_SECTION_INTRO_BADGE_WIDTH = new Dimension(dimensionType, 28.0f, dimensionReference);
        DEFAULT_SECTION_INTRO_BADGE_HEIGHT = new Dimension(dimensionType, 28.0f, dimensionReference2);
    }

    public j(f fVar, in.swiggy.android.tejas.commons.transformers.g gVar) {
        this.paddingTransformer = fVar;
        this.textInfoV2Transformer = gVar;
    }

    public static Dimension a(com.swiggy.gandalf.widgets.v2.Dimension dimension) {
        Object failure;
        Object failure2;
        String name;
        String name2;
        try {
            kotlin.k kVar = Result.b;
            com.swiggy.gandalf.widgets.v2.Dimension.Type type = dimension.getType();
            if (type == null || (name2 = DimensionTypeKt.getName(type)) == null) {
                name2 = "TYPE_INVALID";
            }
            failure = DimensionType.valueOf(name2);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        DimensionType dimensionType = (DimensionType) failure;
        if (dimensionType == null || dimensionType == DimensionType.TYPE_INVALID || dimensionType == DimensionType.UNRECOGNIZED) {
            return null;
        }
        try {
            com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference reference = dimension.getReference();
            if (reference == null || (name = DimensionTypeKt.getName(reference)) == null) {
                name = "RELATIVE_DIMENSION_REFERENCE_INVALID";
            }
            failure2 = DimensionReference.valueOf(name);
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        Object obj = DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID;
        if (failure2 instanceof Result.Failure) {
            failure2 = obj;
        }
        DimensionReference dimensionReference = (DimensionReference) failure2;
        if (dimensionType == DimensionType.TYPE_RELATIVE && (dimensionReference == obj || dimensionReference == DimensionReference.UNRECOGNIZED)) {
            return null;
        }
        return new Dimension(dimensionType, dimension.getValue_(), dimensionReference);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Dimension dimensionA;
        Dimension dimensionA2;
        Dimension dimensionA3;
        Dimension dimensionA4;
        com.swiggy.gandalf.widgets.v2.Dimension height;
        com.swiggy.gandalf.widgets.v2.Dimension width;
        com.swiggy.gandalf.widgets.v2.Dimension height2;
        com.swiggy.gandalf.widgets.v2.Dimension width2;
        Header.SectionIntro sectionIntro = (Header.SectionIntro) obj;
        sectionIntro.getClass();
        TextInfo text = sectionIntro.getText();
        TextInfo subtext = sectionIntro.getSubtext();
        if (text == null && subtext == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.g gVar = this.textInfoV2Transformer;
        TextInfo text2 = sectionIntro.getText();
        if (text2 == null) {
            text2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(text2);
        in.swiggy.android.tejas.commons.transformers.g gVar2 = this.textInfoV2Transformer;
        TextInfo subtext2 = sectionIntro.getSubtext();
        if (subtext2 == null) {
            subtext2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(subtext2);
        String image_id = sectionIntro.getImage_id();
        f fVar = this.paddingTransformer;
        Padding padding = sectionIntro.getPadding();
        if (padding == null) {
            padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        fVar.getClass();
        PaddingInfo paddingInfoA = f.a(padding);
        ImageInfoLayoutCard.ItemStyle dimension = sectionIntro.getDimension();
        if (dimension == null || (width2 = dimension.getWidth()) == null || (dimensionA = a(width2)) == null) {
            dimensionA = DEFAULT_SECTION_INTRO_WIDTH;
        }
        Dimension dimension2 = dimensionA;
        if (dimension == null || (height2 = dimension.getHeight()) == null || (dimensionA2 = a(height2)) == null) {
            dimensionA2 = DEFAULT_SECTION_INTRO_HEIGHT;
        }
        ItemStyle itemStyle = new ItemStyle(dimension2, dimensionA2, null, null, null, null, 60, null);
        ImageInfoLayoutCard.ItemStyle image_size = sectionIntro.getImage_size();
        if (image_size == null || (width = image_size.getWidth()) == null || (dimensionA3 = a(width)) == null) {
            dimensionA3 = DEFAULT_SECTION_INTRO_BADGE_WIDTH;
        }
        Dimension dimension3 = dimensionA3;
        if (image_size == null || (height = image_size.getHeight()) == null || (dimensionA4 = a(height)) == null) {
            dimensionA4 = DEFAULT_SECTION_INTRO_BADGE_HEIGHT;
        }
        return new SectionIntro(image_id, textInfoV2Transform, textInfoV2Transform2, paddingInfoA, itemStyle, null, new ItemStyle(dimension3, dimensionA4, null, null, null, null, 60, null), 32, null);
    }
}
