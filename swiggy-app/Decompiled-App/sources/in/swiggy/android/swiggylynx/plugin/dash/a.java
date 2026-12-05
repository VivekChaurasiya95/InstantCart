package in.swiggy.android.swiggylynx.plugin.dash;

import com.facebook.appevents.j;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65165a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f65165a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SwiggyLynxWebView swiggyLynxWebView;
        int i2 = this.f65165a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.G();
                break;
            default:
                String str = cVar.o;
                if (str != null && (swiggyLynxWebView = cVar.p) != null) {
                    j.V(t.f87459a);
                    swiggyLynxWebView.a(str, 1, null, "Failed to install alcohol module, please try again", z1.f88597a);
                }
                break;
        }
        return Unit.f87273a;
    }
}
