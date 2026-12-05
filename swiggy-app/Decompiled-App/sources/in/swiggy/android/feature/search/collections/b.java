package in.swiggy.android.feature.search.collections;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import androidx.compose.ui.text.android.style.l;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.collection.model.b f50189a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f50191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f50192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f50193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SpannableStringBuilder f50194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f50195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f50196i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f50197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f50198k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f50199l;

    public b(in.swiggy.android.tejas.feature.listing.collection.model.b bVar, AnalyticsData analyticsData) {
        bVar.getClass();
        this.f50189a = bVar;
        this.b = analyticsData;
        this.f50194g = new SpannableStringBuilder();
        final int i2 = 0;
        this.f50195h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.collection.model.b bVar3 = bVar2.f50189a;
                        SpannableStringBuilder spannableStringBuilder = bVar2.f50194g;
                        String strC = bVar3.a().c();
                        String strF = p.f(bVar3.a().b());
                        if (strF == null) {
                            strF = "{{";
                        }
                        String strF2 = p.f(bVar3.a().a());
                        if (strF2 == null) {
                            strF2 = "}}";
                        }
                        for (h hVar : in.swiggy.android.tejas.utils.g.c(gVar, strC, strF, strF2)) {
                            int length = spannableStringBuilder.length();
                            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                                in.swiggy.android.commonsui.view.fonts.d dVar = bVar2.f50193f;
                                if (dVar == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar.a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                                in.swiggy.android.commonsui.view.fonts.d dVar2 = bVar2.f50193f;
                                if (dVar2 == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar2.a(Font.Bold), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            } else {
                                spannableStringBuilder.append((CharSequence) hVar.a());
                                in.swiggy.android.commonsui.view.fonts.d dVar3 = bVar2.f50193f;
                                if (dVar3 == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar3.a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = bVar2.f50192e;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) in.swiggy.android.utils.k.d(18.0f, cVar)), length, spannableStringBuilder.length(), 18);
                        }
                        return spannableStringBuilder;
                    case 1:
                        return new ObservableInt(bVar2.a().n(in.swiggy.android.commonsui.ui.g.dimen_28dp));
                    default:
                        return new ObservableInt(bVar2.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp));
                }
            }
        });
        final int i3 = 1;
        this.f50196i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.collection.model.b bVar3 = bVar2.f50189a;
                        SpannableStringBuilder spannableStringBuilder = bVar2.f50194g;
                        String strC = bVar3.a().c();
                        String strF = p.f(bVar3.a().b());
                        if (strF == null) {
                            strF = "{{";
                        }
                        String strF2 = p.f(bVar3.a().a());
                        if (strF2 == null) {
                            strF2 = "}}";
                        }
                        for (h hVar : in.swiggy.android.tejas.utils.g.c(gVar, strC, strF, strF2)) {
                            int length = spannableStringBuilder.length();
                            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                                in.swiggy.android.commonsui.view.fonts.d dVar = bVar2.f50193f;
                                if (dVar == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar.a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                                in.swiggy.android.commonsui.view.fonts.d dVar2 = bVar2.f50193f;
                                if (dVar2 == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar2.a(Font.Bold), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            } else {
                                spannableStringBuilder.append((CharSequence) hVar.a());
                                in.swiggy.android.commonsui.view.fonts.d dVar3 = bVar2.f50193f;
                                if (dVar3 == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar3.a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = bVar2.f50192e;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) in.swiggy.android.utils.k.d(18.0f, cVar)), length, spannableStringBuilder.length(), 18);
                        }
                        return spannableStringBuilder;
                    case 1:
                        return new ObservableInt(bVar2.a().n(in.swiggy.android.commonsui.ui.g.dimen_28dp));
                    default:
                        return new ObservableInt(bVar2.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp));
                }
            }
        });
        final int i4 = 2;
        this.f50197j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar2 = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.collection.model.b bVar3 = bVar2.f50189a;
                        SpannableStringBuilder spannableStringBuilder = bVar2.f50194g;
                        String strC = bVar3.a().c();
                        String strF = p.f(bVar3.a().b());
                        if (strF == null) {
                            strF = "{{";
                        }
                        String strF2 = p.f(bVar3.a().a());
                        if (strF2 == null) {
                            strF2 = "}}";
                        }
                        for (h hVar : in.swiggy.android.tejas.utils.g.c(gVar, strC, strF, strF2)) {
                            int length = spannableStringBuilder.length();
                            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                                in.swiggy.android.commonsui.view.fonts.d dVar = bVar2.f50193f;
                                if (dVar == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar.a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                                in.swiggy.android.commonsui.view.fonts.d dVar2 = bVar2.f50193f;
                                if (dVar2 == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar2.a(Font.Bold), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            } else {
                                spannableStringBuilder.append((CharSequence) hVar.a());
                                in.swiggy.android.commonsui.view.fonts.d dVar3 = bVar2.f50193f;
                                if (dVar3 == null) {
                                    Intrinsics.l("fontService");
                                    throw null;
                                }
                                spannableStringBuilder.setSpan(new l(dVar3.a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(bVar2.a().a(in.swiggy.android.commonsui.ui.f.blackGrape90)), length, spannableStringBuilder.length(), 18);
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = bVar2.f50192e;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) in.swiggy.android.utils.k.d(18.0f, cVar)), length, spannableStringBuilder.length(), 18);
                        }
                        return spannableStringBuilder;
                    case 1:
                        return new ObservableInt(bVar2.a().n(in.swiggy.android.commonsui.ui.g.dimen_28dp));
                    default:
                        return new ObservableInt(bVar2.a().n(in.swiggy.android.commonsui.ui.g.dimen_6dp));
                }
            }
        });
        this.f50198k = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(11));
        this.f50199l = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(12));
    }

    public final k a() {
        k kVar = this.f50191d;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50190c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }
}
