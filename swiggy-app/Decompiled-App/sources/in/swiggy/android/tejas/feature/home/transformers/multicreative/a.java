package in.swiggy.android.tejas.feature.home.transformers.multicreative;

import com.swiggy.gandalf.home.protobuf.Dimension$RelativeDimensionReference;
import com.swiggy.gandalf.home.protobuf.Dimension$Type;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    public static ItemStyle a(ImageInfoLayoutCard.ItemStyle itemStyle) {
        String name;
        String name2;
        Dimension.RelativeDimensionReference reference;
        String name3;
        Dimension.Type type;
        String name4;
        Dimension.RelativeDimensionReference reference2;
        Dimension.Type type2;
        itemStyle.getClass();
        if (itemStyle.equals(new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null))) {
            return null;
        }
        Dimension width = itemStyle.getWidth();
        String str = "TYPE_INVALID";
        if (width == null || (type2 = width.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = "TYPE_INVALID";
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        Dimension width2 = itemStyle.getWidth();
        float value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float value_2 = width2 != null ? width2.getValue_() : 0.0f;
        Dimension width3 = itemStyle.getWidth();
        String str2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        if (width3 == null || (reference2 = width3.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        Dimension height = itemStyle.getHeight();
        if (height != null && (type = height.getType()) != null && (name4 = DimensionTypeKt.getName(type)) != null) {
            str = name4;
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(str);
        Dimension height2 = itemStyle.getHeight();
        if (height2 != null) {
            value_ = height2.getValue_();
        }
        Dimension height3 = itemStyle.getHeight();
        if (height3 != null && (reference = height3.getReference()) != null && (name3 = DimensionTypeKt.getName(reference)) != null) {
            str2 = name3;
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(str2));
        String strName = dimension.getType().name();
        Dimension$Type.TYPE_INVALID type_invalid = Dimension$Type.TYPE_INVALID.INSTANCE;
        if (Intrinsics.e(strName, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_invalid)) || Intrinsics.e(dimension.getType().name(), "UNRECOGNIZED") || Intrinsics.e(dimension2.getType().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_invalid)) || Intrinsics.e(dimension2.getType().name(), "UNRECOGNIZED")) {
            return null;
        }
        String strName2 = dimension.getType().name();
        Dimension$Type.TYPE_RELATIVE type_relative = Dimension$Type.TYPE_RELATIVE.INSTANCE;
        if (Intrinsics.e(strName2, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_relative)) && (Intrinsics.e(dimension.getReference().name(), "UNRECOGNIZED") || Intrinsics.e(dimension.getReference().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.v(Dimension$RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)))) {
            return null;
        }
        if (Intrinsics.e(dimension2.getType().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_relative)) && (Intrinsics.e(dimension2.getReference().name(), "UNRECOGNIZED") || Intrinsics.e(dimension2.getReference().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.v(Dimension$RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)))) {
            return null;
        }
        if (Intrinsics.e(dimension.getType().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_relative)) && Intrinsics.e(dimension.getReference().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.v(Dimension$RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE)) && Intrinsics.e(dimension2.getType().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_relative)) && Intrinsics.e(dimension2.getReference().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.v(Dimension$RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE))) {
            return null;
        }
        if (Intrinsics.e(dimension.getType().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_relative)) && Intrinsics.e(dimension.getReference().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.v(Dimension$RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE)) && dimension.getValue() > 1.0f) {
            return null;
        }
        if (Intrinsics.e(dimension2.getType().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.w(type_relative)) && Intrinsics.e(dimension2.getReference().name(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.v(Dimension$RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE))) {
            return null;
        }
        return new ItemStyle(dimension, dimension2, null, null, null, null, 60, null);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((ImageInfoLayoutCard.ItemStyle) obj);
    }
}
