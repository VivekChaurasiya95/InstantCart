package in.swiggy.android.mxn.instamart.pathways;

import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.j;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayData;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayItemColor;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayMasthead;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.apputils.interfaces.f {
    public boolean F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f59911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f59913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f59914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f59915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f59916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f59917j;
    public int n;
    public int t;
    public boolean u;
    public boolean v;
    public final in.swiggy.android.listingkit.f z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableArrayList f59918k = new ObservableArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f59919l = new ObservableInt(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f59920m = new ObservableField();
    public final ObservableField o = new ObservableField();
    public final ObservableFloat p = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    public final ObservableFloat q = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    public final ObservableBoolean r = new ObservableBoolean(false);
    public final ObservableInt s = new ObservableInt(0);
    public final ObservableBoolean w = new ObservableBoolean(false);
    public final ObservableBoolean x = new ObservableBoolean(true);
    public final ObservableBoolean y = new ObservableBoolean(true);
    public final ObservableBoolean A = new ObservableBoolean(false);
    public final ObservableInt B = new ObservableInt();
    public final ObservableBoolean C = new ObservableBoolean(false);
    public final ObservableBoolean D = new ObservableBoolean(true);
    public final ObservableInt E = new ObservableInt();
    public boolean G = true;

    public g(ArrayList arrayList, boolean z, boolean z2) {
        this.f59911d = arrayList;
        this.f59912e = z;
        this.f59913f = z2;
        this.z = new in.swiggy.android.listingkit.f((List) arrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void A2(Pair pair, int i2) {
        this.o.f(new Pair(pair.f87263a, Float.valueOf(((Number) pair.b).floatValue() + W3())));
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final int H2() {
        this.y.f(!this.v);
        return this.n;
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void Q1() {
        int i2 = this.f59919l.b;
        b4(i2);
        this.n = i2;
        this.s.f(this.t);
    }

    public final k R3() {
        k kVar = this.f59914g;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final d S3() {
        T t = this.f59918k.get(this.f59919l.b);
        t.getClass();
        return (d) t;
    }

    public final String T3() {
        PathwayMasthead backgroundMasthead = S3().f59898d.a().getBackgroundMasthead();
        String backgroundColor = backgroundMasthead != null ? backgroundMasthead.getBackgroundColor() : null;
        String selectedPathwayColor = S3().f59898d.a().getSelectedPathwayColor();
        this.C.f(true ^ (selectedPathwayColor == null || StringsKt.T(selectedPathwayColor)));
        this.B.f(selectedPathwayColor != null ? in.swiggy.android.foodcartcommons.services.c.N(selectedPathwayColor, 0) : 0);
        return backgroundColor;
    }

    public final void U3(String str) {
        in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar;
        PathwayData pathwayDataA;
        CTA cta;
        String link;
        if (str != null) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("pathwayPageType");
                in.swiggy.android.mvvm.base.a aVar2 = null;
                for (in.swiggy.android.mvvm.base.a aVar3 : this.f59911d) {
                    d dVar = aVar3 instanceof d ? (d) aVar3 : null;
                    if (dVar != null && (aVar = dVar.f59898d) != null && (pathwayDataA = aVar.a()) != null && (cta = pathwayDataA.getCta()) != null && (link = cta.getLink()) != null) {
                        if (StringsKt.K(link, "pathwayPageType=" + queryParameter, false)) {
                            aVar2 = aVar3;
                        }
                    }
                }
                d dVar2 = (d) aVar2;
                if (dVar2 != null) {
                    dVar2.R3();
                }
                n.w(ViewModelKt.getViewModelScope(this), null, null, new PathwaysGridViewModel$handleClickFromDeeplink$1$2(this, null), 3);
            } catch (Exception unused) {
            }
        }
    }

    public final void V3() {
        for (in.swiggy.android.mvvm.base.a aVar : this.f59918k) {
            aVar.getClass();
            d dVar = (d) aVar;
            if (dVar.A) {
                n.w(ViewModelKt.getViewModelScope(dVar), null, null, new PathwayItemViewModel$markTitleInvisble$1(dVar, null), 3);
            }
        }
    }

    public final float W3() {
        return -(this.f59919l.b != 0 ? R3().n(in.swiggy.android.commonsui.ui.g.dimen_14dp) : R3().n(in.swiggy.android.commonsui.ui.g.dimen_6dp));
    }

    public final void X3(String str) {
        this.E.f(str != null ? in.swiggy.android.foodcartcommons.services.c.N(str, 0) : 0);
    }

    public final void Y3() {
        this.A.f(true);
        for (in.swiggy.android.mvvm.base.a aVar : this.f59918k) {
            aVar.getClass();
            d dVar = (d) aVar;
            if (dVar.A) {
                n.w(ViewModelKt.getViewModelScope(dVar), null, null, new PathwayItemViewModel$checkForOnboardingAnimation$1(dVar, null), 3);
            }
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void Z(float f2) {
        Z3(f2);
    }

    public final void Z3(float f2) {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f59915h;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.q.f((-((((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() / 2) - f2)) + R3().n(in.swiggy.android.commonsui.ui.g.dimen_36dp));
    }

    public final void a4(d dVar, boolean z) {
        in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar = dVar.f59898d;
        boolean z2 = this.u;
        ObservableField observableField = this.f59920m;
        if (z2) {
            observableField.f(aVar.a().getBackgroundScrollMasthead().getLinearGradient());
            return;
        }
        if (!z) {
            PathwayMasthead backgroundMasthead = aVar.a().getBackgroundMasthead();
            observableField.f(backgroundMasthead != null ? backgroundMasthead.getBackgroundConfig() : null);
            return;
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b) observableField.b;
        observableField.f(null);
        if (bVar == null) {
            observableField.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b4(int i2) {
        l lVarU3;
        String strE;
        String strD;
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.f59918k;
        T t = observableArrayList.get(i2);
        t.getClass();
        d dVar = (d) t;
        this.G = (dVar.U3() == null || (lVarU3 = dVar.U3()) == null || (((strE = lVarU3.e()) == null || strE.length() == 0) && ((strD = lVarU3.d()) == null || strD.length() == 0))) ? false : true;
        PathwayItemColor pathwayItemColorT3 = dVar.T3();
        a4(dVar, this.G);
        for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
            aVar.getClass();
            d dVar2 = (d) aVar;
            PathwayItemColor pathwayItemColorT4 = dVar.T3();
            ObservableBoolean observableBoolean = dVar2.C;
            ObservableBoolean observableBoolean2 = dVar2.B;
            ObservableInt observableInt = dVar2.r;
            pathwayItemColorT4.getClass();
            ObservableBoolean observableBoolean3 = dVar2.p;
            ObservableInt observableInt2 = dVar2.f59900f;
            int i3 = observableInt2.b;
            int i4 = dVar2.f59899e;
            observableBoolean3.f(i3 == i4);
            int i5 = observableInt2.b;
            ObservableInt observableInt3 = dVar2.q;
            if (i5 == i4) {
                observableInt3.f(in.swiggy.android.foodcartcommons.services.c.N(pathwayItemColorT4.getSelectedTitleColor(), 0));
                if (dVar2.S3() == CreativeType.ICON) {
                    observableInt.f(in.swiggy.android.foodcartcommons.services.c.N(pathwayItemColorT4.getSelectedTitleColor(), 0));
                }
                observableBoolean2.f(dVar2.S3() == CreativeType.LOTTIE);
                observableBoolean.f(false);
            } else {
                observableInt3.f(in.swiggy.android.foodcartcommons.services.c.N(pathwayItemColorT4.getUnselectedTitleColor(), 0));
                if (dVar2.S3() == CreativeType.ICON) {
                    observableInt.f(in.swiggy.android.foodcartcommons.services.c.N(pathwayItemColorT4.getUnselectedTitleColor(), 0));
                }
                CreativeType creativeTypeS3 = dVar2.S3();
                CreativeType creativeType = CreativeType.LOTTIE;
                observableBoolean2.f(creativeTypeS3 == creativeType);
                observableBoolean.f(dVar2.S3() == creativeType);
            }
        }
        X3(pathwayItemColorT3.getSelectedTitleColor());
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f59912e) {
            this.x.f(false);
            this.y.f(false);
            this.v = true;
            n.w(ViewModelKt.getViewModelScope(this), null, null, new PathwaysGridViewModel$init$1(this, null), 3);
            this.w.f(true ^ this.f59913f);
        }
        b4(0);
        if (this.f59913f) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new PathwaysGridViewModel$init$2(this, null), 3);
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void v1() {
        this.r.f(true);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new PathwaysGridViewModel$onCompletePositionAnimation$1(this, null), 3);
    }
}
