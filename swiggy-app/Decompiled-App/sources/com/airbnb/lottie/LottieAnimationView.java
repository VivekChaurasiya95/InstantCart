package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.f2;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final f n = new f(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f13950a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f13951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f13953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f13959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f13960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d0 f13961m;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f13962a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f13963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f13964d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f13965e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13966f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f13967g;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.f13962a);
            parcel.writeFloat(this.f13963c);
            parcel.writeInt(this.f13964d ? 1 : 0);
            parcel.writeString(this.f13965e);
            parcel.writeInt(this.f13966f);
            parcel.writeInt(this.f13967g);
        }
    }

    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f13950a = new i(this, 1);
        this.b = new i(this, 0);
        this.f13952d = 0;
        this.f13953e = new x();
        this.f13956h = false;
        this.f13957i = false;
        this.f13958j = true;
        this.f13959k = new HashSet();
        this.f13960l = new HashSet();
        h(null, f0.lottieAnimationViewStyle);
    }

    private void setCompositionTask(d0 d0Var) {
        c0 c0Var = d0Var.f14280d;
        x xVar = this.f13953e;
        if (c0Var != null && xVar == getDrawable() && xVar.f14594a == c0Var.f14140a) {
            return;
        }
        this.f13959k.add(UserActionTaken.SET_ANIMATION);
        this.f13953e.d();
        g();
        d0Var.b(this.f13950a);
        d0Var.a(this.b);
        this.f13961m = d0Var;
    }

    public final void c(Animator.AnimatorListener animatorListener) {
        this.f13953e.b.addListener(animatorListener);
    }

    public final void d(a0 a0Var) {
        j composition = getComposition();
        if (composition != null) {
            a0Var.a(composition);
        }
        this.f13960l.add(a0Var);
    }

    public final void e(com.airbnb.lottie.model.e eVar, Object obj, com.airbnb.lottie.value.d dVar) {
        this.f13953e.a(eVar, obj, new g(dVar, 0));
    }

    public final void f() {
        this.f13957i = false;
        this.f13959k.add(UserActionTaken.PLAY_OPTION);
        x xVar = this.f13953e;
        xVar.f14599g.clear();
        xVar.b.cancel();
        if (xVar.isVisible()) {
            return;
        }
        xVar.f14598f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void g() {
        d0 d0Var = this.f13961m;
        if (d0Var != null) {
            i iVar = this.f13950a;
            synchronized (d0Var) {
                d0Var.f14278a.remove(iVar);
            }
            d0 d0Var2 = this.f13961m;
            i iVar2 = this.b;
            synchronized (d0Var2) {
                d0Var2.b.remove(iVar2);
            }
        }
    }

    public AsyncUpdates getAsyncUpdates() {
        AsyncUpdates asyncUpdates = this.f13953e.O;
        return asyncUpdates != null ? asyncUpdates : d.f14273a;
    }

    public boolean getAsyncUpdatesEnabled() {
        AsyncUpdates asyncUpdates = this.f13953e.O;
        if (asyncUpdates == null) {
            asyncUpdates = d.f14273a;
        }
        return asyncUpdates == AsyncUpdates.ENABLED;
    }

    public boolean getClipTextToBoundingBox() {
        return this.f13953e.x;
    }

    public boolean getClipToCompositionBounds() {
        return this.f13953e.q;
    }

    public j getComposition() {
        Drawable drawable = getDrawable();
        x xVar = this.f13953e;
        if (drawable == xVar) {
            return xVar.f14594a;
        }
        return null;
    }

    public long getDuration() {
        j composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f13953e.b.f14548h;
    }

    public String getImageAssetsFolder() {
        return this.f13953e.f14601i;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f13953e.p;
    }

    public float getMaxFrame() {
        return this.f13953e.b.e();
    }

    public float getMinFrame() {
        return this.f13953e.b.f();
    }

    public e0 getPerformanceTracker() {
        j jVar = this.f13953e.f14594a;
        if (jVar != null) {
            return jVar.f14290a;
        }
        return null;
    }

    public float getProgress() {
        return this.f13953e.b.d();
    }

    public RenderMode getRenderMode() {
        return this.f13953e.z ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public int getRepeatCount() {
        return this.f13953e.b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f13953e.b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f13953e.b.f14544d;
    }

    public final void h(AttributeSet attributeSet, int i2) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g0.LottieAnimationView, i2, 0);
        this.f13958j = typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            com.google.gson.internal.c.t("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(g0.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(g0.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(g0.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(g0.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_autoPlay, false)) {
            this.f13957i = true;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_loop, false);
        x xVar = this.f13953e;
        if (z) {
            xVar.b.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(g0.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(g0.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(g0.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_clipTextToBoundingBox)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_clipTextToBoundingBox, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(g0.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(g0.LottieAnimationView_lottie_imageAssetsFolder));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_progress);
        float f2 = typedArrayObtainStyledAttributes.getFloat(g0.LottieAnimationView_lottie_progress, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (zHasValue4) {
            this.f13959k.add(UserActionTaken.SET_PROGRESS);
        }
        xVar.A(f2);
        xVar.h(LottieFeatureFlag.MergePathsApi19, typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_applyOpacityToLayers, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_applyShadowToLayers, true));
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_colorFilter)) {
            xVar.a(new com.airbnb.lottie.model.e("**"), b0.I, new in.swiggy.android.widget.compact.item.v2.compose.factory.j(new i0(androidx.compose.ui.graphics.b.b(getContext(), typedArrayObtainStyledAttributes.getResourceId(g0.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_renderMode)) {
            int i3 = g0.LottieAnimationView_lottie_renderMode;
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i3, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_asyncUpdates)) {
            int i4 = g0.LottieAnimationView_lottie_asyncUpdates;
            AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i4, asyncUpdates.ordinal());
            if (iOrdinal2 >= RenderMode.values().length) {
                iOrdinal2 = asyncUpdates.ordinal();
            }
            setAsyncUpdates(AsyncUpdates.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(g0.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(g0.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void i() {
        this.f13957i = false;
        this.f13953e.n();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof x) {
            if ((((x) drawable).z ? RenderMode.SOFTWARE : RenderMode.HARDWARE) == RenderMode.SOFTWARE) {
                this.f13953e.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        x xVar = this.f13953e;
        if (drawable2 == xVar) {
            super.invalidateDrawable(xVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j() {
        this.f13959k.add(UserActionTaken.PLAY_OPTION);
        this.f13953e.o();
    }

    public final void k() {
        this.f13953e.b.removeAllListeners();
    }

    public final void l(Animator.AnimatorListener animatorListener) {
        this.f13953e.b.removeListener(animatorListener);
    }

    public final void m() {
        this.f13959k.add(UserActionTaken.PLAY_OPTION);
        this.f13953e.q();
    }

    public final void n(String str, String str2) {
        setCompositionTask(n.a(str2, new k(0, getContext(), str, str2), null));
    }

    public final void o(float f2, float f3) {
        this.f13953e.x(f2, f3);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f13957i) {
            return;
        }
        this.f13953e.o();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f13954f = savedState.f13962a;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        HashSet hashSet = this.f13959k;
        if (!hashSet.contains(userActionTaken) && !TextUtils.isEmpty(this.f13954f)) {
            setAnimation(this.f13954f);
        }
        this.f13955g = savedState.b;
        if (!hashSet.contains(userActionTaken) && (i2 = this.f13955g) != 0) {
            setAnimation(i2);
        }
        if (!hashSet.contains(UserActionTaken.SET_PROGRESS)) {
            this.f13953e.A(savedState.f13963c);
        }
        if (!hashSet.contains(UserActionTaken.PLAY_OPTION) && savedState.f13964d) {
            j();
        }
        if (!hashSet.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f13965e);
        }
        if (!hashSet.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f13966f);
        }
        if (hashSet.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f13967g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f13962a = this.f13954f;
        savedState.b = this.f13955g;
        x xVar = this.f13953e;
        com.airbnb.lottie.utils.f fVar = xVar.b;
        com.airbnb.lottie.utils.f fVar2 = xVar.b;
        savedState.f13963c = fVar.d();
        if (xVar.isVisible()) {
            z = fVar2.f14553m;
        } else {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = xVar.f14598f;
            z = lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY || lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME;
        }
        savedState.f13964d = z;
        savedState.f13965e = xVar.f14601i;
        savedState.f13966f = fVar2.getRepeatMode();
        savedState.f13967g = fVar2.getRepeatCount();
        return savedState;
    }

    public final void p(Bitmap bitmap, String str) {
        x xVar = this.f13953e;
        com.airbnb.lottie.manager.a aVarK = xVar.k();
        if (aVarK == null) {
            com.airbnb.lottie.utils.d.b("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return;
        }
        Map map = aVarK.f14314c;
        if (bitmap == null) {
            y yVar = (y) map.get(str);
            Bitmap bitmap2 = yVar.f14610f;
            yVar.f14610f = null;
        } else {
            Bitmap bitmap3 = ((y) map.get(str)).f14610f;
            aVarK.a(bitmap, str);
        }
        xVar.invalidateSelf();
    }

    public void setAnimation(String str) {
        d0 d0VarA;
        this.f13954f = str;
        int i2 = 0;
        this.f13955g = 0;
        int i3 = 1;
        if (isInEditMode()) {
            d0VarA = new d0(new e(i2, this, str), true);
        } else if (this.f13958j) {
            d0VarA = n.c(getContext(), str);
        } else {
            Context context = getContext();
            HashMap map = n.f14451a;
            d0VarA = n.a(null, new k(i3, context.getApplicationContext(), str, null), null);
        }
        setCompositionTask(d0VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(n.a(null, new androidx.work.impl.utils.g(byteArrayInputStream, 2), new androidx.activity.o(byteArrayInputStream, 25)));
    }

    public void setAnimationFromUrl(String str) {
        d0 d0VarA;
        if (this.f13958j) {
            d0VarA = n.k(getContext(), str);
        } else {
            d0VarA = n.a(null, new k(0, getContext(), str, null), null);
        }
        setCompositionTask(d0VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.f13953e.v = z;
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.f13953e.w = z;
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.f13953e.O = asyncUpdates;
    }

    public void setCacheComposition(boolean z) {
        this.f13958j = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        x xVar = this.f13953e;
        if (z != xVar.x) {
            xVar.x = z;
            xVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        x xVar = this.f13953e;
        if (z != xVar.q) {
            xVar.q = z;
            com.airbnb.lottie.model.layer.d dVar = xVar.r;
            if (dVar != null) {
                dVar.L = z;
            }
            xVar.invalidateSelf();
        }
    }

    public void setComposition(@NonNull j jVar) {
        AsyncUpdates asyncUpdates = d.f14273a;
        x xVar = this.f13953e;
        xVar.setCallback(this);
        this.f13956h = true;
        boolean zR = xVar.r(jVar);
        if (this.f13957i) {
            xVar.o();
        }
        this.f13956h = false;
        if (getDrawable() != xVar || zR) {
            if (!zR) {
                boolean zL = xVar.l();
                setImageDrawable(null);
                setImageDrawable(xVar);
                if (zL) {
                    xVar.q();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f13960l.iterator();
            while (it.hasNext()) {
                ((a0) it.next()).a(jVar);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        x xVar = this.f13953e;
        xVar.f14604l = str;
        f2 f2VarJ = xVar.j();
        if (f2VarJ != null) {
            f2VarJ.f1071f = str;
        }
    }

    public void setFailureListener(z zVar) {
        this.f13951c = zVar;
    }

    public void setFallbackResource(int i2) {
        this.f13952d = i2;
    }

    public void setFontAssetDelegate(a aVar) {
        x xVar = this.f13953e;
        xVar.f14605m = aVar;
        f2 f2Var = xVar.f14602j;
        if (f2Var != null) {
            f2Var.f1070e = aVar;
        }
    }

    public void setFontMap(Map<String, Typeface> map) {
        x xVar = this.f13953e;
        if (map == xVar.f14603k) {
            return;
        }
        xVar.f14603k = map;
        xVar.invalidateSelf();
    }

    public void setFrame(int i2) {
        this.f13953e.s(i2);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.f13953e.f14596d = z;
    }

    public void setImageAssetDelegate(b bVar) {
        com.airbnb.lottie.manager.a aVar = this.f13953e.f14600h;
    }

    public void setImageAssetsFolder(String str) {
        this.f13953e.f14601i = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f13955g = 0;
        this.f13954f = null;
        g();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f13955g = 0;
        this.f13954f = null;
        g();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i2) {
        this.f13955g = 0;
        this.f13954f = null;
        g();
        super.setImageResource(i2);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.f13953e.p = z;
    }

    public void setMaxFrame(int i2) {
        this.f13953e.t(i2);
    }

    public void setMaxProgress(float f2) {
        x xVar = this.f13953e;
        j jVar = xVar.f14594a;
        if (jVar == null) {
            xVar.f14599g.add(new s(xVar, f2, 0));
            return;
        }
        com.airbnb.lottie.utils.f fVar = xVar.b;
        fVar.j(fVar.f14550j, com.airbnb.lottie.utils.h.f(jVar.f14300l, jVar.f14301m, f2));
    }

    public void setMinAndMaxFrame(String str) {
        this.f13953e.w(str);
    }

    public void setMinFrame(int i2) {
        this.f13953e.y(i2);
    }

    public void setMinProgress(float f2) {
        x xVar = this.f13953e;
        j jVar = xVar.f14594a;
        if (jVar == null) {
            xVar.f14599g.add(new s(xVar, f2, 1));
        } else {
            xVar.y((int) com.airbnb.lottie.utils.h.f(jVar.f14300l, jVar.f14301m, f2));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        x xVar = this.f13953e;
        if (xVar.u == z) {
            return;
        }
        xVar.u = z;
        com.airbnb.lottie.model.layer.d dVar = xVar.r;
        if (dVar != null) {
            dVar.q(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        x xVar = this.f13953e;
        xVar.t = z;
        j jVar = xVar.f14594a;
        if (jVar != null) {
            jVar.f14290a.f14283a = z;
        }
    }

    public void setProgress(float f2) {
        this.f13959k.add(UserActionTaken.SET_PROGRESS);
        this.f13953e.A(f2);
    }

    public void setRenderMode(RenderMode renderMode) {
        x xVar = this.f13953e;
        xVar.y = renderMode;
        xVar.e();
    }

    public void setRepeatCount(int i2) {
        this.f13959k.add(UserActionTaken.SET_REPEAT_COUNT);
        this.f13953e.b.setRepeatCount(i2);
    }

    public void setRepeatMode(int i2) {
        this.f13959k.add(UserActionTaken.SET_REPEAT_MODE);
        this.f13953e.b.setRepeatMode(i2);
    }

    public void setSafeMode(boolean z) {
        this.f13953e.f14597e = z;
    }

    public void setSpeed(float f2) {
        this.f13953e.b.f14544d = f2;
    }

    public void setTextDelegate(j0 j0Var) {
        this.f13953e.n = j0Var;
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.f13953e.b.n = z;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        x xVar;
        if (!this.f13956h && drawable == (xVar = this.f13953e) && xVar.l()) {
            i();
        } else if (!this.f13956h && (drawable instanceof x)) {
            x xVar2 = (x) drawable;
            if (xVar2.l()) {
                xVar2.n();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f13953e.u(str);
    }

    public void setMinFrame(String str) {
        this.f13953e.z(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13950a = new i(this, 1);
        this.b = new i(this, 0);
        this.f13952d = 0;
        this.f13953e = new x();
        this.f13956h = false;
        this.f13957i = false;
        this.f13958j = true;
        this.f13959k = new HashSet();
        this.f13960l = new HashSet();
        h(attributeSet, f0.lottieAnimationViewStyle);
    }

    public void setAnimation(int i2) {
        d0 d0VarH;
        this.f13955g = i2;
        this.f13954f = null;
        if (isInEditMode()) {
            d0VarH = new d0(new in.swiggy.swiggylytics.core.eventHandler.a(this, i2, 2), true);
        } else {
            d0VarH = this.f13958j ? n.h(getContext(), i2) : n.i(getContext(), i2, null);
        }
        setCompositionTask(d0VarH);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13950a = new i(this, 1);
        this.b = new i(this, 0);
        this.f13952d = 0;
        this.f13953e = new x();
        this.f13956h = false;
        this.f13957i = false;
        this.f13958j = true;
        this.f13959k = new HashSet();
        this.f13960l = new HashSet();
        h(attributeSet, i2);
    }
}
