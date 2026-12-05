package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.properties.l5;
import com.swiggy.android.dw.schema.properties.o5;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends AppCompatImageView implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25755a;
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c b;

    public i(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.f25755a = hVar;
        this.b = cVar;
    }

    private final void setTint(w0 w0Var) {
        int color;
        ColorStateList colorStateListValueOf;
        String strO = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.o(w0Var.f26124f);
        if (strO != null) {
            try {
                color = Color.parseColor(strO);
            } catch (Exception unused) {
                color = -16777216;
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        } else {
            colorStateListValueOf = null;
        }
        setImageTintList(colorStateListValueOf);
    }

    public final void c(i iVar, w0 w0Var, w wVar) {
        String strK;
        w0Var.getClass();
        this.b.m(iVar, w0Var, wVar);
        setTint(w0Var);
        s5 s5Var = w0Var.f26122d;
        if (s5Var == null) {
            setImageDrawable(null);
            return;
        }
        com.swiggy.android.dw.renderer.view.h viewContext = getViewContext();
        viewContext.getClass();
        if (s5Var instanceof l5) {
            strK = ((l5) s5Var).b;
        } else if (s5Var instanceof r5) {
            r5 r5Var = (r5) s5Var;
            strK = viewContext.b.a(r5Var.b, null, null, r5Var.f26248c);
        } else if (!(s5Var instanceof o5)) {
            androidx.work.impl.model.p.j();
            return;
        } else {
            byte[] bytes = ((o5) s5Var).b.getBytes(Charsets.UTF_8);
            bytes.getClass();
            strK = defpackage.w.k("data:image/svg+xml;base64,", Base64.encodeToString(bytes, 2));
        }
        s4 s4Var = w0Var.f26123e;
        in.swiggy.android.widget.instamart.grid.di.a aVarB = s4Var != null ? getViewContext().b(s4Var, getLayoutParams().width, getLayoutParams().height) : null;
        com.swiggy.android.dw.renderer.view.h viewContext2 = getViewContext();
        viewContext2.getClass();
        strK.getClass();
        io.ktor.client.plugins.api.c cVar = viewContext2.f25693d;
        cVar.getClass();
        Context context = getContext();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, strK, (in.swiggy.android.commonapp.navigator.d) cVar.b);
        in.swiggy.android.commonsui.glide.d dVarL = ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(applicationContext).f(applicationContext)).l();
        if (aVarB != null) {
            if (aVarB.equals(com.swiggy.android.dw.renderer.view.utils.image.c.f25834a)) {
                dVarL = dVarL.n0(com.bumptech.glide.d.Q());
                dVarL.getClass();
            } else if (aVarB.equals(com.swiggy.android.dw.renderer.view.utils.image.c.b)) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
                typedArrayObtainStyledAttributes.getClass();
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                dVarL = dVarL.n0(resourceId);
                dVarL.getClass();
            } else if (aVarB instanceof com.swiggy.android.dw.renderer.view.utils.image.b) {
                in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                if (!in.swiggy.android.commons.liteListing.g.f31891a.b) {
                    dVarL = dVarL.r0(com.bumptech.glide.c.b(applicationContext).f(applicationContext).t(((com.swiggy.android.dw.renderer.view.utils.image.b) aVarB).f25833a));
                    dVarL.getClass();
                }
            } else if (!(aVarB instanceof com.swiggy.android.dw.renderer.view.utils.image.a)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                dVarL = dVarL.o0(new ColorDrawable(com.facebook.appevents.internal.e.Q(((com.swiggy.android.dw.renderer.view.utils.image.a) aVarB).f25832a, -16777216)));
                dVarL.getClass();
            }
        }
        in.swiggy.android.commonsui.glide.d dVarF0 = ((in.swiggy.android.commonsui.glide.d) dVarL.Y(strK)).p0(new com.bumptech.glide.load.engine.d((BucketKey$BucketKeyValue) cVar.f85984d)).e0(bVar).f0(new in.swiggy.android.commonsui.glide.g(context, true));
        dVarF0.Q(new in.swiggy.android.commonsui.utils.dls.e(this, cVar, 1), null, dVarF0, com.bumptech.glide.util.f.f15609a);
    }

    @Override // android.view.View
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
    public w0 getDataModel() {
        return (w0) this.b.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.f25755a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.f();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.l();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.b;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.b.p = z;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            bitmap.getClass();
            Resources resources = getResources();
            resources.getClass();
            drawable = new BitmapDrawable(resources, bitmap);
        }
        super.setImageDrawable(drawable);
    }
}
