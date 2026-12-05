package in.swiggy.android.mxn.feature.home.offer;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f58977a;
    public final SwiggyOneInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f58981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f58983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f58984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WidgetVariant f58985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f58986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BusinessLine f58987l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f58988m;
    public int n;
    public int o;
    public dagger.b p;
    public final ArrayList q;

    public b(List list, SwiggyOneInfo swiggyOneInfo, String str, int i2, int i3, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, p pVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, io.reactivex.internal.disposables.a aVar2, WidgetVariant widgetVariant, String str3, BusinessLine businessLine, Function0 function0) {
        list.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        pVar.getClass();
        aVar.getClass();
        str2.getClass();
        aVar2.getClass();
        businessLine.getClass();
        this.f58977a = list;
        this.b = swiggyOneInfo;
        this.f58978c = str;
        this.f58979d = i2;
        this.f58980e = i3;
        this.f58981f = pVar;
        this.f58982g = aVar;
        this.f58983h = str2;
        this.f58984i = aVar2;
        this.f58985j = widgetVariant;
        this.f58986k = str3;
        this.f58987l = businessLine;
        this.f58988m = function0;
        this.q = new ArrayList();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.o;
    }
}
