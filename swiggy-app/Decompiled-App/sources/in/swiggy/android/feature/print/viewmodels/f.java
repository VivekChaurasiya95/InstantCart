package in.swiggy.android.feature.print.viewmodels;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49797a;
    public final /* synthetic */ in.swiggy.android.feature.print.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f49798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f49799d;

    public /* synthetic */ f(in.swiggy.android.feature.print.b bVar, String str, String str2, int i2) {
        this.f49797a = i2;
        this.b = bVar;
        this.f49798c = str;
        this.f49799d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49797a;
        String str = this.f49799d;
        String str2 = this.f49798c;
        switch (i2) {
            case 0:
                in.swiggy.android.feature.print.b.d(this.b, EventType.CLICK, "store-menu-print-customize-instamart", "click-reconfirm-cta", p0.g(new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str2), new Pair(EntityTileTextContainer.TITLE, str)), 8);
                break;
            default:
                in.swiggy.android.feature.print.b.d(this.b, EventType.CLICK, "store-menu-print-customize-instamart", "click-reconfirm-cta", p0.g(new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str2), new Pair(EntityTileTextContainer.TITLE, str)), 8);
                break;
        }
        return Unit.f87273a;
    }
}
