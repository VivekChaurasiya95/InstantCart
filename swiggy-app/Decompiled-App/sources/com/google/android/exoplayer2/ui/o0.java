package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.l1;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 extends FrameLayout {
    public static final float[] Y1;
    public final Drawable A;
    public final RecyclerView A0;
    public final com.google.android.exoplayer2.text.cea.i A1;
    public final Drawable B;
    public final float C;
    public final j0 C0;
    public final ImageView C1;
    public final float D;
    public final String E;
    public final String F;
    public final Drawable G;
    public final Drawable H;
    public final String I;
    public final String J;
    public o1 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public long[] S;
    public boolean[] T;
    public final ImageView T1;
    public final long[] U;
    public final ImageView U1;
    public final boolean[] V;
    public final View V1;
    public long W;
    public final View W1;
    public final View X1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f19434a;
    public final CopyOnWriteArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f19435c;
    public final t0 c0;
    public final g0 c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f19436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f19437e;
    public final PopupWindow e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f19438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f19439g;
    public boolean g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f19440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f19441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f19442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f19443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f19444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f19445m;
    public final TextView n;
    public final y0 o;
    public final StringBuilder p;
    public final Resources p0;
    public final int p1;
    public final Formatter q;
    public final a2 r;
    public final b2 s;
    public final com.appsflyer.internal.i t;
    public final Drawable u;
    public final Drawable v;
    public final Drawable w;
    public final String x;
    public final c0 x1;
    public final String y;
    public final c0 y1;
    public final String z;

    static {
        com.google.android.exoplayer2.m0.a("goog.exo.ui");
        Y1 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(Context context, AttributeSet attributeSet) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        d0 d0Var;
        super(context, null, 0);
        int i2 = 0;
        int resourceId = s.exo_styled_player_control_view;
        this.P = 5000;
        this.R = 0;
        this.Q = 200;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, w.StyledPlayerControlView, 0, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(w.StyledPlayerControlView_controller_layout_id, resourceId);
                this.P = typedArrayObtainStyledAttributes.getInt(w.StyledPlayerControlView_show_timeout, this.P);
                this.R = typedArrayObtainStyledAttributes.getInt(w.StyledPlayerControlView_repeat_toggle_modes, this.R);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_show_rewind_button, true);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_show_fastforward_button, true);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_show_previous_button, true);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_show_next_button, true);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_show_shuffle_button, false);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_show_subtitle_button, false);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_show_vr_button, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(w.StyledPlayerControlView_time_bar_min_update_interval, this.Q));
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(w.StyledPlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                z3 = z15;
                z = z16;
                z8 = z13;
                z2 = z14;
                z6 = z17;
                z7 = z12;
                z4 = z10;
                z5 = z11;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = true;
            z5 = true;
            z6 = true;
            z7 = true;
            z8 = true;
        }
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        d0 d0Var2 = new d0(this);
        this.f19434a = d0Var2;
        this.b = new CopyOnWriteArrayList();
        this.r = new a2();
        this.s = new b2();
        StringBuilder sb = new StringBuilder();
        this.p = sb;
        this.q = new Formatter(sb, Locale.getDefault());
        this.S = new long[0];
        this.T = new boolean[0];
        this.U = new long[0];
        this.V = new boolean[0];
        this.t = new com.appsflyer.internal.i(this, 10);
        this.f19445m = (TextView) findViewById(q.exo_duration);
        this.n = (TextView) findViewById(q.exo_position);
        ImageView imageView = (ImageView) findViewById(q.exo_subtitle);
        this.C1 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(d0Var2);
        }
        ImageView imageView2 = (ImageView) findViewById(q.exo_fullscreen);
        this.T1 = imageView2;
        a0 a0Var = new a0(this, i2);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(a0Var);
        }
        ImageView imageView3 = (ImageView) findViewById(q.exo_minimal_fullscreen);
        this.U1 = imageView3;
        a0 a0Var2 = new a0(this, 0);
        if (imageView3 != null) {
            imageView3.setVisibility(8);
            imageView3.setOnClickListener(a0Var2);
        }
        View viewFindViewById = findViewById(q.exo_settings);
        this.V1 = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(d0Var2);
        }
        View viewFindViewById2 = findViewById(q.exo_playback_speed);
        this.W1 = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(d0Var2);
        }
        View viewFindViewById3 = findViewById(q.exo_audio_track);
        this.X1 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(d0Var2);
        }
        y0 y0Var = (y0) findViewById(q.exo_progress);
        View viewFindViewById4 = findViewById(q.exo_progress_placeholder);
        if (y0Var != null) {
            this.o = y0Var;
            z9 = z;
            d0Var = d0Var2;
        } else if (viewFindViewById4 != null) {
            d0Var = d0Var2;
            z9 = z;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet, v.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(q.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.o = defaultTimeBar;
        } else {
            z9 = z;
            d0Var = d0Var2;
            this.o = null;
        }
        y0 y0Var2 = this.o;
        if (y0Var2 != null) {
            ((DefaultTimeBar) y0Var2).x.add(d0Var);
        }
        View viewFindViewById5 = findViewById(q.exo_play_pause);
        this.f19437e = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(d0Var);
        }
        View viewFindViewById6 = findViewById(q.exo_prev);
        this.f19435c = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(d0Var);
        }
        View viewFindViewById7 = findViewById(q.exo_next);
        this.f19436d = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(d0Var);
        }
        Typeface typefaceA = androidx.core.content.res.m.a(context, p.roboto_medium_numbers);
        View viewFindViewById8 = findViewById(q.exo_rew);
        TextView textView = viewFindViewById8 == null ? (TextView) findViewById(q.exo_rew_with_amount) : null;
        this.f19441i = textView;
        if (textView != null) {
            textView.setTypeface(typefaceA);
        }
        viewFindViewById8 = viewFindViewById8 == null ? textView : viewFindViewById8;
        this.f19439g = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(d0Var);
        }
        View viewFindViewById9 = findViewById(q.exo_ffwd);
        TextView textView2 = viewFindViewById9 == null ? (TextView) findViewById(q.exo_ffwd_with_amount) : null;
        this.f19440h = textView2;
        if (textView2 != null) {
            textView2.setTypeface(typefaceA);
        }
        viewFindViewById9 = viewFindViewById9 == null ? textView2 : viewFindViewById9;
        this.f19438f = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(d0Var);
        }
        ImageView imageView4 = (ImageView) findViewById(q.exo_repeat_toggle);
        this.f19442j = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(d0Var);
        }
        ImageView imageView5 = (ImageView) findViewById(q.exo_shuffle);
        this.f19443k = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(d0Var);
        }
        Resources resources = context.getResources();
        this.p0 = resources;
        this.C = resources.getInteger(r.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.D = resources.getInteger(r.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View viewFindViewById10 = findViewById(q.exo_vr);
        this.f19444l = viewFindViewById10;
        boolean z18 = z3;
        if (viewFindViewById10 != null) {
            i(viewFindViewById10, false);
        }
        t0 t0Var = new t0(this);
        this.c0 = t0Var;
        t0Var.C = z6;
        j0 j0Var = new j0(this, new String[]{resources.getString(u.exo_controls_playback_speed), resources.getString(u.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(o.exo_styled_controls_speed), resources.getDrawable(o.exo_styled_controls_audiotrack)});
        this.C0 = j0Var;
        this.p1 = resources.getDimensionPixelSize(n.exo_settings_offset);
        boolean z19 = z2;
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(s.exo_styled_settings_list, (ViewGroup) null);
        this.A0 = recyclerView;
        recyclerView.setAdapter(j0Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.e1 = popupWindow;
        if (com.google.android.exoplayer2.util.x.f19759a < 23) {
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        popupWindow.setOnDismissListener(d0Var);
        this.g1 = true;
        this.A1 = new com.google.android.exoplayer2.text.cea.i(getResources());
        this.G = resources.getDrawable(o.exo_styled_controls_subtitle_on);
        this.H = resources.getDrawable(o.exo_styled_controls_subtitle_off);
        this.I = resources.getString(u.exo_controls_cc_enabled_description);
        this.J = resources.getString(u.exo_controls_cc_disabled_description);
        this.x1 = new c0(this, 1);
        this.y1 = new c0(this, 0);
        this.c1 = new g0(this, resources.getStringArray(l.exo_controls_playback_speeds), Y1);
        resources.getDrawable(o.exo_styled_controls_fullscreen_exit);
        resources.getDrawable(o.exo_styled_controls_fullscreen_enter);
        this.u = resources.getDrawable(o.exo_styled_controls_repeat_off);
        this.v = resources.getDrawable(o.exo_styled_controls_repeat_one);
        this.w = resources.getDrawable(o.exo_styled_controls_repeat_all);
        this.A = resources.getDrawable(o.exo_styled_controls_shuffle_on);
        this.B = resources.getDrawable(o.exo_styled_controls_shuffle_off);
        resources.getString(u.exo_controls_fullscreen_exit_description);
        resources.getString(u.exo_controls_fullscreen_enter_description);
        this.x = resources.getString(u.exo_controls_repeat_off_description);
        this.y = resources.getString(u.exo_controls_repeat_one_description);
        this.z = resources.getString(u.exo_controls_repeat_all_description);
        this.E = resources.getString(u.exo_controls_shuffle_on_description);
        this.F = resources.getString(u.exo_controls_shuffle_off_description);
        t0Var.h((ViewGroup) findViewById(q.exo_bottom_bar), true);
        t0Var.h(viewFindViewById9, z5);
        t0Var.h(viewFindViewById8, z4);
        t0Var.h(viewFindViewById6, z7);
        t0Var.h(viewFindViewById7, z8);
        t0Var.h(imageView5, z19);
        t0Var.h(imageView, z18);
        t0Var.h(viewFindViewById10, z9);
        t0Var.h(imageView4, this.R != 0);
        addOnLayoutChangeListener(new androidx.camera.view.f(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f2) {
        o1 o1Var = this.K;
        if (o1Var == null) {
            return;
        }
        o1Var.c(new j1(f2, o1Var.a().b));
    }

    public final boolean b(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        o1 o1Var = this.K;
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
                }
            } else if (keyCode == 89) {
                o1Var.n0();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 79 || keyCode == 85) {
                    int iZ = o1Var.Z();
                    if (iZ == 1 || iZ == 4 || !o1Var.H()) {
                        int iZ2 = o1Var.Z();
                        if (iZ2 == 1) {
                            o1Var.b();
                        } else if (iZ2 == 4) {
                            o1Var.F(o1Var.e0(), -9223372036854775807L);
                        }
                        o1Var.d0();
                    } else {
                        o1Var.pause();
                    }
                } else if (keyCode == 87) {
                    o1Var.D();
                } else if (keyCode == 88) {
                    o1Var.t();
                } else if (keyCode == 126) {
                    int iZ3 = o1Var.Z();
                    if (iZ3 == 1) {
                        o1Var.b();
                    } else if (iZ3 == 4) {
                        o1Var.F(o1Var.e0(), -9223372036854775807L);
                    }
                    o1Var.d0();
                } else if (keyCode == 127) {
                    o1Var.pause();
                }
            }
        }
        return true;
    }

    public final void c(androidx.recyclerview.widget.v0 v0Var) {
        this.A0.setAdapter(v0Var);
        o();
        this.g1 = false;
        PopupWindow popupWindow = this.e1;
        popupWindow.dismiss();
        this.g1 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i2 = this.p1;
        popupWindow.showAsDropDown(this, width - i2, (-popupWindow.getHeight()) - i2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList d(e2 e2Var, int i2) {
        String strP;
        String string;
        int i3 = 4;
        Object[] objArrCopyOf = new Object[4];
        ImmutableList immutableList = e2Var.f17202a;
        int i4 = 0;
        int i5 = 0;
        while (i4 < immutableList.size()) {
            d2 d2Var = (d2) immutableList.get(i4);
            if (d2Var.f17131c == i2) {
                l1 l1Var = d2Var.f17130a;
                int i6 = 0;
                while (i6 < l1Var.f18629a) {
                    if (d2Var.b[i6] == i3) {
                        com.google.android.exoplayer2.o0 o0Var = l1Var.f18630c[i6];
                        com.google.android.exoplayer2.text.cea.i iVar = this.A1;
                        Resources resources = (Resources) iVar.b;
                        Resources resources2 = (Resources) iVar.b;
                        String str = o0Var.f18089l;
                        int i7 = o0Var.f18085h;
                        int i8 = o0Var.y;
                        int i9 = o0Var.r;
                        int i10 = i5;
                        int i11 = o0Var.q;
                        String str2 = o0Var.f18086i;
                        int iH = com.google.android.exoplayer2.util.m.h(str);
                        if (iH == -1) {
                            if (com.google.android.exoplayer2.util.m.i(str2) != null) {
                                iH = 2;
                            } else if (com.google.android.exoplayer2.util.m.a(str2) != null) {
                                iH = 1;
                            } else if (i11 != -1 || i9 != -1) {
                                iH = 2;
                            } else if (i8 == -1 && o0Var.z == -1) {
                                iH = -1;
                            } else {
                                iH = 1;
                            }
                        }
                        if (iH == 2) {
                            strP = iVar.t(iVar.r(o0Var), (i11 == -1 || i9 == -1) ? "" : resources.getString(u.exo_track_resolution, Integer.valueOf(i11), Integer.valueOf(i9)), i7 != -1 ? resources2.getString(u.exo_track_bitrate, Float.valueOf(i7 / 1000000.0f)) : "");
                        } else if (iH == 1) {
                            String strP2 = iVar.p(o0Var);
                            if (i8 == -1 || i8 < 1) {
                                string = "";
                            } else if (i8 == 1) {
                                string = resources.getString(u.exo_track_mono);
                            } else if (i8 == 2) {
                                string = resources.getString(u.exo_track_stereo);
                            } else if (i8 == 6 || i8 == 7) {
                                string = resources.getString(u.exo_track_surround_5_point_1);
                            } else {
                                string = i8 != 8 ? resources.getString(u.exo_track_surround) : resources.getString(u.exo_track_surround_7_point_1);
                            }
                            strP = iVar.t(strP2, string, i7 != -1 ? resources2.getString(u.exo_track_bitrate, Float.valueOf(i7 / 1000000.0f)) : "");
                        } else {
                            strP = iVar.p(o0Var);
                        }
                        if (strP.length() == 0) {
                            strP = resources.getString(u.exo_track_unknown);
                        }
                        l0 l0Var = new l0(e2Var, i4, i6, strP);
                        i5 = i10 + 1;
                        if (objArrCopyOf.length < i5) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i5));
                        }
                        objArrCopyOf[i10] = l0Var;
                    }
                    i6++;
                    l1Var = l1Var;
                    immutableList = immutableList;
                    d2Var = d2Var;
                    i3 = 4;
                }
            }
            i4++;
            immutableList = immutableList;
            i3 = 4;
        }
        return ImmutableList.i(i5, objArrCopyOf);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return b(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        t0 t0Var = this.c0;
        int i2 = t0Var.z;
        if (i2 == 3 || i2 == 2) {
            return;
        }
        t0Var.f();
        if (!t0Var.C) {
            t0Var.i(2);
        } else if (t0Var.z == 1) {
            t0Var.f19462m.start();
        } else {
            t0Var.n.start();
        }
    }

    public final boolean f() {
        t0 t0Var = this.c0;
        return t0Var.z == 0 && t0Var.f19451a.g();
    }

    public final boolean g() {
        return getVisibility() == 0;
    }

    public o1 getPlayer() {
        return this.K;
    }

    public int getRepeatToggleModes() {
        return this.R;
    }

    public boolean getShowShuffleButton() {
        return this.c0.b(this.f19443k);
    }

    public boolean getShowSubtitleButton() {
        return this.c0.b(this.C1);
    }

    public int getShowTimeoutMs() {
        return this.P;
    }

    public boolean getShowVrButton() {
        return this.c0.b(this.f19444l);
    }

    public final void h() {
        k();
        j();
        n();
        p();
        r();
        l();
        q();
    }

    public final void i(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.C : this.D);
    }

    public final void j() {
        boolean zY;
        boolean zY2;
        boolean zY3;
        boolean zY4;
        boolean zY5;
        if (g() && this.L) {
            o1 o1Var = this.K;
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
            Resources resources = this.p0;
            View view = this.f19439g;
            if (zY4) {
                o1 o1Var2 = this.K;
                int iR0 = (int) ((o1Var2 != null ? o1Var2.r0() : 5000L) / 1000);
                TextView textView = this.f19441i;
                if (textView != null) {
                    textView.setText(String.valueOf(iR0));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(t.exo_controls_rewind_by_amount_description, iR0, Integer.valueOf(iR0)));
                }
            }
            View view2 = this.f19438f;
            if (zY5) {
                o1 o1Var3 = this.K;
                int iU = (int) ((o1Var3 != null ? o1Var3.U() : 15000L) / 1000);
                TextView textView2 = this.f19440h;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(iU));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(t.exo_controls_fastforward_by_amount_description, iU, Integer.valueOf(iU)));
                }
            }
            i(this.f19435c, zY3);
            i(view, zY4);
            i(view2, zY5);
            i(this.f19436d, zY2);
            y0 y0Var = this.o;
            if (y0Var != null) {
                y0Var.setEnabled(zY);
            }
        }
    }

    public final void k() {
        View view;
        if (g() && this.L && (view = this.f19437e) != null) {
            o1 o1Var = this.K;
            Resources resources = this.p0;
            if (o1Var == null || o1Var.Z() == 4 || this.K.Z() == 1 || !this.K.H()) {
                ((ImageView) view).setImageDrawable(resources.getDrawable(o.exo_styled_controls_play));
                view.setContentDescription(resources.getString(u.exo_controls_play_description));
            } else {
                ((ImageView) view).setImageDrawable(resources.getDrawable(o.exo_styled_controls_pause));
                view.setContentDescription(resources.getString(u.exo_controls_pause_description));
            }
        }
    }

    public final void l() {
        o1 o1Var = this.K;
        if (o1Var == null) {
            return;
        }
        float f2 = o1Var.a().f17874a;
        float f3 = Float.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            g0 g0Var = this.c1;
            float[] fArr = (float[]) g0Var.f19409g;
            if (i2 >= fArr.length) {
                g0Var.f19407e = i3;
                this.C0.f19424e[0] = ((String[]) g0Var.f19408f)[g0Var.f19407e];
                return;
            } else {
                float fAbs = Math.abs(f2 - fArr[i2]);
                if (fAbs < f3) {
                    i3 = i2;
                    f3 = fAbs;
                }
                i2++;
            }
        }
    }

    public final void m() {
        long jV;
        long jL0;
        if (g() && this.L) {
            o1 o1Var = this.K;
            if (o1Var != null) {
                jV = o1Var.V() + this.W;
                jL0 = o1Var.l0() + this.W;
            } else {
                jV = 0;
                jL0 = 0;
            }
            TextView textView = this.n;
            if (textView != null && !this.O) {
                textView.setText(com.google.android.exoplayer2.util.x.x(this.p, this.q, jV));
            }
            y0 y0Var = this.o;
            if (y0Var != null) {
                y0Var.setPosition(jV);
                y0Var.setBufferedPosition(jL0);
            }
            com.appsflyer.internal.i iVar = this.t;
            removeCallbacks(iVar);
            int iZ = o1Var == null ? 1 : o1Var.Z();
            if (o1Var != null && o1Var.a0()) {
                long jMin = Math.min(y0Var != null ? y0Var.getPreferredUpdateDelay() : 1000L, 1000 - (jV % 1000));
                float f2 = o1Var.a().f17874a;
                postDelayed(iVar, com.google.android.exoplayer2.util.x.j(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (long) (jMin / f2) : 1000L, this.Q, 1000L));
            } else {
                if (iZ == 4 || iZ == 1) {
                    return;
                }
                postDelayed(iVar, 1000L);
            }
        }
    }

    public final void n() {
        ImageView imageView;
        if (g() && this.L && (imageView = this.f19442j) != null) {
            if (this.R == 0) {
                i(imageView, false);
                return;
            }
            o1 o1Var = this.K;
            String str = this.x;
            Drawable drawable = this.u;
            if (o1Var == null) {
                i(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            i(imageView, true);
            int iH0 = o1Var.h0();
            if (iH0 == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (iH0 == 1) {
                imageView.setImageDrawable(this.v);
                imageView.setContentDescription(this.y);
            } else {
                if (iH0 != 2) {
                    return;
                }
                imageView.setImageDrawable(this.w);
                imageView.setContentDescription(this.z);
            }
        }
    }

    public final void o() {
        RecyclerView recyclerView = this.A0;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i2 = this.p1;
        int iMin = Math.min(recyclerView.getMeasuredWidth(), width - (i2 * 2));
        PopupWindow popupWindow = this.e1;
        popupWindow.setWidth(iMin);
        popupWindow.setHeight(Math.min(getHeight() - (i2 * 2), recyclerView.getMeasuredHeight()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t0 t0Var = this.c0;
        t0Var.f19451a.addOnLayoutChangeListener(t0Var.x);
        this.L = true;
        if (f()) {
            t0Var.g();
        }
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t0 t0Var = this.c0;
        t0Var.f19451a.removeOnLayoutChangeListener(t0Var.x);
        this.L = false;
        removeCallbacks(this.t);
        t0Var.f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        View view = this.c0.b;
        if (view != null) {
            view.layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    public final void p() {
        ImageView imageView;
        if (g() && this.L && (imageView = this.f19443k) != null) {
            o1 o1Var = this.K;
            if (!this.c0.b(imageView)) {
                i(imageView, false);
                return;
            }
            String str = this.F;
            Drawable drawable = this.B;
            if (o1Var == null) {
                i(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            i(imageView, true);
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
    public final void q() {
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
        o1 o1Var = this.K;
        if (o1Var == null) {
            return;
        }
        boolean z5 = this.M;
        long j3 = -9223372036854775807L;
        long j4 = 0;
        b2 b2Var = this.s;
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
        this.N = z;
        this.W = 0L;
        c2 c2VarA2 = o1Var.A();
        if (c2VarA2.p()) {
            z2 = true;
            i2 = 0;
        } else {
            int iE0 = o1Var.e0();
            boolean z8 = this.N;
            int i8 = z8 ? 0 : iE0;
            int iO2 = z8 ? c2VarA2.o() - 1 : iE0;
            long j5 = 0;
            i2 = 0;
            while (i8 <= iO2) {
                long j6 = j3;
                if (i8 == iE0) {
                    this.W = com.google.android.exoplayer2.util.x.O(j5);
                }
                c2VarA2.n(i8, b2Var);
                if (b2Var.n == j6) {
                    com.google.android.exoplayer2.util.c.i(this.N ^ z7);
                    break;
                }
                int i9 = b2Var.o;
                while (i9 <= b2Var.p) {
                    a2 a2Var = this.r;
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
                                    jArr = this.S;
                                    if (i2 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.S = Arrays.copyOf(jArr, length);
                                        this.T = Arrays.copyOf(this.T, length);
                                    }
                                    this.S[i2] = com.google.android.exoplayer2.util.x.O(j5 + j2);
                                    boolean[] zArr = this.T;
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
                                jArr = this.S;
                                if (i2 == jArr.length) {
                                    if (jArr.length == 0) {
                                        length = 1;
                                    } else {
                                        length = jArr.length * 2;
                                    }
                                    this.S = Arrays.copyOf(jArr, length);
                                    this.T = Arrays.copyOf(this.T, length);
                                }
                                this.S[i2] = com.google.android.exoplayer2.util.x.O(j5 + j2);
                                boolean[] zArr2 = this.T;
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
        TextView textView = this.f19445m;
        if (textView != null) {
            textView.setText(com.google.android.exoplayer2.util.x.x(this.p, this.q, jO));
        }
        y0 y0Var = this.o;
        if (y0Var != null) {
            y0Var.setDuration(jO);
            long[] jArr2 = this.U;
            int length2 = jArr2.length;
            int i12 = i2 + length2;
            long[] jArr3 = this.S;
            if (i12 > jArr3.length) {
                this.S = Arrays.copyOf(jArr3, i12);
                this.T = Arrays.copyOf(this.T, i12);
            }
            System.arraycopy(jArr2, 0, this.S, i2, length2);
            System.arraycopy(this.V, 0, this.T, i2, length2);
            long[] jArr4 = this.S;
            boolean[] zArr3 = this.T;
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) y0Var;
            com.google.android.exoplayer2.util.c.e((i12 == 0 || !(jArr4 == null || zArr3 == null)) ? z2 : false);
            defaultTimeBar.M = i12;
            defaultTimeBar.N = jArr4;
            defaultTimeBar.O = zArr3;
            defaultTimeBar.e();
        }
        m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        c0 c0Var = this.x1;
        c0Var.getClass();
        List list = Collections.EMPTY_LIST;
        c0Var.f19386d = list;
        c0 c0Var2 = this.y1;
        c0Var2.getClass();
        c0Var2.f19386d = list;
        o1 o1Var = this.K;
        ImageView imageView = this.C1;
        if (o1Var != null && o1Var.y(30) && this.K.y(29)) {
            e2 e2VarZ = this.K.z();
            ImmutableList immutableListD = d(e2VarZ, 1);
            c0Var2.f19386d = immutableListD;
            o0 o0Var = c0Var2.f19389g;
            o1 o1Var2 = o0Var.K;
            j0 j0Var = o0Var.C0;
            o1Var2.getClass();
            com.google.android.exoplayer2.trackselection.w wVarC = o1Var2.C();
            if (immutableListD.isEmpty()) {
                j0Var.f19424e[1] = o0Var.getResources().getString(u.exo_track_selection_none);
            } else if (c0Var2.w(wVarC.x)) {
                for (int i2 = 0; i2 < immutableListD.size(); i2++) {
                    l0 l0Var = (l0) immutableListD.get(i2);
                    if (l0Var.f19429a.f17132d[l0Var.b]) {
                        j0Var.f19424e[1] = l0Var.f19430c;
                        break;
                    }
                }
            } else {
                j0Var.f19424e[1] = o0Var.getResources().getString(u.exo_track_selection_auto);
            }
            if (this.c0.b(imageView)) {
                c0Var.x(d(e2VarZ, 3));
            } else {
                c0Var.x(ImmutableList.m());
            }
        }
        i(imageView, c0Var.e() > 0);
    }

    public void setAnimationEnabled(boolean z) {
        this.c0.C = z;
    }

    public void setOnFullScreenModeChangedListener(e0 e0Var) {
        boolean z = e0Var != null;
        ImageView imageView = this.T1;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = e0Var != null;
        ImageView imageView2 = this.U1;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void setPlayer(o1 o1Var) {
        com.google.android.exoplayer2.util.c.i(Looper.myLooper() == Looper.getMainLooper());
        com.google.android.exoplayer2.util.c.e(o1Var == null || o1Var.B() == Looper.getMainLooper());
        o1 o1Var2 = this.K;
        if (o1Var2 == o1Var) {
            return;
        }
        d0 d0Var = this.f19434a;
        if (o1Var2 != null) {
            o1Var2.l(d0Var);
        }
        this.K = o1Var;
        if (o1Var != null) {
            o1Var.W(d0Var);
        }
        h();
    }

    public void setProgressUpdateListener(h0 h0Var) {
    }

    public void setRepeatToggleModes(int i2) {
        this.R = i2;
        o1 o1Var = this.K;
        if (o1Var != null) {
            int iH0 = o1Var.h0();
            if (i2 == 0 && iH0 != 0) {
                this.K.f0(0);
            } else if (i2 == 1 && iH0 == 2) {
                this.K.f0(1);
            } else if (i2 == 2 && iH0 == 1) {
                this.K.f0(2);
            }
        }
        this.c0.h(this.f19442j, i2 != 0);
        n();
    }

    public void setShowFastForwardButton(boolean z) {
        this.c0.h(this.f19438f, z);
        j();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.M = z;
        q();
    }

    public void setShowNextButton(boolean z) {
        this.c0.h(this.f19436d, z);
        j();
    }

    public void setShowPreviousButton(boolean z) {
        this.c0.h(this.f19435c, z);
        j();
    }

    public void setShowRewindButton(boolean z) {
        this.c0.h(this.f19439g, z);
        j();
    }

    public void setShowShuffleButton(boolean z) {
        this.c0.h(this.f19443k, z);
        p();
    }

    public void setShowSubtitleButton(boolean z) {
        this.c0.h(this.C1, z);
    }

    public void setShowTimeoutMs(int i2) {
        this.P = i2;
        if (f()) {
            this.c0.g();
        }
    }

    public void setShowVrButton(boolean z) {
        this.c0.h(this.f19444l, z);
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.Q = com.google.android.exoplayer2.util.x.i(i2, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f19444l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            i(view, onClickListener != null);
        }
    }
}
