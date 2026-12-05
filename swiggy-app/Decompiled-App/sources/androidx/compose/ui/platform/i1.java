package androidx.compose.ui.platform;

import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8060a = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalAccessibilityManager$1.b);
    public static final androidx.compose.runtime.z2 b = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalAutofill$1.b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8061c = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalAutofillTree$1.b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8062d = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalAutofillManager$1.b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8063e = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalClipboardManager$1.b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8064f = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalClipboard$1.b);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8065g = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalGraphicsContext$1.b);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8066h = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalDensity$1.b);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8067i = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalFocusManager$1.b);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8068j = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalFontLoader$1.b);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8069k = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalFontFamilyResolver$1.b);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8070l = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalHapticFeedback$1.b);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8071m = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalInputModeManager$1.b);
    public static final androidx.compose.runtime.z2 n = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalLayoutDirection$1.b);
    public static final androidx.compose.runtime.z2 o = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalProvidableLocaleList$1.b);
    public static final androidx.compose.runtime.z2 p;
    public static final androidx.compose.runtime.z2 q;
    public static final androidx.compose.runtime.z2 r;
    public static final androidx.compose.runtime.z2 s;
    public static final androidx.compose.runtime.z2 t;
    public static final androidx.compose.runtime.z2 u;
    public static final androidx.compose.runtime.z2 v;
    public static final androidx.compose.runtime.x w;
    public static final androidx.compose.runtime.z2 x;

    static {
        LazyKt.lazy(new defpackage.h(13));
        p = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalTextInputService$1.b);
        q = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalSoftwareKeyboardController$1.b);
        r = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalTextToolbar$1.b);
        s = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalUriHandler$1.b);
        t = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalViewConfiguration$1.b);
        u = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalWindowInfo$1.b);
        v = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalPointerIconService$1.b);
        w = new androidx.compose.runtime.x(CompositionLocalsKt$LocalProvidableScrollCaptureInProgress$1.b);
        x = new androidx.compose.runtime.z2(CompositionLocalsKt$LocalCursorBlinkEnabled$1.b);
    }

    public static final void a(final androidx.compose.ui.node.o1 o1Var, final p0 p0Var, final Function2 function2, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1925803616);
        int i3 = (i0Var.g(o1Var) ? 4 : 2) | i2 | (i0Var.g(p0Var) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.runtime.w1 w1VarA = f8060a.a(o1Var.getAccessibilityManager());
            androidx.compose.runtime.w1 w1VarA2 = b.a(o1Var.getAutofill());
            androidx.compose.runtime.w1 w1VarA3 = f8062d.a(o1Var.getAutofillManager());
            androidx.compose.runtime.w1 w1VarA4 = f8061c.a(o1Var.getAutofillTree());
            androidx.compose.runtime.w1 w1VarA5 = f8063e.a(o1Var.getClipboardManager());
            androidx.compose.runtime.w1 w1VarA6 = f8064f.a(o1Var.getClipboard());
            androidx.compose.runtime.w1 w1VarA7 = f8066h.a(o1Var.getDensity());
            androidx.compose.runtime.w1 w1VarA8 = f8067i.a(o1Var.getFocusOwner());
            androidx.compose.runtime.w1 w1VarA9 = f8068j.a(o1Var.getFontLoader());
            w1VarA9.f6829f = false;
            androidx.compose.runtime.w1 w1VarA10 = f8069k.a(o1Var.getFontFamilyResolver());
            w1VarA10.f6829f = false;
            androidx.compose.runtime.j.b(new androidx.compose.runtime.w1[]{w1VarA, w1VarA2, w1VarA3, w1VarA4, w1VarA5, w1VarA6, w1VarA7, w1VarA8, w1VarA9, w1VarA10, f8070l.a(o1Var.getHapticFeedBack()), f8071m.a(o1Var.getInputModeManager()), n.a(o1Var.getLayoutDirection()), p.a(o1Var.getTextInputService()), q.a(o1Var.getSoftwareKeyboardController()), r.a(o1Var.getTextToolbar()), s.a(p0Var), t.a(o1Var.getViewConfiguration()), u.a(o1Var.getWindowInfo()), v.a(o1Var.getPointerIconService()), f8065g.a(o1Var.getGraphicsContext()), androidx.compose.runtime.retain.b.f6646a.a(o1Var.getRetainedValuesStore()), o.a(o1Var.getLocaleList())}, function2, i0Var, ((i3 >> 3) & 112) | 8);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(p0Var, function2, i2) { // from class: androidx.compose.ui.platform.CompositionLocalsKt$ProvideCommonCompositionLocals$1

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p0 f7952c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function2 f7953d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(1);
                    i1.a(this.b, this.f7952c, this.f7953d, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final androidx.compose.runtime.z2 c() {
        return f8066h;
    }
}
