package in.swiggy.android.feature.chatbubble.v2.util;

import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.text.android.k;
import in.swiggy.android.commonsFeature.utils.FloatyOrderType;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f47958a = i0.c(4280032284L);
    public static final long b = i0.c(4278210815L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f47959c = i0.c(4278288425L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f47960d = 0;

    public static long a(FloatyOrderType floatyOrderType, m mVar) {
        floatyOrderType.getClass();
        switch (a.f47957a[floatyOrderType.ordinal()]) {
            case 1:
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                i0Var.j0(-2065816188);
                i0Var.s(false);
                return b;
            case 2:
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                i0Var2.j0(-2065813957);
                i0Var2.j0(468356887);
                w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                long jO0 = wVar.o0();
                i0Var2.s(false);
                return jO0;
            case 3:
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                i0Var3.j0(-2065812600);
                i0Var3.s(false);
                return f47959c;
            case 4:
            case 5:
            case 6:
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
                i0Var4.j0(-2065807776);
                long jE = k.e(TextColor.TEXT_COLOR_BUTTON_SECONDARY, i0Var4);
                i0Var4.s(false);
                return jE;
            default:
                throw defpackage.w.y(-2065817779, (androidx.compose.runtime.i0) mVar, false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static FloatyOrderType b(String str) {
        switch (str.hashCode()) {
            case 2195582:
                if (str.equals("Food")) {
                    return FloatyOrderType.FOOD;
                }
                break;
            case 2245473:
                if (str.equals("Help")) {
                    return FloatyOrderType.HELP;
                }
                break;
            case 80986983:
                if (str.equals("Toing")) {
                    return FloatyOrderType.TOING;
                }
                break;
            case 2033034257:
                if (str.equals("Instamart")) {
                    return FloatyOrderType.INSTAMART;
                }
                break;
        }
        return FloatyOrderType.DEFAULT;
    }
}
