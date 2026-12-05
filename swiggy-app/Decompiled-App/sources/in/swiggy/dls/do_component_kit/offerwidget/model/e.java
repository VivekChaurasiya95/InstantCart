package in.swiggy.dls.do_component_kit.offerwidget.model;

import androidx.databinding.ObservableInt;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f82973a;
    public final in.swiggy.dls.do_component_kit.view.common.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.l f82974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f82975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.b f82976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f82977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.viewmodels.offers.b f82978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f82979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f82980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f82981j;

    public e(ArrayList arrayList, in.swiggy.dls.do_component_kit.view.common.a aVar, in.swiggy.dls.common_component_kit.model.l lVar, f fVar, in.swiggy.dls.common_component_kit.model.b bVar, ObservableInt observableInt, in.swiggy.android.dodineoutwidgets.viewmodels.offers.b bVar2, Function1 function1) {
        this.f82973a = arrayList;
        this.b = aVar;
        this.f82974c = lVar;
        this.f82975d = fVar;
        this.f82976e = bVar;
        this.f82977f = observableInt;
        this.f82978g = bVar2;
        this.f82979h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f82973a.equals(eVar.f82973a) && this.b.equals(eVar.b) && Intrinsics.e(this.f82974c, eVar.f82974c) && Intrinsics.e(this.f82975d, eVar.f82975d) && this.f82976e.equals(eVar.f82976e) && this.f82977f.equals(eVar.f82977f) && this.f82978g == eVar.f82978g && this.f82979h.equals(eVar.f82979h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f82973a.hashCode() * 31)) * 31;
        in.swiggy.dls.common_component_kit.model.l lVar = this.f82974c;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        f fVar = this.f82975d;
        return this.f82979h.hashCode() + ((this.f82978g.hashCode() + ((this.f82977f.hashCode() + ((this.f82976e.hashCode() + ((iHashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "OfferPanelDataModel(segments=" + this.f82973a + ", gradientConfig=" + this.b + ", padding=" + this.f82974c + ", headerStyling=" + this.f82975d + ", borderStyle=" + this.f82976e + ", visibleObservableInt=" + this.f82977f + ", onToolTipDismissed=" + this.f82978g + ", isTabSelected=" + this.f82979h + ")";
    }
}
