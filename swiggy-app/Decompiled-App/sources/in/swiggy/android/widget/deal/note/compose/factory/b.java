package in.swiggy.android.widget.deal.note.compose.factory;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteEntity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f70220a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public b(in.swiggy.android.analytics.interfaces.a aVar, e eVar) {
        eVar.getClass();
        aVar.getClass();
        this.f70220a = eVar;
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(DealNoteEntity.class));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        String strConcat;
        ThemeInfo defaultMode;
        String requestId;
        int i2 = hVar.f69877a;
        listingCardEntity.getClass();
        ThemeType themeType = null;
        DealNoteEntity dealNoteEntity = listingCardEntity instanceof DealNoteEntity ? (DealNoteEntity) listingCardEntity : null;
        if (dealNoteEntity == null) {
            return null;
        }
        AnalyticsData analyticsData = dealNoteEntity.getAnalyticsData();
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2));
        } else {
            analyticsData = (AnalyticsData) this.f70220a.a(i2, dealNoteEntity);
        }
        AnalyticsData analyticsData2 = analyticsData;
        RequestContextMetadata contextMetadata = dealNoteEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            strConcat = null;
        } else {
            if (StringsKt.T(requestId)) {
                requestId = null;
            }
            if (requestId != null) {
                strConcat = "_".concat(requestId);
            } else {
                strConcat = null;
            }
        }
        if (strConcat == null) {
            strConcat = "";
        }
        String strJ = l.j(i2, "do_deal_note_", strConcat);
        DealNoteInfo data = dealNoteEntity.getData();
        WidgetTheme widgetTheme = dealNoteEntity.getData().getWidgetTheme();
        if (widgetTheme != null && (defaultMode = widgetTheme.getDefaultMode()) != null) {
            themeType = defaultMode.getThemeType();
        }
        a aVar = new a(strJ, data, this.b, analyticsData2, themeType == ThemeType.THEME_TYPE_DARK ? ThemeColorMode.Dark : ThemeColorMode.Light);
        return new h0(aVar.f70219d, new DealNoteComposeWidgetFactory$toItemSlots$1(1, aVar, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new DealNoteComposeWidgetFactory$toItemSlots$2(0, aVar, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
