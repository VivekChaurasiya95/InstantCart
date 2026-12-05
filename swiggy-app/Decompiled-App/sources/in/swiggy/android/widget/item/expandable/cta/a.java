package in.swiggy.android.widget.item.expandable.cta;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import com.google.android.material.shape.m;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.android.widget.item.label.d;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends d implements in.swiggy.android.searchresultskit.interfaces.a, in.swiggy.android.widget.item.expandable.cta.kit.a {
    public final ArrayList I;
    public final in.swiggy.android.analytics.interfaces.a J;
    public final AnalyticsData K;
    public Function1 L;
    public final String M;
    public final ObservableField N;
    public final ObservableFloat O;
    public final ObservableFloat P;
    public final ObservableFloat Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.android.tejas.feature.listing.collection.model.d dVar, k kVar, c cVar, in.swiggy.android.mvvm.services.k kVar2, ThemeType themeType, ArrayList arrayList, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData) {
        super(dVar.a().b(), kVar, cVar, kVar2, themeType, aVar, analyticsData, null, false);
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        themeType.getClass();
        aVar.getClass();
        this.I = arrayList;
        this.J = aVar;
        this.K = analyticsData;
        this.L = new b0(21);
        this.M = "";
        this.N = new ObservableField();
        this.O = new ObservableFloat(b.DEFAULT_ASPECT_RATIO);
        this.P = new ObservableFloat(b.DEFAULT_ASPECT_RATIO);
        this.Q = new ObservableFloat(b.DEFAULT_ASPECT_RATIO);
    }

    @Override // in.swiggy.android.widget.item.label.d
    public final String F0() {
        return this.M;
    }

    @Override // in.swiggy.android.widget.item.label.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        n();
    }

    @Override // in.swiggy.android.widget.item.label.d, in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.J;
    }

    @Override // in.swiggy.android.widget.item.label.d, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.K;
    }

    @Override // in.swiggy.android.widget.item.label.d, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        this.L.invoke(this.I);
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.a
    public final void q0(boolean z, boolean z2) {
        m mVar = new m();
        int i2 = g.dimen_8dp;
        in.swiggy.android.mvvm.services.k kVar = this.f74483c;
        float fS = kVar.s(i2);
        float fS2 = kVar.s(g.dimen_24dp);
        if (z) {
            mVar.h(fS2);
            mVar.j(fS2, 0);
            this.P.f(fS);
        }
        if (z2) {
            mVar.d(fS2);
            mVar.f(fS2);
        }
        this.N.f(mVar.a());
    }
}
