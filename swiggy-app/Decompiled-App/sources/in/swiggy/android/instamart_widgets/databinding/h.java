package in.swiggy.android.instamart_widgets.databinding;

import android.view.View;
import androidx.camera.camera2.internal.w1;
import androidx.compose.ui.graphics.v0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public final SwiggyCommonRecyclerView w;
    public in.swiggy.android.instamart_widgets.featuredproducts.l x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) z.x(gVar, view, 1, null, null)[0];
        this.w = swiggyCommonRecyclerView;
        this.y = -1L;
        swiggyCommonRecyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.instamart_widgets.featuredproducts.l) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamart_widgets.featuredproducts.l lVar) {
        this.x = lVar;
        synchronized (this) {
            this.y |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.view.View$OnLayoutChangeListener, in.swiggy.android.instamart_widgets.featuredproducts.e] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.instamart_widgets.featuredproducts.k kVar;
        in.swiggy.android.commonsui.rv.d dVar;
        ArrayList arrayList;
        in.swiggy.android.listingkit.rv.b bVar;
        HashMap map;
        int i2;
        int i3;
        int i4;
        int i5;
        final int iK;
        boolean z;
        int i6;
        int i7;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.featuredproducts.l lVar = this.x;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt3 = lVar != null ? lVar.z : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i6 = observableInt3.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 48) == 0 || lVar == null) {
                j4 = 52;
                j5 = 50;
                map = null;
                kVar = null;
                dVar = null;
                arrayList = null;
                iK = 0;
                i7 = 0;
            } else {
                i7 = lVar.i();
                map = (HashMap) lVar.S.getF87262a();
                j4 = 52;
                kVar = lVar.A;
                dVar = lVar.T;
                j5 = 50;
                arrayList = lVar.J;
                iK = lVar.k();
            }
            if ((j2 & 56) != 0) {
                j3 = 56;
                if (lVar != null) {
                    bVar = lVar.K;
                    if (bVar == null) {
                        Intrinsics.l("gridItemVisibilityHelper");
                        throw null;
                    }
                    observableBoolean = lVar.L;
                } else {
                    bVar = null;
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & j5) == 0) {
                    i2 = 0;
                } else {
                    if (lVar != null) {
                        observableInt2 = lVar.H;
                    } else {
                        observableInt2 = null;
                    }
                    R(1, observableInt2);
                    if (observableInt2 != null) {
                        i2 = observableInt2.b;
                    } else {
                        i2 = 0;
                    }
                }
                if ((j2 & j4) == 0) {
                    i5 = 0;
                } else {
                    if (lVar != null) {
                        observableInt = lVar.E;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                }
                i4 = i6;
                i3 = i7;
            } else {
                j3 = 56;
                bVar = null;
            }
            if ((j2 & j5) == 0) {
                i2 = 0;
            } else {
                if (lVar != null) {
                    observableInt2 = lVar.H;
                } else {
                    observableInt2 = null;
                }
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & j4) == 0) {
                i5 = 0;
            } else {
                if (lVar != null) {
                    observableInt = lVar.E;
                } else {
                    observableInt = null;
                }
                R(2, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            i4 = i6;
            i3 = i7;
        } else {
            j3 = 56;
            j4 = 52;
            j5 = 50;
            kVar = null;
            dVar = null;
            arrayList = null;
            bVar = null;
            map = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            iK = 0;
            z = false;
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.m0(this.w, i2);
        }
        if ((j2 & 48) != 0) {
            in.swiggy.android.network.interceptors.v.E(this.w, i3);
            in.swiggy.android.commonsui.bindingadapters.g.v0(this.w, dVar);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.w, kVar);
            final SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.w;
            swiggyCommonRecyclerView.getClass();
            int i8 = in.swiggy.android.instamart_widgets.e.instaup_blur_scroll_attach;
            Object tag = swiggyCommonRecyclerView.getTag(i8);
            in.swiggy.android.instamart_widgets.featuredproducts.n nVar = tag instanceof in.swiggy.android.instamart_widgets.featuredproducts.n ? (in.swiggy.android.instamart_widgets.featuredproducts.n) tag : null;
            if (nVar != null) {
                swiggyCommonRecyclerView.p0(nVar.f54577a);
                swiggyCommonRecyclerView.removeOnLayoutChangeListener(nVar.b);
            }
            swiggyCommonRecyclerView.setTag(i8, null);
            if (iK != -1) {
                in.swiggy.android.instamart_widgets.featuredproducts.f fVar = new in.swiggy.android.instamart_widgets.featuredproducts.f(iK);
                ?? r9 = new View.OnLayoutChangeListener() { // from class: in.swiggy.android.instamart_widgets.featuredproducts.e
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                        v0.a(swiggyCommonRecyclerView, iK);
                    }
                };
                swiggyCommonRecyclerView.l(fVar);
                swiggyCommonRecyclerView.addOnLayoutChangeListener(r9);
                swiggyCommonRecyclerView.setTag(i8, new in.swiggy.android.instamart_widgets.featuredproducts.n(fVar, r9));
                swiggyCommonRecyclerView.post(new in.swiggy.android.dochatbot.viewmodels.m(swiggyCommonRecyclerView, iK, 2));
            }
            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = this.w;
            swiggyCommonRecyclerView2.getClass();
            if (lVar != null) {
                Object tag2 = swiggyCommonRecyclerView2.getTag(-30425);
                i1 i1Var = tag2 instanceof i1 ? (i1) tag2 : null;
                if (i1Var != null) {
                    swiggyCommonRecyclerView2.p0(i1Var);
                }
                Object tag3 = swiggyCommonRecyclerView2.getTag(-30426);
                View.OnAttachStateChangeListener onAttachStateChangeListener = tag3 instanceof View.OnAttachStateChangeListener ? (View.OnAttachStateChangeListener) tag3 : null;
                if (onAttachStateChangeListener != null) {
                    swiggyCommonRecyclerView2.removeOnAttachStateChangeListener(onAttachStateChangeListener);
                }
                androidx.recyclerview.widget.u uVar = new androidx.recyclerview.widget.u(lVar, 17);
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(lVar, 5);
                swiggyCommonRecyclerView2.setTag(-30425, uVar);
                swiggyCommonRecyclerView2.setTag(-30426, eVar);
                swiggyCommonRecyclerView2.l(uVar);
                swiggyCommonRecyclerView2.addOnAttachStateChangeListener(eVar);
                swiggyCommonRecyclerView2.post(new in.swiggy.android.imPdp.views.g(3, lVar, swiggyCommonRecyclerView2));
                lVar.O = new in.swiggy.android.feature.home.b(29, swiggyCommonRecyclerView2, lVar);
            }
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, arrayList);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 49) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.w, i4);
        }
        if ((j2 & j3) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = this.w;
            swiggyCommonRecyclerView3.getClass();
            if (z) {
                swiggyCommonRecyclerView3.post(new w1(bVar, swiggyCommonRecyclerView3, z, 6));
            }
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.w, i5, true);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 32L;
        }
        C();
    }
}
