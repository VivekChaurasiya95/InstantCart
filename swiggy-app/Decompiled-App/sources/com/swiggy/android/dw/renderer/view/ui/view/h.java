package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.android.dw.schema.model.v2.w;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import io.reactivex.internal.operators.flowable.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends FrameLayout implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25754a;
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c b;

    public h(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.f25754a = hVar;
        this.b = cVar;
    }

    private final void setSlotContent(k0 k0Var) {
        View viewInflate;
        io.reactivex.d zVar;
        com.swiggy.android.dw.renderer.view.h viewContext = getViewContext();
        viewContext.getClass();
        k0Var.getClass();
        in.swiggy.android.widget.item.meals.b bVar = (in.swiggy.android.widget.item.meals.b) viewContext.f25702m.get(k0Var.f26050d);
        if (bVar != null) {
            Context context = viewContext.f25691a;
            boolean z = bVar.o;
            ArrayList arrayList = bVar.n;
            ArrayList arrayList2 = bVar.f74514m;
            context.getClass();
            viewInflate = LayoutInflater.from(context).inflate(in.swiggy.android.widget.item.meals.i.view_meal_add_button, (ViewGroup) null, false);
            ICartService iCartService = bVar.f74513l;
            if (!bVar.p) {
                bVar.p = true;
                MenuComboItem menuComboItem = bVar.f74512k;
                if (menuComboItem != null) {
                    io.reactivex.d dVarSubscribeComboItemChanged = iCartService.subscribeComboItemChanged(menuComboItem.getId());
                    in.swiggy.android.tejas.payment.manager.b bVar2 = new in.swiggy.android.tejas.payment.manager.b(new b0(22), 14);
                    dVarSubscribeComboItemChanged.getClass();
                    zVar = new z(dVarSubscribeComboItemChanged, bVar2);
                } else {
                    MenuItem menuItem = (MenuItem) CollectionsKt.p0(bVar.f74511j);
                    if (menuItem != null) {
                        io.reactivex.d dVarSubscribeMenuItemChanged = iCartService.subscribeMenuItemChanged(menuItem.mId);
                        in.swiggy.android.tejas.payment.manager.b bVar3 = new in.swiggy.android.tejas.payment.manager.b(new b0(23), 15);
                        dVarSubscribeMenuItemChanged.getClass();
                        zVar = new z(dVarSubscribeMenuItemChanged, bVar3);
                    } else {
                        zVar = null;
                    }
                    if (zVar == null) {
                        int i2 = io.reactivex.d.f86431a;
                        zVar = io.reactivex.internal.operators.flowable.p.b;
                    }
                }
                bVar.f74504c.b(zVar.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.widget.faq.compose.a(bVar, 20), 16), new in.swiggy.android.tejas.payment.manager.b(new b0(24), 17)));
            }
            AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) viewInflate.findViewById(in.swiggy.android.widget.item.meals.h.meal_add_item_button);
            addItemButtonV2.setDataModel(new in.swiggy.android.dls.addbutton.g(bVar.f74505d ? in.swiggy.android.dls.addbutton.r.f43982c : u.f43985c, bVar.q, bVar.r, null, null, bVar.b(), null, null, null, null, null, null, null, null, null, null, null, 262080));
            arrayList2.add(new WeakReference(addItemButtonV2));
            arrayList.add(new WeakReference(viewInflate.findViewById(in.swiggy.android.widget.item.meals.h.meal_unavailable_item_button)));
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    ((AddItemButtonV2) view).setVisibility(z ? 8 : 0);
                } else {
                    it.remove();
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                View view2 = (View) ((WeakReference) it2.next()).get();
                if (view2 != null) {
                    ((UnavailableItemButton) view2).setVisibility(z ? 0 : 8);
                } else {
                    it2.remove();
                }
            }
            MealEntity mealEntity = bVar.f74503a;
            in.swiggy.android.tejas.feature.deferredaction.d deferredAction = mealEntity.getDeferredAction();
            in.swiggy.android.tejas.feature.deferredaction.a aVar = deferredAction instanceof in.swiggy.android.tejas.feature.deferredaction.a ? (in.swiggy.android.tejas.feature.deferredaction.a) deferredAction : null;
            if (aVar != null && Intrinsics.e(aVar.b(), mealEntity.getId())) {
                mealEntity.setDeferredAction(null);
                bVar.a();
            }
        } else {
            viewInflate = null;
        }
        if (viewInflate == null) {
            removeAllViews();
            return;
        }
        if (getChildAt(0) == viewInflate) {
            return;
        }
        ViewParent parent = viewInflate.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(viewInflate);
        }
        removeAllViews();
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void a(h hVar, k0 k0Var, w wVar) {
        k0Var.getClass();
        this.b.m(hVar, k0Var, wVar);
        setSlotContent(k0Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        cVar.i(canvas, this);
        super.dispatchDraw(canvas);
        cVar.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c getBehaviour() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public k0 getDataModel() {
        return (k0) this.b.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.f25754a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.l();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.b.p = z;
    }
}
