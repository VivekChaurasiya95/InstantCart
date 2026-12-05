package in.swiggy.android.mxn.feature.home.timebound;

import com.google.gson.JsonSyntaxException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59054a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f59058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f59060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f59061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f59063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f59064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.swiggy.mxn_kit.common.d f59065m;
    public final Lazy n;

    public c(in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.a aVar, String str, int i2, GridLayout gridLayout, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar2, String str2, p pVar, String str3) {
        str.getClass();
        gridLayout.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        str2.getClass();
        pVar.getClass();
        this.f59054a = str;
        this.b = i2;
        this.f59055c = cVar;
        this.f59056d = aVar2;
        this.f59057e = str2;
        this.f59058f = pVar;
        this.f59059g = str3;
        this.f59064l = new ArrayList();
        this.f59065m = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, aVar.getStyle().getWidth(), aVar.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        this.n = LazyKt.lazy(new x(this, 13));
    }

    public static String a(in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c cVar) {
        try {
            String strC = m.t().c(p0.g(new Pair("Icon_size", cVar.b()), new Pair("offer_title", cVar.a().d()), new Pair("Description", cVar.a().a()), new Pair("imageId", cVar.a().e()), new Pair("validity", cVar.a().c())));
            strC.getClass();
            return strC;
        } catch (JsonSyntaxException e2) {
            w.g(e2.getMessage());
            return "-";
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f59063k;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f59064l;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59061i;
    }
}
