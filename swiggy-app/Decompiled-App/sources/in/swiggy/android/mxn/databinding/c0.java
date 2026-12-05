package in.swiggy.android.mxn.databinding;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableField;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends androidx.databinding.z implements in.swiggy.android.mxn.generated.callback.a {
    public final FrameLayout w;
    public in.swiggy.android.mxn.grid.nativemxn.w x;
    public final c1 y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        FrameLayout frameLayout = (FrameLayout) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = frameLayout;
        this.z = -1L;
        frameLayout.setTag(null);
        K(view);
        this.y = new c1(this, 10);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.nativemxn.w) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.nativemxn.w wVar) {
        this.x = wVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.mxn.generated.callback.a
    public final Unit a() {
        in.swiggy.android.mxn.grid.nativemxn.w wVar = this.x;
        if (wVar == null) {
            return null;
        }
        wVar.B1();
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int i3;
        int i4;
        int i5;
        int iF;
        in.swiggy.android.mvvm.base.a aVar;
        int i6;
        androidx.databinding.z zVarD;
        in.swiggy.android.commonsui.rv.c cVarD;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        final in.swiggy.android.mxn.grid.nativemxn.w wVar = this.x;
        long j3 = 7 & j2;
        final int iH = 0;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || wVar == null) {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
            } else {
                i2 = wVar.x2 + wVar.o2;
                i3 = wVar.v2 + wVar.n2;
                int i7 = wVar.w2;
                in.swiggy.android.widget.commons.cardheader.c cVar = wVar.i2;
                i4 = i7 + cVar.b;
                i5 = cVar.f69540c + wVar.y2;
            }
            ObservableField observableField = wVar != null ? wVar.K2 : null;
            R(0, observableField);
            iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            iF = 0;
        }
        if ((j2 & 4) != 0) {
            com.facebook.appevents.c.o0(this.w, this.y);
        }
        if (j3 != 0) {
            this.w.setBackgroundColor(iF);
        }
        if ((j2 & 6) != 0) {
            in.swiggy.android.network.interceptors.v.E(this.w, i3);
            in.swiggy.android.network.interceptors.v.F(this.w, i4);
            in.swiggy.android.network.interceptors.v.B(this.w, i2);
            in.swiggy.android.network.interceptors.v.A(this.w, i5);
            FrameLayout frameLayout = this.w;
            int i8 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            frameLayout.getClass();
            if (wVar == null || (aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(wVar.I)) == null) {
                return;
            }
            boolean z = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.k;
            if (z) {
                i6 = in.swiggy.android.mxn.l.grid_image_item;
            } else if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.m) {
                i6 = in.swiggy.android.mxn.l.grid_image_item_with_sla;
            } else if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) {
                i6 = in.swiggy.android.mxn.l.grid_remote_lottie_item;
            } else if (aVar instanceof in.swiggy.android.rive.e) {
                i6 = in.swiggy.android.mxn.l.grid_remote_rive_item;
            } else if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.w) {
                i6 = in.swiggy.android.mxn.l.grid_widget_video_card;
            } else if (aVar instanceof in.swiggy.android.mxn.feature.dynamicwidget.e) {
                i6 = in.swiggy.android.dynamicwidget.shared.c.grid_dynamic_widget_card;
            } else if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.eatapp.a) {
                i6 = in.swiggy.android.mxn.l.dynamic_banner;
            } else if (!(aVar instanceof in.swiggy.android.mxn.grid.viewmodels.a)) {
                return;
            } else {
                i6 = in.swiggy.android.mxn.l.item_ad_placeholder_wrapper;
            }
            final int i9 = 1;
            View childAt = frameLayout.getChildCount() == 1 ? frameLayout.getChildAt(0) : null;
            Object tag = childAt != null ? childAt.getTag(in.swiggy.android.mxn.k.lite_single_content_layout_id) : null;
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (childAt != null && num != null && num.intValue() == i6) {
                if (childAt.getTag(in.swiggy.android.mxn.k.lite_single_content_bound_item) == aVar) {
                    return;
                }
                in.swiggy.android.widget.commons.grid.a aVar2 = wVar.I2;
                int iG = aVar2 != null ? aVar2.g() : 0;
                in.swiggy.android.widget.commons.grid.a aVar3 = wVar.I2;
                int iH2 = aVar3 != null ? aVar3.h() : 0;
                if (iG > 0 && iH2 > 0) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = iG;
                        layoutParams.height = iH2;
                    } else {
                        layoutParams = new FrameLayout.LayoutParams(iG, iH2);
                    }
                    childAt.setLayoutParams(layoutParams);
                }
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                androidx.databinding.z zVarL = androidx.databinding.z.l(childAt);
                if (zVarL == null) {
                    zVarL = androidx.databinding.h.a(childAt);
                }
                if (zVarL != null) {
                    zVarL.N(225, aVar);
                    zVarL.j();
                    childAt.setTag(in.swiggy.android.mxn.k.lite_single_content_bound_item, aVar);
                }
                ((in.swiggy.android.widget.commons.d) aVar).init();
                if (z || (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.a)) {
                    childAt.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.mxn.bindingadapters.a0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i10 = iH;
                            in.swiggy.android.mxn.grid.nativemxn.w wVar2 = wVar;
                            switch (i10) {
                                case 0:
                                    wVar2.B1();
                                    break;
                                default:
                                    wVar2.B1();
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            in.swiggy.android.widget.commons.grid.a aVar4 = wVar.I2;
            int iG2 = aVar4 != null ? aVar4.g() : 0;
            in.swiggy.android.widget.commons.grid.a aVar5 = wVar.I2;
            iH = aVar5 != null ? aVar5.h() : 0;
            FrameLayout.LayoutParams layoutParams2 = (iG2 <= 0 || iH <= 0) ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(iG2, iH);
            Context context = frameLayout.getContext();
            context.getClass();
            ComponentCallbacks2 componentCallbacks2Q = com.facebook.appevents.internal.e.q(context);
            in.swiggy.android.commonsui.interfaces.a aVar6 = componentCallbacks2Q instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) componentCallbacks2Q : null;
            View viewD = (aVar6 == null || (cVarD = aVar6.D()) == null) ? null : cVarD.d(i6);
            if (viewD != null) {
                ViewParent parent = viewD.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(viewD);
                }
                frameLayout.removeAllViews();
                frameLayout.addView(viewD, layoutParams2);
                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                zVarD = androidx.databinding.z.l(viewD);
                if (zVarD == null && (zVarD = androidx.databinding.h.a(viewD)) == null) {
                    frameLayout.removeView(viewD);
                    zVarD = androidx.databinding.h.d(LayoutInflater.from(frameLayout.getContext()), i6, frameLayout, true, null);
                    zVarD.getClass();
                }
            } else {
                frameLayout.removeAllViews();
                zVarD = androidx.databinding.h.d(LayoutInflater.from(frameLayout.getContext()), i6, frameLayout, true, null);
                zVarD.getClass();
            }
            if (iG2 > 0 && iH > 0) {
                View view = zVarD.f10142e;
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = iG2;
                    layoutParams3.height = iH;
                } else {
                    layoutParams3 = new FrameLayout.LayoutParams(iG2, iH);
                }
                view.setLayoutParams(layoutParams3);
            }
            View view2 = zVarD.f10142e;
            view2.setTag(in.swiggy.android.mxn.k.lite_single_content_layout_id, Integer.valueOf(i6));
            view2.setTag(in.swiggy.android.mxn.k.lite_single_content_bound_item, aVar);
            zVarD.N(225, aVar);
            zVarD.j();
            ((in.swiggy.android.widget.commons.d) aVar).init();
            if (z || (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.a)) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.mxn.bindingadapters.a0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i10 = i9;
                        in.swiggy.android.mxn.grid.nativemxn.w wVar2 = wVar;
                        switch (i10) {
                            case 0:
                                wVar2.B1();
                                break;
                            default:
                                wVar2.B1();
                                break;
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
