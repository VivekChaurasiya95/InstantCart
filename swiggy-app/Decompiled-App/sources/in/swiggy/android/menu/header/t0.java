package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 extends l0 {
    public final Lazy A2;
    public final ObservableBoolean B2;
    public final ObservableBoolean C2;
    public final boolean D2;
    public final TextStyle E2;
    public final Lazy F2;
    public final Lazy y2;
    public final Lazy z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(AnalyticsData analyticsData, RestaurantEntity restaurantEntity, io.reactivex.internal.disposables.a aVar, WidgetVariant widgetVariant, in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar2, in.swiggy.grouporder.analytics.a aVar3, in.swiggy.android.tejas.feature.menu.header.model.f fVar, boolean z) {
        super(analyticsData, restaurantEntity, aVar, widgetVariant, mVar, aVar2, aVar3, fVar, z);
        restaurantEntity.getClass();
        aVar.getClass();
        widgetVariant.getClass();
        mVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        fVar.getClass();
        this.y2 = LazyKt.lazy(new in.swiggy.android.apputils.m(restaurantEntity, widgetVariant, this, aVar, mVar, aVar2, aVar3, fVar, 2));
        final int i2 = 0;
        this.z2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.s0
            public final /* synthetic */ t0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextMessage message;
                int i3 = i2;
                t0 t0Var = this.b;
                switch (i3) {
                    case 0:
                        OrderabilityCommunication orderabilityCommunication = t0Var.X3().f55957c;
                        String text = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getText();
                        return Boolean.valueOf(!(text == null || text.length() == 0));
                    case 1:
                        return new ObservableInt(t0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                    default:
                        return Integer.valueOf(t0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_6dp) + ((Integer) t0Var.Y1.getF87262a()).intValue());
                }
            }
        });
        final int i3 = 1;
        this.A2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.s0
            public final /* synthetic */ t0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextMessage message;
                int i4 = i3;
                t0 t0Var = this.b;
                switch (i4) {
                    case 0:
                        OrderabilityCommunication orderabilityCommunication = t0Var.X3().f55957c;
                        String text = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getText();
                        return Boolean.valueOf(!(text == null || text.length() == 0));
                    case 1:
                        return new ObservableInt(t0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                    default:
                        return Integer.valueOf(t0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_6dp) + ((Integer) t0Var.Y1.getF87262a()).intValue());
                }
            }
        });
        this.B2 = new ObservableBoolean(false);
        this.C2 = new ObservableBoolean(true);
        this.D2 = true;
        this.E2 = TextStyle.HEADER3;
        final int i4 = 2;
        this.F2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.s0
            public final /* synthetic */ t0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextMessage message;
                int i5 = i4;
                t0 t0Var = this.b;
                switch (i5) {
                    case 0:
                        OrderabilityCommunication orderabilityCommunication = t0Var.X3().f55957c;
                        String text = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getText();
                        return Boolean.valueOf(!(text == null || text.length() == 0));
                    case 1:
                        return new ObservableInt(t0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                    default:
                        return Integer.valueOf(t0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_6dp) + ((Integer) t0Var.Y1.getF87262a()).intValue());
                }
            }
        });
    }

    @Override // in.swiggy.android.menu.header.l0
    public final ObservableBoolean R3() {
        return this.B2;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final ObservableInt U3() {
        return (ObservableInt) this.A2.getF87262a();
    }

    @Override // in.swiggy.android.menu.header.l0
    public final boolean Y3() {
        return ((Boolean) this.z2.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.menu.header.l0
    public final int Z3() {
        return 0;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final int b4() {
        return in.swiggy.android.commonsui.ui.h.brown_placeholder;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final ObservableBoolean c4() {
        return this.C2;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final int d4() {
        return 0;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final int e4() {
        return 0;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final String f4() {
        Object next;
        String assetId;
        List<MediaItem> list = this.f55914e.getData().mediaItems;
        if (list == null) {
            return "";
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((MediaItem) next) instanceof MediaItem.ImageMediaItem));
        MediaItem mediaItem = (MediaItem) next;
        return (mediaItem == null || (assetId = ((MediaItem.ImageMediaItem) mediaItem).getAssetId()) == null) ? "" : assetId;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final boolean g4() {
        return this.D2;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final TextStyle h4() {
        return this.E2;
    }

    @Override // in.swiggy.android.menu.header.l0
    public final Integer i4() {
        return (Integer) this.F2.getF87262a();
    }

    @Override // in.swiggy.android.menu.header.l0
    public final d0 j4() {
        return (r0) this.y2.getF87262a();
    }

    @Override // in.swiggy.android.menu.header.l0
    public final boolean l4() {
        Object next;
        List<MediaItem> list = this.f55914e.getData().mediaItems;
        String assetId = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((MediaItem) next) instanceof MediaItem.ImageMediaItem));
            MediaItem mediaItem = (MediaItem) next;
            if (mediaItem != null) {
                assetId = ((MediaItem.ImageMediaItem) mediaItem).getAssetId();
            }
        }
        return true ^ (assetId == null || assetId.length() == 0);
    }
}
