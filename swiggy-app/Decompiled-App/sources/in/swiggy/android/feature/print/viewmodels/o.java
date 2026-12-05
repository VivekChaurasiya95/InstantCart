package in.swiggy.android.feature.print.viewmodels;

import androidx.fragment.app.DialogFragment;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49816a;
    public final /* synthetic */ in.swiggy.android.feature.print.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f49817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f49818d;

    public /* synthetic */ o(in.swiggy.android.feature.print.b bVar, String str, String str2, int i2) {
        this.f49816a = i2;
        this.b = bVar;
        this.f49817c = str;
        this.f49818d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f49816a;
        String str = this.f49818d;
        String str2 = this.f49817c;
        DialogFragment dialogFragment = (DialogFragment) obj;
        switch (i2) {
            case 0:
                dialogFragment.getClass();
                in.swiggy.android.feature.print.b.d(this.b, EventType.CLICK, "store-menu-print-customize-instamart", "click-error-cta", p0.g(new Pair("errorType", "compliance"), new Pair(EntityTileTextContainer.TITLE, str2), new Pair("action", str)), 8);
                break;
            default:
                dialogFragment.getClass();
                EventType eventType = EventType.CLICK;
                Map mapG = p0.g(new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str2), new Pair(EntityTileTextContainer.TITLE, str));
                in.swiggy.android.feature.print.b bVar = this.b;
                in.swiggy.android.feature.print.b.d(bVar, eventType, "store-menu-print-customize-instamart", "click-reconfirm-cta", mapG, 8);
                bVar.a();
                break;
        }
        return Unit.f87273a;
    }
}
