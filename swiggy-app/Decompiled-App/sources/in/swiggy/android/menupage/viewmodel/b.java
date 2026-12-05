package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56905a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f56905a = i2;
        this.b = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f56905a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                ObservableArrayList<in.swiggy.android.menupage.widgetviewmodel.h> observableArrayList = dVar.t;
                CharSequence charSequence = dVar.B;
                if (charSequence == null) {
                    charSequence = (CharSequence) dVar.f56909g.o.b;
                }
                if ((charSequence == null || charSequence.length() == 0) && observableArrayList.size() > 0) {
                    charSequence = ((in.swiggy.android.menupage.widgetviewmodel.h) observableArrayList.get(0)).f57022e;
                }
                for (in.swiggy.android.menupage.widgetviewmodel.h hVar : observableArrayList) {
                    hVar.f57025h.f(Intrinsics.e(hVar.f57022e, charSequence));
                    boolean z = hVar.f57025h.b;
                    ObservableField observableField = hVar.f57024g;
                    if (z) {
                        observableField.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                    } else {
                        observableField.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                    }
                }
                dVar.r.f(true);
                return Unit.f87273a;
            case 1:
                dVar.r.f(false);
                dVar.n.f(true);
                in.swiggy.android.analytics.interfaces.a aVar = dVar.f56911i;
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, "menu", "click-menu-fab", "-", (String) dVar.Z.getF87262a());
                in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f56911i;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar2.d(cVarF);
                dVar.f56910h.invoke();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.commons.utils.a aVar3 = dVar.f56912j;
                if (aVar3 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar3);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            default:
                boolean z2 = dVar.P;
                if (z2 || dVar.Q) {
                    return in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "category", z2 ? "swiggy_cafe" : "swiggy_daily"), CollectionLinkProcessor.QUERY_PARAM_REST_ID, dVar.R);
                }
                return "-";
        }
    }
}
