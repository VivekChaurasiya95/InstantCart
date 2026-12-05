package in.swiggy.android.feature.search;

import android.view.View;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f50439a;

    public l(m mVar) {
        this.f50439a = mVar;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        ObservableField observableField;
        in.swiggy.android.feature.search.facets.f fVar;
        m mVar = this.f50439a;
        mVar.f50443e.i();
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        e0 e0Var = mVar.b;
        if (iB1 > e0Var.F2 + 1 || (observableField = e0Var.w2) == null || (fVar = (in.swiggy.android.feature.search.facets.f) observableField.b) == null) {
            return;
        }
        fVar.B1(true);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:200:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:203:0x0305  */
    /* JADX WARN: Code duplicated, block: B:209:0x031f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x0321  */
    /* JADX WARN: Code duplicated, block: B:220:0x0343  */
    /* JADX WARN: Code duplicated, block: B:223:0x034a  */
    /* JADX WARN: Code duplicated, block: B:225:0x034f  */
    /* JADX WARN: Code duplicated, block: B:227:0x035e  */
    /* JADX WARN: Code duplicated, block: B:231:0x036c  */
    /* JADX WARN: Code duplicated, block: B:235:0x037b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0384  */
    /* JADX WARN: Code duplicated, block: B:95:0x0150  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) throws Throwable {
        Throwable th;
        int i4;
        int i5;
        boolean z;
        LinearLayoutManager linearLayoutManager;
        int i6;
        int i7;
        int i8;
        in.swiggy.android.feature.search.facets.f fVar;
        in.swiggy.android.feature.search.facets.f fVar2;
        boolean z2;
        int i9;
        in.swiggy.android.searchcommons.s sVarP;
        in.swiggy.android.searchcommons.s sVarP2;
        in.swiggy.android.searchcommons.s sVarP3;
        int i10;
        int i11;
        in.swiggy.android.pagination.d dVarN4;
        in.swiggy.android.searchcommons.s sVarP4;
        ObservableArrayList observableArrayList;
        int iMin;
        int i12;
        boolean z3;
        in.swiggy.android.mvvm.base.a aVar;
        IFeatureFlags iFeatureFlags;
        in.swiggy.android.feature.search.facets.f fVar3;
        boolean z4;
        int top;
        int i13;
        int iL;
        m mVar = this.f50439a;
        r1 r1Var = mVar.f50445g;
        int i14 = mVar.f50450l;
        boolean z5 = mVar.f50448j;
        ObservableBoolean observableBoolean = mVar.f50451m;
        SearchEntryPoint searchEntryPoint = mVar.f50446h;
        j jVar = mVar.f50441c;
        int i15 = mVar.f50449k;
        e0 e0Var = mVar.b;
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager2 == null) {
            return;
        }
        int iY0 = linearLayoutManager2.Y0();
        int iC1 = linearLayoutManager2.c1();
        int iD1 = linearLayoutManager2.d1();
        int iB1 = linearLayoutManager2.b1();
        View viewC = linearLayoutManager2.C(iB1);
        if (viewC != null) {
            th = null;
            if (searchEntryPoint == SearchEntryPoint.INSTAMART) {
                if (linearLayoutManager2.p == 1) {
                    i13 = -viewC.getTop();
                    iL = d1.P(viewC);
                } else {
                    i13 = -viewC.getLeft();
                    iL = d1.L(viewC);
                }
                top = iL + i13;
            } else {
                top = viewC.getTop();
            }
            i4 = top;
        } else {
            th = null;
            i4 = 0;
        }
        ObservableInt observableInt = mVar.f50442d;
        observableInt.f(observableInt.b + i3);
        if (((e0Var.q2.p() instanceof in.swiggy.android.searchsuggestion.g0) || (e0Var.q2.p() instanceof in.swiggy.android.searchlanding.y)) && iY0 != 0) {
            observableBoolean.f(true);
            i5 = 0;
        } else {
            i5 = 0;
            observableBoolean.f(false);
        }
        mVar.n += i3;
        int i16 = mVar.o + i3;
        mVar.o = i16;
        if (z5 && iY0 == 0 && i16 > 0) {
            mVar.o = i5;
            mVar.n = i5;
        }
        if (Intrinsics.e(mVar.f50444f.f50488a, in.swiggy.android.searchkit.k.b)) {
            if (!z5) {
                int i17 = mVar.n;
                if (i17 <= i14 || mVar.o <= i15) {
                    if ((i17 < (-i14) || mVar.o < i15) && e0Var.k().x.b && jVar != null) {
                        z4 = true;
                        jVar.a(true, mVar.o < i15, e0Var);
                    }
                } else if (e0Var.k().x.b && jVar != null) {
                    jVar.a(false, mVar.o < i15, e0Var);
                }
                z4 = true;
            } else if (!e0Var.k().x.b || jVar == null) {
                z4 = true;
            } else {
                z4 = true;
                jVar.a(true, mVar.o <= 0, e0Var);
            }
            int i18 = mVar.n;
            if (i18 > i14 && mVar.o > i15) {
                if (r1Var != null) {
                    r1Var.e(z4);
                }
                mVar.n = 0;
            } else if (i18 < (-i14) || mVar.o < i15) {
                mVar.n = 0;
                if (r1Var != null) {
                    r1Var.e(false);
                }
            }
        }
        if (searchEntryPoint == SearchEntryPoint.INSTAMART) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            in.swiggy.android.instamart_tooltip_kit.u.q();
            if (iB1 != -1) {
                in.swiggy.android.searchresults.c cVarU = e0Var.u();
                ObservableBoolean observableBoolean2 = e0Var.z2;
                if (cVarU.b() && cVarU.a()) {
                    z = true;
                    z = true;
                    z = true;
                    z = true;
                    in.swiggy.android.searchresults.c cVarU2 = e0Var.u();
                    iFeatureFlags = cVarU2.f63957c;
                    if (iFeatureFlags != null) {
                        Intrinsics.l("featureFlags");
                        throw th;
                    }
                    if (com.google.android.play.core.splitinstall.l.A(iFeatureFlags) && cVarU2.b() && cVarU2.a()) {
                        e0Var.d0();
                    }
                } else {
                    View viewC2 = linearLayoutManager2.C(e0Var.F2);
                    int top2 = viewC2 != null ? viewC2.getTop() : -1;
                    int i19 = e0Var.F2;
                    if (i19 != -1) {
                        if (i19 < iB1) {
                            z = true;
                        } else if (top2 < 0) {
                            z = true;
                            observableBoolean2.f(true);
                        } else {
                            z = true;
                            e0Var.d0();
                        }
                        if (e0Var.F2 < iB1) {
                            observableBoolean2.f(z);
                        }
                        if (iB1 > e0Var.F2 + (z ? 1 : 0)) {
                            boolean z6 = i3 < 0 ? z ? 1 : 0 : false;
                            ObservableField observableField = e0Var.w2;
                            if (observableField != null && (fVar3 = (in.swiggy.android.feature.search.facets.f) observableField.b) != null) {
                                fVar3.B1(z6);
                            }
                        }
                    } else {
                        z = true;
                        e0Var.d0();
                    }
                    e0Var.s0(observableBoolean2.b);
                }
            } else {
                z = true;
                z = true;
                z = true;
                z = true;
                in.swiggy.android.searchresults.c cVarU3 = e0Var.u();
                iFeatureFlags = cVarU3.f63957c;
                if (iFeatureFlags != null) {
                    Intrinsics.l("featureFlags");
                    throw th;
                }
                if (com.google.android.play.core.splitinstall.l.A(iFeatureFlags)) {
                    e0Var.d0();
                }
            }
        } else {
            z = true;
            z = true;
            f fVarO = e0Var.o();
            boolean z7 = mVar.o <= 0;
            in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) fVarO.f50254i.b;
            if (iB1 == -1 || bVar == null || !fVarO.f50255j.b) {
                fVarO.q = 0;
                fVarO.r = th;
                ObservableBoolean observableBoolean3 = e0Var.A2;
                if (iB1 != -1) {
                    int i20 = e0Var.F2;
                    ObservableBoolean observableBoolean4 = e0Var.z2;
                    if (i20 != -1) {
                        i8 = iB1;
                        linearLayoutManager = linearLayoutManager2;
                        i6 = iC1;
                        i7 = iD1;
                        m.d(i8, linearLayoutManager, i20, new SearchControllerRecyclerScrollHandler$handleStickyDiscoveryFacetVisibility$1(1, observableBoolean4, ObservableBoolean.class, "set", "set(Z)V", 0), new SearchControllerRecyclerScrollHandler$handleStickyDiscoveryFacetVisibility$2(0, e0Var, e0.class, "hideStickyFacets", "hideStickyFacets()V", 0));
                    } else {
                        linearLayoutManager = linearLayoutManager2;
                        i6 = iC1;
                        i7 = iD1;
                        i8 = iB1;
                        e0Var.d0();
                    }
                    int i21 = e0Var.G2;
                    if (i21 != -1) {
                        m.d(i8, linearLayoutManager, i21, new SearchControllerRecyclerScrollHandler$handleStickyDiscoveryFacetVisibility$3(1, observableBoolean3, ObservableBoolean.class, "set", "set(Z)V", 0), new SearchControllerRecyclerScrollHandler$handleStickyDiscoveryFacetVisibility$4(0, e0Var, e0.class, "hideSmartStickyFacets", "hideSmartStickyFacets()V", 0));
                    } else {
                        observableBoolean3.f(false);
                    }
                    e0Var.s0(observableBoolean4.b);
                    boolean z8 = observableBoolean3.b;
                    ObservableField observableField2 = e0Var.x2;
                    if (observableField2 != null && (fVar2 = (in.swiggy.android.feature.search.facets.f) observableField2.b) != null) {
                        fVar2.A1(z8);
                    }
                    if (observableField2 != null && (fVar = (in.swiggy.android.feature.search.facets.f) observableField2.b) != null) {
                        fVar.J1();
                    }
                }
                i9 = mVar.o;
                sVarP = e0Var.q2.p();
                if (sVarP != null) {
                    sVarP.d4(i9);
                }
                e0Var.r0(i9);
                sVarP2 = e0Var.q2.p();
                if (sVarP2 != null) {
                    sVarP2.b4(i4);
                }
                sVarP3 = e0Var.q2.p();
                if (sVarP3 != null) {
                    sVarP3.f4(i8);
                }
                r1 r1Var2 = e0Var.q2;
                i10 = i7;
                if (i10 == -1 && (r1Var2.p() instanceof in.swiggy.android.searchlanding.y)) {
                    i11 = 0;
                    e0Var.O2.T.f(i10, false);
                } else if (i10 == -1 && (r1Var2.p() instanceof o0)) {
                    in.swiggy.android.searchcommons.s sVarP5 = r1Var2.p();
                    o0 o0Var = sVarP5 instanceof o0 ? (o0) sVarP5 : null;
                    if (o0Var == null || (dVarN4 = o0Var.N4()) == null) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        dVarN4.f(i10, false);
                    }
                } else {
                    i11 = 0;
                }
                sVarP4 = r1Var2.p();
                if (sVarP4 != null) {
                    sVarP4.g4(i10);
                }
                if (i10 != -1) {
                    observableArrayList = e0Var.v;
                    iMin = Math.min(i10 + 1, observableArrayList.size());
                    for (i12 = i11; i12 < iMin; i12++) {
                        aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i12);
                        if ((aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.p) || (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.rig.r)) {
                            i11++;
                        }
                    }
                    if (e0Var.o().f50255j.b) {
                        z3 = e0Var.o().f50258m.b;
                    } else {
                        z3 = e0Var.l().x.b;
                    }
                    ((in.swiggy.android.smart_filters.j) e0Var.X().get()).f64476m.l(i11, z3);
                }
                mVar.f50447i.c(i6);
            }
            boolean z9 = !z7;
            d dVar = new d(bVar, z9);
            if (!dVar.equals(fVarO.r)) {
                bVar.M0(!z7 ? 0.9f : 1.0f);
                fVarO.r = dVar;
            }
            ObservableBoolean observableBoolean5 = fVarO.f50256k;
            if (observableBoolean5.b != z9) {
                observableBoolean5.f(z9);
            }
            if (z7) {
                z2 = false;
                fVarO.q = 0;
            } else {
                if (i3 > 0) {
                    fVarO.q = 0;
                } else if (i3 < 0) {
                    int i22 = fVarO.q - i3;
                    int i23 = fVarO.f50253h;
                    if (i22 > i23) {
                        i22 = i23;
                    }
                    fVarO.q = i22;
                    if (i22 >= i23) {
                        z2 = true;
                    }
                } else {
                    z2 = fVarO.v;
                }
                z2 = false;
            }
            fVarO.v = z2;
            fVarO.w = z7;
            fVarO.d(z2, z2 && fVarO.a(), z7, false);
        }
        i6 = iC1;
        i7 = iD1;
        i8 = iB1;
        i9 = mVar.o;
        sVarP = e0Var.q2.p();
        if (sVarP != null) {
            sVarP.d4(i9);
        }
        e0Var.r0(i9);
        sVarP2 = e0Var.q2.p();
        if (sVarP2 != null) {
            sVarP2.b4(i4);
        }
        sVarP3 = e0Var.q2.p();
        if (sVarP3 != null) {
            sVarP3.f4(i8);
        }
        r1 r1Var3 = e0Var.q2;
        i10 = i7;
        if (i10 == -1) {
            if (i10 == -1) {
                i11 = 0;
            } else {
                i11 = 0;
            }
        } else if (i10 == -1) {
            i11 = 0;
        } else {
            i11 = 0;
        }
        sVarP4 = r1Var3.p();
        if (sVarP4 != null) {
            sVarP4.g4(i10);
        }
        if (i10 != -1) {
            observableArrayList = e0Var.v;
            iMin = Math.min(i10 + 1, observableArrayList.size());
            while (i12 < iMin) {
                aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i12);
                if (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.p) {
                    i11++;
                } else {
                    i11++;
                }
            }
            if (e0Var.o().f50255j.b) {
                z3 = e0Var.o().f50258m.b;
            } else {
                z3 = e0Var.l().x.b;
            }
            ((in.swiggy.android.smart_filters.j) e0Var.X().get()).f64476m.l(i11, z3);
        }
        mVar.f50447i.c(i6);
    }
}
