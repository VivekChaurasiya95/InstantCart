package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.text.h1;
import androidx.compose.material.v3;
import androidx.compose.material.w2;
import androidx.compose.material.x;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.compose.screen.host.ActionButton;
import in.swiggy.android.compose.screen.host.CornerRadius;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.GiftCardPreviewCard;
import in.swiggy.android.compose.screen.host.Header;
import in.swiggy.android.compose.screen.host.InputType;
import in.swiggy.android.compose.screen.host.MessageCard;
import in.swiggy.android.compose.screen.host.MobileNumberInput;
import in.swiggy.android.compose.screen.host.PersonalMessageCard;
import in.swiggy.android.compose.screen.host.RecipientOption;
import in.swiggy.android.compose.screen.host.RecipientToggleCard;
import in.swiggy.android.compose.screen.host.RecipientType;
import in.swiggy.android.compose.screen.host.TextInput;
import in.swiggy.android.compose.screen.host.ThemeColor;
import in.swiggy.android.compose.screen.host.ThemeItemStyle;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.compose.screen.host.ThemeSelectorCard;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n {
    public static final void a(String str, boolean z, boolean z2, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1139983446);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            q qVarE = n2.e(qVar, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f, 12.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.instamart_widgets.di.b.i(new y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, z ? in.swiggy.android.dls.compose.superbutton.e.f44492a : in.swiggy.android.dls.compose.superbutton.d.f44487a, z2 ? v.f44518a : in.swiggy.android.dls.compose.superbutton.w.f44519a, r.b, ButtonElevationConfig.OFF, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792), n2.e(androidx.compose.ui.n.b, 1.0f), null, null, null, null, i0Var, 48, 60);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new x(str, z, z2, function0, qVar, i2);
        }
    }

    public static final void b(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(462444920);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, androidx.compose.foundation.layout.c.a(1.0f, n2.e(androidx.compose.ui.n.b, 1.0f), false), i0Var, 468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(qVarI, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            c(i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 16);
        }
    }

    public static final void c(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1216677945);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            q qVarK = androidx.compose.foundation.layout.k.k(n2.f3607c, 16.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(R.drawable.ic_menu_gallery, i0Var, 6);
            i0Var.j0(468356887);
            androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.6f, 14), 5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, 28.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var, 440, 56);
            n1.a(i0Var, n2.g(nVar, 8.0f));
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_preview_placeholder), TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 15);
        }
    }

    public static final void d(int i2, androidx.compose.runtime.m mVar, q qVar, String str, boolean z) {
        int i3;
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2106718204);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            String strR = r(str);
            i0Var.j0(-1626591996);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            dVar.c(strR);
            if (z) {
                i0Var.j0(826810420);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                int i5 = dVar.i(new s0(wVar.M1(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                try {
                    dVar.c(" " + in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_optional_suffix));
                    dVar.f(i5);
                    i0Var.s(false);
                } catch (Throwable th) {
                    dVar.f(i5);
                    throw th;
                }
            } else {
                i0Var.j0(827024351);
                i0Var.s(false);
                dVar.c(" *");
            }
            androidx.compose.ui.text.h hVarJ = dVar.j();
            i0Var.s(false);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            int i6 = ((i4 >> 6) & 14) | 3456;
            qVar2 = androidx.compose.ui.n.b;
            com.facebook.internal.x.d(qVar2, hVarJ, textStyleV2, textColor, 0, null, 0, false, null, null, false, i0Var, i6, 2032);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.map.p(str, z, qVar2, i2);
        }
    }

    public static final void e(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        jVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(203005261);
        int i3 = (i0Var.i(jVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(403695928, new g(function0, FlowExtKt.collectAsStateWithLifecycle(jVar.n, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7)), i0Var), i0Var, 54);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 24, qVar2, jVar, function0);
        }
    }

    public static final void f(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar, Function0 function0, Function0 function1, boolean z, boolean z2, boolean z3, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        w0 w0Var;
        jVar.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-207682884);
        int i3 = i2 | (i0Var.i(jVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | 1572864;
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e eVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e) FlowExtKt.collectAsStateWithLifecycle(jVar.n, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
            in.swiggy.android.compose.instamart.error.j jVar2 = (in.swiggy.android.compose.instamart.error.j) FlowExtKt.collectAsStateWithLifecycle(((in.swiggy.android.compose.instamart.error.b) jVar.s.getF87262a()).f33145d, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
            in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) ((in.swiggy.android.viewmodelfactoryutils.error.j) jVar.q.getF87262a()).r.getF87262a();
            in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) jVar.r.getF87262a();
            boolean zI = i0Var.i(jVar);
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var2) {
                w0Var = w0Var2;
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$1$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$1$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$1$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onErrorAction", "onErrorAction(Lin/swiggy/android/compose/instamart/error/InstamartErrorAction;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$1$1);
                objU = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$1$1;
            } else {
                w0Var = w0Var2;
            }
            Function1 function2 = (Function1) ((kotlin.reflect.f) objU);
            boolean zI2 = i0Var.i(jVar);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$2$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$2$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$2$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onThemeSelected", "onThemeSelected(Ljava/lang/String;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$2$1);
                objU2 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$2$1;
            }
            Function1 function3 = (Function1) ((kotlin.reflect.f) objU2);
            boolean zI3 = i0Var.i(jVar);
            Object objU3 = i0Var.U();
            if (zI3 || objU3 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$3$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$3$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$3$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onRecipientSelected", "onRecipientSelected(Lin/swiggy/android/compose/screen/host/RecipientType;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$3$1);
                objU3 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$3$1;
            }
            Function1 function4 = (Function1) ((kotlin.reflect.f) objU3);
            boolean zI4 = i0Var.i(jVar);
            Object objU4 = i0Var.U();
            if (zI4 || objU4 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$4$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$4$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$4$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onMobileChanged", "onMobileChanged(Ljava/lang/String;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$4$1);
                objU4 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$4$1;
            }
            Function1 function5 = (Function1) ((kotlin.reflect.f) objU4);
            boolean zI5 = i0Var.i(jVar);
            Object objU5 = i0Var.U();
            if (zI5 || objU5 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$5$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$5$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$5$1(0, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onMobileFocusLost", "onMobileFocusLost()V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$5$1);
                objU5 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$5$1;
            }
            Function0 function6 = (Function0) ((kotlin.reflect.f) objU5);
            boolean zI6 = i0Var.i(jVar);
            Object objU6 = i0Var.U();
            if (zI6 || objU6 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$6$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$6$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$6$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onRecipientNameChanged", "onRecipientNameChanged(Ljava/lang/String;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$6$1);
                objU6 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$6$1;
            }
            Function1 function7 = (Function1) ((kotlin.reflect.f) objU6);
            boolean zI7 = i0Var.i(jVar);
            Object objU7 = i0Var.U();
            if (zI7 || objU7 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$7$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$7$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$7$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onSenderNameChanged", "onSenderNameChanged(Ljava/lang/String;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$7$1);
                objU7 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$7$1;
            }
            Function1 function8 = (Function1) ((kotlin.reflect.f) objU7);
            boolean zI8 = i0Var.i(jVar);
            Object objU8 = i0Var.U();
            if (zI8 || objU8 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$8$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$8$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$8$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onPrefilledMessageSelected", "onPrefilledMessageSelected(Lin/swiggy/android/compose/screen/host/ThemeMessage;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$8$1);
                objU8 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$8$1;
            }
            Function1 function9 = (Function1) ((kotlin.reflect.f) objU8);
            boolean zI9 = i0Var.i(jVar);
            Object objU9 = i0Var.U();
            if (zI9 || objU9 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$9$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$9$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$9$1(1, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onMessageChanged", "onMessageChanged(Ljava/lang/String;)V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$9$1);
                objU9 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$9$1;
            }
            Function1 function10 = (Function1) ((kotlin.reflect.f) objU9);
            boolean zI10 = i0Var.i(jVar);
            Object objU10 = i0Var.U();
            if (zI10 || objU10 == w0Var) {
                GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$10$1 giftCardCustomizationScreenKt$GiftCardCustomizationScreen$10$1 = new GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$10$1(0, jVar, in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.class, "onShuffleClicked", "onShuffleClicked()V", 0);
                i0Var.t0(giftCardCustomizationScreenKt$GiftCardCustomizationScreen$10$1);
                objU10 = giftCardCustomizationScreenKt$GiftCardCustomizationScreen$10$1;
            }
            g(eVar, function0, jVar2, aVar, hVar, function2, function3, function4, function5, function6, function7, function8, function9, function10, (Function0) ((kotlin.reflect.f) objU10), function1, z, z2, z3, i0Var, i3 & 112, (i3 << 9) & 2147418112);
            i0Var = i0Var;
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(jVar, function0, function1, z, z2, z3, qVar2, i2);
        }
    }

    public static final void g(final in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e eVar, final Function0 function0, final in.swiggy.android.compose.instamart.error.j jVar, final in.swiggy.android.dls.imageloading.a aVar, final in.swiggy.android.dls.imageloading.h hVar, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function0 function5, final Function1 function6, final Function1 function7, final Function1 function8, final Function1 function9, final Function0 function10, final Function0 function11, final boolean z, final boolean z2, final boolean z3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        Function0 function12;
        int i5;
        i0 i0Var;
        eVar.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        function11.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-810160547);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var2.g(eVar) : i0Var2.i(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            function12 = function0;
            i4 |= i0Var2.i(function12) ? 32 : 16;
        } else {
            function12 = function0;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? i0Var2.g(jVar) : i0Var2.i(jVar) ? 256 : 128;
        }
        int i6 = i2 & 3072;
        int i7 = Barcode.FORMAT_PDF417;
        if (i6 == 0) {
            i4 |= (i2 & 4096) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var2.i(hVar) ? 16384 : 8192;
        }
        int i8 = i2 & 196608;
        int i9 = Streams.DEFAULT_BUFFER_SIZE;
        if (i8 == 0) {
            i4 |= i0Var2.i(function1) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var2.i(function2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var2.i(function3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= i0Var2.i(function4) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var2.i(function5) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.i(function6) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.i(function7) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.i(function8) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            if (!i0Var2.i(function9)) {
                i7 = 1024;
            }
            i5 |= i7;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.i(function10) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (i0Var2.i(function11)) {
                i9 = 131072;
            }
            i5 |= i9;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= i0Var2.h(z) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= i0Var2.h(z2) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= i0Var2.h(z3) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= i0Var2.g(androidx.compose.ui.n.b) ? 536870912 : 268435456;
        }
        if (i0Var2.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            final p pVarA = o.a(i0Var2);
            final androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
            final f2 f2Var = (f2) i0Var2.k(i1.q);
            final Function0 function13 = function12;
            i0Var = i0Var2;
            com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-2115512824, new Function2() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.h
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v13 */
                /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r1v18 */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ?? r1;
                    q qVarG;
                    float f2;
                    int i10;
                    boolean z4;
                    boolean z5;
                    String strA;
                    i0 i0Var3;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var4 = (i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        boolean z6 = z2;
                        q qVarE = z6 ? n2.e(nVar, 1.0f) : n2.f3607c;
                        i0Var4.j0(468356887);
                        w wVar = (w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var4.s(false);
                        q qVarD = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
                        Unit unit = Unit.f87273a;
                        androidx.compose.ui.focus.j jVar3 = jVar2;
                        boolean zI = i0Var4.i(jVar3);
                        f2 f2Var2 = f2Var;
                        boolean zG = zI | i0Var4.g(f2Var2);
                        Object objU = i0Var4.U();
                        if (zG || objU == androidx.compose.runtime.l.f6605a) {
                            objU = new k(0, jVar3, f2Var2);
                            i0Var4.t0(objU);
                        }
                        q qVarI = z2.i(z2.k(androidx.compose.foundation.layout.k.o(f0.a(qVarD, unit, (PointerInputEventHandler) objU), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)));
                        androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
                        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                        a0 a0VarA = z.a(dVar, eVar2, i0Var4, 0);
                        int iHashCode = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarI);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function14 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function14);
                        } else {
                            i0Var4.w0();
                        }
                        Function2 function15 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var4, a0VarA, function15);
                        Function2 function16 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var4, kVarM, function16);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function17 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var4, numValueOf, function17);
                        Function1 function18 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var4, function18);
                        Function2 function19 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var4, qVarD2, function19);
                        if (z6) {
                            i0Var4.j0(937781732);
                        } else {
                            i0Var4.j0(949122028);
                            n.q(0, i0Var4, null, function13, z);
                        }
                        i0Var4.s(false);
                        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.d dVar2 = in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.d.f33359a;
                        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e eVar3 = eVar;
                        if (Intrinsics.e(eVar3, dVar2)) {
                            i0Var4.j0(-1631943732);
                            n.i(i0Var4, 0);
                            i0Var4.s(false);
                        } else {
                            if (eVar3 instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.c) {
                                i0Var4.j0(949437236);
                                in.swiggy.android.compose.instamart.error.i.b(jVar, aVar, n2.f3607c, 0, 0, function1, !z6, i0Var4, 384, 24);
                                i0Var4.s(false);
                            } else {
                                if (!(eVar3 instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b)) {
                                    throw defpackage.w.y(-1631940967, i0Var4, false);
                                }
                                i0Var4.j0(950079091);
                                q qVarE2 = z6 ? n2.e(nVar, 1.0f) : n2.f3607c;
                                a0 a0VarA2 = z.a(dVar, eVar2, i0Var4, 0);
                                int iHashCode2 = Long.hashCode(i0Var4.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                                q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarE2);
                                i0Var4.n0();
                                if (i0Var4.S) {
                                    i0Var4.l(function14);
                                } else {
                                    i0Var4.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var4, a0VarA2, function15);
                                androidx.compose.runtime.j.r(i0Var4, kVarM2, function16);
                                androidx.activity.a.u(iHashCode2, i0Var4, function17, i0Var4, function18);
                                androidx.compose.runtime.j.r(i0Var4, qVarD3, function19);
                                i0Var4.j0(-622703308);
                                if (z6) {
                                    i0Var4.j0(-1012853563);
                                    r1 = 0;
                                    i0Var4.s(false);
                                    qVarG = nVar;
                                } else {
                                    r1 = 0;
                                    i0Var4.j0(-1012761958);
                                    qVarG = androidx.compose.foundation.f2.g(new r1(1.0f, true), androidx.compose.foundation.f2.f(i0Var4), true);
                                    i0Var4.s(false);
                                }
                                i0Var4.s(r1);
                                q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarG);
                                a0 a0VarA3 = z.a(dVar, eVar2, i0Var4, r1);
                                int iHashCode3 = Long.hashCode(i0Var4.T);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                                q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarM);
                                i0Var4.n0();
                                if (i0Var4.S) {
                                    i0Var4.l(function14);
                                } else {
                                    i0Var4.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var4, a0VarA3, function15);
                                androidx.compose.runtime.j.r(i0Var4, kVarM3, function16);
                                androidx.activity.a.u(iHashCode3, i0Var4, function17, i0Var4, function18);
                                androidx.compose.runtime.j.r(i0Var4, qVarD4, function19);
                                p pVar = pVarA;
                                if (z6) {
                                    f2 = 20.0f;
                                    i10 = 0;
                                    i0Var4.j0(-1415178952);
                                    i0Var4.s(false);
                                } else {
                                    i0Var4.j0(-1402215465);
                                    i10 = 0;
                                    n.h((in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) eVar3, pVar, i0Var4, 0);
                                    f2 = 20.0f;
                                    com.swiggy.gandalf.widgets.v2.h.D(nVar, 20.0f, i0Var4, false);
                                }
                                q0 q0Var = o.f33311a;
                                pVar.getClass();
                                q qVarH = androidx.compose.ui.graphics.i0.h(nVar, new a(pVar, 2));
                                a0 a0VarA4 = z.a(dVar, eVar2, i0Var4, i10);
                                int iHashCode4 = Long.hashCode(i0Var4.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
                                q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarH);
                                i0Var4.n0();
                                if (i0Var4.S) {
                                    i0Var4.l(function14);
                                } else {
                                    i0Var4.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var4, a0VarA4, function15);
                                androidx.compose.runtime.j.r(i0Var4, kVarM4, function16);
                                androidx.activity.a.u(iHashCode4, i0Var4, function17, i0Var4, function18);
                                androidx.compose.runtime.j.r(i0Var4, qVarD5, function19);
                                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) eVar3;
                                String str = bVar.b;
                                CustomizeItemWidget customizeItemWidget = bVar.f33346a;
                                ThemeSelectorCard themeSelectorCard = customizeItemWidget.b;
                                MessageCard messageCard = customizeItemWidget.f33903e;
                                n.p(themeSelectorCard.f34610a, customizeItemWidget.f33905g, str, themeSelectorCard.f34612d, themeSelectorCard.f34613e, hVar, function2, i0Var4, 0);
                                n1.a(i0Var4, n2.g(nVar, f2));
                                RecipientToggleCard recipientToggleCard = customizeItemWidget.f33901c;
                                n.o(recipientToggleCard.f34563a, recipientToggleCard.b, bVar.f33347c, function3, i0Var4, 0);
                                n1.a(i0Var4, n2.g(nVar, f2));
                                n.n(bVar, function4, function5, function6, function7, i0Var4, 0);
                                n1.a(i0Var4, n2.g(nVar, f2));
                                PersonalMessageCard personalMessageCard = messageCard.f34549a;
                                Header header = personalMessageCard.f34552a;
                                boolean z7 = personalMessageCard.f34553c;
                                List listI = in.swiggy.android.widget.instamart.item.kit.marker.c.I(customizeItemWidget, str);
                                boolean z8 = messageCard.b;
                                String str2 = bVar.n;
                                int i11 = personalMessageCard.b;
                                int i12 = customizeItemWidget.f33903e.f34549a.b;
                                n.l(header, z7, listI, z8, str2, i11, (i12 <= 0 || str2.length() <= i12) ? null : androidx.camera.camera2.internal.l.j(personalMessageCard.b, "Max ", " characters allowed"), function8, function9, function10, i0Var4, 0);
                                i0 i0Var5 = i0Var4;
                                n1.a(i0Var5, n2.g(nVar, 24.0f));
                                i0Var5.s(true);
                                i0Var5.s(true);
                                if (z3) {
                                    i0Var5.j0(-2120389318);
                                    ActionButton actionButtonT = in.swiggy.android.widget.multisizemxn.item.n.t(bVar);
                                    if (actionButtonT == null || (strA = actionButtonT.f33852c) == null || StringsKt.T(strA)) {
                                        strA = null;
                                    }
                                    if (strA == null) {
                                        i0Var5.j0(-622584183);
                                        strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var5, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_save);
                                        z5 = false;
                                        i0Var5.s(false);
                                    } else {
                                        z5 = false;
                                        i0Var5.j0(-622586663);
                                        i0Var5.s(false);
                                    }
                                    z4 = true;
                                    n.a(strA, in.swiggy.android.widget.multisizemxn.item.n.q(bVar), bVar.q, function11, androidx.compose.ui.graphics.i0.h(nVar, new a(pVar, 1)), i0Var5, 0);
                                } else {
                                    z4 = true;
                                    z5 = false;
                                    i0Var5.j0(-2136334354);
                                }
                                i0Var5.s(z5);
                                i0Var5.s(z4);
                                i0Var5.s(z5);
                                i0Var3 = i0Var5;
                            }
                            i0Var3.s(z4);
                        }
                        z4 = true;
                        i0Var3 = i0Var4;
                        i0Var3.s(z4);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    n.g(eVar, function0, jVar, aVar, hVar, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, z, z2, z3, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar, p pVar, androidx.compose.runtime.m mVar, int i2) {
        Object next;
        Object failure;
        long jC;
        Function2 function2;
        GiftCardPreviewCard giftCardPreviewCard;
        Function1 function1;
        androidx.compose.ui.n nVar;
        Function2 function3;
        float f2;
        boolean z;
        ThemeColor themeColor;
        i0 i0Var = (i0) mVar;
        i0Var.l0(819058512);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2) | (i0Var.g(pVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            String strS = in.swiggy.android.widget.multisizemxn.item.n.s(bVar);
            CustomizeItemWidget customizeItemWidget = bVar.f33346a;
            String str = null;
            if (StringsKt.T(strS)) {
                strS = null;
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            q qVarA = androidx.compose.foundation.layout.c.a(1.0f, n2.e(nVar2, 1.0f), false);
            boolean z2 = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new a(pVar, 0);
                i0Var.t0(objU);
            }
            q qVarA2 = androidx.compose.ui.draw.n.a(androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU), fVarB);
            String str2 = bVar.b;
            customizeItemWidget.getClass();
            GiftCardPreviewCard giftCardPreviewCard2 = customizeItemWidget.f33900a;
            ArrayList arrayList = customizeItemWidget.f33905g;
            if (StringsKt.T(str2)) {
                str2 = customizeItemWidget.b.f34611c;
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((ThemeMap) next).f34605a, str2));
            ThemeMap themeMap = (ThemeMap) next;
            if (themeMap == null) {
                themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
            }
            ThemeMap themeMap2 = themeMap;
            if (themeMap2 != null && (themeColor = themeMap2.f34607d) != null) {
                str = themeColor.f34603a;
            }
            if (str == null) {
                str = "";
            }
            if (StringsKt.T(str)) {
                jC = androidx.compose.ui.graphics.i0.c(4294965479L);
            } else {
                try {
                    kotlin.k kVar = Result.b;
                    failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Object a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294965479L));
                if (failure instanceof Result.Failure) {
                    failure = a0Var;
                }
                jC = ((androidx.compose.ui.graphics.a0) failure).f7017a;
            }
            q qVarD = androidx.compose.foundation.p.d(qVarA2, jC, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            if (strS != null) {
                i0Var.j0(1373694089);
                giftCardPreviewCard = giftCardPreviewCard2;
                function1 = function7;
                function3 = function4;
                function2 = function5;
                f2 = 1.0f;
                nVar = nVar2;
                coil.compose.l.a(strS, null, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1573296, 952);
                i0Var.s(false);
            } else {
                function2 = function5;
                giftCardPreviewCard = giftCardPreviewCard2;
                function1 = function7;
                nVar = nVar2;
                function3 = function4;
                f2 = 1.0f;
                i0Var.j0(1373910593);
                c(i0Var, 0);
                i0Var.s(false);
            }
            q qVarK = androidx.compose.foundation.layout.k.k(n2.e(nVar, f2), 16.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6887j, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            GiftCardPreviewCard giftCardPreviewCard3 = giftCardPreviewCard;
            if (StringsKt.T(giftCardPreviewCard3.b)) {
                if (StringsKt.T(giftCardPreviewCard3.f33930a)) {
                    z = true;
                    i0Var.j0(433997756);
                } else {
                    i0Var.j0(452851553);
                    z = true;
                    com.facebook.internal.x.g(giftCardPreviewCard3.f33930a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                    i0Var = i0Var;
                }
                i0Var.s(false);
            } else {
                i0Var.j0(452551938);
                coil.compose.l.a(giftCardPreviewCard3.b, giftCardPreviewCard3.f33930a, n2.g(nVar, 20.0f), null, null, null, null, i0Var, 384, 1016);
                i0Var.s(false);
                z = true;
            }
            i0 i0Var2 = i0Var;
            com.facebook.internal.x.g(giftCardPreviewCard3.f33933e + giftCardPreviewCard3.f33932d, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8184);
            i0Var = i0Var2;
            i0Var.s(z);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(bVar, pVar, i2, 13);
        }
    }

    public static final void i(androidx.compose.runtime.m mVar, int i2) {
        Float fValueOf = Float.valueOf(1.0f);
        i0 i0Var = (i0) mVar;
        i0Var.l0(488869862);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            b(i0Var, 0);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.g(nVar, 20.0f));
            m(16.0f, Float.valueOf(0.35f), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 54, 12);
            float f2 = 12.0f;
            n1.a(i0Var, n2.g(nVar, 12.0f));
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i0Var.j0(-1200879244);
            int i3 = 0;
            while (i3 < 4) {
                m(72.0f, null, new androidx.compose.ui.unit.g(72.0f), 8.0f, i0Var, 3462, 2);
                i3++;
                f2 = f2;
            }
            float f3 = f2;
            i0Var.s(false);
            i0Var.s(true);
            n1.a(i0Var, n2.g(nVar, 20.0f));
            m(16.0f, Float.valueOf(0.5f), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 54, 12);
            n1.a(i0Var, n2.g(nVar, f3));
            m(48.0f, fValueOf, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 54, 12);
            n1.a(i0Var, n2.g(nVar, 20.0f));
            m(16.0f, Float.valueOf(0.45f), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 54, 12);
            n1.a(i0Var, n2.g(nVar, f3));
            m(96.0f, fValueOf, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 54, 12);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 14);
        }
    }

    public static final void j(String str, String str2, String str3, String str4, Function1 function1, Function1 function2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        String str5;
        String str6;
        i0 i0Var = (i0) mVar;
        i0Var.l0(945823264);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str5 = str2;
            i3 |= i0Var.g(str5) ? 32 : 16;
        } else {
            str5 = str2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            str6 = str4;
            i3 |= i0Var.g(str6) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            str6 = str4;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.i(function0) ? 1048576 : 524288;
        }
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.activity.result.contract.k kVar = new androidx.activity.result.contract.k(2);
            boolean zI = i0Var.i(context) | ((i3 & 57344) == 16384) | ((458752 & i3) == 131072);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new androidx.compose.foundation.i(16, context, function1, function2);
                i0Var.t0(objU);
            }
            androidx.activity.compose.r rVarA = com.google.common.util.concurrent.c.A(kVar, (Function1) objU, i0Var, 0);
            boolean zI2 = i0Var.i(rVarA);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.cartcrouton.f(rVarA, 2);
                i0Var.t0(objU2);
            }
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_pick_contact);
            int i4 = i3 << 3;
            String str7 = str5;
            String str8 = str6;
            in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.f.b(str7, function1, n2.e(androidx.compose.ui.n.b, 1.0f), str3, str8, false, new h1(0, 3, 0, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU), function0, false, androidx.compose.runtime.internal.g.d(83490527, new v3(str, 3), i0Var), androidx.compose.runtime.internal.g.d(-953519874, new androidx.compose.foundation.contextmenu.i(11, strA, (Function0) objU2), i0Var), i0Var, ((i3 >> 3) & 14) | 1573248 | ((i3 >> 9) & 112) | (i4 & 7168) | (i4 & 57344) | ((i3 << 6) & 234881024), 432, 1696);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigation3.ui.h(str, str2, str3, str4, function1, function2, function0, i2, 1);
        }
    }

    public static final void k(TextInput textInput, String str, String str2, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        InputType inputType = textInput.f34601c;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2087084000);
        int i3 = i2 | (i0Var.g(textInput) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.g(str2) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            int[] iArr = m.b;
            int i4 = iArr[inputType.ordinal()] == 1 ? in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_name_recipient_fallback : in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_name_sender_fallback;
            int i5 = iArr[inputType.ordinal()] == 1 ? in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_name_placeholder_recipient : in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_name_placeholder_sender;
            i0Var.j0(-61978519);
            String strR = r(textInput.f34600a);
            if (StringsKt.T(strR)) {
                strR = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, i4);
            }
            i0Var.s(false);
            d(0, i0Var, null, strR, textInput.f34602d);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.g(nVar, 8.0f));
            i0Var.j0(-61970641);
            String strA = textInput.b;
            if (StringsKt.T(strA)) {
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, i5);
            }
            i0Var.s(false);
            in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.f.b(str, function1, n2.e(nVar, 1.0f), strA, str2, false, null, null, false, null, null, i0Var, ((i3 >> 3) & 14) | 100663680 | ((i3 >> 6) & 112) | ((i3 << 6) & 57344), 0, 7904);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 5, textInput, str, str2, function1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(Header header, boolean z, List list, boolean z2, String str, int i2, String str2, Function1 function1, Function1 function2, Function0 function0, androidx.compose.runtime.m mVar, int i3) {
        i0 i0Var;
        boolean z3;
        long jM1;
        boolean z4;
        boolean z5;
        long jI;
        int i4 = i2;
        String str3 = str2;
        Function1 function3 = function2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1428873631);
        int i5 = i3 | (i0Var2.g(header) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(list) ? 256 : 128) | (i0Var2.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(str) ? 16384 : 8192) | (i0Var2.e(i4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.g(str3) ? 1048576 : 524288) | (i0Var2.i(function3) ? 67108864 : 33554432) | (i0Var2.i(function0) ? 536870912 : 268435456);
        if (i0Var2.Z(i5 & 1, (i5 & 302589075) != 302589074)) {
            if (list.isEmpty()) {
                i0Var = i0Var2;
                z3 = false;
                i0Var.j0(118597699);
            } else {
                i0Var2.j0(154013153);
                Object objU = i0Var2.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = t.p(Boolean.FALSE);
                    i0Var2.t0(objU);
                }
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
                Object objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = defpackage.w.d(i0Var2);
                }
                androidx.compose.ui.focus.r rVar = (androidx.compose.ui.focus.r) objU2;
                View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                Object objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var2.t0(objU3);
                }
                androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU3;
                Object objU4 = i0Var2.U();
                if (objU4 == w0Var) {
                    int length = str.length();
                    objU4 = t.p(new androidx.compose.ui.text.input.y(4, str, com.facebook.appevents.j.e(length, length)));
                    i0Var2.t0(objU4);
                }
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU4;
                boolean z6 = (i5 & 57344) == 16384;
                Object objU5 = i0Var2.U();
                if (z6 || objU5 == w0Var) {
                    objU5 = new GiftCardCustomizationScreenKt$PersonalMessageBlock$2$1(h1Var2, str, null);
                    i0Var2.t0(objU5);
                }
                androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU5);
                boolean z7 = i5 & 3670016;
                boolean zI = (z7 == 1048576) | i0Var2.i(view) | i0Var2.i(bVar);
                Object objU6 = i0Var2.U();
                if (zI || objU6 == w0Var) {
                    objU6 = new GiftCardCustomizationScreenKt$PersonalMessageBlock$3$1(str3, view, bVar, null);
                    i0Var2.t0(objU6);
                }
                androidx.compose.runtime.j.g(i0Var2, str3, (Function2) objU6);
                if (str3 != null) {
                    i0Var2.j0(-1241936857);
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jM1 = wVar.F0();
                    i0Var2.s(false);
                } else if (((Boolean) h1Var.getValue()).booleanValue()) {
                    i0Var2.j0(-1241935152);
                    i0Var2.j0(468356887);
                    w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jM1 = wVar2.T0();
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-1241933331);
                    i0Var2.j0(468356887);
                    w wVar3 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jM1 = wVar3.m1();
                    i0Var2.s(false);
                }
                long j2 = jM1;
                long jF1 = com.google.android.gms.dynamite.f.b0(i0Var2).F1();
                i0Var2.j0(-1241925974);
                String strA = header.f33938a;
                if (StringsKt.T(strA)) {
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_message_header);
                }
                i0Var2.s(false);
                d(i5 & 112, i0Var2, null, strA, z);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 8.0f, i0Var2, nVar, 1.0f);
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                a0 a0VarA = z.a(dVar, eVar, i0Var2, 0);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function4 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                Function2 function5 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, a0VarA, function5);
                Function2 function6 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function7 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
                Function1 function8 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function8);
                Function2 function9 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD, function9);
                q qVarH = n1.h(((Number) bVar.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                boolean zF = (z7 == 1048576) | i0Var2.f(jF1);
                Object objU7 = i0Var2.U();
                if (zF || objU7 == w0Var) {
                    objU7 = new androidx.compose.foundation.lazy.layout.c0(str3, jF1, 3);
                    i0Var2.t0(objU7);
                }
                q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.h.a(qVarH, (Function1) objU7), androidx.compose.foundation.shape.g.b(16.0f)), 1.0f, j2, androidx.compose.foundation.shape.g.b(16.0f));
                long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var2).Q1();
                u0 u0Var = androidx.compose.ui.graphics.i0.b;
                q qVarD2 = androidx.compose.foundation.p.d(qVarF, jQ1, u0Var);
                Object objU8 = i0Var2.U();
                if (objU8 == w0Var) {
                    objU8 = new d(rVar, 0);
                    i0Var2.t0(objU8);
                }
                q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.k(qVarD2, false, null, null, null, (Function0) objU8, 15), 12.0f);
                a0 a0VarA2 = z.a(dVar, eVar, i0Var2, 0);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarK);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA2, function5);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
                androidx.activity.a.u(iHashCode2, i0Var2, function7, i0Var2, function8);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function9);
                q qVarE = n2.e(nVar, 1.0f);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, fVar, i0Var2, 54);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarE);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function5);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function6);
                androidx.activity.a.u(iHashCode3, i0Var2, function7, i0Var2, function8);
                androidx.compose.runtime.j.r(i0Var2, qVarD4, function9);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.instamart.giftcard.customization.b.message_image, i0Var2, 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 124);
                i0 i0Var3 = i0Var2;
                if (z2) {
                    i0Var3.j0(-823021352);
                    q qVarL2 = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.b(40.0f)), com.google.android.gms.dynamite.f.b0(i0Var3).S0(), u0Var), false, null, null, null, function0, 15), 10.0f, 6.0f);
                    i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var3, 48);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarL2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function4);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA2, function5);
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function6);
                    androidx.activity.a.u(iHashCode4, i0Var3, function7, i0Var3, function8);
                    androidx.compose.runtime.j.r(i0Var3, qVarD5, function9);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.instamart.giftcard.customization.b.shufle_image, i0Var3, 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 56, 124);
                    n1.a(i0Var3, n2.s(nVar, 6.0f));
                    com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_shuffle), TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY, null, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8184);
                    i0Var3 = i0Var3;
                    z4 = true;
                    i0Var3.s(true);
                    z5 = false;
                } else {
                    z4 = true;
                    z5 = false;
                    i0Var3.j0(-860989160);
                }
                i0Var3.s(z5);
                x0.u(i0Var3, z4, nVar, 3.0f, i0Var3);
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) h1Var2.getValue();
                boolean z8 = (i5 & 234881024) == 67108864;
                Object objU9 = i0Var3.U();
                if (z8 || objU9 == w0Var) {
                    function3 = function2;
                    objU9 = new androidx.compose.foundation.text.t(h1Var2, function3, 4);
                    i0Var3.t0(objU9);
                } else {
                    function3 = function2;
                }
                Function1 function10 = (Function1) objU9;
                q qVarC = androidx.compose.ui.focus.t.c(n2.e(nVar, 1.0f), rVar);
                Object objU10 = i0Var3.U();
                if (objU10 == w0Var) {
                    objU10 = new androidx.compose.foundation.text.n(11, h1Var);
                    i0Var3.t0(objU10);
                }
                q qVarB = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU10);
                b1 b1VarB = b1.b(com.google.android.gms.dynamite.f.r0(i0Var3).r, com.google.android.gms.dynamite.f.b0(i0Var3).j(), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                h1 h1Var3 = new h1(3, 0, 7, 118);
                if (str2 != null) {
                    i0Var3.j0(1251161390);
                    jI = com.google.android.gms.dynamite.f.b0(i0Var3).F0();
                } else {
                    i0Var3.j0(1251162445);
                    jI = com.google.android.gms.dynamite.f.b0(i0Var3).I();
                }
                i0Var3.s(false);
                i0 i0Var4 = i0Var3;
                androidx.compose.foundation.text.k.a(yVar, function10, qVarB, false, b1VarB, h1Var3, null, false, 0, 0, null, null, null, new androidx.compose.ui.graphics.b1(jI), null, i0Var4, 1572864, 0, 49048);
                i0Var = i0Var4;
                if (i2 > 0) {
                    x0.D(i0Var, 131428403, nVar, 8.0f, i0Var);
                    int length2 = str.length();
                    StringBuilder sb = new StringBuilder();
                    sb.append(length2);
                    sb.append(RemoteSettings.FORWARD_SLASH_STRING);
                    i4 = i2;
                    sb.append(i4);
                    com.facebook.internal.x.g(sb.toString(), TextStyleV2.CAPTION_NEUTRAL_MEDIUM, str2 != null ? TextColor.COLOR_NEGATIVE : TextColor.TEXT_COLOR_DISABLED, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
                    i0Var = i0Var;
                    z3 = false;
                } else {
                    i4 = i2;
                    z3 = false;
                    i0Var.j0(90990236);
                }
                i0Var.s(z3);
                i0Var.s(true);
                if (str2 == null) {
                    i0Var.j0(821718999);
                    i0Var.s(z3);
                    str3 = str2;
                } else {
                    i0Var.j0(821719000);
                    str3 = str2;
                    in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.f.a(str3, i0Var, z3 ? 1 : 0);
                    i0Var.s(z3);
                }
                i0Var.s(true);
            }
            i0Var.s(z3);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(header, z, list, z2, str, i4, str3, function1, function3, function0, i3);
        }
    }

    public static final void m(float f2, Float f3, androidx.compose.ui.unit.g gVar, float f4, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        float f5;
        q qVarE;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1148564687);
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 = i2 | 48;
        } else if ((i2 & 48) == 0) {
            i4 = (i0Var.g(f3) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(gVar) ? 256 : 128;
        }
        int i7 = i3 & 8;
        if (i7 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= i0Var.d(f4) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            if (i5 != 0) {
                f3 = null;
            }
            if (i6 != 0) {
                gVar = null;
            }
            float f6 = i7 != 0 ? 8.0f : f4;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (gVar != null) {
                qVarE = n2.s(nVar, gVar.f8729a);
            } else {
                qVarE = n2.e(nVar, f3 != null ? f3.floatValue() : 1.0f);
            }
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(f6, n2.g(qVarE, f2), i0Var, 468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarI, wVar.r0(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            f5 = f6;
        } else {
            i0Var.c0();
            f5 = f4;
        }
        Float f7 = f3;
        androidx.compose.ui.unit.g gVar2 = gVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(f2, f7, gVar2, f5, i2, i3);
        }
    }

    public static final void n(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        String str;
        String str2;
        String str3;
        Function1 function4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2032976643);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            CustomizeItemWidget customizeItemWidget = bVar.f33346a;
            RecipientType recipientType = bVar.f33347c;
            MobileNumberInput mobileNumberInputA = customizeItemWidget.a(recipientType);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (mobileNumberInputA != null) {
                i0Var.j0(1073658730);
                i0Var.j0(-519553482);
                MobileNumberInput mobileNumberInputA2 = customizeItemWidget.a(recipientType);
                String strA = mobileNumberInputA2 != null ? mobileNumberInputA2.f34551a : null;
                if (strA == null) {
                    strA = "";
                }
                if (StringsKt.T(strA)) {
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_mobile_header_fallback);
                }
                i0Var.s(false);
                d(48, i0Var, null, strA, false);
                n1.a(i0Var, n2.g(nVar, 8.0f));
                String str4 = bVar.f33348d;
                String str5 = bVar.f33349e;
                i0Var.j0(-519542437);
                MobileNumberInput mobileNumberInputA3 = customizeItemWidget.a(recipientType);
                String strA2 = mobileNumberInputA3 != null ? mobileNumberInputA3.b : null;
                if (strA2 == null) {
                    strA2 = "";
                }
                if (StringsKt.T(strA2)) {
                    strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_mobile_placeholder_fallback);
                }
                i0Var.s(false);
                j(str4, str5, strA2, bVar.f33351g ? bVar.f33350f : null, function1, m.f33310a[recipientType.ordinal()] == 1 ? function2 : function3, function0, i0Var, ((i3 << 9) & 57344) | ((i3 << 12) & 3670016));
            } else {
                i0Var.j0(1041811903);
            }
            i0Var.s(false);
            int i4 = 0;
            for (Object obj : bVar.f33346a.c(recipientType)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw r8;
                }
                TextInput textInput = (TextInput) obj;
                n1.a(i0Var, n2.g(nVar, 20.0f));
                InputType inputType = textInput.f34601c;
                int[] iArr = m.b;
                int i6 = iArr[inputType.ordinal()];
                if (i6 == 1) {
                    str = bVar.f33352h;
                } else if (i6 == 2) {
                    str = bVar.f33355k;
                } else {
                    if (i6 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    str = "";
                }
                int i7 = iArr[inputType.ordinal()];
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                    } else if (bVar.f33357m) {
                        str2 = bVar.f33356l;
                        str3 = str2;
                    }
                    str3 = null;
                } else if (bVar.f33354j) {
                    str2 = bVar.f33353i;
                    str3 = str2;
                } else {
                    str3 = null;
                }
                int i8 = iArr[inputType.ordinal()];
                if (i8 == 1) {
                    i0Var.j0(1858072751);
                    i0Var.s(false);
                    function4 = function2;
                } else if (i8 == 2) {
                    i0Var.j0(1858074796);
                    i0Var.s(false);
                    function4 = function3;
                } else {
                    if (i8 != 3) {
                        throw defpackage.w.y(1858070763, i0Var, false);
                    }
                    i0Var.j0(1765800002);
                    Object objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.commonsui.ui.arch.b(8);
                        i0Var.t0(objU);
                    }
                    function4 = (Function1) objU;
                    i0Var.s(false);
                }
                k(textInput, str, str3, function4, i0Var, 0);
                i4 = i5;
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(bVar, function1, function0, function2, function3, i2, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v9, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r20v2, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    public static final void o(Header header, ArrayList arrayList, RecipientType recipientType, final Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        ?? r11;
        i0 i0Var = (i0) mVar;
        i0Var.l0(635697955);
        int i3 = i2 | (i0Var.g(header) ? 4 : 2) | (i0Var.i(arrayList) ? 32 : 16) | (i0Var.e(recipientType.ordinal()) ? 256 : 128);
        boolean zI = i0Var.i(function1);
        int i4 = Barcode.FORMAT_PDF417;
        int i5 = i3 | (zI ? 2048 : 1024);
        if (i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            i0Var.j0(1020390724);
            String strR = r(header.f33938a);
            if (StringsKt.T(strR)) {
                strR = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_recipient_header);
            }
            i0Var.s(false);
            String str = strR + " *";
            final ?? r5 = 0;
            boolean z = true;
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0 i0Var2 = i0Var;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var2, n2.g(nVar, 8.0f));
            float f2 = 12.0f;
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(12.0f, true, new c0(false));
            float f3 = 1.0f;
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(hVar, androidx.compose.ui.b.f6887j, i0Var2, 6);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.j0(-609192303);
            Iterator it = arrayList.iterator();
            ?? r12 = i0Var2;
            while (it.hasNext()) {
                final RecipientOption recipientOption = (RecipientOption) it.next();
                RecipientType recipientType2 = recipientOption.f34559a;
                ?? r25 = (recipientType2 == RecipientType.INVALID || recipientType2 != recipientType) ? r5 : z;
                q qVarA = androidx.compose.ui.draw.n.a(new r1(f3, z), androidx.compose.foundation.shape.g.b(f2));
                r12.j0(468356887);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                w wVar = (w) r12.k(z2Var);
                r12.s(r5);
                float f4 = f2;
                q qVarF = androidx.compose.foundation.p.f(qVarA, f3, wVar.m1(), androidx.compose.foundation.shape.g.b(f4));
                int i6 = i5 & 7168;
                int i7 = (i6 == i4 ? z : r5) | (r12.i(recipientOption) ? 1 : 0);
                Object objU = r12.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                Object obj = objU;
                if (i7 != 0 || objU == w0Var) {
                    Function0 function2 = new Function0() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = r5;
                            RecipientOption recipientOption2 = recipientOption;
                            Function1 function3 = function1;
                            switch (i8) {
                                case 0:
                                    function3.invoke(recipientOption2.f34559a);
                                    break;
                                default:
                                    function3.invoke(recipientOption2.f34559a);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    r12.t0(function2);
                    obj = function2;
                }
                q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.k(qVarF, false, null, null, null, (Function0) obj, 15), f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r12, 48);
                int iHashCode2 = Long.hashCode(r12.T);
                androidx.compose.runtime.internal.k kVarM2 = r12.m();
                q qVarD2 = androidx.compose.ui.j.d(r12, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                r12.n0();
                if (r12.S) {
                    r12.l(function3);
                } else {
                    r12.w0();
                }
                androidx.compose.runtime.j.r(r12, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(r12, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(r12, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(r12, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(r12, qVarD2, androidx.compose.ui.node.f.f7794d);
                ?? r20 = r12;
                float f5 = f3;
                com.facebook.internal.x.g(recipientOption.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, new r1(f3, true), 0, null, 0, false, null, false, null, null, null, r20, 432, 0, 8176);
                boolean zI2 = r20.i(recipientOption) | (i6 == 2048);
                Object objU2 = r20.U();
                if (zI2 || objU2 == w0Var) {
                    final int i8 = 1;
                    objU2 = new Function0() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i8;
                            RecipientOption recipientOption2 = recipientOption;
                            Function1 function4 = function1;
                            switch (i9) {
                                case 0:
                                    function4.invoke(recipientOption2.f34559a);
                                    break;
                                default:
                                    function4.invoke(recipientOption2.f34559a);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    r20.t0(objU2);
                }
                r20.j0(468356887);
                w wVar2 = (w) r20.k(z2Var);
                r20.s(false);
                w2.a(r25, (Function0) objU2, null, false, androidx.compose.material.l.n(wVar2.I(), 0L, r20, 0, 6), r20, 0, 28);
                ?? r13 = r20;
                r13.s(true);
                z = true;
                i4 = 2048;
                f2 = f4;
                f3 = f5;
                r5 = 0;
                r12 = r13;
            }
            r12.s(r5);
            r12.s(z);
            r11 = r12;
        } else {
            i0Var.c0();
            r11 = i0Var;
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 4, header, arrayList, recipientType, function1);
        }
    }

    public static final void p(Header header, final ArrayList arrayList, final String str, ThemeItemStyle themeItemStyle, final CornerRadius cornerRadius, final in.swiggy.android.dls.imageloading.h hVar, final Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(31192707);
        int i3 = i2 | (i0Var.g(header) ? 4 : 2) | (i0Var.i(arrayList) ? 32 : 16) | (i0Var.g(str) ? 256 : 128) | (i0Var.g(themeItemStyle) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(cornerRadius) ? 16384 : 8192) | (i0Var.i(hVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function1) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 >> 9;
            float f2 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp;
            boolean zD = ((((i4 & 14) ^ 6) > 4 && i0Var.g(themeItemStyle)) || (i4 & 6) == 4) | i0Var.d(f2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zD || objU == w0Var) {
                float f3 = f2 - 32.0f;
                if (f3 < 1.0f) {
                    f3 = 1.0f;
                }
                float fC = kotlin.ranges.r.c(in.swiggy.android.compose.instamart.giftcard.customization.data.r.a(themeItemStyle != null ? themeItemStyle.f34604a : null, f2, f3, 72.0f, 72.0f), 1.0f, f3);
                float fA = in.swiggy.android.compose.instamart.giftcard.customization.data.r.a(themeItemStyle != null ? themeItemStyle.b : null, f2, f3, fC, fC);
                androidx.compose.ui.unit.i iVar = new androidx.compose.ui.unit.i(com.facebook.appevents.j.b(fC, fA >= 1.0f ? fA : 1.0f));
                i0Var.t0(iVar);
                objU = iVar;
            }
            final long j2 = ((androidx.compose.ui.unit.i) objU).f8731a;
            final androidx.compose.foundation.shape.f fVarS = s(cornerRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i0Var.j0(-88566900);
            String strA = header.f33938a;
            if (StringsKt.T(strA)) {
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_theme_header);
            }
            i0Var.s(false);
            com.facebook.internal.x.g(strA, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(androidx.compose.ui.n.b, 12.0f));
            androidx.compose.foundation.layout.h hVar2 = new androidx.compose.foundation.layout.h(12.0f, true, new c0(false));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            boolean zI = i0Var.i(arrayList) | ((i3 & 896) == 256) | i0Var.f(j2) | i0Var.i(hVar) | ((57344 & i3) == 16384) | i0Var.g(fVarS) | ((i3 & 3670016) == 1048576);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                Function1 function2 = new Function1() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                        lVar.getClass();
                        in.swiggy.android.commonsui.ui.arch.b bVar = new in.swiggy.android.commonsui.ui.arch.b(7);
                        ArrayList arrayList2 = arrayList;
                        lVar.n(arrayList2.size(), new androidx.compose.runtime.s0(11, bVar, arrayList2), new in.swiggy.android.accounts.components.ui.screen.s(1, arrayList2), new androidx.compose.runtime.internal.f(new l(arrayList2, str, j2, hVar, cornerRadius, fVarS, function1), true, 802480018));
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function2);
                objU2 = function2;
            }
            androidx.compose.foundation.lazy.s.c(null, null, null, hVar2, fVar, null, false, null, (Function1) objU2, i0Var, 221184, 463);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(header, arrayList, str, themeItemStyle, cornerRadius, hVar, function1, i2, 1);
        }
    }

    public static final void q(int i2, androidx.compose.runtime.m mVar, q qVar, Function0 function0, boolean z) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1059484703);
        int i3 = i2 | (i0Var.i(function0) ? 4 : 2) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(n2.e(nVar, 1.0f), 68.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.accounts.utils.b.f29707c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_16dp);
                in.swiggy.android.accounts.utils.b.f29707c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.foundation.p.k(nVar, false, null, null, null, function0, 15), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3120, 16);
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_title), TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.r(i2, qVar2, function0, z);
        }
    }

    public static final String r(String str) {
        return StringsKt.w0(StringsKt.Z(StringsKt.w0(str).toString(), ComposeSessionReplayConstants.Masking.MASK_CHARACTER)).toString();
    }

    public static final androidx.compose.foundation.shape.f s(CornerRadius cornerRadius, float f2) {
        if (cornerRadius != null) {
            float f3 = cornerRadius.f33899d;
            float f4 = cornerRadius.f33898c;
            float f5 = cornerRadius.b;
            float f6 = cornerRadius.f33897a;
            List listJ = kotlin.collections.a0.j(Float.valueOf(f6), Float.valueOf(f5), Float.valueOf(f4), Float.valueOf(f3));
            if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        return androidx.compose.foundation.shape.g.c(f6 + f2, f5 + f2, f3 + f2, f4 + f2);
                    }
                }
            }
        }
        return androidx.compose.foundation.shape.g.b(8.0f + f2);
    }
}
