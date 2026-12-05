package in.swiggy.android.widget.instamart.grid.di;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaMetadataRetriever;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.animation.o;
import androidx.compose.animation.o1;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.g;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.d;
import com.facebook.appevents.iap.t;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.r;
import defpackage.s;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_tooltip_kit.b1;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.GetLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.TenantParams;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.timeline.model.OverlayCtaType;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.c;
import kotlin.collections.f;
import kotlin.collections.f0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final String A(m mVar, int i2) {
        return ((Resources) ((i0) mVar).k(AndroidCompositionLocals_androidKt.f7933c)).getString(i2);
    }

    public static final byte[] B(String str, Charset charset) throws CharacterCodingException {
        str.getClass();
        charset.getClass();
        Charset charset2 = Charsets.UTF_8;
        if (!charset.equals(charset2)) {
            return in.swiggy.android.widget.clustercard.di.a.m(charset.newEncoder(), str, 0, str.length());
        }
        int length = str.length();
        c cVar = f.Companion;
        int length2 = str.length();
        cVar.getClass();
        c.a(0, length, length2);
        CharsetEncoder charsetEncoderNewEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, 0, length));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            bArrArray.getClass();
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                bArrArray2.getClass();
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static final ToolTipType C(CKToolTipType cKToolTipType) {
        cKToolTipType.getClass();
        switch (b1.f54322a[cKToolTipType.ordinal()]) {
            case 1:
                return ToolTipType.HANDPICKED;
            case 2:
                return ToolTipType.GOURMET;
            case 3:
                return ToolTipType.MAXSAVERR;
            case 4:
                return ToolTipType.INSTARUSH;
            case 5:
                return ToolTipType.RE_X_PRESELECT_AWARENESS;
            case 6:
                return ToolTipType.RE_X_PRESELECT_INTERACTION;
            case 7:
                return ToolTipType.VALUESAVER;
            case 8:
                return ToolTipType.MENU_DYNAMIC_FILTER;
            case 9:
                return ToolTipType.SRP_FILTER;
            case 10:
                return ToolTipType.MENU_SEARCH;
            case 11:
                return ToolTipType.SWITCH;
            case 12:
                return ToolTipType.FINAL_PRICE;
            default:
                return ToolTipType.NONE;
        }
    }

    public static final void a(in.swiggy.android.dls.filterchip.a aVar, boolean z, FilterUiSize filterUiSize, boolean z2, m mVar, int i2) {
        int i3;
        FilterUiSize filterUiSize2;
        long j2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1467006703);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(filterUiSize.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
            filterUiSize2 = filterUiSize;
        } else {
            Drawable drawable = aVar.f45020a;
            i0Var.j0(-1044156627);
            q qVarP = n.b;
            if (z2) {
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                qVarP = k.o(qVarP, 8.0f, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 14);
            }
            i0Var.s(false);
            i0Var.j0(-2024532464);
            d dVar = (d) i0Var.k(i1.f8066h);
            if (drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
                qVarP = n2.p(qVarP, dVar.n0(drawable.getIntrinsicWidth()), dVar.n0(drawable.getIntrinsicHeight()));
            }
            q qVar = qVarP;
            i0Var.s(false);
            i0Var.j0(1991206852);
            i iVar = new i(t.S(drawable, 0, 0, 7));
            filterUiSize2 = filterUiSize;
            if (filterUiSize2 == FilterUiSize.Compact && z) {
                i0Var.j0(1991357605);
                i0Var.j0(468356887);
                j2 = com.airbnb.lottie.compose.a.D(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(1991407484);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                j2 = wVar.j();
                i0Var.s(false);
            }
            k1.a(iVar, qVar, j2, i0Var, 48, 0);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.header.a(aVar, z, filterUiSize2, z2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:102:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:105:0x030c  */
    /* JADX WARN: Code duplicated, block: B:107:0x031d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0336 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x0338  */
    /* JADX WARN: Code duplicated, block: B:114:0x0394  */
    /* JADX WARN: Code duplicated, block: B:115:0x0397  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:119:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:128:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:129:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:133:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:136:0x0406  */
    /* JADX WARN: Code duplicated, block: B:137:0x0408  */
    /* JADX WARN: Code duplicated, block: B:140:0x040f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0411  */
    /* JADX WARN: Code duplicated, block: B:144:0x041a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x042d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0486  */
    /* JADX WARN: Code duplicated, block: B:151:0x048a  */
    /* JADX WARN: Code duplicated, block: B:154:0x049d  */
    /* JADX WARN: Code duplicated, block: B:156:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:159:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:160:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:162:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:163:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:166:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:167:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:170:0x050b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0519  */
    /* JADX WARN: Code duplicated, block: B:176:0x0536  */
    /* JADX WARN: Code duplicated, block: B:178:0x053e  */
    /* JADX WARN: Code duplicated, block: B:179:0x055d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0589  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x0201  */
    /* JADX WARN: Code duplicated, block: B:77:0x0204  */
    /* JADX WARN: Code duplicated, block: B:78:0x0223  */
    /* JADX WARN: Code duplicated, block: B:81:0x0278 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x027e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0295  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x02ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x02d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v8, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(in.swiggy.android.dls.compose.filterchip.active.a aVar, q qVar, Haptic haptic, boolean z, FilterUiSize filterUiSize, FilterChipShape filterChipShape, Function0 function0, m mVar, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        long jX1;
        ?? r3;
        long jA;
        int i4;
        float f2;
        y2 y2VarB;
        y2 y2VarB2;
        androidx.compose.foundation.shape.f fVarB;
        ?? r11;
        boolean zT;
        ?? r12;
        ?? r38;
        long jF;
        FilterUiSize filterUiSize2;
        int i5;
        n nVar;
        n nVar2;
        q qVarE;
        boolean zG;
        Object obj;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        boolean z6;
        Haptic haptic2;
        FilterUiSize filterUiSize3;
        Object obj2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Object aVar2;
        boolean z12;
        int i8;
        in.swiggy.android.dls.compose.filterchip.active.a aVar3;
        Haptic haptic3;
        int iHashCode;
        Function0 function1;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        int i9;
        n nVar3;
        int iHashCode2;
        boolean z13;
        boolean z14;
        boolean z15;
        ?? r13;
        Haptic haptic4;
        FilterChipShape filterChipShape2;
        boolean z16;
        ?? r14;
        function0.getClass();
        ?? r15 = (i0) mVar;
        r15.l0(-516646466);
        if ((i2 & 6) == 0) {
            i3 = (r15.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= r15.g(qVar) ? 32 : 16;
        }
        int i10 = i3 | 3456;
        if ((i2 & 24576) == 0) {
            i10 |= r15.e(filterUiSize == null ? -1 : filterUiSize.ordinal()) ? 16384 : 8192;
        }
        int i11 = i10 | 196608;
        if ((1572864 & i2) == 0) {
            i11 |= r15.i(function0) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && r15.I()) {
            r15.c0();
            haptic4 = haptic;
            z16 = z;
            filterChipShape2 = filterChipShape;
            r14 = r15;
        } else {
            Haptic haptic5 = Haptic.Weak;
            FilterChipShape filterChipShape3 = FilterChipShape.Circle;
            r15.j0(1849434622);
            Object objU = r15.U();
            w0 w0Var = l.f6605a;
            Object objE = objU;
            if (objU == w0Var) {
                objE = androidx.camera.camera2.internal.l.e(r15);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objE;
            r15.s(false);
            h1 h1VarB = e.b(lVar, r15);
            View view = (View) r15.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean z17 = filterUiSize == FilterUiSize.Compact;
            boolean z18 = aVar.b;
            int iB = kotlin.math.c.b(280.0f);
            if (z17 && z18) {
                r15.j0(1718978053);
                r15.j0(468356887);
                z2 = false;
                jX1 = com.airbnb.lottie.compose.a.D(r15, false, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                z2 = false;
                if (z17) {
                    r15.j0(1718979468);
                    r15.j0(468356887);
                    w wVar = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(false);
                    jX1 = wVar.m1();
                    r15.s(false);
                } else if (((Boolean) h1VarB.getValue()).booleanValue() && z18) {
                    r15.j0(1718981547);
                    r15.j0(468356887);
                    w wVar2 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z3 = false;
                    r15.s(false);
                    jX1 = wVar2.o1();
                    r15.s(false);
                } else if (((Boolean) h1VarB.getValue()).booleanValue()) {
                    r15.j0(1718983156);
                    r15.j0(468356887);
                    w wVar3 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z3 = false;
                    r15.s(false);
                    jX1 = wVar3.j0();
                    r15.s(false);
                } else {
                    z3 = false;
                    if (z18) {
                        r15.j0(1718985067);
                        r15.j0(468356887);
                        w wVar4 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                        r15.s(false);
                        jX1 = wVar4.o1();
                        r15.s(false);
                    } else {
                        r15.j0(1718986509);
                        r15.j0(468356887);
                        w wVar5 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                        r15.s(false);
                        jX1 = wVar5.X1();
                        r15.s(false);
                    }
                }
                if (z17 || !z18) {
                    if (z17) {
                        r15.j0(1718993391);
                        r15.j0(468356887);
                        jA = com.airbnb.lottie.compose.a.a(r15, z3, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), z3);
                    } else if (((Boolean) h1VarB.getValue()).booleanValue()) {
                        r15.j0(1718995124);
                        r15.j0(468356887);
                        w wVar6 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                        r3 = 0;
                        r15.s(false);
                        jA = wVar6.j0();
                        r15.s(false);
                    } else {
                        r3 = 0;
                        r3 = 0;
                        if (z18) {
                            r15.j0(1718997041);
                            r15.j0(468356887);
                            w wVar7 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                            r15.s(false);
                            jA = wVar7.r0();
                            r15.s(false);
                        } else {
                            r15.j0(1718998671);
                            r15.j0(468356887);
                            jA = com.airbnb.lottie.compose.a.a(r15, false, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                        }
                    }
                    i4 = i11;
                    y2 y2VarA = o1.a(jX1, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_border", r15, 384, 8);
                    y2 y2VarA2 = o1.a(jA, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_background", r15, 384, 8);
                    float f3 = b.DEFAULT_ASPECT_RATIO;
                    f2 = 1.0f;
                    if (!z17 && z18) {
                        f3 = 1.0f;
                    }
                    y2VarB = androidx.compose.animation.core.e.b(f3, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_label_color", null, r15, 3072, 20);
                    if (z17 && ((Boolean) h1VarB.getValue()).booleanValue()) {
                        f2 = 0.95f;
                    }
                    y2VarB2 = androidx.compose.animation.core.e.b(f2, androidx.compose.animation.core.c.i(50, r3, null, 6), "active_chip_scale", null, r15, 3120, 20);
                    fVarB = g.b(in.swiggy.android.widget.clustercard.di.a.n(filterUiSize, filterChipShape3, r15));
                    String str = aVar.f44204a;
                    r11 = aVar.f44206d;
                    zT = StringsKt.T(str);
                    if (r11 != 0) {
                        r12 = 1;
                    } else {
                        r12 = r3;
                    }
                    if (zT || r12 != 0) {
                        r38 = 1;
                    } else {
                        r38 = r3;
                    }
                    r15.j0(468356887);
                    jF = h.f(r15, r3, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), 0.12f, 14);
                    r15.j0(1749049045);
                    filterUiSize2 = FilterUiSize.Normal;
                    if (filterUiSize == filterUiSize2) {
                        i5 = in.swiggy.android.dls.h.filter_chip_height;
                    } else {
                        i5 = in.swiggy.android.dls.h.filter_chip_new_height;
                    }
                    float fJ = kotlin.jvm.internal.m.j(r15, i5);
                    r15.s(r3);
                    q qVarG = n2.g(qVar, fJ);
                    nVar = n.b;
                    if (z17) {
                        qVarE = androidx.compose.ui.draw.n.e(nVar, 4.0f, fVarB, false, jF, jF, 4);
                        nVar2 = nVar;
                    } else {
                        nVar2 = nVar;
                        qVarE = nVar2;
                    }
                    q qVarThen = qVarG.then(qVarE);
                    r15.j0(5004770);
                    zG = r15.g(y2VarB2);
                    Object objU2 = r15.U();
                    obj = objU2;
                    if (zG || objU2 == w0Var) {
                        r rVar = new r(y2VarB2, 11);
                        r15.t0(rVar);
                        obj = rVar;
                    }
                    r15.s(r3);
                    q qVarJ = o.j(androidx.compose.ui.draw.n.a(p.f(p.d(androidx.compose.ui.graphics.i0.h(qVarThen, (Function1) obj), ((a0) y2VarA2.getValue()).f7017a, fVarB), kotlin.jvm.internal.m.j(r15, in.swiggy.android.dls.h.filter_chip_stroke_width), ((a0) y2VarA.getValue()).f7017a, fVarB), fVarB), androidx.compose.animation.core.c.i(200, r3, null, 6), 2);
                    String str2 = aVar.f44207e.b;
                    r15.j0(-1746271574);
                    boolean zI = r15.i(view);
                    i6 = i4 & 896;
                    if (i6 == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z19 = zI | z4;
                    i7 = i4 & 3670016;
                    if (i7 == 1048576) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | z19;
                    Object objU3 = r15.U();
                    if (!z6 || objU3 == w0Var) {
                        haptic2 = haptic5;
                        filterUiSize3 = filterUiSize2;
                        s sVar = new s(view, haptic2, function0, 6);
                        r15.t0(sVar);
                        obj2 = sVar;
                    } else {
                        haptic2 = haptic5;
                        filterUiSize3 = filterUiSize2;
                        obj2 = objU3;
                    }
                    r15.s(false);
                    q qVarI = p.i(qVarJ, lVar, null, true, str2, null, (Function0) obj2, 16);
                    r15.j0(-1224400529);
                    if ((i4 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((i4 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean zI2 = z8 | z7 | r15.i(view);
                    if (i6 == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z20 = zI2 | z9;
                    if (i7 == 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z10 | z20;
                    Object objU4 = r15.U();
                    if (!z11 || objU4 == w0Var) {
                        z12 = false;
                        i8 = 2;
                        aVar3 = aVar;
                        Haptic haptic6 = haptic2;
                        aVar2 = new androidx.compose.animation.core.a((Object) aVar3, (Object) view, (Object) haptic6, (Object) function0, 21);
                        haptic3 = haptic6;
                        r15.t0(aVar2);
                    } else {
                        z12 = false;
                        aVar2 = objU4;
                        haptic3 = haptic2;
                        i8 = 2;
                        aVar3 = aVar;
                    }
                    r15.s(z12);
                    q qVarM = k.m(kotlin.jvm.internal.m.j(r15, in.swiggy.android.dls.h.filter_chip_horizontal_padding), b.DEFAULT_ASPECT_RATIO, i8, androidx.compose.ui.semantics.r.a(qVarI, (Function1) aVar2));
                    i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                    iHashCode = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM = r15.m();
                    q qVarD = j.d(r15, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    r15.n0();
                    if (r15.S) {
                        r15.l(function1);
                    } else {
                        r15.w0();
                    }
                    function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(r15, i2VarA, function2);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(r15, kVarM, function3);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    if (r15.S || !Intrinsics.e(r15.U(), Integer.valueOf(iHashCode))) {
                        defpackage.w.A(iHashCode, r15, iHashCode, function4);
                    }
                    function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(r15, qVarD, function5);
                    r15.j0(1828725801);
                    if (r11 == 0) {
                        nVar3 = nVar2;
                        z13 = false;
                        z14 = true;
                    } else {
                        r15.j0(-1676086961);
                        if (filterUiSize == filterUiSize3) {
                            i9 = in.swiggy.android.dls.h.active_chip_left_view_height;
                        } else {
                            i9 = in.swiggy.android.dls.h.active_chip_left_view_height_new;
                        }
                        float fJ2 = kotlin.jvm.internal.m.j(r15, i9);
                        r15.s(false);
                        nVar3 = nVar2;
                        q qVarG2 = n2.g(nVar3, fJ2);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                        iHashCode2 = Long.hashCode(r15.T);
                        androidx.compose.runtime.internal.k kVarM2 = r15.m();
                        q qVarD2 = j.d(r15, qVarG2);
                        r15.n0();
                        if (r15.S) {
                            r15.l(function1);
                        } else {
                            r15.w0();
                        }
                        androidx.compose.runtime.j.r(r15, z0VarD, function2);
                        androidx.compose.runtime.j.r(r15, kVarM2, function3);
                        if (r15.S || !Intrinsics.e(r15.U(), Integer.valueOf(iHashCode2))) {
                            defpackage.w.A(iHashCode2, r15, iHashCode2, function4);
                        }
                        androidx.compose.runtime.j.r(r15, qVarD2, function5);
                        z13 = false;
                        r11.invoke(r15, 0);
                        z14 = true;
                        r15.s(true);
                    }
                    r15.s(z13);
                    r15.j0(1828732543);
                    if (zT) {
                        z15 = false;
                        r13 = r15;
                    } else {
                        r15.j0(1828732930);
                        if (r12 != 0) {
                            r15.j0(1043118094);
                            d0 d0Var = (d0) r15.k(e0.f44707a);
                            z15 = false;
                            r15.s(false);
                            d0Var.getClass();
                            n1.a(r15, n2.s(nVar3, 8.0f));
                        } else {
                            z15 = false;
                        }
                        r15.s(z15);
                        x.a(aVar3.f44204a, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextColor.COLOR_PRIMARY, ((Number) y2VarB.getValue()).floatValue(), null, 1, 0, false, null, false, r15, 1576368);
                        r13 = r15;
                    }
                    r13.s(z15);
                    a(aVar3.f44205c, z18, filterUiSize, r38, r13, (i4 >> 6) & 896);
                    r13.s(z14);
                    haptic4 = haptic3;
                    filterChipShape2 = filterChipShape3;
                    z16 = true;
                    r14 = r13;
                } else {
                    r15.j0(1718991880);
                    r15.j0(468356887);
                    w wVar8 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(z3);
                    jA = wVar8.X();
                    r15.s(z3);
                }
                r3 = z3;
                i4 = i11;
                y2 y2VarA3 = o1.a(jX1, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_border", r15, 384, 8);
                y2 y2VarA4 = o1.a(jA, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_background", r15, 384, 8);
                float f4 = b.DEFAULT_ASPECT_RATIO;
                f2 = 1.0f;
                if (!z17) {
                }
                y2VarB = androidx.compose.animation.core.e.b(f4, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_label_color", null, r15, 3072, 20);
                if (z17) {
                    f2 = 0.95f;
                }
                y2VarB2 = androidx.compose.animation.core.e.b(f2, androidx.compose.animation.core.c.i(50, r3, null, 6), "active_chip_scale", null, r15, 3120, 20);
                fVarB = g.b(in.swiggy.android.widget.clustercard.di.a.n(filterUiSize, filterChipShape3, r15));
                String str3 = aVar.f44204a;
                r11 = aVar.f44206d;
                zT = StringsKt.T(str3);
                if (r11 != 0) {
                    r12 = 1;
                } else {
                    r12 = r3;
                }
                if (zT) {
                    r38 = 1;
                } else {
                    r38 = 1;
                }
                r15.j0(468356887);
                jF = h.f(r15, r3, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), 0.12f, 14);
                r15.j0(1749049045);
                filterUiSize2 = FilterUiSize.Normal;
                if (filterUiSize == filterUiSize2) {
                    i5 = in.swiggy.android.dls.h.filter_chip_height;
                } else {
                    i5 = in.swiggy.android.dls.h.filter_chip_new_height;
                }
                float fJ3 = kotlin.jvm.internal.m.j(r15, i5);
                r15.s(r3);
                q qVarG3 = n2.g(qVar, fJ3);
                nVar = n.b;
                if (z17) {
                    qVarE = androidx.compose.ui.draw.n.e(nVar, 4.0f, fVarB, false, jF, jF, 4);
                    nVar2 = nVar;
                } else {
                    nVar2 = nVar;
                    qVarE = nVar2;
                }
                q qVarThen2 = qVarG3.then(qVarE);
                r15.j0(5004770);
                zG = r15.g(y2VarB2);
                Object objU5 = r15.U();
                obj = objU5;
                if (zG) {
                    r rVar2 = new r(y2VarB2, 11);
                    r15.t0(rVar2);
                    obj = rVar2;
                } else {
                    r rVar3 = new r(y2VarB2, 11);
                    r15.t0(rVar3);
                    obj = rVar3;
                }
                r15.s(r3);
                q qVarJ2 = o.j(androidx.compose.ui.draw.n.a(p.f(p.d(androidx.compose.ui.graphics.i0.h(qVarThen2, (Function1) obj), ((a0) y2VarA4.getValue()).f7017a, fVarB), kotlin.jvm.internal.m.j(r15, in.swiggy.android.dls.h.filter_chip_stroke_width), ((a0) y2VarA3.getValue()).f7017a, fVarB), fVarB), androidx.compose.animation.core.c.i(200, r3, null, 6), 2);
                String str4 = aVar.f44207e.b;
                r15.j0(-1746271574);
                boolean zI3 = r15.i(view);
                i6 = i4 & 896;
                if (i6 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z110 = zI3 | z4;
                i7 = i4 & 3670016;
                if (i7 == 1048576) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | z110;
                Object objU6 = r15.U();
                if (z6) {
                    haptic2 = haptic5;
                    filterUiSize3 = filterUiSize2;
                    s sVar2 = new s(view, haptic2, function0, 6);
                    r15.t0(sVar2);
                    obj2 = sVar2;
                } else {
                    haptic2 = haptic5;
                    filterUiSize3 = filterUiSize2;
                    s sVar3 = new s(view, haptic2, function0, 6);
                    r15.t0(sVar3);
                    obj2 = sVar3;
                }
                r15.s(false);
                q qVarI2 = p.i(qVarJ2, lVar, null, true, str4, null, (Function0) obj2, 16);
                r15.j0(-1224400529);
                if ((i4 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i4 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zI4 = z8 | z7 | r15.i(view);
                if (i6 == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z21 = zI4 | z9;
                if (i7 == 1048576) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z10 | z21;
                Object objU7 = r15.U();
                if (z11) {
                    z12 = false;
                    i8 = 2;
                    aVar3 = aVar;
                    Haptic haptic7 = haptic2;
                    aVar2 = new androidx.compose.animation.core.a((Object) aVar3, (Object) view, (Object) haptic7, (Object) function0, 21);
                    haptic3 = haptic7;
                    r15.t0(aVar2);
                } else {
                    z12 = false;
                    i8 = 2;
                    aVar3 = aVar;
                    Haptic haptic8 = haptic2;
                    aVar2 = new androidx.compose.animation.core.a((Object) aVar3, (Object) view, (Object) haptic8, (Object) function0, 21);
                    haptic3 = haptic8;
                    r15.t0(aVar2);
                }
                r15.s(z12);
                q qVarM2 = k.m(kotlin.jvm.internal.m.j(r15, in.swiggy.android.dls.h.filter_chip_horizontal_padding), b.DEFAULT_ASPECT_RATIO, i8, androidx.compose.ui.semantics.r.a(qVarI2, (Function1) aVar2));
                i2 i2VarA2 = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                iHashCode = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM3 = r15.m();
                q qVarD3 = j.d(r15, qVarM2);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                r15.n0();
                if (r15.S) {
                    r15.l(function1);
                } else {
                    r15.w0();
                }
                function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(r15, i2VarA2, function2);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(r15, kVarM3, function3);
                function4 = androidx.compose.ui.node.f.f7800j;
                if (r15.S) {
                    defpackage.w.A(iHashCode, r15, iHashCode, function4);
                } else {
                    defpackage.w.A(iHashCode, r15, iHashCode, function4);
                }
                function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(r15, qVarD3, function5);
                r15.j0(1828725801);
                if (r11 == 0) {
                    nVar3 = nVar2;
                    z13 = false;
                    z14 = true;
                } else {
                    r15.j0(-1676086961);
                    if (filterUiSize == filterUiSize3) {
                        i9 = in.swiggy.android.dls.h.active_chip_left_view_height;
                    } else {
                        i9 = in.swiggy.android.dls.h.active_chip_left_view_height_new;
                    }
                    float fJ4 = kotlin.jvm.internal.m.j(r15, i9);
                    r15.s(false);
                    nVar3 = nVar2;
                    q qVarG4 = n2.g(nVar3, fJ4);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    iHashCode2 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM4 = r15.m();
                    q qVarD4 = j.d(r15, qVarG4);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function1);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, z0VarD2, function2);
                    androidx.compose.runtime.j.r(r15, kVarM4, function3);
                    if (r15.S) {
                        defpackage.w.A(iHashCode2, r15, iHashCode2, function4);
                    } else {
                        defpackage.w.A(iHashCode2, r15, iHashCode2, function4);
                    }
                    androidx.compose.runtime.j.r(r15, qVarD4, function5);
                    z13 = false;
                    r11.invoke(r15, 0);
                    z14 = true;
                    r15.s(true);
                }
                r15.s(z13);
                r15.j0(1828732543);
                if (zT) {
                    r15.j0(1828732930);
                    if (r12 != 0) {
                        r15.j0(1043118094);
                        d0 d0Var2 = (d0) r15.k(e0.f44707a);
                        z15 = false;
                        r15.s(false);
                        d0Var2.getClass();
                        n1.a(r15, n2.s(nVar3, 8.0f));
                    } else {
                        z15 = false;
                    }
                    r15.s(z15);
                    x.a(aVar3.f44204a, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextColor.COLOR_PRIMARY, ((Number) y2VarB.getValue()).floatValue(), null, 1, 0, false, null, false, r15, 1576368);
                    r13 = r15;
                } else {
                    z15 = false;
                    r13 = r15;
                }
                r13.s(z15);
                a(aVar3.f44205c, z18, filterUiSize, r38, r13, (i4 >> 6) & 896);
                r13.s(z14);
                haptic4 = haptic3;
                filterChipShape2 = filterChipShape3;
                z16 = true;
                r14 = r13;
            }
            z3 = z2;
            if (z17) {
                if (z17) {
                    r15.j0(1718993391);
                    r15.j0(468356887);
                    jA = com.airbnb.lottie.compose.a.a(r15, z3, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), z3);
                    r3 = z3;
                } else if (((Boolean) h1VarB.getValue()).booleanValue()) {
                    r15.j0(1718995124);
                    r15.j0(468356887);
                    w wVar9 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r3 = 0;
                    r15.s(false);
                    jA = wVar9.j0();
                    r15.s(false);
                } else {
                    r3 = 0;
                    r3 = 0;
                    if (z18) {
                        r15.j0(1718997041);
                        r15.j0(468356887);
                        w wVar10 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                        r15.s(false);
                        jA = wVar10.r0();
                        r15.s(false);
                    } else {
                        r15.j0(1718998671);
                        r15.j0(468356887);
                        jA = com.airbnb.lottie.compose.a.a(r15, false, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                    }
                }
            } else if (z17) {
                r15.j0(1718993391);
                r15.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(r15, z3, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), z3);
                r3 = z3;
            } else if (((Boolean) h1VarB.getValue()).booleanValue()) {
                r15.j0(1718995124);
                r15.j0(468356887);
                w wVar11 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                r3 = 0;
                r15.s(false);
                jA = wVar11.j0();
                r15.s(false);
            } else {
                r3 = 0;
                r3 = 0;
                if (z18) {
                    r15.j0(1718997041);
                    r15.j0(468356887);
                    w wVar12 = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(false);
                    jA = wVar12.r0();
                    r15.s(false);
                } else {
                    r15.j0(1718998671);
                    r15.j0(468356887);
                    jA = com.airbnb.lottie.compose.a.a(r15, false, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                }
            }
            i4 = i11;
            y2 y2VarA5 = o1.a(jX1, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_border", r15, 384, 8);
            y2 y2VarA6 = o1.a(jA, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_background", r15, 384, 8);
            float f5 = b.DEFAULT_ASPECT_RATIO;
            f2 = 1.0f;
            if (!z17) {
            }
            y2VarB = androidx.compose.animation.core.e.b(f5, androidx.compose.animation.core.c.i(iB, r3, null, 6), "active_chip_label_color", null, r15, 3072, 20);
            if (z17) {
                f2 = 0.95f;
            }
            y2VarB2 = androidx.compose.animation.core.e.b(f2, androidx.compose.animation.core.c.i(50, r3, null, 6), "active_chip_scale", null, r15, 3120, 20);
            fVarB = g.b(in.swiggy.android.widget.clustercard.di.a.n(filterUiSize, filterChipShape3, r15));
            String str5 = aVar.f44204a;
            r11 = aVar.f44206d;
            zT = StringsKt.T(str5);
            if (r11 != 0) {
                r12 = 1;
            } else {
                r12 = r3;
            }
            if (zT) {
                r38 = 1;
            } else {
                r38 = 1;
            }
            r15.j0(468356887);
            jF = h.f(r15, r3, (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b), 0.12f, 14);
            r15.j0(1749049045);
            filterUiSize2 = FilterUiSize.Normal;
            if (filterUiSize == filterUiSize2) {
                i5 = in.swiggy.android.dls.h.filter_chip_height;
            } else {
                i5 = in.swiggy.android.dls.h.filter_chip_new_height;
            }
            float fJ5 = kotlin.jvm.internal.m.j(r15, i5);
            r15.s(r3);
            q qVarG5 = n2.g(qVar, fJ5);
            nVar = n.b;
            if (z17) {
                qVarE = androidx.compose.ui.draw.n.e(nVar, 4.0f, fVarB, false, jF, jF, 4);
                nVar2 = nVar;
            } else {
                nVar2 = nVar;
                qVarE = nVar2;
            }
            q qVarThen3 = qVarG5.then(qVarE);
            r15.j0(5004770);
            zG = r15.g(y2VarB2);
            Object objU8 = r15.U();
            obj = objU8;
            if (zG) {
                r rVar4 = new r(y2VarB2, 11);
                r15.t0(rVar4);
                obj = rVar4;
            } else {
                r rVar5 = new r(y2VarB2, 11);
                r15.t0(rVar5);
                obj = rVar5;
            }
            r15.s(r3);
            q qVarJ3 = o.j(androidx.compose.ui.draw.n.a(p.f(p.d(androidx.compose.ui.graphics.i0.h(qVarThen3, (Function1) obj), ((a0) y2VarA6.getValue()).f7017a, fVarB), kotlin.jvm.internal.m.j(r15, in.swiggy.android.dls.h.filter_chip_stroke_width), ((a0) y2VarA5.getValue()).f7017a, fVarB), fVarB), androidx.compose.animation.core.c.i(200, r3, null, 6), 2);
            String str6 = aVar.f44207e.b;
            r15.j0(-1746271574);
            boolean zI5 = r15.i(view);
            i6 = i4 & 896;
            if (i6 == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z111 = zI5 | z4;
            i7 = i4 & 3670016;
            if (i7 == 1048576) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z5 | z111;
            Object objU9 = r15.U();
            if (z6) {
                haptic2 = haptic5;
                filterUiSize3 = filterUiSize2;
                s sVar4 = new s(view, haptic2, function0, 6);
                r15.t0(sVar4);
                obj2 = sVar4;
            } else {
                haptic2 = haptic5;
                filterUiSize3 = filterUiSize2;
                s sVar5 = new s(view, haptic2, function0, 6);
                r15.t0(sVar5);
                obj2 = sVar5;
            }
            r15.s(false);
            q qVarI3 = p.i(qVarJ3, lVar, null, true, str6, null, (Function0) obj2, 16);
            r15.j0(-1224400529);
            if ((i4 & 14) == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((i4 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean zI6 = z8 | z7 | r15.i(view);
            if (i6 == 256) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z22 = zI6 | z9;
            if (i7 == 1048576) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z10 | z22;
            Object objU10 = r15.U();
            if (z11) {
                z12 = false;
                i8 = 2;
                aVar3 = aVar;
                Haptic haptic9 = haptic2;
                aVar2 = new androidx.compose.animation.core.a((Object) aVar3, (Object) view, (Object) haptic9, (Object) function0, 21);
                haptic3 = haptic9;
                r15.t0(aVar2);
            } else {
                z12 = false;
                i8 = 2;
                aVar3 = aVar;
                Haptic haptic10 = haptic2;
                aVar2 = new androidx.compose.animation.core.a((Object) aVar3, (Object) view, (Object) haptic10, (Object) function0, 21);
                haptic3 = haptic10;
                r15.t0(aVar2);
            }
            r15.s(z12);
            q qVarM3 = k.m(kotlin.jvm.internal.m.j(r15, in.swiggy.android.dls.h.filter_chip_horizontal_padding), b.DEFAULT_ASPECT_RATIO, i8, androidx.compose.ui.semantics.r.a(qVarI3, (Function1) aVar2));
            i2 i2VarA3 = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
            iHashCode = Long.hashCode(r15.T);
            androidx.compose.runtime.internal.k kVarM5 = r15.m();
            q qVarD5 = j.d(r15, qVarM3);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            r15.n0();
            if (r15.S) {
                r15.l(function1);
            } else {
                r15.w0();
            }
            function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(r15, i2VarA3, function2);
            function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(r15, kVarM5, function3);
            function4 = androidx.compose.ui.node.f.f7800j;
            if (r15.S) {
                defpackage.w.A(iHashCode, r15, iHashCode, function4);
            } else {
                defpackage.w.A(iHashCode, r15, iHashCode, function4);
            }
            function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(r15, qVarD5, function5);
            r15.j0(1828725801);
            if (r11 == 0) {
                nVar3 = nVar2;
                z13 = false;
                z14 = true;
            } else {
                r15.j0(-1676086961);
                if (filterUiSize == filterUiSize3) {
                    i9 = in.swiggy.android.dls.h.active_chip_left_view_height;
                } else {
                    i9 = in.swiggy.android.dls.h.active_chip_left_view_height_new;
                }
                float fJ6 = kotlin.jvm.internal.m.j(r15, i9);
                r15.s(false);
                nVar3 = nVar2;
                q qVarG6 = n2.g(nVar3, fJ6);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                iHashCode2 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM6 = r15.m();
                q qVarD6 = j.d(r15, qVarG6);
                r15.n0();
                if (r15.S) {
                    r15.l(function1);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, z0VarD3, function2);
                androidx.compose.runtime.j.r(r15, kVarM6, function3);
                if (r15.S) {
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function4);
                } else {
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function4);
                }
                androidx.compose.runtime.j.r(r15, qVarD6, function5);
                z13 = false;
                r11.invoke(r15, 0);
                z14 = true;
                r15.s(true);
            }
            r15.s(z13);
            r15.j0(1828732543);
            if (zT) {
                r15.j0(1828732930);
                if (r12 != 0) {
                    r15.j0(1043118094);
                    d0 d0Var3 = (d0) r15.k(e0.f44707a);
                    z15 = false;
                    r15.s(false);
                    d0Var3.getClass();
                    n1.a(r15, n2.s(nVar3, 8.0f));
                } else {
                    z15 = false;
                }
                r15.s(z15);
                x.a(aVar3.f44204a, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextColor.COLOR_PRIMARY, ((Number) y2VarB.getValue()).floatValue(), null, 1, 0, false, null, false, r15, 1576368);
                r13 = r15;
            } else {
                z15 = false;
                r13 = r15;
            }
            r13.s(z15);
            a(aVar3.f44205c, z18, filterUiSize, r38, r13, (i4 >> 6) & 896);
            r13.s(z14);
            haptic4 = haptic3;
            filterChipShape2 = filterChipShape3;
            z16 = true;
            r14 = r13;
        }
        y1 y1VarW = r14.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.b(aVar, qVar, haptic4, z16, filterUiSize, filterChipShape2, function0, i2);
        }
    }

    public static final void c(int i2, m mVar, q qVar, String str, Function1 function1, boolean z) {
        i0 i0Var;
        q qVar2;
        long jA;
        long jM1;
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(473571376);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | 3072;
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.foundation.shape.f fVarB = g.b(8.0f);
            if (z) {
                i0Var2.j0(-802461499);
                i0Var2.j0(468356887);
                w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jA = wVar.X();
                i0Var2.s(false);
            } else {
                i0Var2.j0(-802410690);
                i0Var2.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            if (z) {
                i0Var2.j0(-802320728);
                i0Var2.j0(468356887);
                jM1 = com.airbnb.lottie.compose.a.D(i0Var2, false, (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(-802272895);
                i0Var2.j0(468356887);
                w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jM1 = wVar2.m1();
                i0Var2.s(false);
            }
            n nVar = n.b;
            q qVarM = k.m(12.0f, b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.selection.g.b(p.f(p.d(androidx.compose.ui.draw.n.a(n2.g(nVar, 32.0f), fVarB), jA, fVarB), 1.0f, jM1, fVarB), z, new androidx.compose.ui.semantics.k(1), function1));
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarM);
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
            qVar2 = nVar;
            x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, z ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, (i3 & 14) | 1597488, 0, 8104);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.settings.ui.b(str, z, function1, qVar2, i2);
        }
    }

    public static final StringBuilder d(int i2, StringBuilder sb) {
        return sb.appendCodePoint(i2);
    }

    public static final in.swiggy.koordinates.compass.analytics.c e(in.swiggy.android.compass.defaulting.d dVar) {
        dVar.getClass();
        in.swiggy.koordinates.compass.analytics.c cVar = new in.swiggy.koordinates.compass.analytics.c((String) null, (Double) null, (Double) null, (Double) null, (Integer) null, 63);
        in.swiggy.koordinates.addressDefaulting.models.i iVar = dVar.f33063g;
        if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
            in.swiggy.koordinates.core.a aVar = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).f84788a;
            String str = aVar.f85041a;
            in.swiggy.koordinates.core.e eVar = aVar.b;
            cVar.f84821a = str;
            cVar.b = Double.valueOf(eVar.f85061a);
            cVar.f84822c = Double.valueOf(eVar.b);
        } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
            in.swiggy.koordinates.core.a aVar2 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar).f84790a;
            String str2 = aVar2.f85041a;
            in.swiggy.koordinates.core.e eVar2 = aVar2.b;
            cVar.f84821a = str2;
            cVar.b = Double.valueOf(eVar2.f85061a);
            cVar.f84822c = Double.valueOf(eVar2.b);
        } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
            in.swiggy.koordinates.core.a aVar3 = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar).f84792a;
            String str3 = aVar3.f85041a;
            in.swiggy.koordinates.core.e eVar3 = aVar3.b;
            cVar.f84821a = str3;
            cVar.b = Double.valueOf(eVar3.f85061a);
            cVar.f84822c = Double.valueOf(eVar3.b);
        } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.h) {
            in.swiggy.koordinates.core.e eVar4 = ((in.swiggy.koordinates.addressDefaulting.models.h) iVar).f84793a;
            cVar.b = Double.valueOf(eVar4.f85061a);
            cVar.f84822c = Double.valueOf(eVar4.b);
        } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) {
            in.swiggy.koordinates.core.e eVar5 = ((in.swiggy.koordinates.addressDefaulting.models.e) iVar).f84789a.f84808a;
            cVar.b = Double.valueOf(eVar5.f85061a);
            cVar.f84822c = Double.valueOf(eVar5.b);
        } else if (!Intrinsics.e(iVar, in.swiggy.koordinates.addressDefaulting.models.c.f84787a) && iVar != null) {
            androidx.work.impl.model.p.j();
            return null;
        }
        cVar.f84823d = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        cVar.f84824e = -1;
        return cVar;
    }

    public static org.bouncycastle.pqc.math.linearalgebra.a f(org.bouncycastle.pqc.math.linearalgebra.b bVar, org.bouncycastle.pqc.math.linearalgebra.e eVar) {
        int i2 = bVar.f90033a;
        int i3 = bVar.b;
        int i4 = 1;
        int i5 = 1 << i2;
        int[] iArr = eVar.f90037c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            length = -1;
        }
        int i6 = 0;
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, length, i5);
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, length, i5);
        int i7 = 0;
        while (i7 < i5) {
            int[] iArr4 = iArr3[0];
            int[] iArr5 = eVar.f90037c;
            int i8 = i4;
            int i9 = eVar.b;
            int iX = iArr5[i9];
            for (int i10 = i9 - 1; i10 >= 0; i10--) {
                iX = eVar.f90037c[i10] ^ org.slf4j.helpers.g.X(iX, i7, eVar.f90036a.b);
            }
            iArr4[i7] = bVar.a(iX);
            i7++;
            i4 = i8;
        }
        int i11 = i4;
        for (int i12 = i11; i12 < length; i12++) {
            for (int i13 = 0; i13 < i5; i13++) {
                iArr3[i12][i13] = org.slf4j.helpers.g.X(iArr3[i12 - 1][i13], i13, i3);
            }
        }
        for (int i14 = 0; i14 < length; i14++) {
            for (int i15 = i6; i15 < i5; i15++) {
                int i16 = i6;
                while (i16 <= i14) {
                    int[] iArr6 = iArr2[i14];
                    iArr6[i15] = org.slf4j.helpers.g.X(iArr3[i16][i15], eVar.d((length + i16) - i14), i3) ^ iArr6[i15];
                    i16++;
                    i6 = i6;
                }
            }
        }
        int i17 = i6;
        int i18 = i5 + 31;
        int[] iArr7 = new int[2];
        iArr7[i11] = i18 >>> 5;
        iArr7[i17] = length * i2;
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) cls, iArr7);
        for (int i19 = i17; i19 < i5; i19++) {
            int i20 = i19 >>> 5;
            int i21 = i11 << (i19 & 31);
            for (int i22 = i17; i22 < length; i22++) {
                int i23 = iArr2[i22][i19];
                for (int i24 = i17; i24 < i2; i24++) {
                    if (((i23 >>> i24) & 1) != 0) {
                        int[] iArr9 = iArr8[(((i22 + 1) * i2) - i24) - 1];
                        iArr9[i20] = iArr9[i20] ^ i21;
                    }
                }
            }
        }
        org.bouncycastle.pqc.math.linearalgebra.a aVar = new org.bouncycastle.pqc.math.linearalgebra.a();
        int[] iArr10 = iArr8[i17];
        if (iArr10.length != (i18 >> 5)) {
            kotlinx.io.a.C("Int array does not match given number of columns.");
            return null;
        }
        aVar.b = i5;
        aVar.f90030a = iArr8.length;
        aVar.f90032d = iArr10.length;
        int i25 = i5 & 31;
        int i26 = i25 == 0 ? -1 : (i11 << i25) - 1;
        for (int i27 = i17; i27 < aVar.f90030a; i27++) {
            int[] iArr11 = iArr8[i27];
            int i28 = aVar.f90032d - 1;
            iArr11[i28] = iArr11[i28] & i26;
        }
        aVar.f90031c = iArr8;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    public static final in.swiggy.koordinates.compass.analytics.l g(in.swiggy.android.compass.defaulting.d dVar) {
        String str;
        dVar.getClass();
        in.swiggy.koordinates.compass.analytics.l lVar = new in.swiggy.koordinates.compass.analytics.l();
        in.swiggy.koordinates.compass.core.dataModels.i iVar = dVar.f33065i;
        in.swiggy.koordinates.compass.core.dataModels.f fVar = iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f ? (in.swiggy.koordinates.compass.core.dataModels.f) iVar : null;
        in.swiggy.koordinates.compass.core.dataModels.a aVar = fVar != null ? fVar.f84861a : null;
        lVar.f84835a = Boolean.valueOf(iVar != null);
        lVar.b = aVar != null ? Double.valueOf(aVar.f84847a.f85061a) : null;
        lVar.f84836c = aVar != null ? Double.valueOf(aVar.f84847a.b) : null;
        lVar.f84837d = aVar != null ? Double.valueOf(aVar.b) : null;
        lVar.f84838e = aVar != null ? Long.valueOf(aVar.f84852g) : null;
        in.swiggy.koordinates.addressDefaulting.models.i iVar2 = dVar.f33063g;
        if (iVar2 != null) {
            String str2 = "defaulting_error";
            if (dVar.f33065i != null) {
                if ((iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.d) || (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.e) || (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.f)) {
                    str2 = "hc";
                } else if (!(iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.c)) {
                    str2 = "splash";
                }
                lVar.f84840g = str2;
            } else {
                if (!iVar2.equals(in.swiggy.koordinates.addressDefaulting.models.c.f84787a)) {
                    str2 = "last-order-location";
                    if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                        if (!(((in.swiggy.koordinates.addressDefaulting.models.d) iVar2).b instanceof in.swiggy.koordinates.addressDefaulting.models.l)) {
                            in.swiggy.android.compass.defaulting.e eVar = dVar.f33064h;
                            if (eVar != null) {
                                str2 = eVar.f33070a;
                            } else {
                                str2 = null;
                            }
                        }
                    } else if (!(iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.e)) {
                        str2 = null;
                    } else if (!(((in.swiggy.koordinates.addressDefaulting.models.e) iVar2).b instanceof in.swiggy.koordinates.addressDefaulting.models.k)) {
                        in.swiggy.android.compass.defaulting.e eVar2 = dVar.f33064h;
                        if (eVar2 != null) {
                            str2 = eVar2.f33070a;
                        } else {
                            str2 = null;
                        }
                    }
                }
                lVar.f84840g = str2;
            }
            if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
                str = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar2).b.f26429a;
            } else {
                str = iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.h ? ((in.swiggy.koordinates.addressDefaulting.models.h) iVar2).b.f26429a : null;
            }
            lVar.f84844k = str;
        }
        lVar.f84841h = null;
        lVar.f84842i = null;
        lVar.r = String.valueOf(dVar.f33068l - dVar.f33067k);
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    public static ArrayList h(CartUpdateParams cartUpdateParams) {
        String strValueOf;
        in.swiggy.android.swiggylynx.plugin.cart.a aVar;
        String strValueOf2;
        cartUpdateParams.getClass();
        List listC = z.c(cartUpdateParams);
        Iterable iterable = cartUpdateParams.f65114j;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        ArrayList<CartUpdateParams> arrayListJ0 = CollectionsKt.j0(iterable, listC);
        ArrayList arrayList = new ArrayList();
        for (CartUpdateParams cartUpdateParams2 : arrayListJ0) {
            Long lD = cartUpdateParams2.d();
            if (lD == null || (strValueOf = String.valueOf(lD.longValue())) == null) {
                Long lC = cartUpdateParams2.getOriginalCartId();
                if (lC == null) {
                    strValueOf = "unknown_cart_id";
                } else {
                    if (lC.longValue() <= 0) {
                        lC = null;
                    }
                    if (lC != null) {
                        strValueOf = String.valueOf(lC.longValue());
                    } else {
                        strValueOf = "unknown_cart_id";
                    }
                }
            }
            Iterable<CartItem> iterable2 = cartUpdateParams2.f65116l;
            if (iterable2 == null) {
                iterable2 = EmptyList.f87280a;
            }
            ArrayList arrayList2 = new ArrayList();
            for (CartItem cartItem : iterable2) {
                if (cartItem.f65055h == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    String str = cartUpdateParams2.f65106a;
                    if (str == null) {
                        str = "unknown_cart_id";
                    } else {
                        if (StringsKt.T(str)) {
                            str = null;
                        }
                        if (str == null) {
                            str = "unknown_cart_id";
                        }
                    }
                    String str2 = cartUpdateParams2.b;
                    if (str2 == null) {
                        str2 = "unknown_cart_id";
                    } else {
                        if (StringsKt.T(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = "unknown_cart_id";
                        }
                    }
                    Long l2 = cartItem.b;
                    if (l2 == null) {
                        strValueOf2 = "unknown_cart_id";
                    } else {
                        if (l2.longValue() <= 0) {
                            l2 = null;
                        }
                        if (l2 == null || (strValueOf2 = String.valueOf(l2.longValue())) == null) {
                            strValueOf2 = "unknown_cart_id";
                        }
                    }
                    aVar = new in.swiggy.android.swiggylynx.plugin.cart.a(strValueOf, str, str2, strValueOf2);
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    arrayList2.add(aVar);
                }
            }
            f0.u(arrayList2, arrayList);
        }
        return arrayList;
    }

    public static Typeface i(com.afollestad.materialdialogs.b bVar, Integer num) {
        AppCompatActivity appCompatActivity = bVar.f13902k;
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{num.intValue()});
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            Typeface typefaceA = null;
            if (resourceId == 0) {
                typedArrayObtainStyledAttributes.recycle();
                return null;
            }
            try {
                typefaceA = androidx.core.content.res.m.a(appCompatActivity, resourceId);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            typedArrayObtainStyledAttributes.recycle();
            return typefaceA;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Font j(String str, Font font) {
        font.getClass();
        if (str != null) {
            switch (str.hashCode()) {
                case -252885355:
                    if (str.equals("extrabold")) {
                        return Font.ExtraBold;
                    }
                    break;
                case 3029637:
                    if (str.equals("bold")) {
                        return Font.Bold;
                    }
                    break;
                case 1086463900:
                    if (str.equals("regular")) {
                        return Font.Regular;
                    }
                    break;
                case 1223860979:
                    if (str.equals("semibold")) {
                        return Font.SemiBold;
                    }
                    break;
            }
        }
        return font;
    }

    public static in.swiggy.android.dash.a k(OverlayCtaType overlayCtaType, in.swiggy.android.mvvm.services.k kVar) {
        kVar.getClass();
        String type = overlayCtaType != null ? overlayCtaType.getType() : null;
        if (type == null) {
            return null;
        }
        int iHashCode = type.hashCode();
        if (iHashCode == 1307458784) {
            if (type.equals("COMPLETE_PAYMENT")) {
                return new in.swiggy.android.dash.a(overlayCtaType.getTitle(), kVar.a(in.swiggy.android.dashutils.a.gauva_green_90), kVar.a(in.swiggy.android.commonsui.ui.f.white100));
            }
            return null;
        }
        if (iHashCode == 1497953979) {
            if (type.equals("BILL_CHANGED_REFUND")) {
                return new in.swiggy.android.dash.a(overlayCtaType.getTitle(), kVar.a(in.swiggy.android.commonsui.ui.f.white100), kVar.a(in.swiggy.android.dashutils.a.gauva_green_100));
            }
            return null;
        }
        if (iHashCode == 1615221660 && type.equals("BILL_CHANGED_PAY_NOW")) {
            return new in.swiggy.android.dash.a(overlayCtaType.getTitle(), kVar.a(in.swiggy.android.dashutils.a.gauva_green_100), kVar.a(in.swiggy.android.commonsui.ui.f.white100));
        }
        return null;
    }

    public static int l(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getClass();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.data;
    }

    public static final GradientDrawable.Orientation m(int i2) {
        if (i2 == 45) {
            return GradientDrawable.Orientation.BL_TR;
        }
        if (i2 == 90) {
            return GradientDrawable.Orientation.BOTTOM_TOP;
        }
        if (i2 == 135) {
            return GradientDrawable.Orientation.BR_TL;
        }
        if (i2 == 180) {
            return GradientDrawable.Orientation.RIGHT_LEFT;
        }
        if (i2 == 225) {
            return GradientDrawable.Orientation.TR_BL;
        }
        if (i2 != 270) {
            return i2 != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
        }
        return GradientDrawable.Orientation.TOP_BOTTOM;
    }

    public static in.swiggy.android.payment.c n(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("payment_config", "{\n        \"credEnabled\":false,\n        \"cardEnabled\": false,\n        \"netBankingEnabled\":false,\n        \"nativeUpiEnabled\":false,\n        \"inAppUpiEnabled\":false\n    }");
        if (string == null) {
            string = "";
        }
        Object objA = kotlin.jvm.internal.m.t().a(string, in.swiggy.android.payment.c.class);
        objA.getClass();
        return (in.swiggy.android.payment.c) objA;
    }

    public static final Boolean o(in.swiggy.android.compass.defaulting.d dVar) {
        in.swiggy.koordinates.addressDefaulting.models.i iVar = dVar.f33063g;
        if (iVar == null) {
            return null;
        }
        return Boolean.valueOf((iVar instanceof in.swiggy.koordinates.addressDefaulting.models.g) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.h));
    }

    public static final boolean p(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static void q(Context context) {
        context.getClass();
        context.startActivity(new Intent(context, (Class<?>) AccountContainerActivity.class));
    }

    public static final in.swiggy.android.cappingsdk.periodic.data.models.d r(in.swiggy.android.cappingsdk.periodic.a aVar, String str) {
        str.getClass();
        return new in.swiggy.android.cappingsdk.periodic.data.models.d(aVar.f30963a, aVar.b, str, aVar.f30964c, aVar.f30965d, aVar.f30966e);
    }

    public static ArrayList s(GetLocalCartRequestPayload getLocalCartRequestPayload, boolean z) {
        String str;
        getLocalCartRequestPayload.getClass();
        ArrayList arrayList = new ArrayList();
        TenantParams tenantParams = getLocalCartRequestPayload.f65041a;
        if (StringsKt.T(tenantParams.b)) {
            arrayList.add("tenant.marketplaceCategory");
        }
        if (StringsKt.T(tenantParams.f65043c)) {
            arrayList.add("tenant.marketplaceBusinessline");
        }
        String strA = getLocalCartRequestPayload.a();
        if (strA == null || StringsKt.T(strA)) {
            arrayList.add("cartType");
        }
        if (z && ((str = tenantParams.f65044d) == null || StringsKt.T(str))) {
            arrayList.add("tenant.cartType");
        }
        return arrayList;
    }

    public static ArrayList t(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, boolean z) {
        Long lC;
        updateLocalCartRequestPayload.getClass();
        ArrayList arrayList = new ArrayList();
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        String str = updateLocalCartRequestPayload.f65124a.f65044d;
        if (str == null || StringsKt.T(str)) {
            arrayList.add("tenant.cartType");
        }
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            Long lD = cartUpdateParams.d();
            Collection collection = cartUpdateParams.f65114j;
            if (lD == null) {
                arrayList2.add("cart_id");
            }
            if (cartUpdateParams.getOriginalCartId() == null || ((lC = cartUpdateParams.getOriginalCartId()) != null && lC.longValue() == 0)) {
                arrayList2.add("originalCartId");
            }
            List list = cartUpdateParams.f65113i;
            if (list == null || list.isEmpty()) {
                arrayList2.add("selected_rxids");
            }
            Collection collection2 = collection;
            if (collection2 == null || collection2.isEmpty()) {
                arrayList2.add("child_carts");
            }
            String str2 = cartUpdateParams.u;
            if (str2 == null || StringsKt.T(str2)) {
                arrayList2.add("cart_type");
            }
            f0.u(arrayList2, arrayList);
            if (collection == null) {
                collection = EmptyList.f87280a;
            }
            int i2 = 0;
            for (Object obj : collection) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                CartUpdateParams cartUpdateParams2 = (CartUpdateParams) obj;
                String strJ = androidx.camera.camera2.internal.l.j(i2, "child_carts[", "]");
                ArrayList arrayList3 = new ArrayList();
                String str3 = cartUpdateParams2.f65106a;
                if (str3 == null || StringsKt.T(str3)) {
                    arrayList3.add(strJ.concat(".restaurantId"));
                }
                if (cartUpdateParams2.d() == null) {
                    arrayList3.add(strJ.concat(".cart_id"));
                }
                List list2 = cartUpdateParams2.f65116l;
                if (list2 == null || list2.isEmpty()) {
                    arrayList3.add(strJ.concat(".cartItems"));
                }
                f0.u(arrayList3, arrayList);
                i2 = i3;
            }
        } else {
            String str4 = cartUpdateParams.f65106a;
            if (str4 == null || StringsKt.T(str4)) {
                arrayList.add(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
                return arrayList;
            }
        }
        return arrayList;
    }

    public static final String w(int i2, m mVar, int i3) {
        return ((Resources) ((i0) mVar).k(AndroidCompositionLocals_androidKt.f7933c)).getQuantityString(i2, i3);
    }

    public static final int x(Context context, String str) {
        int color;
        context.getClass();
        try {
            color = Color.parseColor(str);
        } catch (Exception unused) {
            color = 0;
        }
        if (color != 0 && kotlin.text.x.x(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, true)) {
            return color;
        }
        int iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        int iO = kotlin.jvm.internal.m.O(theme, iF);
        if (iO == 0) {
            return 0;
        }
        return context.getColor(iO);
    }

    public static void y(MediaMetadataRetriever mediaMetadataRetriever, androidx.exifinterface.media.a aVar) {
        mediaMetadataRetriever.setDataSource(aVar);
    }

    public static final String z(int i2, Object[] objArr, m mVar) {
        return ((Resources) ((i0) mVar).k(AndroidCompositionLocals_androidKt.f7933c)).getString(i2, Arrays.copyOf(objArr, objArr.length));
    }

    public abstract void u(int i2);

    public abstract void v(Typeface typeface, boolean z);
}
