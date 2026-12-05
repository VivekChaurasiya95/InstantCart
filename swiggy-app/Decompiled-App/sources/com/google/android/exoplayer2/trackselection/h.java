package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends v {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public final SparseArray M;
    public final SparseBooleanArray N;
    public boolean z;

    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0111  */
    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    public h(Context context) {
        Point point;
        Point point2;
        DisplayManager displayManager;
        CaptioningManager captioningManager;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        if (i2 >= 19 && ((i2 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled())) {
            this.t = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.s = ImmutableList.o(i2 >= 21 ? locale.toLanguageTag() : locale.toString());
            }
        }
        Display display = (i2 < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && com.google.android.exoplayer2.util.x.C(context)) {
            String strY = i2 < 28 ? com.google.android.exoplayer2.util.x.y("sys.display-size") : com.google.android.exoplayer2.util.x.y("vendor.display-size");
            if (!TextUtils.isEmpty(strY)) {
                try {
                    String[] strArrSplit = strY.trim().split(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, -1);
                    if (strArrSplit.length == 2) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        if (i3 > 0 && i4 > 0) {
                            point2 = new Point(i3, i4);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                String strValueOf = String.valueOf(strY);
                LogInstrumentation.e("Util", strValueOf.length() != 0 ? "Invalid display size: ".concat(strValueOf) : new String("Invalid display size: "));
            }
            if ("Sony".equals(com.google.android.exoplayer2.util.x.f19760c) && com.google.android.exoplayer2.util.x.f19761d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                point = new Point(3840, 2160);
            } else {
                point = new Point();
                if (i2 >= 23) {
                    Display.Mode mode = display.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                } else if (i2 >= 17) {
                    display.getRealSize(point);
                } else {
                    display.getSize(point);
                }
            }
            point2 = point;
        } else {
            point = new Point();
            if (i2 >= 23) {
                Display.Mode mode2 = display.getMode();
                point.x = mode2.getPhysicalWidth();
                point.y = mode2.getPhysicalHeight();
            } else if (i2 >= 17) {
                display.getRealSize(point);
            } else {
                display.getSize(point);
            }
            point2 = point;
        }
        f(point2.x, point2.y);
        this.M = new SparseArray();
        this.N = new SparseBooleanArray();
        g();
    }

    @Override // com.google.android.exoplayer2.trackselection.v
    public final w a() {
        return new g(this);
    }

    @Override // com.google.android.exoplayer2.trackselection.v
    public final v c(Set set) {
        super.c(set);
        return this;
    }

    @Override // com.google.android.exoplayer2.trackselection.v
    public final v d(int i2, int i3) {
        this.f19290a = i2;
        this.b = i3;
        return this;
    }

    @Override // com.google.android.exoplayer2.trackselection.v
    public final v e(u uVar) {
        this.x = uVar;
        return this;
    }

    @Override // com.google.android.exoplayer2.trackselection.v
    public final v f(int i2, int i3) {
        super.f(i2, i3);
        return this;
    }

    public final void g() {
        this.z = true;
        this.A = false;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = 0;
        this.J = true;
        this.K = false;
        this.L = true;
    }

    public h() {
        this.M = new SparseArray();
        this.N = new SparseBooleanArray();
        g();
    }

    public h(g gVar) {
        b(gVar);
        this.I = gVar.z;
        this.z = gVar.A;
        this.A = gVar.B;
        this.B = gVar.C;
        this.C = gVar.D;
        this.D = gVar.E;
        this.E = gVar.F;
        this.F = gVar.G;
        this.G = gVar.H;
        this.H = gVar.I;
        this.J = gVar.J;
        this.K = gVar.K;
        this.L = gVar.L;
        SparseArray sparseArray = gVar.M;
        SparseArray sparseArray2 = new SparseArray();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            sparseArray2.put(sparseArray.keyAt(i2), new HashMap((Map) sparseArray.valueAt(i2)));
        }
        this.M = sparseArray2;
        this.N = gVar.N.clone();
    }
}
