package com.google.maps.android.compose;

import android.content.Context;
import android.view.ViewParent;
import androidx.compose.runtime.i0;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.gms.maps.MapView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapView f23405a;
    public final Function1 b;

    public f(MapView mapView, Function1 function1) {
        mapView.getClass();
        this.f23405a = mapView;
        this.b = function1;
    }

    public final ComposeView a(final com.google.android.gms.maps.model.e eVar) {
        final kotlin.jvm.functions.c cVar;
        u uVar = (u) ((MapApplier$attachClickListeners$10) this.b).invoke(eVar);
        if (uVar == null || (cVar = uVar.f23445i) == null) {
            return null;
        }
        MapView mapView = this.f23405a;
        Context context = mapView.getContext();
        context.getClass();
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        mapView.addView(composeView);
        androidx.compose.runtime.q qVar = uVar.f23438a;
        androidx.compose.runtime.internal.f fVar = new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: com.google.maps.android.compose.ComposeInfoWindowAdapter$getInfoContents$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:8:0x001b  */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    i0 i0Var = (i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    } else {
                        cVar.invoke(eVar, mVar, 8);
                    }
                } else {
                    cVar.invoke(eVar, mVar, 8);
                }
                return Unit.f87273a;
            }
        }, true, -546559146);
        composeView.setParentCompositionContext(qVar);
        composeView.setContent(fVar);
        ViewParent parent = composeView.getParent();
        MapView mapView2 = parent instanceof MapView ? (MapView) parent : null;
        if (mapView2 != null) {
            mapView2.removeView(composeView);
        }
        return composeView;
    }

    public final ComposeView b(final com.google.android.gms.maps.model.e eVar) {
        final kotlin.jvm.functions.c cVar;
        u uVar = (u) ((MapApplier$attachClickListeners$10) this.b).invoke(eVar);
        if (uVar == null || (cVar = uVar.f23444h) == null) {
            return null;
        }
        MapView mapView = this.f23405a;
        Context context = mapView.getContext();
        context.getClass();
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        mapView.addView(composeView);
        androidx.compose.runtime.q qVar = uVar.f23438a;
        androidx.compose.runtime.internal.f fVar = new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: com.google.maps.android.compose.ComposeInfoWindowAdapter$getInfoWindow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:8:0x001b  */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    i0 i0Var = (i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    } else {
                        cVar.invoke(eVar, mVar, 8);
                    }
                } else {
                    cVar.invoke(eVar, mVar, 8);
                }
                return Unit.f87273a;
            }
        }, true, 10795116);
        composeView.setParentCompositionContext(qVar);
        composeView.setContent(fVar);
        ViewParent parent = composeView.getParent();
        MapView mapView2 = parent instanceof MapView ? (MapView) parent : null;
        if (mapView2 != null) {
            mapView2.removeView(composeView);
        }
        return composeView;
    }
}
