package androidx.compose.foundation.text.contextmenu.internal;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import androidx.compose.animation.core.g0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f4650a = new x();

    public static String a(TextClassification textClassification, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(950061013);
        String strValueOf = String.valueOf(textClassification.getLabel());
        i0Var.s(false);
        return strValueOf;
    }

    public static Unit b(RemoteAction remoteAction) throws PendingIntent.CanceledException {
        PendingIntent actionIntent = remoteAction.getActionIntent();
        if (Build.VERSION.SDK_INT >= 34) {
            androidx.camera.camera2.internal.compat.params.a.c(actionIntent);
        } else {
            actionIntent.send();
        }
        return Unit.f87273a;
    }

    public static String c(RemoteAction remoteAction, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1376593684);
        String string = remoteAction.getTitle().toString();
        i0Var.s(false);
        return string;
    }

    public static void f(androidx.compose.foundation.contextmenu.g gVar, Context context, androidx.compose.foundation.text.contextmenu.data.h hVar) {
        if (context == null) {
            return;
        }
        int i2 = hVar.f4593c;
        TextClassification textClassification = hVar.b;
        int i3 = 6;
        int i4 = 1;
        if (i2 < 0) {
            g0 g0Var = new g0(textClassification, i3);
            Drawable icon = textClassification.getIcon();
            androidx.compose.foundation.contextmenu.g.b(gVar, g0Var, icon != null ? new androidx.compose.runtime.internal.f(new n(icon, i4), true, -1123224187) : null, new d(3, context, textClassification), 6);
        } else {
            RemoteAction remoteAction = textClassification.getActions().get(i2);
            androidx.compose.foundation.contextmenu.g.b(gVar, new g0(remoteAction, 7), ((i2 == 0) || remoteAction.shouldShowIcon()) ? new androidx.compose.runtime.internal.f(new w(remoteAction), true, -1261173016) : null, new androidx.activity.e(remoteAction, 13), 6);
        }
    }

    public final void d(Drawable drawable, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(257732500);
        int i3 = (i0Var.i(drawable) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.ui.n.b, androidx.compose.foundation.contextmenu.h.f2995e);
            boolean zI = i0Var.i(drawable);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new v(drawable, i4);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.h.a(qVarO, (Function1) objU), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m(this, drawable, i2);
        }
    }

    public final void e(final Icon icon, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2116504409);
        int i3 = (i0Var.i(icon) ? 4 : 2) | i2;
        final int i4 = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(icon) | i0Var.g(context);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = icon.loadDrawable(context);
                i0Var.t0(objU);
            }
            Drawable drawable = (Drawable) objU;
            if (drawable == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(this, icon, i2, i4) { // from class: androidx.compose.foundation.text.contextmenu.internal.u

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f4646a;
                        public final /* synthetic */ x b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Icon f4647c;

                        {
                            this.f4646a = i4;
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f4646a;
                            Icon icon2 = this.f4647c;
                            x xVar = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    xVar.e(icon2, mVar2, androidx.compose.runtime.j.t(49));
                                    break;
                                default:
                                    xVar.e(icon2, mVar2, androidx.compose.runtime.j.t(49));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                d(drawable, i0Var, 48);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(this, icon, i2, i5) { // from class: androidx.compose.foundation.text.contextmenu.internal.u

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f4646a;
                public final /* synthetic */ x b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Icon f4647c;

                {
                    this.f4646a = i5;
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f4646a;
                    Icon icon2 = this.f4647c;
                    x xVar = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            xVar.e(icon2, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                        default:
                            xVar.e(icon2, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
