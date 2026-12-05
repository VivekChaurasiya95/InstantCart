package in.swiggy.android.dodineoutwidgets.viewmodels.events;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46738a;
    public final /* synthetic */ HashMap b;

    public /* synthetic */ a(int i2, HashMap map) {
        this.f46738a = i2;
        this.b = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        int i2 = this.f46738a;
        HashMap map = this.b;
        switch (i2) {
            case 0:
                obj = map != null ? (String) map.get("eventId") : null;
                return obj == null ? "" : obj;
            case 1:
                obj = map != null ? (String) map.get(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) : null;
                return obj == null ? "" : obj;
            default:
                return Boolean.valueOf((map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.mxn.instamart.grid.viewModel.section.a.class)) : null) == WidgetVariant.VARIANT_PDP);
        }
    }
}
