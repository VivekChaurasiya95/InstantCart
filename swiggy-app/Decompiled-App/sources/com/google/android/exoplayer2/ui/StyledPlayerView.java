package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.o1;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class StyledPlayerView extends FrameLayout {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f19352a;
    public final AspectRatioFrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f19353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f19354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f19356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SubtitleView f19357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f19358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f19359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0 f19360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FrameLayout f19361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final FrameLayout f19362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o1 f19363m;
    public boolean n;
    public n0 o;
    public boolean p;
    public Drawable q;
    public int r;
    public boolean s;
    public CharSequence t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public boolean z;

    /* JADX WARN: Multi-variable type inference failed */
    public StyledPlayerView(Context context, AttributeSet attributeSet, int i2) {
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        int integer;
        int i5;
        boolean z5;
        int i6;
        int i7;
        boolean z6;
        int i8;
        boolean z7;
        boolean z8;
        super(context, attributeSet, i2);
        u0 u0Var = new u0(this);
        this.f19352a = u0Var;
        if (isInEditMode()) {
            this.b = null;
            this.f19353c = null;
            this.f19354d = null;
            this.f19355e = false;
            this.f19356f = null;
            this.f19357g = null;
            this.f19358h = null;
            this.f19359i = null;
            this.f19360j = null;
            this.f19361k = null;
            this.f19362l = null;
            ImageView imageView = new ImageView(context);
            if (com.google.android.exoplayer2.util.x.f19759a >= 23) {
                Resources resources = getResources();
                imageView.setImageDrawable(resources.getDrawable(o.exo_edit_mode_logo, null));
                imageView.setBackgroundColor(resources.getColor(m.exo_edit_mode_background_color, null));
            } else {
                Resources resources2 = getResources();
                imageView.setImageDrawable(resources2.getDrawable(o.exo_edit_mode_logo));
                imageView.setBackgroundColor(resources2.getColor(m.exo_edit_mode_background_color));
            }
            addView(imageView);
            return;
        }
        int i9 = s.exo_styled_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, w.StyledPlayerView, i2, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(w.StyledPlayerView_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(w.StyledPlayerView_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(w.StyledPlayerView_player_layout_id, i9);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerView_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(w.StyledPlayerView_default_artwork, 0);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerView_use_controller, true);
                int i10 = typedArrayObtainStyledAttributes.getInt(w.StyledPlayerView_surface_type, 1);
                int i11 = typedArrayObtainStyledAttributes.getInt(w.StyledPlayerView_resize_mode, 0);
                int i12 = typedArrayObtainStyledAttributes.getInt(w.StyledPlayerView_show_timeout, 5000);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerView_hide_on_touch, true);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerView_auto_show, true);
                integer = typedArrayObtainStyledAttributes.getInteger(w.StyledPlayerView_show_buffering, 0);
                this.s = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerView_keep_content_on_player_reset, this.s);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i9 = resourceId;
                i4 = i12;
                z6 = z13;
                z4 = z10;
                i3 = i10;
                z2 = z11;
                z3 = z9;
                i7 = resourceId2;
                z5 = zHasValue;
                i6 = color;
                i5 = i11;
                z = z12;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i3 = 1;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i4 = 5000;
            integer = 0;
            i5 = 0;
            z5 = false;
            i6 = 0;
            i7 = 0;
            z6 = true;
        }
        LayoutInflater.from(context).inflate(i9, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(q.exo_content_frame);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i5);
        }
        View viewFindViewById = findViewById(q.exo_shutter);
        this.f19353c = viewFindViewById;
        if (viewFindViewById != null && z5) {
            viewFindViewById.setBackgroundColor(i6);
        }
        if (aspectRatioFrameLayout == null || i3 == 0) {
            i8 = 0;
            this.f19354d = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i3 != 2) {
                if (i3 == 3) {
                    try {
                        int i13 = com.google.android.exoplayer2.video.spherical.k.f19887l;
                        this.f19354d = (View) com.google.android.exoplayer2.video.spherical.k.class.getConstructor(Context.class).newInstance(context);
                        z8 = true;
                    } catch (Exception e2) {
                        kotlinx.io.a.l("spherical_gl_surface_view requires an ExoPlayer dependency", e2);
                        throw r6;
                    }
                } else if (i3 != 4) {
                    this.f19354d = new SurfaceView(context);
                } else {
                    try {
                        int i14 = com.google.android.exoplayer2.video.j.b;
                        this.f19354d = (View) com.google.android.exoplayer2.video.j.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e3) {
                        kotlinx.io.a.l("video_decoder_gl_surface_view requires an ExoPlayer dependency", e3);
                        throw r6;
                    }
                }
                this.f19354d.setLayoutParams(layoutParams);
                this.f19354d.setOnClickListener(u0Var);
                i8 = 0;
                this.f19354d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f19354d, 0);
                z7 = z8;
            } else {
                this.f19354d = new TextureView(context);
            }
            z8 = false;
            this.f19354d.setLayoutParams(layoutParams);
            this.f19354d.setOnClickListener(u0Var);
            i8 = 0;
            this.f19354d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f19354d, 0);
            z7 = z8;
        }
        this.f19355e = z7;
        this.f19361k = (FrameLayout) findViewById(q.exo_ad_overlay);
        this.f19362l = (FrameLayout) findViewById(q.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(q.exo_artwork);
        this.f19356f = imageView2;
        this.p = (!z3 || imageView2 == null) ? i8 : 1;
        if (i7 != 0) {
            this.q = getContext().getDrawable(i7);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(q.exo_subtitles);
        this.f19357g = subtitleView;
        if (subtitleView != null) {
            subtitleView.a();
            subtitleView.b();
        }
        View viewFindViewById2 = findViewById(q.exo_buffering);
        this.f19358h = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.r = integer;
        TextView textView = (TextView) findViewById(q.exo_error_message);
        this.f19359i = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        o0 o0Var = (o0) findViewById(q.exo_controller);
        View viewFindViewById3 = findViewById(q.exo_controller_placeholder);
        if (o0Var != null) {
            this.f19360j = o0Var;
        } else if (viewFindViewById3 != null) {
            o0 o0Var2 = new o0(context, attributeSet);
            this.f19360j = o0Var2;
            o0Var2.setId(q.exo_controller);
            o0Var2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(o0Var2, iIndexOfChild);
        } else {
            this.f19360j = null;
        }
        o0 o0Var3 = this.f19360j;
        this.u = o0Var3 != null ? i4 : i8;
        this.x = z2;
        this.v = z;
        this.w = z6;
        this.n = (!z4 || o0Var3 == null) ? i8 : 1;
        if (o0Var3 != null) {
            t0 t0Var = o0Var3.c0;
            int i15 = t0Var.z;
            if (i15 != 3 && i15 != 2) {
                t0Var.f();
                t0Var.i(2);
            }
            this.f19360j.b.add(u0Var);
        }
        j();
    }

    public static void a(TextureView textureView, int i2) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && height != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && i2 != 0) {
            float f2 = width / 2.0f;
            float f3 = height / 2.0f;
            matrix.postRotate(i2, f2, f3);
            RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f2, f3);
        }
        textureView.setTransform(matrix);
    }

    public final boolean b() {
        o1 o1Var = this.f19363m;
        return o1Var != null && o1Var.e() && this.f19363m.H();
    }

    public final void c(boolean z) {
        if (!(b() && this.w) && m()) {
            o0 o0Var = this.f19360j;
            boolean z2 = o0Var.f() && o0Var.getShowTimeoutMs() <= 0;
            boolean zE = e();
            if (z || z2 || zE) {
                f(zE);
            }
        }
    }

    public final boolean d(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f2 = intrinsicWidth / intrinsicHeight;
                AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f2);
                }
                ImageView imageView = this.f19356f;
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        o1 o1Var = this.f19363m;
        if (o1Var != null && o1Var.e()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        o0 o0Var = this.f19360j;
        if (z && m() && !o0Var.f()) {
            c(true);
            return true;
        }
        if ((m() && o0Var.b(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            c(true);
            return true;
        }
        if (z && m()) {
            c(true);
        }
        return false;
    }

    public final boolean e() {
        o1 o1Var = this.f19363m;
        if (o1Var == null) {
            return true;
        }
        int iZ = o1Var.Z();
        if (!this.v || this.f19363m.A().p()) {
            return false;
        }
        if (iZ != 1 && iZ != 4) {
            o1 o1Var2 = this.f19363m;
            o1Var2.getClass();
            if (o1Var2.H()) {
                return false;
            }
        }
        return true;
    }

    public final void f(boolean z) {
        if (m()) {
            int i2 = z ? 0 : this.u;
            o0 o0Var = this.f19360j;
            o0Var.setShowTimeoutMs(i2);
            t0 t0Var = o0Var.c0;
            o0 o0Var2 = t0Var.f19451a;
            if (!o0Var2.g()) {
                o0Var2.setVisibility(0);
                o0Var2.h();
                View view = o0Var2.f19437e;
                if (view != null) {
                    view.requestFocus();
                }
            }
            t0Var.k();
        }
    }

    public final boolean g() {
        if (m() && this.f19363m != null) {
            o0 o0Var = this.f19360j;
            if (!o0Var.f()) {
                c(true);
                return true;
            }
            if (this.x) {
                o0Var.e();
                return true;
            }
        }
        return false;
    }

    public List<com.airbnb.lottie.network.d> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        int i2 = 26;
        FrameLayout frameLayout = this.f19362l;
        if (frameLayout != null) {
            arrayList.add(new com.airbnb.lottie.network.d(frameLayout, i2));
        }
        o0 o0Var = this.f19360j;
        if (o0Var != null) {
            arrayList.add(new com.airbnb.lottie.network.d(o0Var, i2));
        }
        return ImmutableList.j(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f19361k;
        com.google.android.exoplayer2.util.c.k(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public boolean getControllerAutoShow() {
        return this.v;
    }

    public boolean getControllerHideOnTouch() {
        return this.x;
    }

    public int getControllerShowTimeoutMs() {
        return this.u;
    }

    public Drawable getDefaultArtwork() {
        return this.q;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f19362l;
    }

    public o1 getPlayer() {
        return this.f19363m;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        com.google.android.exoplayer2.util.c.j(aspectRatioFrameLayout);
        return aspectRatioFrameLayout.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f19357g;
    }

    public boolean getUseArtwork() {
        return this.p;
    }

    public boolean getUseController() {
        return this.n;
    }

    public View getVideoSurfaceView() {
        return this.f19354d;
    }

    public final void h() {
        o1 o1Var = this.f19363m;
        com.google.android.exoplayer2.video.u uVarN = o1Var != null ? o1Var.N() : com.google.android.exoplayer2.video.u.f19905e;
        int i2 = uVarN.f19906a;
        int i3 = uVarN.b;
        int i4 = uVarN.f19907c;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f3 = (i3 == 0 || i2 == 0) ? 0.0f : (i2 * uVarN.f19908d) / i3;
        View view = this.f19354d;
        if (view instanceof TextureView) {
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (i4 == 90 || i4 == 270)) {
                f3 = 1.0f / f3;
            }
            int i5 = this.y;
            u0 u0Var = this.f19352a;
            if (i5 != 0) {
                view.removeOnLayoutChangeListener(u0Var);
            }
            this.y = i4;
            if (i4 != 0) {
                view.addOnLayoutChangeListener(u0Var);
            }
            a((TextureView) view, this.y);
        }
        if (!this.f19355e) {
            f2 = f3;
        }
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public final void i() {
        boolean z;
        View view = this.f19358h;
        if (view != null) {
            o1 o1Var = this.f19363m;
            if (o1Var == null || o1Var.Z() != 2) {
                z = false;
            } else {
                int i2 = this.r;
                z = true;
                if (i2 != 2 && (i2 != 1 || !this.f19363m.H())) {
                    z = false;
                }
            }
            view.setVisibility(z ? 0 : 8);
        }
    }

    public final void j() {
        o0 o0Var = this.f19360j;
        if (o0Var == null || !this.n) {
            setContentDescription(null);
        } else if (o0Var.f()) {
            setContentDescription(this.x ? getResources().getString(u.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(u.exo_controls_show));
        }
    }

    public final void k() {
        TextView textView = this.f19359i;
        if (textView != null) {
            CharSequence charSequence = this.t;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
            } else {
                o1 o1Var = this.f19363m;
                if (o1Var != null) {
                    o1Var.c0();
                }
                textView.setVisibility(8);
            }
        }
    }

    public final void l(boolean z) {
        o1 o1Var = this.f19363m;
        View view = this.f19353c;
        ImageView imageView = this.f19356f;
        boolean zD = false;
        if (o1Var == null || o1Var.z().f17202a.isEmpty()) {
            if (this.s) {
                return;
            }
            if (imageView != null) {
                imageView.setImageResource(R.color.transparent);
                imageView.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (z && !this.s && view != null) {
            view.setVisibility(0);
        }
        if (o1Var.z().a()) {
            if (imageView != null) {
                imageView.setImageResource(R.color.transparent);
                imageView.setVisibility(4);
                return;
            }
            return;
        }
        if (view != null) {
            view.setVisibility(0);
        }
        if (this.p) {
            com.google.android.exoplayer2.util.c.j(imageView);
            byte[] bArr = o1Var.p0().f19948k;
            if (bArr != null) {
                zD = d(new BitmapDrawable(getResources(), BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length)));
            }
            if (zD || d(this.q)) {
                return;
            }
        }
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            imageView.setVisibility(4);
        }
    }

    public final boolean m() {
        if (!this.n) {
            return false;
        }
        com.google.android.exoplayer2.util.c.j(this.f19360j);
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (m() && this.f19363m != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.z = true;
                return true;
            }
            if (action == 1 && this.z) {
                this.z = false;
                return performClick();
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m() || this.f19363m == null) {
            return false;
        }
        c(true);
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return g();
    }

    public void setAspectRatioListener(a aVar) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        com.google.android.exoplayer2.util.c.j(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setAspectRatioListener(aVar);
    }

    public void setControllerAutoShow(boolean z) {
        this.v = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.w = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        com.google.android.exoplayer2.util.c.j(this.f19360j);
        this.x = z;
        j();
    }

    public void setControllerOnFullScreenModeChangedListener(e0 e0Var) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setOnFullScreenModeChangedListener(e0Var);
    }

    public void setControllerShowTimeoutMs(int i2) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        this.u = i2;
        if (o0Var.f()) {
            f(e());
        }
    }

    public void setControllerVisibilityListener(n0 n0Var) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        CopyOnWriteArrayList copyOnWriteArrayList = o0Var.b;
        n0 n0Var2 = this.o;
        if (n0Var2 == n0Var) {
            return;
        }
        if (n0Var2 != null) {
            copyOnWriteArrayList.remove(n0Var2);
        }
        this.o = n0Var;
        if (n0Var != null) {
            copyOnWriteArrayList.add(n0Var);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        com.google.android.exoplayer2.util.c.i(this.f19359i != null);
        this.t = charSequence;
        k();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.q != drawable) {
            this.q = drawable;
            l(false);
        }
    }

    public void setErrorMessageProvider(com.google.android.exoplayer2.util.f fVar) {
        if (fVar != null) {
            k();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.s != z) {
            this.s = z;
            l(false);
        }
    }

    public void setPlayer(o1 o1Var) {
        com.google.android.exoplayer2.util.c.i(Looper.myLooper() == Looper.getMainLooper());
        com.google.android.exoplayer2.util.c.e(o1Var == null || o1Var.B() == Looper.getMainLooper());
        o1 o1Var2 = this.f19363m;
        if (o1Var2 == o1Var) {
            return;
        }
        View view = this.f19354d;
        u0 u0Var = this.f19352a;
        if (o1Var2 != null) {
            o1Var2.l(u0Var);
            if (view instanceof TextureView) {
                o1Var2.M((TextureView) view);
            } else if (view instanceof SurfaceView) {
                o1Var2.g0((SurfaceView) view);
            }
        }
        SubtitleView subtitleView = this.f19357g;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f19363m = o1Var;
        boolean zM = m();
        o0 o0Var = this.f19360j;
        if (zM) {
            o0Var.setPlayer(o1Var);
        }
        i();
        k();
        l(true);
        if (o1Var == null) {
            if (o0Var != null) {
                o0Var.e();
                return;
            }
            return;
        }
        if (o1Var.y(27)) {
            if (view instanceof TextureView) {
                o1Var.E((TextureView) view);
            } else if (view instanceof SurfaceView) {
                o1Var.n((SurfaceView) view);
            }
            h();
        }
        if (subtitleView != null && o1Var.y(28)) {
            subtitleView.setCues(o1Var.w());
        }
        o1Var.W(u0Var);
        c(false);
    }

    public void setRepeatToggleModes(int i2) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setRepeatToggleModes(i2);
    }

    public void setResizeMode(int i2) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        com.google.android.exoplayer2.util.c.j(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setResizeMode(i2);
    }

    public void setShowBuffering(int i2) {
        if (this.r != i2) {
            this.r = i2;
            i();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.j(o0Var);
        o0Var.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i2) {
        View view = this.f19353c;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    public void setUseArtwork(boolean z) {
        com.google.android.exoplayer2.util.c.i((z && this.f19356f == null) ? false : true);
        if (this.p != z) {
            this.p = z;
            l(false);
        }
    }

    public void setUseController(boolean z) {
        o0 o0Var = this.f19360j;
        com.google.android.exoplayer2.util.c.i((z && o0Var == null) ? false : true);
        if (this.n == z) {
            return;
        }
        this.n = z;
        if (m()) {
            o0Var.setPlayer(this.f19363m);
        } else if (o0Var != null) {
            o0Var.e();
            o0Var.setPlayer(null);
        }
        j();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.f19354d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    public StyledPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StyledPlayerView(Context context) {
        this(context, null);
    }
}
