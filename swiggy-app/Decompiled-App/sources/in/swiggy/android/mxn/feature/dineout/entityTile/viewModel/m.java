package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import android.content.Context;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.widget.commons.d f58551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.widget.commons.d f58552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.widget.commons.d f58553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.widget.commons.d f58554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f58555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f58556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThemeType f58557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f58558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f58559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Padding f58560m;
    public final ObservableInt n;
    public final int o;
    public final int p;
    public final ObservableInt q;

    public m(in.swiggy.android.widget.commons.d dVar, in.swiggy.android.widget.commons.d dVar2, in.swiggy.android.widget.commons.d dVar3, in.swiggy.android.widget.commons.d dVar4, int i2, GridLayout gridLayout, String str, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        ContainerStyle containerStyle;
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        ThemeType themeType;
        dVar.getClass();
        dVar2.getClass();
        dVar3.getClass();
        dVar4.getClass();
        str.getClass();
        businessLine.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f58551d = dVar;
        this.f58552e = dVar2;
        this.f58553f = dVar3;
        this.f58554g = dVar4;
        this.f58555h = i2;
        this.f58556i = cVar;
        this.f58557j = (gridLayout == null || (widgetTheme = gridLayout.getWidgetTheme()) == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? ThemeType.THEME_TYPE_DARK : themeType;
        float itemSpacing = gridLayout != null ? gridLayout.getItemSpacing() : 16.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.f58558k = com.google.android.play.core.appupdate.b.Q(itemSpacing, context);
        this.f58559l = new ObservableField(Integer.valueOf(com.facebook.appevents.internal.e.Q(gridLayout != null ? gridLayout.getBackgroundColor() : null, kVar.a(in.swiggy.android.mxn.h.container_with_element_default_bg))));
        Padding padding = (gridLayout == null || (containerStyle = gridLayout.getContainerStyle()) == null || (padding = containerStyle.getContainerPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        this.f58560m = padding;
        this.n = new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, context));
        this.o = com.google.android.play.core.appupdate.b.Q(padding.getLeft(), context);
        this.p = com.google.android.play.core.appupdate.b.Q(padding.getRight(), context);
        this.q = new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, context));
    }

    public final boolean R3() {
        List listW0 = CollectionsKt.w0(a0.j(this.f58551d, this.f58552e, this.f58553f, this.f58554g), this.f58555h);
        if ((listW0 instanceof Collection) && listW0.isEmpty()) {
            return false;
        }
        Iterator it = listW0.iterator();
        while (it.hasNext()) {
            if (((in.swiggy.android.widget.commons.d) it.next()).isFakeItem()) {
                return true;
            }
        }
        return false;
    }

    public final void S3(boolean z) {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f58556i;
        in.swiggy.android.discovery.b.z(this.q, z ? com.google.android.play.core.appupdate.b.Q(this.f58560m.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a) : com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return this.f58557j;
    }
}
