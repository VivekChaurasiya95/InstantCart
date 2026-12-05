package in.swiggy.android.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.contextualtriggerkit.models.TriggerReason;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.track.v4.service.a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ContextualTriggerView extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f68150k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f68151a;
    public ContextualTriggerState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.contextualtrigger.triggers.e f68152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f68153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f68154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a f68155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.foodcommons.databinding.b f68156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function1 f68157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f68158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f68159j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualTriggerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f68151a = new MutableLiveData(Boolean.TRUE);
        this.b = ContextualTriggerState.Hidden;
        Context context2 = getContext();
        context2.getClass();
        in.swiggy.android.discovery.contextualtrigger.triggers.e eVar = new in.swiggy.android.discovery.contextualtrigger.triggers.e(context2);
        this.f68152c = eVar;
        this.f68153d = "";
        this.f68158i = new a0(6);
        z zVarD = androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.foodcommons.f.contextual_trigger_view, this, true, null);
        zVarD.getClass();
        in.swiggy.android.foodcommons.databinding.b bVar = (in.swiggy.android.foodcommons.databinding.b) zVarD;
        this.f68156g = bVar;
        bVar.Z(eVar);
        this.f68156g.A.d(new in.swiggy.android.mxn.bindingadapters.z(this, 2));
    }

    public static Unit a(ContextualTriggerView contextualTriggerView, in.swiggy.android.contextualtriggerkit.models.a aVar) {
        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a aVar2 = contextualTriggerView.f68155f;
        if (aVar2 != null) {
            ((in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) aVar2).b(contextualTriggerView.f68153d, aVar.f39072l, false);
        }
        contextualTriggerView.set_contextualTriggerState(ContextualTriggerState.Dismissed);
        contextualTriggerView.b();
        return Unit.f87273a;
    }

    private final void set_contextualTriggerState(ContextualTriggerState contextualTriggerState) {
        this.b = contextualTriggerState;
        Function1 function1 = this.f68157h;
        if (function1 != null) {
            function1.invoke(contextualTriggerState);
        }
    }

    public final void b() {
        int currentState = this.f68156g.B.getCurrentState();
        int i2 = in.swiggy.android.foodcommons.e.expanded;
        in.swiggy.android.foodcommons.databinding.b bVar = this.f68156g;
        if (currentState == i2) {
            bVar.B.F(in.swiggy.android.foodcommons.e.hidden_from_expanded);
        } else {
            bVar.B.F(in.swiggy.android.foodcommons.e.hidden_from_small);
        }
    }

    public final void c(boolean z) {
        in.swiggy.android.contextualtriggerkit.models.a aVar;
        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a aVar2;
        ContextualTriggerState contextualTriggerState = this.b;
        ContextualTriggerState contextualTriggerState2 = ContextualTriggerState.Dismissed;
        if (contextualTriggerState != contextualTriggerState2) {
            if (z && contextualTriggerState == ContextualTriggerState.Shown && (aVar = (in.swiggy.android.contextualtriggerkit.models.a) this.f68152c.f41728a.b) != null && (aVar2 = this.f68155f) != null) {
                ((in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) aVar2).b(this.f68153d, aVar.f39072l, true);
            }
            set_contextualTriggerState(contextualTriggerState2);
            b();
            this.f68156g.A.i();
        }
    }

    public final void d(boolean z, boolean z2) {
        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a aVar;
        in.swiggy.android.discovery.contextualtrigger.triggers.e eVar = this.f68152c;
        in.swiggy.android.contextualtriggerkit.models.a aVar2 = (in.swiggy.android.contextualtriggerkit.models.a) eVar.f41728a.b;
        if (aVar2 == null || aVar2.w) {
            this.f68156g.B.F(in.swiggy.android.foodcommons.e.small_without_background);
            this.f68156g.B.setTransitionDuration(0);
            this.f68156g.B.E();
        } else {
            in.swiggy.android.foodcommons.databinding.b bVar = this.f68156g;
            if (z) {
                bVar.B.F(in.swiggy.android.foodcommons.e.expanded_without_close_button);
            } else if (z2) {
                bVar.B.F(in.swiggy.android.foodcommons.e.small);
                this.f68156g.B.setTransitionDuration(0);
                this.f68156g.B.E();
            } else {
                bVar.B.F(in.swiggy.android.foodcommons.e.expanded);
            }
        }
        in.swiggy.android.contextualtriggerkit.models.a aVar3 = (in.swiggy.android.contextualtriggerkit.models.a) eVar.f41728a.b;
        if (aVar3 != null && (aVar = this.f68155f) != null) {
            String str = this.f68153d;
            String str2 = aVar3.f39072l;
            ((in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) aVar).c(str, str2, str2, aVar3.f39073m, aVar3.v);
        }
        ContextualTriggerState contextualTriggerState = this.b;
        ContextualTriggerState contextualTriggerState2 = ContextualTriggerState.Shown;
        if (contextualTriggerState != contextualTriggerState2) {
            set_contextualTriggerState(contextualTriggerState2);
            this.f68156g.A.j();
        }
    }

    public final in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a getAnalyticsHandler() {
        return this.f68155f;
    }

    @NotNull
    public final ContextualTriggerState getCurrentState() {
        return this.b;
    }

    @NotNull
    public final String getScreenName() {
        return this.f68153d;
    }

    public final Function1<ContextualTriggerState, Unit> getStateChangeListener() {
        return this.f68157h;
    }

    @NotNull
    public final in.swiggy.android.foodcommons.databinding.b getViewBinding() {
        return this.f68156g;
    }

    public final void setAnalyticsHandler(in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a aVar) {
        this.f68155f = aVar;
    }

    public final void setContextualTriggerData(final in.swiggy.android.contextualtriggerkit.models.a aVar) {
        if (aVar == null) {
            return;
        }
        in.swiggy.android.dls.cardcontainer.p kVar = aVar.f39067g;
        boolean z = aVar.w;
        in.swiggy.android.discovery.contextualtrigger.triggers.e eVar = this.f68152c;
        in.swiggy.android.contextualtriggerkit.models.a aVar2 = (in.swiggy.android.contextualtriggerkit.models.a) eVar.f41728a.b;
        Integer numValueOf = aVar2 != null ? Integer.valueOf(aVar2.hashCode()) : null;
        int iHashCode = aVar.hashCode();
        if (numValueOf == null || iHashCode != numValueOf.intValue()) {
            eVar.f41728a.f(aVar);
        }
        ObservableField observableField = eVar.f41733g;
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.f44051l;
        CardThemeColor cardThemeColor = aVar.r;
        in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
        observableField.f(new in.swiggy.android.dls.cardcontainer.a(kVar, fVar, hVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        ObservableField observableField2 = eVar.f41734h;
        if (z) {
            kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE);
        }
        observableField2.f(new in.swiggy.android.dls.cardcontainer.a(kVar, in.swiggy.android.dls.cardcontainer.e.f44049l, hVar, z ? CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE : aVar.r, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        final int i2 = 0;
        eVar.b.f(new Function0(this) { // from class: in.swiggy.android.view.b
            public final /* synthetic */ ContextualTriggerView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                in.swiggy.android.contextualtriggerkit.models.a aVar3 = aVar;
                ContextualTriggerView contextualTriggerView = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a aVar4 = contextualTriggerView.f68155f;
                        if (aVar4 != null) {
                            String str = contextualTriggerView.f68153d;
                            String str2 = aVar3.f39072l;
                            ((in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) aVar4).a(str, str2, str2, aVar3.f39073m, aVar3.v);
                        }
                        in.swiggy.android.contextualtriggerkit.models.a aVar5 = (in.swiggy.android.contextualtriggerkit.models.a) contextualTriggerView.f68152c.f41728a.b;
                        if (aVar5 != null) {
                            String str3 = aVar5.f39072l;
                            String str4 = str3 == null ? "-" : str3;
                            TriggerReason triggerReason = aVar5.v;
                            String strP = triggerReason != null ? in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.P(triggerReason) : null;
                            String str5 = aVar5.f39073m;
                            in.swiggy.android.analytics.attribution.b bVar = new in.swiggy.android.analytics.attribution.b(contextualTriggerView.f68153d, (String) null, (String) null, "contextual_trigger", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str4, strP, null, null, str3 == null ? "null" : str3, str5 == null ? "null" : str5, null, null, null, 14595), 32);
                            in.swiggy.android.analytics.interfaces.a aVar6 = contextualTriggerView.f68154e;
                            if (aVar6 != null) {
                                aVar6.k(bVar);
                            }
                        }
                        g gVar = contextualTriggerView.f68159j;
                        if (gVar != null) {
                            ((in.swiggy.android.composer.feature.settings.ui.e) gVar).b.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        return ContextualTriggerView.a(contextualTriggerView, aVar3);
                }
            }
        });
        final int i3 = 1;
        eVar.f41729c.f(new Function0(this) { // from class: in.swiggy.android.view.b
            public final /* synthetic */ ContextualTriggerView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                in.swiggy.android.contextualtriggerkit.models.a aVar3 = aVar;
                ContextualTriggerView contextualTriggerView = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.interfaces.a aVar4 = contextualTriggerView.f68155f;
                        if (aVar4 != null) {
                            String str = contextualTriggerView.f68153d;
                            String str2 = aVar3.f39072l;
                            ((in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) aVar4).a(str, str2, str2, aVar3.f39073m, aVar3.v);
                        }
                        in.swiggy.android.contextualtriggerkit.models.a aVar5 = (in.swiggy.android.contextualtriggerkit.models.a) contextualTriggerView.f68152c.f41728a.b;
                        if (aVar5 != null) {
                            String str3 = aVar5.f39072l;
                            String str4 = str3 == null ? "-" : str3;
                            TriggerReason triggerReason = aVar5.v;
                            String strP = triggerReason != null ? in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.P(triggerReason) : null;
                            String str5 = aVar5.f39073m;
                            in.swiggy.android.analytics.attribution.b bVar = new in.swiggy.android.analytics.attribution.b(contextualTriggerView.f68153d, (String) null, (String) null, "contextual_trigger", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str4, strP, null, null, str3 == null ? "null" : str3, str5 == null ? "null" : str5, null, null, null, 14595), 32);
                            in.swiggy.android.analytics.interfaces.a aVar6 = contextualTriggerView.f68154e;
                            if (aVar6 != null) {
                                aVar6.k(bVar);
                            }
                        }
                        g gVar = contextualTriggerView.f68159j;
                        if (gVar != null) {
                            ((in.swiggy.android.composer.feature.settings.ui.e) gVar).b.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        return ContextualTriggerView.a(contextualTriggerView, aVar3);
                }
            }
        });
        eVar.f41737k.f(z ? 54 : 28);
        eVar.f41736j.f(z ? 0 : 31);
    }

    public final void setDismissingListener(@NotNull Function0<Boolean> function0) {
        function0.getClass();
        this.f68158i = function0;
    }

    public final void setExpanded(boolean z) {
        this.f68151a.setValue(Boolean.valueOf(z));
    }

    public final void setIsInForeground(boolean z) {
        this.f68152c.f41735i.f(z && this.b != ContextualTriggerState.Dismissed);
    }

    public final void setOnStateChangeListener(Function1<? super ContextualTriggerState, Unit> function1) {
        if (function1 == null) {
            return;
        }
        this.f68157h = function1;
    }

    public final void setOnTriggerClickedListener(@NotNull g gVar) {
        gVar.getClass();
        this.f68159j = gVar;
    }

    public final void setScreenName(@NotNull String str) {
        str.getClass();
        this.f68153d = str;
    }

    public final void setStateChangeListener(Function1<? super ContextualTriggerState, Unit> function1) {
        this.f68157h = function1;
    }

    public final void setSwiggyEventHandler(@NotNull in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f68154e = aVar;
    }

    public final void setViewBinding(@NotNull in.swiggy.android.foodcommons.databinding.b bVar) {
        bVar.getClass();
        this.f68156g = bVar;
    }

    public final void setupWithRecyclerView(@NotNull RecyclerView recyclerView) {
        recyclerView.getClass();
        recyclerView.l(new u(this, 29));
    }
}
