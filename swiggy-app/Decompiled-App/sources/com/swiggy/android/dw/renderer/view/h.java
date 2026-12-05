package com.swiggy.android.dw.renderer.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.android.dw.schema.properties.l4;
import com.swiggy.android.dw.schema.properties.p4;
import com.swiggy.android.dw.schema.properties.q2;
import com.swiggy.android.dw.schema.properties.q4;
import com.swiggy.android.dw.schema.properties.r4;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.w2;
import com.swiggy.android.dw.schema.properties.x2;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25691a;
    public final in.swiggy.android.dynamicwidget.common.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.b f25692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.ktor.client.plugins.api.c f25693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f25694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.b f25695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.h f25696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.g f25697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.c f25698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f25699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f25700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d0 f25701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f25702m;
    public final LinkedHashMap n;
    public final Lazy o;

    public h(Context context, in.swiggy.android.dynamicwidget.common.d dVar, in.swiggy.android.dynamicwidget.common.b bVar, io.ktor.client.plugins.api.c cVar, Function1 function1, in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar2, in.swiggy.android.mxn.feature.dynamicwidget.h hVar, kotlinx.coroutines.flow.g gVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar) {
        context.getClass();
        dVar.getClass();
        bVar.getClass();
        cVar.getClass();
        function1.getClass();
        bVar2.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f25691a = context;
        this.b = dVar;
        this.f25692c = bVar;
        this.f25693d = cVar;
        this.f25694e = function1;
        this.f25695f = bVar2;
        this.f25696g = hVar;
        this.f25697h = gVar;
        this.f25698i = cVar2;
        this.f25699j = aVar;
        j0 j0VarB = k.b(0, 1, null, 5);
        this.f25700k = j0VarB;
        this.f25701l = i.c(j0VarB);
        this.f25702m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.o = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 7));
    }

    public final String a(x2 x2Var, int i2, int i3) {
        Integer numValueOf;
        Integer numValueOf2;
        x2Var.getClass();
        if (x2Var instanceof q2) {
            return ((q2) x2Var).b;
        }
        Integer numValueOf3 = null;
        if (!(x2Var instanceof t2)) {
            if (!(x2Var instanceof w2)) {
                p.j();
                return null;
            }
            Integer numValueOf4 = i2 <= 0 ? null : Integer.valueOf(i2);
            Integer numValueOf5 = i3 <= 0 ? null : Integer.valueOf(i3);
            w2 w2Var = (w2) x2Var;
            boolean z = w2Var.f26281f;
            Float f2 = w2Var.f26279d;
            if (f2 != null) {
                float fFloatValue = f2.floatValue();
                if (z) {
                    fFloatValue *= c();
                }
                numValueOf = Integer.valueOf((int) fFloatValue);
            } else {
                numValueOf = null;
            }
            Float f3 = w2Var.f26280e;
            if (f3 != null) {
                float fFloatValue2 = f3.floatValue();
                if (z) {
                    fFloatValue2 *= c();
                }
                numValueOf3 = Integer.valueOf((int) fFloatValue2);
            }
            return this.f25692c.a(RemoteSettings.FORWARD_SLASH_STRING.concat(o.Z(w2Var.b, w2Var.f26282g, w2Var.f26278c, numValueOf, numValueOf3, numValueOf4, numValueOf5)), w2Var.f26283h);
        }
        t2 t2Var = (t2) x2Var;
        boolean z2 = t2Var.f26260e;
        Map map = t2Var.f26261f;
        String str = t2Var.b;
        Float f4 = t2Var.f26259d;
        Float f5 = t2Var.f26258c;
        in.swiggy.android.dynamicwidget.common.d dVar = this.b;
        if (f5 == null && f4 == null) {
            return dVar.a(str, i2 <= 0 ? null : Integer.valueOf(i2), i3 > 0 ? Integer.valueOf(i3) : null, map);
        }
        if (f5 != null) {
            float fFloatValue3 = f5.floatValue();
            if (z2) {
                fFloatValue3 *= c();
            }
            numValueOf2 = Integer.valueOf((int) fFloatValue3);
        } else {
            numValueOf2 = null;
        }
        if (f4 != null) {
            float fFloatValue4 = f4.floatValue();
            if (z2) {
                fFloatValue4 *= c();
            }
            numValueOf3 = Integer.valueOf((int) fFloatValue4);
        }
        return dVar.a(str, numValueOf2, numValueOf3, map);
    }

    public final in.swiggy.android.widget.instamart.grid.di.a b(s4 s4Var, int i2, int i3) {
        s4Var.getClass();
        if (s4Var.equals(q4.INSTANCE)) {
            return com.swiggy.android.dw.renderer.view.utils.image.c.f25834a;
        }
        if (s4Var.equals(r4.INSTANCE)) {
            return com.swiggy.android.dw.renderer.view.utils.image.c.b;
        }
        if (s4Var instanceof p4) {
            return new com.swiggy.android.dw.renderer.view.utils.image.b(a(((p4) s4Var).b, i2, i3));
        }
        if (s4Var instanceof l4) {
            return new com.swiggy.android.dw.renderer.view.utils.image.a(((l4) s4Var).b);
        }
        p.j();
        return null;
    }

    public final float c() {
        return ((Number) this.o.getF87262a()).floatValue();
    }

    public final void d(String str, in.swiggy.android.widget.instamart.grid.di.a aVar, ImageView imageView) {
        str.getClass();
        io.ktor.client.plugins.api.c cVar = this.f25693d;
        cVar.getClass();
        Context context = imageView.getContext();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, (in.swiggy.android.commonapp.navigator.d) cVar.b);
        in.swiggy.android.commonsui.glide.d dVarL = ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(applicationContext).f(applicationContext)).l();
        int i2 = 0;
        if (aVar != null) {
            if (aVar.equals(com.swiggy.android.dw.renderer.view.utils.image.c.f25834a)) {
                dVarL = dVarL.n0(com.bumptech.glide.d.Q());
                dVarL.getClass();
            } else if (aVar.equals(com.swiggy.android.dw.renderer.view.utils.image.c.b)) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
                typedArrayObtainStyledAttributes.getClass();
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                dVarL = dVarL.n0(resourceId);
                dVarL.getClass();
            } else if (aVar instanceof com.swiggy.android.dw.renderer.view.utils.image.b) {
                in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                if (!in.swiggy.android.commons.liteListing.g.f31891a.b) {
                    dVarL = dVarL.r0(com.bumptech.glide.c.b(applicationContext).f(applicationContext).t(((com.swiggy.android.dw.renderer.view.utils.image.b) aVar).f25833a));
                    dVarL.getClass();
                }
            } else if (!(aVar instanceof com.swiggy.android.dw.renderer.view.utils.image.a)) {
                p.j();
                return;
            } else {
                dVarL = dVarL.o0(new ColorDrawable(com.facebook.appevents.internal.e.Q(((com.swiggy.android.dw.renderer.view.utils.image.a) aVar).f25832a, -16777216)));
                dVarL.getClass();
            }
        }
        in.swiggy.android.commonsui.glide.d dVarF0 = ((in.swiggy.android.commonsui.glide.d) dVarL.Y(str)).p0(new com.bumptech.glide.load.engine.d((BucketKey$BucketKeyValue) cVar.f85984d)).e0(bVar).f0(new in.swiggy.android.commonsui.glide.g(context, true));
        dVarF0.Q(new in.swiggy.android.commonsui.utils.dls.e(imageView, cVar, i2), null, dVarF0, com.bumptech.glide.util.f.f15609a);
    }
}
