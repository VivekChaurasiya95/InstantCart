package in.swiggy.android.widget.masthead.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.b0;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.v;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.x0;
import kotlin.collections.z;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f74847a;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f74847a = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        v vVar;
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity;
        a aVar2 = new a(aVar, this.f74847a, hVar);
        MastheadComposeWidgetFactory$toItemSlots$1 mastheadComposeWidgetFactory$toItemSlots$1 = new MastheadComposeWidgetFactory$toItemSlots$1(1, aVar2, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
        MastheadComposeWidgetFactory$toItemSlots$2 mastheadComposeWidgetFactory$toItemSlots$2 = new MastheadComposeWidgetFactory$toItemSlots$2(0, aVar2, a.class, "onImpression", "onImpression()V", 0);
        h0 h0Var = aVar2.b;
        if (h0Var == null || (vVar = h0Var.b) == null) {
            vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
        }
        v vVar2 = vVar;
        SetBuilder setBuilder = new SetBuilder();
        Set set = h0Var != null ? h0Var.f69893f : null;
        if (set == null) {
            set = EmptySet.f87282a;
        }
        setBuilder.addAll(set);
        String widgetId = aVar.getWidgetId();
        if (StringsKt.T(widgetId) || widgetId.equals("null")) {
            widgetId = null;
        }
        if (widgetId != null) {
            setBuilder.add(widgetId);
        }
        SetBuilder setBuilderA = x0.a(setBuilder);
        ListBuilder listBuilderB = z.b();
        e0 e0Var = aVar2.f74846a;
        listBuilderB.add(new b0(((c2) e0Var.f87960a.getValue()).k(), 6, (Set) null));
        List list = h0Var != null ? h0Var.f69897j : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        listBuilderB.addAll(list);
        return new h0(e0Var, mastheadComposeWidgetFactory$toItemSlots$1, mastheadComposeWidgetFactory$toItemSlots$2, vVar2, null, null, false, setBuilderA, null, null, null, z.a(listBuilderB), new MastheadComposeWidgetFactory$toItemSlots$5(0, aVar2, a.class, "dispose", "dispose()V", 0), null, null, null, 59248);
    }
}
