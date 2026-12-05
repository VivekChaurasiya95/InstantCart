package in.swiggy.android.feature.print.viewmodels;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends in.swiggy.android.mvvm.aarch.a {
    public final Lazy A;
    public final y B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.print.b f49857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.f f49858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.print.c f49859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.feature.print.d f49860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f49861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.imCart.y f49862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f49863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.b f49864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.b f49865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f49866m;
    public in.swiggy.android.commons.utils.a n;
    public dagger.a o;
    public dagger.a p;
    public dagger.a q;
    public final ObservableArrayList r;
    public final ObservableBoolean s;
    public String t;
    public boolean u;
    public boolean v;
    public r w;
    public v x;
    public io.reactivex.disposables.a y;
    public final Lazy z;

    public z(in.swiggy.android.feature.print.b bVar, androidx.constraintlayout.core.motion.utils.f fVar, in.swiggy.android.feature.print.c cVar, in.swiggy.android.feature.print.d dVar) {
        bVar.getClass();
        cVar.getClass();
        this.f49857d = bVar;
        this.f49858e = fVar;
        this.f49859f = cVar;
        this.f49860g = dVar;
        this.r = new ObservableArrayList();
        this.s = new ObservableBoolean();
        this.t = "";
        this.z = LazyKt.lazy(new x(this, 0));
        this.A = LazyKt.lazy(new x(this, 1));
        this.B = new y(this);
    }

    public static /* synthetic */ Object S3(z zVar, Collection collection, SuspendLambda suspendLambda, int i2) {
        if ((i2 & 1) != 0) {
            collection = null;
        }
        return zVar.R3(collection, null, null, suspendLambda);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object R3(Collection collection, g gVar, g gVar2, ContinuationImpl continuationImpl) throws Throwable {
        PrintPreviewFragmentViewModel$fetchDataAndUpdateUI$1 printPreviewFragmentViewModel$fetchDataAndUpdateUI$1;
        g gVar3;
        g gVar4;
        Throwable th;
        Collection collection2 = collection;
        if (continuationImpl instanceof PrintPreviewFragmentViewModel$fetchDataAndUpdateUI$1) {
            printPreviewFragmentViewModel$fetchDataAndUpdateUI$1 = (PrintPreviewFragmentViewModel$fetchDataAndUpdateUI$1) continuationImpl;
            int i2 = printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49759f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49759f = i2 - Integer.MIN_VALUE;
            } else {
                printPreviewFragmentViewModel$fetchDataAndUpdateUI$1 = new PrintPreviewFragmentViewModel$fetchDataAndUpdateUI$1(this, continuationImpl);
            }
        } else {
            printPreviewFragmentViewModel$fetchDataAndUpdateUI$1 = new PrintPreviewFragmentViewModel$fetchDataAndUpdateUI$1(this, continuationImpl);
        }
        Object objW = printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49757d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49759f;
        Throwable th2 = null;
        final int i4 = 0;
        in.swiggy.android.feature.print.c cVar = this.f49859f;
        if (i3 == 0) {
            kotlin.l.b(objW);
            j0 j0VarA = cVar.a(ViewModelKt.getViewModelScope(this), cVar.b(!(collection2 == null || collection2.isEmpty()) || this.u, collection2));
            printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49755a = collection2;
            printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.b = gVar;
            gVar3 = gVar2;
            printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49756c = gVar3;
            printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49759f = 1;
            objW = j0VarA.w(printPreviewFragmentViewModel$fetchDataAndUpdateUI$1);
            if (objW == coroutineSingletons) {
                return coroutineSingletons;
            }
            gVar4 = gVar;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g gVar5 = printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49756c;
            gVar4 = printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.b;
            Collection collection3 = printPreviewFragmentViewModel$fetchDataAndUpdateUI$1.f49755a;
            kotlin.l.b(objW);
            gVar3 = gVar5;
            collection2 = collection3;
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objW;
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        ObservableBoolean observableBoolean = this.s;
        ObservableArrayList observableArrayList = this.r;
        y yVar = this.B;
        if (z) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            if (!this.v) {
                this.v = true;
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                dagger.a aVar = this.f49866m;
                if (aVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "print", p0.i(new Pair("storeId", ((in.swiggy.android.instamart.repository.k) aVar.get()).d()))));
            }
            for (ListingCardEntity listingCardEntity : ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i()) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.print.data.v) {
                    if (cVar.f49717d == null || this.u) {
                        observableArrayList.clear();
                        if (this.w == null) {
                            dagger.a aVar2 = this.o;
                            if (aVar2 == null) {
                                Throwable th3 = th2;
                                Intrinsics.l("printActionImpl");
                                throw th3;
                            }
                            androidx.constraintlayout.core.motion.utils.f fVar2 = this.f49858e;
                            r rVar = new r(fVar2, cVar, yVar, aVar2);
                            this.w = rVar;
                            th = th2;
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f49863j;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw th;
                            }
                            v vVar = new v(fVar2, rVar, cVar2, V3());
                            String str = this.t;
                            str.getClass();
                            vVar.f49849j = str;
                            this.x = vVar;
                        } else {
                            th = th2;
                        }
                        v vVar2 = this.x;
                        if (vVar2 == null) {
                            Intrinsics.l("docPreviewContainerVm");
                            throw th;
                        }
                        r rVar2 = this.w;
                        if (rVar2 == null) {
                            Intrinsics.l("controllerContainerVm");
                            throw th;
                        }
                        observableArrayList.addAll(kotlin.collections.a0.j(vVar2, rVar2));
                    } else {
                        th = th2;
                    }
                    cVar.e(((in.swiggy.android.tejas.print.data.v) listingCardEntity).a().a());
                    in.swiggy.android.feature.print.model.k kVar = cVar.f49717d;
                    if (kVar != null) {
                        yVar.i1(kVar);
                    }
                } else {
                    th = th2;
                    if (listingCardEntity instanceof in.swiggy.android.tejas.print.data.b) {
                        p pVarU3 = U3();
                        in.swiggy.android.tejas.print.data.a aVarA = ((in.swiggy.android.tejas.print.data.b) listingCardEntity).a();
                        pVarU3.getClass();
                        aVarA.getClass();
                        pVarU3.f49828m.f(aVarA.a());
                        pVarU3.n.f(aVarA.b());
                    }
                }
                th2 = th;
            }
            this.u = false;
            observableBoolean.f(true);
            if (gVar4 != null) {
                gVar4.invoke();
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            if (collection2 != null) {
                cVar.c(collection2);
            }
            if (cVar.f49719f.size() > 0) {
                in.swiggy.android.tejas.g gVar6 = (in.swiggy.android.tejas.g) fVar;
                if (this.x == null && this.w == null) {
                    observableBoolean.f(false);
                    in.swiggy.android.tejas.commons.error.s sVarA = gVar6.a();
                    in.swiggy.android.viewmodelfactoryutils.d dVarD = sVarA instanceof in.swiggy.android.tejas.commons.error.j ? null : ((in.swiggy.android.viewmodelfactoryutils.error.j) this.z.getF87262a()).d(sVarA, new in.swiggy.android.logging.error.a("store-menu-print-customize-instamart", "mReferrer", null), gVar6.c());
                    if (dVarD != null) {
                        observableArrayList.clear();
                        observableArrayList.add(dVarD);
                    }
                } else {
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f49863j;
                    if (cVar3 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    boolean zJ = ((in.swiggy.android.commons.utils.contextservice.b) cVar3).J();
                    dagger.a aVar3 = this.o;
                    if (zJ) {
                        if (aVar3 == null) {
                            Intrinsics.l("printActionImpl");
                            throw null;
                        }
                        final in.swiggy.android.feature.print.b bVar2 = (in.swiggy.android.feature.print.b) aVar3.get();
                        bVar2.e(V3().getString(in.swiggy.android.print.v.something_went_wrong_exclamation), V3().getString(in.swiggy.android.print.v.ours_best_minds_are_on_this), V3().getString(in.swiggy.android.print.v.retry), V3().getString(in.swiggy.android.commonsui.ui.n.go_back), new Function1(this) { // from class: in.swiggy.android.feature.print.viewmodels.w
                            public final /* synthetic */ z b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i5 = i4;
                                z zVar = this.b;
                                DialogFragment dialogFragment = (DialogFragment) obj;
                                switch (i5) {
                                    case 0:
                                        dialogFragment.getClass();
                                        zVar.Y3();
                                        in.swiggy.android.feature.print.b bVar3 = bVar2;
                                        bVar3.getClass();
                                        in.swiggy.android.feature.print.b.d(bVar3, EventType.CLICK, "store-menu-print-customize-instamart", "click-error-cta", p0.g(new Pair("errorType", "server error"), new Pair(EntityTileTextContainer.TITLE, zVar.V3().getString(in.swiggy.android.print.v.something_went_wrong_exclamation)), new Pair("action", zVar.V3().getString(in.swiggy.android.print.v.retry))), 8);
                                        break;
                                    default:
                                        dialogFragment.getClass();
                                        zVar.f49857d.a();
                                        in.swiggy.android.feature.print.b.d(bVar2, EventType.CLICK, "store-menu-print-customize-instamart", "click-error-cta", p0.g(new Pair("errorType", AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE), new Pair(EntityTileTextContainer.TITLE, zVar.V3().getString(in.swiggy.android.print.v.you_re_offline))), 8);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }, new in.swiggy.android.feature.home.b(9, this, bVar2));
                        in.swiggy.android.feature.print.b.d(bVar2, EventType.IMPRESSION, "store-menu-print-customize-instamart", "impression-error-popup", p0.g(new Pair("errorType", "server error"), new Pair(EntityTileTextContainer.TITLE, V3().getString(in.swiggy.android.print.v.something_went_wrong_exclamation))), 8);
                    } else {
                        if (aVar3 == null) {
                            Intrinsics.l("printActionImpl");
                            throw null;
                        }
                        final in.swiggy.android.feature.print.b bVar3 = (in.swiggy.android.feature.print.b) aVar3.get();
                        bVar3.getClass();
                        final int i5 = 1;
                        bVar3.e(V3().getString(in.swiggy.android.print.v.you_re_offline), V3().getString(in.swiggy.android.print.v.looks_like_no_internet), V3().getString(in.swiggy.android.commonsui.ui.n.go_back), null, new Function1(this) { // from class: in.swiggy.android.feature.print.viewmodels.w
                            public final /* synthetic */ z b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i6 = i5;
                                z zVar = this.b;
                                DialogFragment dialogFragment = (DialogFragment) obj;
                                switch (i6) {
                                    case 0:
                                        dialogFragment.getClass();
                                        zVar.Y3();
                                        in.swiggy.android.feature.print.b bVar4 = bVar3;
                                        bVar4.getClass();
                                        in.swiggy.android.feature.print.b.d(bVar4, EventType.CLICK, "store-menu-print-customize-instamart", "click-error-cta", p0.g(new Pair("errorType", "server error"), new Pair(EntityTileTextContainer.TITLE, zVar.V3().getString(in.swiggy.android.print.v.something_went_wrong_exclamation)), new Pair("action", zVar.V3().getString(in.swiggy.android.print.v.retry))), 8);
                                        break;
                                    default:
                                        dialogFragment.getClass();
                                        zVar.f49857d.a();
                                        in.swiggy.android.feature.print.b.d(bVar3, EventType.CLICK, "store-menu-print-customize-instamart", "click-error-cta", p0.g(new Pair("errorType", AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE), new Pair(EntityTileTextContainer.TITLE, zVar.V3().getString(in.swiggy.android.print.v.you_re_offline))), 8);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }, null);
                        in.swiggy.android.feature.print.b.d(bVar3, EventType.IMPRESSION, "store-menu-print-customize-instamart", "impression-error-popup", p0.g(new Pair("errorType", AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE), new Pair(EntityTileTextContainer.TITLE, V3().getString(in.swiggy.android.print.v.you_re_offline))), 8);
                    }
                }
                yVar.onError();
            }
            this.u = true;
            if (gVar3 != null) {
                gVar3.invoke();
            }
        }
        return Unit.f87273a;
    }

    public final q0 T3() {
        String string = V3().getString(in.swiggy.android.print.v.add_documents);
        String string2 = V3().getString(in.swiggy.android.print.v.add_documents);
        PrintPreviewFragmentViewModel$addDocBtnStateModel$1 printPreviewFragmentViewModel$addDocBtnStateModel$1 = new PrintPreviewFragmentViewModel$addDocBtnStateModel$1(0, this, z.class, "onClickAddNewDocument", "onClickAddNewDocument()V", 0);
        in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.n;
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.commons.utils.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        return kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a(string, string2, printPreviewFragmentViewModel$addDocBtnStateModel$1, oVar, in.swiggy.android.dls.compose.superbutton.l.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, null, null, fVar, businessLine, null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 108416));
    }

    public final p U3() {
        return (p) this.A.getF87262a();
    }

    public final in.swiggy.android.mvvm.services.k V3() {
        in.swiggy.android.mvvm.services.k kVar = this.f49861h;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void W3() {
        List list;
        in.swiggy.android.imCart.y yVar = this.f49862i;
        if (yVar == null) {
            Intrinsics.l("imCart");
            throw null;
        }
        e0 cart = yVar.getCart();
        in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
        int i2 = 1;
        boolean z = false;
        if (c0Var != null && (list = c0Var.f52017a.b) != null) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (in.swiggy.android.widget.list.label.di.a.A(((in.swiggy.android.imCart.data.l) it.next()).f52278g)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        EventType eventType = EventType.CLICK;
        in.swiggy.android.feature.print.b bVar = this.f49857d;
        in.swiggy.android.feature.print.b.d(bVar, eventType, "store-menu-print-customize-instamart", "click-leave", null, 24);
        String string = V3().getString(in.swiggy.android.print.v.yes_leave);
        String string2 = V3().getString(in.swiggy.android.print.v.cancel);
        String string3 = V3().getString(in.swiggy.android.print.v.are_you_sure);
        bVar.e(string3, z ? V3().getString(in.swiggy.android.print.v.warning_while_cart_have_print_items) : V3().getString(in.swiggy.android.print.v.warning_while_uploading_doc), string, string2, new o(bVar, string, string3, i2), new f(bVar, string2, string3, i2));
        in.swiggy.android.feature.print.b.d(bVar, EventType.IMPRESSION, "store-menu-print-customize-instamart", "impression-leave-reconfirm", null, 24);
    }

    public final void X3(ArrayList arrayList) {
        String strB;
        ArrayList<DocumentMetaInfo> arrayListS = CollectionsKt.S(arrayList);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListS, 10));
        for (DocumentMetaInfo documentMetaInfo : arrayListS) {
            this.f49860g.getClass();
            arrayList2.add(in.swiggy.android.feature.print.d.a(documentMetaInfo));
        }
        Collection collectionValues = this.f49859f.f49719f.values();
        collectionValues.getClass();
        ArrayList arrayList3 = new ArrayList(collectionValues);
        arrayList3.addAll(arrayList2);
        in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) CollectionsKt.W(0, arrayList2);
        if (aVar == null || (strB = aVar.b()) == null) {
            strB = "";
        }
        this.t = strB;
        v vVar = this.x;
        if (vVar != null) {
            vVar.f49849j = strB;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new PrintPreviewFragmentViewModel$onDocumentValidated$1(this, arrayList3, null), 3);
    }

    public final void Y3() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new PrintPreviewFragmentViewModel$reInitViewData$1(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        ?? arrayList;
        in.swiggy.android.tejas.feature.print.a aVarA;
        Bundle bundle = this.f57508a;
        if (bundle == null || (string = bundle.getString("docId")) == null) {
            string = "";
        }
        this.t = string;
        Bundle bundle2 = this.f57508a;
        ArrayList<DocumentMetaInfo> parcelableArrayList = bundle2 != null ? bundle2.getParcelableArrayList("extra_validated_document") : null;
        if (parcelableArrayList != null) {
            arrayList = new ArrayList();
            for (DocumentMetaInfo documentMetaInfo : parcelableArrayList) {
                if (documentMetaInfo != null) {
                    this.f49860g.getClass();
                    aVarA = in.swiggy.android.feature.print.d.a(documentMetaInfo);
                } else {
                    aVarA = null;
                }
                if (aVarA != null) {
                    arrayList.add(aVarA);
                }
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new PrintPreviewFragmentViewModel$init$1(this, arrayList, null), 3);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        io.reactivex.disposables.a aVar = this.y;
        if (aVar != null) {
            aVar.dispose();
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.z.getF87262a()).a();
    }
}
