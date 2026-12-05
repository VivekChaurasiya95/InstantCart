package in.swiggy.android.transformersPlugin.feature.events.grid.transformers;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.ContainerWithElements;
import com.swiggy.gandalf.widgets.v2.GestureConfig;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.dinersone.v1.EntityTile;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ColumnConfigV2;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2;
import in.swiggy.android.tejas.commons.feature.events.grid.model.GestureConfigV2;
import in.swiggy.android.tejas.commons.feature.events.grid.model.GestureTypeV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.accounts.order.b f67914a;
    public final in.swiggy.android.tejas.commons.transformers.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.events.grid.transformers.b f67915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f67916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.container.transformers.a f67917e;

    public a(in.swiggy.android.accounts.order.b bVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.feature.events.grid.transformers.b bVar2, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.container.transformers.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        this.f67914a = bVar;
        this.b = cVar;
        this.f67915c = bVar2;
        this.f67916d = cVar2;
        this.f67917e = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GestureConfig.GestureType gesture_type;
        ContainerWithElements containerWithElements = (ContainerWithElements) obj;
        containerWithElements.getClass();
        if (containerWithElements.equals(new ContainerWithElements(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        GestureConfig gesture_config = containerWithElements.getGesture_config();
        if (gesture_config == null || (gesture_type = gesture_config.getGesture_type()) == null) {
            gesture_type = GestureConfig.GestureType.GESTURE_TYPE_INVALID.INSTANCE;
        }
        GestureConfigV2 gestureConfigV2 = new GestureConfigV2(Intrinsics.e(gesture_type, GestureConfig.GestureType.GESTURE_TYPE_PINCH_ZOOM.INSTANCE) ? GestureTypeV2.GESTURE_TYPE_PINCH_ZOOM : GestureTypeV2.GESTURE_TYPE_INVALID);
        ArrayList arrayList = new ArrayList();
        for (AnyMessage anyMessage : containerWithElements.getElements()) {
            ProtoAdapter<EntityTile> protoAdapter = EntityTile.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter) != null) {
                EntityTileListingCardEntity entityTileListingCardEntity = (EntityTileListingCardEntity) this.f67914a.transform((EntityTile) anyMessage.unpack(protoAdapter));
                if (entityTileListingCardEntity != null) {
                    arrayList.add(entityTileListingCardEntity);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Layout layout = containerWithElements.getLayout();
        if (layout == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayout = (GridLayout) this.b.transform(layout);
        if (gridLayout == null) {
            return null;
        }
        Container.Background overlay = containerWithElements.getOverlay();
        if (overlay == null) {
            overlay = new Container.Background(null, null, 0, null, null, 31, null);
        }
        ContainerBackground containerBackground = (ContainerBackground) this.f67917e.transform(overlay);
        ContainerWithElements.ColumnsConfig columns_config = containerWithElements.getColumns_config();
        if (columns_config == null) {
            columns_config = new ContainerWithElements.ColumnsConfig(0, 0, 0, null, 15, null);
        }
        ColumnConfigV2 columnConfigV2 = (ColumnConfigV2) this.f67915c.transform(columns_config);
        Analytics analytics = containerWithElements.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new ContainerWithElementsV2(arrayList, gridLayout, containerBackground, columnConfigV2, gestureConfigV2, (AnalyticsData) this.f67916d.transform(analytics));
    }
}
