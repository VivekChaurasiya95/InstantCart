package in.swiggy.android.tejas.feature.scenes.grid.transformers;

import com.swiggy.gandalf.widgets.v2.Asset;
import com.swiggy.gandalf.widgets.v2.IconStyle;
import com.swiggy.gandalf.widgets.v2.Margin;
import com.swiggy.gandalf.widgets.v2.MuteIcon;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.AssetEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.IconPosition;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.feature.events.grid.transformers.d marginTransformer;

    public d(in.swiggy.android.tejas.feature.events.grid.transformers.d dVar) {
        this.marginTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MuteIconEntity transform(MuteIcon muteIcon) {
        Margin margin;
        IconStyle.Type type;
        IconStyle.Position position;
        IconPosition iconPosition;
        muteIcon.getClass();
        if (muteIcon.equals(new MuteIcon(null, null, null, 7, null))) {
            return null;
        }
        Asset icon_asset = muteIcon.getIcon_asset();
        String asset_id = icon_asset != null ? icon_asset.getAsset_id() : null;
        if (asset_id == null) {
            asset_id = "";
        }
        Asset icon_asset2 = muteIcon.getIcon_asset();
        int width = icon_asset2 != null ? icon_asset2.getWidth() : 0;
        Asset icon_asset3 = muteIcon.getIcon_asset();
        AssetEntity assetEntity = new AssetEntity(asset_id, width, icon_asset3 != null ? icon_asset3.getHeight() : 0);
        in.swiggy.android.tejas.feature.events.grid.transformers.d dVar = this.marginTransformer;
        IconStyle icon_style = muteIcon.getIcon_style();
        if (icon_style == null || (margin = icon_style.getMargin()) == null) {
            margin = new Margin(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        dVar.getClass();
        WidgetMargin widgetMargin = new WidgetMargin((int) margin.getTop(), (int) margin.getRight(), (int) margin.getBottom(), (int) margin.getLeft());
        IconStyle icon_style2 = muteIcon.getIcon_style();
        if (icon_style2 == null || (type = icon_style2.getType()) == null) {
            type = IconStyle.Type.TYPE_INVALID.INSTANCE;
        }
        MuteIconType muteIconType = Intrinsics.e(type, IconStyle.Type.TYPE_V2.INSTANCE) ? MuteIconType.ICON_V2 : MuteIconType.ICON_V1;
        IconStyle icon_style3 = muteIcon.getIcon_style();
        if (icon_style3 == null || (position = icon_style3.getPosition()) == null) {
            position = IconStyle.Position.POSITION_INVALID.INSTANCE;
        }
        if (Intrinsics.e(position, IconStyle.Position.POSITION_TOP_LEFT.INSTANCE)) {
            iconPosition = IconPosition.POSITION_TOP_LEFT;
        } else {
            iconPosition = Intrinsics.e(position, IconStyle.Position.POSITION_BOTTOM_RIGHT.INSTANCE) ? IconPosition.POSITION_BOTTOM_RIGHT : IconPosition.POSITION_TOP_RIGHT;
        }
        return new MuteIconEntity(assetEntity, widgetMargin, muteIconType, iconPosition);
    }
}
