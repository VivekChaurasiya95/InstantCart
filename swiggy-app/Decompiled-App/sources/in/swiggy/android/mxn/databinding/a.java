package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import java.util.HashMap;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d A;
    public in.swiggy.android.widget.commons.cardheader.g B;
    public final ConstraintLayout C;
    public final in.swiggy.android.imshoppinglist.databinding.f D;
    public long E;
    public final in.swiggy.android.widget.commons.databinding.c w;
    public final DotIndicator x;
    public final ViewPager2 y;
    public final FrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        F = zVar;
        zVar.Q(0, new String[]{"card_header_dls"}, new int[]{3}, new int[]{in.swiggy.android.widget.commons.g.card_header_dls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.view_pager_clip, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, F, G);
        in.swiggy.android.widget.commons.databinding.c cVar = (in.swiggy.android.widget.commons.databinding.c) objArrX[3];
        DotIndicator dotIndicator = (DotIndicator) objArrX[2];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        this.w = cVar;
        this.x = dotIndicator;
        this.y = viewPager2;
        this.z = frameLayout;
        this.D = new in.swiggy.android.imshoppinglist.databinding.f(this, 4);
        this.E = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        dotIndicator.setTag(null);
        viewPager2.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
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
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) obj);
            return true;
        }
        if (25 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.commons.cardheader.g) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.g gVar) {
        this.B = gVar;
        synchronized (this) {
            this.E |= 32;
        }
        c(25);
        C();
    }

    public final void a0(in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar) {
        this.A = dVar;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Multi-variable type inference failed */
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
        int i2;
        androidx.databinding.q qVar;
        in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.a aVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iF;
        in.swiggy.android.feature.scenes.viewmodel.a aVar2;
        boolean z;
        androidx.viewpager2.widget.j jVar;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = this.A;
        in.swiggy.android.widget.commons.cardheader.g gVar = this.B;
        long j5 = 80;
        if ((94 & j2) != 0) {
            if ((j2 & 80) == 0 || dVar == null) {
                j3 = 84;
                j4 = 82;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
            } else {
                i3 = dVar.S;
                i4 = dVar.T;
                j3 = 84;
                i5 = dVar.C;
                i6 = dVar.V;
                j4 = 82;
                i7 = dVar.U;
            }
            if ((j2 & j4) != 0) {
                MutableLiveData mutableLiveData = dVar != null ? dVar.E : null;
                O(1, mutableLiveData);
                iF = androidx.databinding.z.F(mutableLiveData != null ? (Integer) mutableLiveData.getValue() : null);
            } else {
                iF = 0;
            }
            if ((j2 & j3) != 0) {
                if (dVar != null) {
                    aVar2 = dVar.C0;
                    z = dVar.G.size() > 1;
                    qVar = dVar.G;
                    aVar = dVar.J;
                } else {
                    qVar = null;
                    aVar = null;
                    aVar2 = null;
                    z = false;
                }
                T(2, qVar);
            } else {
                qVar = null;
                aVar = null;
                aVar2 = null;
                z = false;
            }
            if ((j2 & 88) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = dVar != null ? dVar.Y : null;
                R(3, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j5 = 80;
            j3 = 84;
            j4 = 82;
            i2 = 0;
            qVar = null;
            aVar = null;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            iF = 0;
            aVar2 = null;
            z = false;
        }
        long j6 = j2 & 96;
        long j7 = j2 & j3;
        HashMap map = j7 != 0 ? (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59454f.getF87262a() : null;
        if (j6 != 0) {
            this.w.f0(gVar);
        }
        if ((j2 & j5) != 0) {
            this.C.setBackgroundColor(i5);
            kotlin.jvm.internal.m.g0(this.x, i3);
            kotlin.jvm.internal.m.h0(this.x, i7);
            kotlin.jvm.internal.m.j0(this.x, i4);
            kotlin.jvm.internal.m.e0(this.x, i6);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.y, iF);
        }
        if ((j2 & 88) != 0) {
            ViewPager2 viewPager2 = this.y;
            viewPager2.getClass();
            if (viewPager2.getCurrentItem() != i2) {
                viewPager2.i(i2, false);
            }
        }
        if ((j2 & 64) != 0) {
            ViewPager2 viewPager3 = this.y;
            in.swiggy.android.imshoppinglist.databinding.f fVar = this.D;
            viewPager3.getClass();
            int i8 = in.swiggy.android.commonsui.ui.j.view_pager_page_change_callback_tag;
            Object tag = viewPager3.getTag(i8);
            androidx.viewpager2.widget.j jVar2 = tag instanceof androidx.viewpager2.widget.j ? (androidx.viewpager2.widget.j) tag : null;
            if (jVar2 != null) {
                viewPager3.k(jVar2);
            }
            if (fVar != null) {
                in.swiggy.android.commonsui.bindingadapters.h0 h0Var = new in.swiggy.android.commonsui.bindingadapters.h0(0, new Ref$BooleanRef(), fVar);
                viewPager3.f(h0Var);
                viewPager3.setTag(i8, h0Var);
            }
        }
        if (j7 != 0) {
            ViewPager2 viewPager4 = this.y;
            viewPager4.getClass();
            map.getClass();
            if (qVar != null && !qVar.isEmpty()) {
                if (viewPager4.getAdapter() == null) {
                    jVar = null;
                    viewPager4.setAdapter(new in.swiggy.android.commonsui.ui.binding.b(map, null, 8));
                } else {
                    jVar = null;
                }
                Object tag2 = viewPager4.getTag(in.swiggy.android.commonsui.ui.k.view_pager_adapter_key);
                androidx.viewpager2.widget.j jVar3 = tag2 instanceof androidx.viewpager2.widget.j ? (androidx.viewpager2.widget.j) tag2 : jVar;
                if (jVar3 != null) {
                    viewPager4.k(jVar3);
                }
                in.swiggy.android.commonsui.bindingadapters.g0 g0Var = new in.swiggy.android.commonsui.bindingadapters.g0(0, aVar);
                viewPager4.setTag(in.swiggy.android.commonsui.ui.k.view_pager_adapter_key, g0Var);
                viewPager4.f(g0Var);
                androidx.recyclerview.widget.v0 adapter = viewPager4.getAdapter();
                in.swiggy.android.commonsui.ui.binding.b bVar = adapter instanceof in.swiggy.android.commonsui.ui.binding.b ? (in.swiggy.android.commonsui.ui.binding.b) adapter : jVar;
                if (bVar != 0) {
                    bVar.f32404g = true;
                }
                if (bVar != 0) {
                    bVar.f32403f = z;
                }
                if (bVar != 0) {
                    bVar.y(qVar);
                }
                if (aVar2 != null && bVar != 0) {
                    bVar.f32409l = aVar2;
                }
                if (bVar != 0 && bVar.f32405h > 1) {
                    viewPager4.i(qVar.size(), false);
                }
            }
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 64L;
        }
        this.w.t();
        C();
    }
}
