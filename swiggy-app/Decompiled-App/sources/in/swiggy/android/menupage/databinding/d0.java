package in.swiggy.android.menupage.databinding;

import in.swiggy.android.menupage.widgetviewmodel.MenuFilterAction;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56216a;
    public in.swiggy.android.menupage.widgetviewmodel.k b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f56216a) {
            case 0:
                in.swiggy.android.menupage.widgetviewmodel.k kVar = this.b;
                in.swiggy.android.menupage.analytics.b bVarA4 = kVar.a4();
                bVarA4.f56188a.d(bVarA4.f56188a.q("menu", "click-voice-search-mic", "", "", ""));
                kVar.H = MenuFilterAction.MICROPHONE;
                in.swiggy.android.listingkit.handlers.a aVar = kVar.q;
                if (aVar != null) {
                    aVar.Q0(kVar.f57031e);
                }
                break;
            default:
                in.swiggy.android.menupage.widgetviewmodel.k kVar2 = this.b;
                kVar2.getClass();
                kVar2.H = MenuFilterAction.SEARCH;
                in.swiggy.android.listingkit.handlers.a aVar2 = kVar2.q;
                if (aVar2 != null) {
                    aVar2.Q0(kVar2.f57031e);
                }
                break;
        }
        return null;
    }
}
