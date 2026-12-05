package in.swiggy.android.menu.category;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.n;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.nestedCategory.model.b f55712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.nestedCategory.model.e f55713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f55714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f55716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f55717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f55718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f55719k = new ObservableField("");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ObservableField f55720l = new ObservableField("");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f55721m = new ObservableBoolean(false);
    public final ObservableBoolean n = new ObservableBoolean(false);
    public int o;
    public final Lazy p;
    public final Lazy q;
    public final ObservableBoolean r;
    public final Lazy s;
    public in.swiggy.android.listingkit.handlers.a t;
    public final int u;
    public final Lazy v;
    public String w;
    public final l x;

    /* JADX WARN: Type inference failed for: r1v16, types: [in.swiggy.android.menu.category.l] */
    public m(in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVar, in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        this.f55712d = bVar;
        this.f55713e = eVar;
        this.f55714f = arrayList;
        this.f55715g = z2;
        final int i2 = 0;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z4;
                int i3 = i2;
                int iIntValue = 0;
                m mVar = this.b;
                switch (i3) {
                    case 0:
                        SeparatorStyle separatorStyle = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10, null), null, 8, null);
                        in.swiggy.android.commons.utils.contextservice.c cVar = mVar.f55717i;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyle, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStylingA = mVar.f55712d.a();
                        if (headerStylingA == null) {
                            headerStylingA = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_med_emphasis", null, LabelFont.DlsBody1Medium, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = mVar.f55717i;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStylingA, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        in.swiggy.android.repositories.interfaces.b bVar2 = mVar.f55718j;
                        if (bVar2 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        if (StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("browsability_xp", "old_ui"), "new_ui", false) && mVar.f55712d.d()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar3 = mVar.f55717i;
                            if (cVar3 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            z4 = ((in.swiggy.android.commons.utils.contextservice.b) cVar3).H() ? false : true;
                        }
                        return Boolean.valueOf(z4);
                    case 3:
                        in.swiggy.android.mvvm.services.k kVar = mVar.f55716h;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        String string = kVar.getString(in.swiggy.android.menu.h.subcategory_count);
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVar3 = mVar.f55712d;
                        String strF = bVar3.f();
                        List listF = mVar.f55713e.b().f();
                        if (listF.isEmpty()) {
                            Integer numB = bVar3.b();
                            if (numB != null) {
                                iIntValue = numB.intValue();
                            }
                        } else {
                            iIntValue = listF.size();
                        }
                        return String.format(string, Arrays.copyOf(new Object[]{strF, String.valueOf(iIntValue)}, 2));
                    default:
                        ObservableBoolean observableBoolean = mVar.r;
                        if (!((Boolean) mVar.s.getF87262a()).booleanValue()) {
                            observableBoolean.f(!observableBoolean.b);
                            mVar.f55721m.f((observableBoolean.b || mVar.f55715g) ? false : true);
                            in.swiggy.android.listingkit.handlers.a aVar = mVar.t;
                            if (aVar != null) {
                                aVar.Q0(mVar.f55713e);
                            }
                        }
                        return Unit.f87273a;
                }
            }
        });
        final int i3 = 1;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z4;
                int i4 = i3;
                int iIntValue = 0;
                m mVar = this.b;
                switch (i4) {
                    case 0:
                        SeparatorStyle separatorStyle = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10, null), null, 8, null);
                        in.swiggy.android.commons.utils.contextservice.c cVar = mVar.f55717i;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyle, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStylingA = mVar.f55712d.a();
                        if (headerStylingA == null) {
                            headerStylingA = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_med_emphasis", null, LabelFont.DlsBody1Medium, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = mVar.f55717i;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStylingA, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        in.swiggy.android.repositories.interfaces.b bVar2 = mVar.f55718j;
                        if (bVar2 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        if (StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("browsability_xp", "old_ui"), "new_ui", false) && mVar.f55712d.d()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar3 = mVar.f55717i;
                            if (cVar3 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            z4 = ((in.swiggy.android.commons.utils.contextservice.b) cVar3).H() ? false : true;
                        }
                        return Boolean.valueOf(z4);
                    case 3:
                        in.swiggy.android.mvvm.services.k kVar = mVar.f55716h;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        String string = kVar.getString(in.swiggy.android.menu.h.subcategory_count);
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVar3 = mVar.f55712d;
                        String strF = bVar3.f();
                        List listF = mVar.f55713e.b().f();
                        if (listF.isEmpty()) {
                            Integer numB = bVar3.b();
                            if (numB != null) {
                                iIntValue = numB.intValue();
                            }
                        } else {
                            iIntValue = listF.size();
                        }
                        return String.format(string, Arrays.copyOf(new Object[]{strF, String.valueOf(iIntValue)}, 2));
                    default:
                        ObservableBoolean observableBoolean = mVar.r;
                        if (!((Boolean) mVar.s.getF87262a()).booleanValue()) {
                            observableBoolean.f(!observableBoolean.b);
                            mVar.f55721m.f((observableBoolean.b || mVar.f55715g) ? false : true);
                            in.swiggy.android.listingkit.handlers.a aVar = mVar.t;
                            if (aVar != null) {
                                aVar.Q0(mVar.f55713e);
                            }
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.r = new ObservableBoolean(z);
        final int i4 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z4;
                int i5 = i4;
                int iIntValue = 0;
                m mVar = this.b;
                switch (i5) {
                    case 0:
                        SeparatorStyle separatorStyle = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10, null), null, 8, null);
                        in.swiggy.android.commons.utils.contextservice.c cVar = mVar.f55717i;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyle, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStylingA = mVar.f55712d.a();
                        if (headerStylingA == null) {
                            headerStylingA = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_med_emphasis", null, LabelFont.DlsBody1Medium, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = mVar.f55717i;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStylingA, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        in.swiggy.android.repositories.interfaces.b bVar2 = mVar.f55718j;
                        if (bVar2 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        if (StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("browsability_xp", "old_ui"), "new_ui", false) && mVar.f55712d.d()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar3 = mVar.f55717i;
                            if (cVar3 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            z4 = ((in.swiggy.android.commons.utils.contextservice.b) cVar3).H() ? false : true;
                        }
                        return Boolean.valueOf(z4);
                    case 3:
                        in.swiggy.android.mvvm.services.k kVar = mVar.f55716h;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        String string = kVar.getString(in.swiggy.android.menu.h.subcategory_count);
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVar3 = mVar.f55712d;
                        String strF = bVar3.f();
                        List listF = mVar.f55713e.b().f();
                        if (listF.isEmpty()) {
                            Integer numB = bVar3.b();
                            if (numB != null) {
                                iIntValue = numB.intValue();
                            }
                        } else {
                            iIntValue = listF.size();
                        }
                        return String.format(string, Arrays.copyOf(new Object[]{strF, String.valueOf(iIntValue)}, 2));
                    default:
                        ObservableBoolean observableBoolean = mVar.r;
                        if (!((Boolean) mVar.s.getF87262a()).booleanValue()) {
                            observableBoolean.f(!observableBoolean.b);
                            mVar.f55721m.f((observableBoolean.b || mVar.f55715g) ? false : true);
                            in.swiggy.android.listingkit.handlers.a aVar = mVar.t;
                            if (aVar != null) {
                                aVar.Q0(mVar.f55713e);
                            }
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.u = z3 ? in.swiggy.android.dls.f.colorBackgroundSecondary : in.swiggy.android.dls.f.colorBackgroundPrimary;
        final int i5 = 3;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z4;
                int i6 = i5;
                int iIntValue = 0;
                m mVar = this.b;
                switch (i6) {
                    case 0:
                        SeparatorStyle separatorStyle = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10, null), null, 8, null);
                        in.swiggy.android.commons.utils.contextservice.c cVar = mVar.f55717i;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyle, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStylingA = mVar.f55712d.a();
                        if (headerStylingA == null) {
                            headerStylingA = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_med_emphasis", null, LabelFont.DlsBody1Medium, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = mVar.f55717i;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStylingA, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        in.swiggy.android.repositories.interfaces.b bVar2 = mVar.f55718j;
                        if (bVar2 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        if (StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("browsability_xp", "old_ui"), "new_ui", false) && mVar.f55712d.d()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar3 = mVar.f55717i;
                            if (cVar3 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            z4 = ((in.swiggy.android.commons.utils.contextservice.b) cVar3).H() ? false : true;
                        }
                        return Boolean.valueOf(z4);
                    case 3:
                        in.swiggy.android.mvvm.services.k kVar = mVar.f55716h;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        String string = kVar.getString(in.swiggy.android.menu.h.subcategory_count);
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVar3 = mVar.f55712d;
                        String strF = bVar3.f();
                        List listF = mVar.f55713e.b().f();
                        if (listF.isEmpty()) {
                            Integer numB = bVar3.b();
                            if (numB != null) {
                                iIntValue = numB.intValue();
                            }
                        } else {
                            iIntValue = listF.size();
                        }
                        return String.format(string, Arrays.copyOf(new Object[]{strF, String.valueOf(iIntValue)}, 2));
                    default:
                        ObservableBoolean observableBoolean = mVar.r;
                        if (!((Boolean) mVar.s.getF87262a()).booleanValue()) {
                            observableBoolean.f(!observableBoolean.b);
                            mVar.f55721m.f((observableBoolean.b || mVar.f55715g) ? false : true);
                            in.swiggy.android.listingkit.handlers.a aVar = mVar.t;
                            if (aVar != null) {
                                aVar.Q0(mVar.f55713e);
                            }
                        }
                        return Unit.f87273a;
                }
            }
        });
        final int i6 = 4;
        this.x = new Function0(this) { // from class: in.swiggy.android.menu.category.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z4;
                int i7 = i6;
                int iIntValue = 0;
                m mVar = this.b;
                switch (i7) {
                    case 0:
                        SeparatorStyle separatorStyle = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10, null), null, 8, null);
                        in.swiggy.android.commons.utils.contextservice.c cVar = mVar.f55717i;
                        if (cVar != null) {
                            return new in.swiggy.android.widget.commons.i(separatorStyle, cVar);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        HeaderStyling headerStylingA = mVar.f55712d.a();
                        if (headerStylingA == null) {
                            headerStylingA = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_med_emphasis", null, LabelFont.DlsBody1Medium, null, false, null, null, null, null, null, 4074, null);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = mVar.f55717i;
                        if (cVar2 != null) {
                            return new in.swiggy.android.widget.commons.b(headerStylingA, cVar2);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        in.swiggy.android.repositories.interfaces.b bVar2 = mVar.f55718j;
                        if (bVar2 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        if (StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("browsability_xp", "old_ui"), "new_ui", false) && mVar.f55712d.d()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar3 = mVar.f55717i;
                            if (cVar3 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            z4 = ((in.swiggy.android.commons.utils.contextservice.b) cVar3).H() ? false : true;
                        }
                        return Boolean.valueOf(z4);
                    case 3:
                        in.swiggy.android.mvvm.services.k kVar = mVar.f55716h;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        String string = kVar.getString(in.swiggy.android.menu.h.subcategory_count);
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVar3 = mVar.f55712d;
                        String strF = bVar3.f();
                        List listF = mVar.f55713e.b().f();
                        if (listF.isEmpty()) {
                            Integer numB = bVar3.b();
                            if (numB != null) {
                                iIntValue = numB.intValue();
                            }
                        } else {
                            iIntValue = listF.size();
                        }
                        return String.format(string, Arrays.copyOf(new Object[]{strF, String.valueOf(iIntValue)}, 2));
                    default:
                        ObservableBoolean observableBoolean = mVar.r;
                        if (!((Boolean) mVar.s.getF87262a()).booleanValue()) {
                            observableBoolean.f(!observableBoolean.b);
                            mVar.f55721m.f((observableBoolean.b || mVar.f55715g) ? false : true);
                            in.swiggy.android.listingkit.handlers.a aVar = mVar.t;
                            if (aVar != null) {
                                aVar.Q0(mVar.f55713e);
                            }
                        }
                        return Unit.f87273a;
                }
            }
        };
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.mvvm.services.k kVar = this.f55716h;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int i2 = in.swiggy.android.menu.h.menu_subcategory_header_content_description;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVar = this.f55712d;
        this.f55719k.f(kVar.d(i2, bVar.f(), bVar.b()));
        ObservableBoolean observableBoolean = this.r;
        final n[] nVarArr = {observableBoolean};
        this.f55720l = new ObservableField<String>(nVarArr) { // from class: in.swiggy.android.menu.category.MenuSubcategoryHeaderViewModel$setActionContentDescription$1
            @Override // androidx.databinding.ObservableField
            public final Object e() {
                m mVar = this.f55662c;
                boolean z = mVar.r.b;
                in.swiggy.android.mvvm.services.k kVar2 = mVar.f55716h;
                if (z) {
                    if (kVar2 != null) {
                        return kVar2.getString(in.swiggy.android.menu.h.action_menu_category_minimize_content_description);
                    }
                    Intrinsics.l("resourceService");
                    throw null;
                }
                if (kVar2 != null) {
                    return kVar2.getString(in.swiggy.android.menu.h.action_menu_category_expand_content_description);
                }
                Intrinsics.l("resourceService");
                throw null;
            }
        };
        this.f55721m.f((observableBoolean.b || this.f55715g) ? false : true);
    }
}
