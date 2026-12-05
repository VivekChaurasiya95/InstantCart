package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.o1;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends FrameLayout {
    public final Drawable A;
    public long A0;
    public final Drawable B;
    public final float C;
    public final float D;
    public final String E;
    public final String F;
    public o1 G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public long T;
    public long[] U;
    public boolean[] V;
    public final long[] W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f19411a;
    public final CopyOnWriteArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f19412c;
    public final boolean[] c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f19413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f19414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f19415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f19416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f19417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f19418i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f19419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f19420k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f19421l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f19422m;
    public final y0 n;
    public final StringBuilder o;
    public final Formatter p;
    public long p0;
    public final a2 q;
    public final b2 r;
    public final e s;
    public final e t;
    public final Drawable u;
    public final Drawable v;
    public final Drawable w;
    public final String x;
    public final String y;
    public final String z;

    static {
        com.google.android.exoplayer2.m0.a("goog.exo.ui");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.google.android.exoplayer2.ui.e] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.exoplayer2.ui.e] */
    public j(Context context, AttributeSet attributeSet) {
        super(context, null, 0);
        final int i2 = 0;
        int resourceId = s.exo_player_control_view;
        this.L = 5000;
        this.N = 0;
        this.M = 200;
        this.T = -9223372036854775807L;
        final int i3 = 1;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, w.PlayerControlView, 0, 0);
            try {
                this.L = typedArrayObtainStyledAttributes.getInt(w.PlayerControlView_show_timeout, this.L);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(w.PlayerControlView_controller_layout_id, resourceId);
                this.N = typedArrayObtainStyledAttributes.getInt(w.PlayerControlView_repeat_toggle_modes, this.N);
                this.O = typedArrayObtainStyledAttributes.getBoolean(w.PlayerControlView_show_rewind_button, this.O);
                this.P = typedArrayObtainStyledAttributes.getBoolean(w.PlayerControlView_show_fastforward_button, this.P);
                this.Q = typedArrayObtainStyledAttributes.getBoolean(w.PlayerControlView_show_previous_button, this.Q);
                this.R = typedArrayObtainStyledAttributes.getBoolean(w.PlayerControlView_show_next_button, this.R);
                this.S = typedArrayObtainStyledAttributes.getBoolean(w.PlayerControlView_show_shuffle_button, this.S);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(w.PlayerControlView_time_bar_min_update_interval, this.M));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.b = new CopyOnWriteArrayList();
        this.q = new a2();
        this.r = new b2();
        StringBuilder sb = new StringBuilder();
        this.o = sb;
        this.p = new Formatter(sb, Locale.getDefault());
        this.U = new long[0];
        this.V = new boolean[0];
        this.W = new long[0];
        this.c0 = new boolean[0];
        g gVar = new g(this);
        this.f19411a = gVar;
        this.s = new Runnable(this) { // from class: com.google.android.exoplayer2.ui.e
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i2;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        jVar.j();
                        break;
                    default:
                        jVar.c();
                        break;
                }
            }
        };
        this.t = new Runnable(this) { // from class: com.google.android.exoplayer2.ui.e
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        jVar.j();
                        break;
                    default:
                        jVar.c();
                        break;
                }
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        y0 y0Var = (y0) findViewById(q.exo_progress);
        View viewFindViewById = findViewById(q.exo_progress_placeholder);
        if (y0Var != null) {
            this.n = y0Var;
        } else if (viewFindViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet);
            defaultTimeBar.setId(q.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.n = defaultTimeBar;
        } else {
            this.n = null;
        }
        this.f19421l = (TextView) findViewById(q.exo_duration);
        this.f19422m = (TextView) findViewById(q.exo_position);
        y0 y0Var2 = this.n;
        if (y0Var2 != null) {
            ((DefaultTimeBar) y0Var2).x.add(gVar);
        }
        View viewFindViewById2 = findViewById(q.exo_play);
        this.f19414e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(gVar);
        }
        View viewFindViewById3 = findViewById(q.exo_pause);
        this.f19415f = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(gVar);
        }
        View viewFindViewById4 = findViewById(q.exo_prev);
        this.f19412c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(gVar);
        }
        View viewFindViewById5 = findViewById(q.exo_next);
        this.f19413d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(gVar);
        }
        View viewFindViewById6 = findViewById(q.exo_rew);
        this.f19417h = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(gVar);
        }
        View viewFindViewById7 = findViewById(q.exo_ffwd);
        this.f19416g = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(gVar);
        }
        ImageView imageView = (ImageView) findViewById(q.exo_repeat_toggle);
        this.f19418i = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(gVar);
        }
        ImageView imageView2 = (ImageView) findViewById(q.exo_shuffle);
        this.f19419j = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(gVar);
        }
        View viewFindViewById8 = findViewById(q.exo_vr);
        this.f19420k = viewFindViewById8;
        setShowVrButton(false);
        g(viewFindViewById8, false, false);
        Resources resources = context.getResources();
        this.C = resources.getInteger(r.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.D = resources.getInteger(r.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.u = resources.getDrawable(o.exo_controls_repeat_off);
        this.v = resources.getDrawable(o.exo_controls_repeat_one);
        this.w = resources.getDrawable(o.exo_controls_repeat_all);
        this.A = resources.getDrawable(o.exo_controls_shuffle_on);
        this.B = resources.getDrawable(o.exo_controls_shuffle_off);
        this.x = resources.getString(u.exo_controls_repeat_off_description);
        this.y = resources.getString(u.exo_controls_repeat_one_description);
        this.z = resources.getString(u.exo_controls_repeat_all_description);
        this.E = resources.getString(u.exo_controls_shuffle_on_description);
        this.F = resources.getString(u.exo_controls_shuffle_off_description);
        this.A0 = -9223372036854775807L;
    }

    public static void b(o1 o1Var) {
        int iZ = o1Var.Z();
        if (iZ == 1) {
            o1Var.b();
        } else if (iZ == 4) {
            o1Var.F(o1Var.e0(), -9223372036854775807L);
        }
        o1Var.d0();
    }

    public final boolean a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        o1 o1Var = this.G;
        if (o1Var == null) {
            return false;
        }
        if (keyCode != 90 && keyCode != 89 && keyCode != 85 && keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 87 && keyCode != 88) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                if (o1Var.Z() != 4) {
                    o1Var.m0();
                    return true;
                }
            } else {
                if (keyCode == 89) {
                    o1Var.n0();
                    return true;
                }
                if (keyEvent.getRepeatCount() == 0) {
                    if (keyCode == 79 || keyCode == 85) {
                        int iZ = o1Var.Z();
                        if (iZ != 1 && iZ != 4 && o1Var.H()) {
                            o1Var.pause();
                            return true;
                        }
                        b(o1Var);
                    } else {
                        if (keyCode == 87) {
                            o1Var.D();
                            return true;
                        }
                        if (keyCode == 88) {
                            o1Var.t();
                            return true;
                        }
                        if (keyCode == 126) {
                            b(o1Var);
                            return true;
                        }
                        if (keyCode == 127) {
                            o1Var.pause();
                            return true;
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void c() {
        if (e()) {
            setVisibility(8);
            for (i iVar : this.b) {
                getVisibility();
                ((k) iVar).f19428c.j();
            }
            removeCallbacks(this.s);
            removeCallbacks(this.t);
            this.T = -9223372036854775807L;
        }
    }

    public final void d() {
        e eVar = this.t;
        removeCallbacks(eVar);
        if (this.L <= 0) {
            this.T = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j2 = this.L;
        this.T = jUptimeMillis + j2;
        if (this.H) {
            postDelayed(eVar, j2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.t);
        } else if (motionEvent.getAction() == 1) {
            d();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e() {
        return getVisibility() == 0;
    }

    public final boolean f() {
        o1 o1Var = this.G;
        return (o1Var == null || o1Var.Z() == 4 || this.G.Z() == 1 || !this.G.H()) ? false : true;
    }

    public final void g(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.C : this.D);
        view.setVisibility(z ? 0 : 8);
    }

    public o1 getPlayer() {
        return this.G;
    }

    public int getRepeatToggleModes() {
        return this.N;
    }

    public boolean getShowShuffleButton() {
        return this.S;
    }

    public int getShowTimeoutMs() {
        return this.L;
    }

    public boolean getShowVrButton() {
        View view = this.f19420k;
        return view != null && view.getVisibility() == 0;
    }

    public final void h() {
        boolean zY;
        boolean zY2;
        boolean zY3;
        boolean zY4;
        boolean zY5;
        if (e() && this.H) {
            o1 o1Var = this.G;
            if (o1Var != null) {
                zY = o1Var.y(5);
                zY3 = o1Var.y(7);
                zY4 = o1Var.y(11);
                zY5 = o1Var.y(12);
                zY2 = o1Var.y(9);
            } else {
                zY = false;
                zY2 = false;
                zY3 = false;
                zY4 = false;
                zY5 = false;
            }
            g(this.f19412c, this.Q, zY3);
            g(this.f19417h, this.O, zY4);
            g(this.f19416g, this.P, zY5);
            g(this.f19413d, this.R, zY2);
            y0 y0Var = this.n;
            if (y0Var != null) {
                y0Var.setEnabled(zY);
            }
        }
    }

    public final void i() {
        boolean z;
        boolean z2;
        if (e() && this.H) {
            boolean zF = f();
            View view = this.f19414e;
            boolean z3 = true;
            if (view != null) {
                z = zF && view.isFocused();
                if (com.google.android.exoplayer2.util.x.f19759a < 21) {
                    z2 = z;
                } else {
                    z2 = zF && f.a(view);
                }
                view.setVisibility(zF ? 8 : 0);
            } else {
                z = false;
                z2 = false;
            }
            View view2 = this.f19415f;
            if (view2 != null) {
                z |= !zF && view2.isFocused();
                if (com.google.android.exoplayer2.util.x.f19759a < 21) {
                    z3 = z;
                } else if (zF || !f.a(view2)) {
                    z3 = false;
                }
                z2 |= z3;
                view2.setVisibility(zF ? 0 : 8);
            }
            if (z) {
                boolean zF2 = f();
                if (!zF2 && view != null) {
                    view.requestFocus();
                } else if (zF2 && view2 != null) {
                    view2.requestFocus();
                }
            }
            if (z2) {
                boolean zF3 = f();
                if (!zF3 && view != null) {
                    view.sendAccessibilityEvent(8);
                } else {
                    if (!zF3 || view2 == null) {
                        return;
                    }
                    view2.sendAccessibilityEvent(8);
                }
            }
        }
    }

    public final void j() {
        long jV;
        long jL0;
        if (e() && this.H) {
            o1 o1Var = this.G;
            if (o1Var != null) {
                jV = o1Var.V() + this.p0;
                jL0 = o1Var.l0() + this.p0;
            } else {
                jV = 0;
                jL0 = 0;
            }
            boolean z = jV != this.A0;
            this.A0 = jV;
            TextView textView = this.f19422m;
            if (textView != null && !this.K && z) {
                textView.setText(com.google.android.exoplayer2.util.x.x(this.o, this.p, jV));
            }
            y0 y0Var = this.n;
            if (y0Var != null) {
                y0Var.setPosition(jV);
                y0Var.setBufferedPosition(jL0);
            }
            e eVar = this.s;
            removeCallbacks(eVar);
            int iZ = o1Var == null ? 1 : o1Var.Z();
            if (o1Var != null && o1Var.a0()) {
                long jMin = Math.min(y0Var != null ? y0Var.getPreferredUpdateDelay() : 1000L, 1000 - (jV % 1000));
                float f2 = o1Var.a().f17874a;
                postDelayed(eVar, com.google.android.exoplayer2.util.x.j(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (long) (jMin / f2) : 1000L, this.M, 1000L));
            } else {
                if (iZ == 4 || iZ == 1) {
                    return;
                }
                postDelayed(eVar, 1000L);
            }
        }
    }

    public final void k() {
        ImageView imageView;
        if (e() && this.H && (imageView = this.f19418i) != null) {
            if (this.N == 0) {
                g(imageView, false, false);
                return;
            }
            o1 o1Var = this.G;
            String str = this.x;
            Drawable drawable = this.u;
            if (o1Var == null) {
                g(imageView, true, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            g(imageView, true, true);
            int iH0 = o1Var.h0();
            if (iH0 == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (iH0 == 1) {
                imageView.setImageDrawable(this.v);
                imageView.setContentDescription(this.y);
            } else if (iH0 == 2) {
                imageView.setImageDrawable(this.w);
                imageView.setContentDescription(this.z);
            }
            imageView.setVisibility(0);
        }
    }

    public final void l() {
        ImageView imageView;
        if (e() && this.H && (imageView = this.f19419j) != null) {
            o1 o1Var = this.G;
            if (!this.S) {
                g(imageView, false, false);
                return;
            }
            String str = this.F;
            Drawable drawable = this.B;
            if (o1Var == null) {
                g(imageView, true, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            g(imageView, true, true);
            if (o1Var.j0()) {
                drawable = this.A;
            }
            imageView.setImageDrawable(drawable);
            if (o1Var.j0()) {
                str = this.E;
            }
            imageView.setContentDescription(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x003a A[EDGE_INSN: B:17:0x003a->B:18:0x003b BREAK  A[LOOP:0: B:11:0x0028->B:15:0x0035]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    public final void m() {
        boolean z;
        boolean z2;
        int i2;
        long j2;
        long[] jArr;
        com.google.android.exoplayer2.source.ads.a aVarA;
        int i3;
        int i4;
        c2 c2Var;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int length;
        o1 o1Var = this.G;
        if (o1Var == null) {
            return;
        }
        boolean z5 = this.I;
        long j3 = -9223372036854775807L;
        long j4 = 0;
        b2 b2Var = this.r;
        boolean z6 = false;
        boolean z7 = true;
        if (!z5) {
            z = false;
            break;
        }
        c2 c2VarA = o1Var.A();
        if (c2VarA.o() <= 100) {
            int iO = c2VarA.o();
            int i7 = 0;
            while (true) {
                if (i7 >= iO) {
                    z = true;
                    break;
                } else {
                    if (c2VarA.m(i7, b2Var, 0L).n == -9223372036854775807L) {
                        z = false;
                        break;
                    }
                    i7++;
                }
            }
        } else {
            z = false;
            break;
        }
        this.J = z;
        this.p0 = 0L;
        c2 c2VarA2 = o1Var.A();
        if (c2VarA2.p()) {
            z2 = true;
            i2 = 0;
        } else {
            int iE0 = o1Var.e0();
            boolean z8 = this.J;
            int i8 = z8 ? 0 : iE0;
            int iO2 = z8 ? c2VarA2.o() - 1 : iE0;
            long j5 = 0;
            i2 = 0;
            while (i8 <= iO2) {
                long j6 = j3;
                if (i8 == iE0) {
                    this.p0 = com.google.android.exoplayer2.util.x.O(j5);
                }
                c2VarA2.n(i8, b2Var);
                if (b2Var.n == j6) {
                    com.google.android.exoplayer2.util.c.i(this.J ^ z7);
                    break;
                }
                int i9 = b2Var.o;
                while (i9 <= b2Var.p) {
                    a2 a2Var = this.q;
                    c2VarA2.f(i9, a2Var, z6);
                    long j7 = j4;
                    com.google.android.exoplayer2.source.ads.b bVar = a2Var.f16863g;
                    int i10 = bVar.f18170d;
                    int i11 = bVar.f18168a;
                    while (i10 < i11) {
                        long jD = a2Var.d(i10);
                        if (jD == Long.MIN_VALUE) {
                            long j8 = a2Var.f16860d;
                            if (j8 == j6) {
                                c2Var = c2VarA2;
                                z3 = true;
                            } else {
                                jD = j8;
                                j2 = jD + a2Var.f16861e;
                                if (j2 >= j7) {
                                    jArr = this.U;
                                    if (i2 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.U = Arrays.copyOf(jArr, length);
                                        this.V = Arrays.copyOf(this.V, length);
                                    }
                                    this.U[i2] = com.google.android.exoplayer2.util.x.O(j5 + j2);
                                    boolean[] zArr = this.V;
                                    aVarA = a2Var.f16863g.a(i10);
                                    i3 = aVarA.b;
                                    if (i3 != -1) {
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < i3) {
                                                c2Var = c2VarA2;
                                                z3 = true;
                                                z4 = false;
                                                break;
                                            }
                                            i5 = i4;
                                            i6 = aVarA.f18161d[i5];
                                            c2Var = c2VarA2;
                                            z3 = true;
                                            if (i6 != 0 || i6 == 1) {
                                                z4 = true;
                                                break;
                                            } else {
                                                i4 = i5 + 1;
                                                c2VarA2 = c2Var;
                                            }
                                        }
                                    } else {
                                        c2Var = c2VarA2;
                                        z3 = true;
                                        z4 = true;
                                    }
                                    zArr[i2] = !z4;
                                    i2++;
                                } else {
                                    c2Var = c2VarA2;
                                    z3 = true;
                                }
                            }
                        } else {
                            j2 = jD + a2Var.f16861e;
                            if (j2 >= j7) {
                                jArr = this.U;
                                if (i2 == jArr.length) {
                                    if (jArr.length == 0) {
                                        length = 1;
                                    } else {
                                        length = jArr.length * 2;
                                    }
                                    this.U = Arrays.copyOf(jArr, length);
                                    this.V = Arrays.copyOf(this.V, length);
                                }
                                this.U[i2] = com.google.android.exoplayer2.util.x.O(j5 + j2);
                                boolean[] zArr2 = this.V;
                                aVarA = a2Var.f16863g.a(i10);
                                i3 = aVarA.b;
                                if (i3 != -1) {
                                    c2Var = c2VarA2;
                                    z3 = true;
                                    z4 = true;
                                } else {
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            c2Var = c2VarA2;
                                            z3 = true;
                                            z4 = false;
                                            break;
                                        } else {
                                            i5 = i4;
                                            i6 = aVarA.f18161d[i5];
                                            c2Var = c2VarA2;
                                            z3 = true;
                                            if (i6 != 0) {
                                            }
                                            z4 = true;
                                            break;
                                        }
                                        i4 = i5 + 1;
                                        c2VarA2 = c2Var;
                                    }
                                }
                                zArr2[i2] = !z4;
                                i2++;
                            } else {
                                c2Var = c2VarA2;
                                z3 = true;
                            }
                        }
                        i10++;
                        z7 = z3;
                        iE0 = iE0;
                        c2VarA2 = c2Var;
                        j6 = -9223372036854775807L;
                    }
                    i9++;
                    j4 = j7;
                    c2VarA2 = c2VarA2;
                    z6 = false;
                    j6 = -9223372036854775807L;
                }
                j5 += b2Var.n;
                i8++;
                c2VarA2 = c2VarA2;
                j3 = -9223372036854775807L;
                z6 = false;
            }
            z2 = z7;
            j4 = j5;
        }
        long jO = com.google.android.exoplayer2.util.x.O(j4);
        TextView textView = this.f19421l;
        if (textView != null) {
            textView.setText(com.google.android.exoplayer2.util.x.x(this.o, this.p, jO));
        }
        y0 y0Var = this.n;
        if (y0Var != null) {
            y0Var.setDuration(jO);
            long[] jArr2 = this.W;
            int length2 = jArr2.length;
            int i12 = i2 + length2;
            long[] jArr3 = this.U;
            if (i12 > jArr3.length) {
                this.U = Arrays.copyOf(jArr3, i12);
                this.V = Arrays.copyOf(this.V, i12);
            }
            System.arraycopy(jArr2, 0, this.U, i2, length2);
            System.arraycopy(this.c0, 0, this.V, i2, length2);
            long[] jArr4 = this.U;
            boolean[] zArr3 = this.V;
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) y0Var;
            com.google.android.exoplayer2.util.c.e((i12 == 0 || !(jArr4 == null || zArr3 == null)) ? z2 : false);
            defaultTimeBar.M = i12;
            defaultTimeBar.N = jArr4;
            defaultTimeBar.O = zArr3;
            defaultTimeBar.e();
        }
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        long j2 = this.T;
        if (j2 != -9223372036854775807L) {
            long jUptimeMillis = j2 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                c();
            } else {
                postDelayed(this.t, jUptimeMillis);
            }
        } else if (e()) {
            d();
        }
        i();
        h();
        k();
        l();
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        removeCallbacks(this.s);
        removeCallbacks(this.t);
    }

    public void setPlayer(o1 o1Var) {
        com.google.android.exoplayer2.util.c.i(Looper.myLooper() == Looper.getMainLooper());
        com.google.android.exoplayer2.util.c.e(o1Var == null || o1Var.B() == Looper.getMainLooper());
        o1 o1Var2 = this.G;
        if (o1Var2 == o1Var) {
            return;
        }
        g gVar = this.f19411a;
        if (o1Var2 != null) {
            o1Var2.l(gVar);
        }
        this.G = o1Var;
        if (o1Var != null) {
            o1Var.W(gVar);
        }
        i();
        h();
        k();
        l();
        m();
    }

    public void setProgressUpdateListener(h hVar) {
    }

    public void setRepeatToggleModes(int i2) {
        this.N = i2;
        o1 o1Var = this.G;
        if (o1Var != null) {
            int iH0 = o1Var.h0();
            if (i2 == 0 && iH0 != 0) {
                this.G.f0(0);
            } else if (i2 == 1 && iH0 == 2) {
                this.G.f0(1);
            } else if (i2 == 2 && iH0 == 1) {
                this.G.f0(2);
            }
        }
        k();
    }

    public void setShowFastForwardButton(boolean z) {
        this.P = z;
        h();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.I = z;
        m();
    }

    public void setShowNextButton(boolean z) {
        this.R = z;
        h();
    }

    public void setShowPreviousButton(boolean z) {
        this.Q = z;
        h();
    }

    public void setShowRewindButton(boolean z) {
        this.O = z;
        h();
    }

    public void setShowShuffleButton(boolean z) {
        this.S = z;
        l();
    }

    public void setShowTimeoutMs(int i2) {
        this.L = i2;
        if (e()) {
            d();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.f19420k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.M = com.google.android.exoplayer2.util.x.i(i2, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f19420k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            g(view, getShowVrButton(), onClickListener != null);
        }
    }
}
