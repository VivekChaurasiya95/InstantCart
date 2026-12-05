package in.swiggy.android.feature.search.nextquery;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.base.b;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mvvm.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f50461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.searchpagecommons.interfaces.a f50462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f50463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f50464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f50466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f50467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f50468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.presearchquery.model.b f50469m;
    public final ObservableArrayList n;
    public final ObservableField o;
    public final ObservableField p;

    public a(k kVar, in.swiggy.android.searchpagecommons.interfaces.a aVar, String str, BusinessLine businessLine) {
        aVar.getClass();
        this.f50461e = kVar;
        this.f50462f = aVar;
        this.f50463g = str;
        this.f50464h = businessLine;
        this.n = new ObservableArrayList();
        this.o = new ObservableField("");
        this.p = new ObservableField("");
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        c cVar = this.f50467k;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        float f2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).v().a().b;
        c cVar2 = this.f50467k;
        if (cVar2 != null) {
            this.f50468l = (f2 / ((in.swiggy.android.commons.utils.contextservice.b) cVar2).t()) - 32.0f;
        } else {
            Intrinsics.l("contextService");
            throw null;
        }
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50465i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }
}
