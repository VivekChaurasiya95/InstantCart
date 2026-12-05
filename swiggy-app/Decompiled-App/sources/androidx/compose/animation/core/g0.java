package androidx.compose.animation.core;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.text.p2;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.runtime.w2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.Message;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.FieldBinding;
import in.swiggy.android.compose.screen.host.r4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2538a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g0(Object obj, int i2) {
        this.f2538a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x04ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x04bc A[Catch: all -> 0x04fe, LOOP:0: B:142:0x0489->B:152:0x04bc, LOOP_END, TryCatch #0 {all -> 0x04fe, blocks: (B:139:0x046d, B:142:0x0489, B:144:0x049c, B:146:0x04a6, B:148:0x04ac, B:149:0x04b4, B:154:0x04ca, B:157:0x04d5, B:159:0x04e1, B:161:0x04eb, B:163:0x04f1, B:166:0x0500, B:169:0x0508, B:170:0x050b, B:152:0x04bc), top: B:227:0x046d }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0506 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0508 A[Catch: all -> 0x04fe, LOOP:2: B:157:0x04d5->B:169:0x0508, LOOP_END, TryCatch #0 {all -> 0x04fe, blocks: (B:139:0x046d, B:142:0x0489, B:144:0x049c, B:146:0x04a6, B:148:0x04ac, B:149:0x04b4, B:154:0x04ca, B:157:0x04d5, B:159:0x04e1, B:161:0x04eb, B:163:0x04f1, B:166:0x0500, B:169:0x0508, B:170:0x050b, B:152:0x04bc), top: B:227:0x046d }] */
    /* JADX WARN: Code duplicated, block: B:230:0x04ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x050b A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j2;
        char c2;
        long j3;
        long j4;
        boolean zG;
        switch (this.f2538a) {
            case 0:
                ((Integer) obj2).getClass();
                ((i0) this.b).a((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.b;
                float fFloatValue = ((Float) obj2).floatValue();
                ((androidx.compose.ui.input.pointer.q) obj).a();
                ref$FloatRef.f87426a = fFloatValue;
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                androidx.compose.foundation.text.t0.i((androidx.compose.foundation.text.selection.p0) this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((androidx.compose.foundation.text.q1) this.b).f(((androidx.compose.ui.geometry.b) obj2).f6991a);
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                ((p2) this.b).a((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 5:
                androidx.compose.foundation.text.contextmenu.data.d dVar = (androidx.compose.foundation.text.contextmenu.data.d) this.b;
                ((Integer) obj2).getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj);
                i0Var.j0(666084174);
                String str = dVar.b;
                i0Var.s(false);
                return str;
            case 6:
                ((Integer) obj2).getClass();
                return androidx.compose.foundation.text.contextmenu.internal.x.a((TextClassification) this.b, (androidx.compose.runtime.m) obj);
            case 7:
                ((Integer) obj2).getClass();
                return androidx.compose.foundation.text.contextmenu.internal.x.c((RemoteAction) this.b, (androidx.compose.runtime.m) obj);
            case 8:
                Ref$LongRef ref$LongRef = (Ref$LongRef) this.b;
                ((androidx.compose.ui.input.pointer.q) obj).a();
                ref$LongRef.f87428a = ((androidx.compose.ui.geometry.b) obj2).f6991a;
                return Unit.f87273a;
            case 9:
                androidx.compose.material.q qVar = ((androidx.compose.material.g2) this.b).f5608a;
                androidx.compose.ui.unit.m mVar = (androidx.compose.ui.unit.m) obj;
                float fH = androidx.compose.ui.unit.b.h(((androidx.compose.ui.unit.b) obj2).f8722a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(ModalBottomSheetValue.Hidden, Float.valueOf(fH));
                float f2 = fH / 2.0f;
                if (((int) (mVar.f8737a & 4294967295L)) > f2) {
                    linkedHashMap.put(ModalBottomSheetValue.HalfExpanded, Float.valueOf(f2));
                }
                int i2 = (int) (mVar.f8737a & 4294967295L);
                if (i2 != 0) {
                    linkedHashMap.put(ModalBottomSheetValue.Expanded, Float.valueOf(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fH - i2)));
                }
                androidx.compose.material.p1 p1Var = new androidx.compose.material.p1(linkedHashMap);
                boolean z = qVar.d().f5809a.size() > 0;
                ModalBottomSheetValue modalBottomSheetValue = (ModalBottomSheetValue) ((w2) qVar.f5861g).getValue();
                if (z || !linkedHashMap.containsKey(modalBottomSheetValue)) {
                    int i3 = androidx.compose.material.d2.f5515a[((ModalBottomSheetValue) qVar.f5862h.getValue()).ordinal()];
                    if (i3 == 1) {
                        modalBottomSheetValue = ModalBottomSheetValue.Hidden;
                    } else {
                        if (i3 != 2 && i3 != 3) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        ModalBottomSheetValue modalBottomSheetValue2 = ModalBottomSheetValue.HalfExpanded;
                        if (!linkedHashMap.containsKey(modalBottomSheetValue2)) {
                            modalBottomSheetValue2 = ModalBottomSheetValue.Expanded;
                            if (!linkedHashMap.containsKey(modalBottomSheetValue2)) {
                                modalBottomSheetValue2 = ModalBottomSheetValue.Hidden;
                            }
                        }
                        modalBottomSheetValue = modalBottomSheetValue2;
                    }
                }
                return new Pair(p1Var, modalBottomSheetValue);
            case 10:
                androidx.compose.material.pullrefresh.g gVar = (androidx.compose.material.pullrefresh.g) this.b;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                gVar.f5848e.j(fFloatValue2);
                return Unit.f87273a;
            case 11:
                androidx.compose.runtime.f1 f1Var = (androidx.compose.runtime.f1) this.b;
                Set set = (Set) obj;
                synchronized (f1Var.f6615a) {
                    try {
                        androidx.collection.p0 p0Var = f1Var.b;
                        androidx.activity.compose.i iVar = new androidx.activity.compose.i(24, set, f1Var);
                        kotlin.jvm.internal.u.m(1, iVar);
                        Object[] objArr = p0Var.b;
                        long[] jArr = p0Var.f2182a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            j2 = 128;
                            j3 = 255;
                            while (true) {
                                long j5 = jArr[i4];
                                c2 = 7;
                                j4 = -9187201950435737472L;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        if ((j5 & 255) < 128) {
                                            iVar.invoke(objArr[(i4 << 3) + i6]);
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i5 == 8) {
                                        if (i4 != length) {
                                            i4++;
                                        }
                                    }
                                } else if (i4 != length) {
                                    i4++;
                                }
                            }
                        } else {
                            j2 = 128;
                            c2 = 7;
                            j3 = 255;
                            j4 = -9187201950435737472L;
                        }
                        androidx.collection.q0 q0Var = f1Var.f6522d;
                        Object[] objArr2 = q0Var.b;
                        long[] jArr2 = q0Var.f2188a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i7 = 0;
                            while (true) {
                                long j6 = jArr2[i7];
                                if ((((~j6) << c2) & j6 & j4) != j4) {
                                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        if ((j6 & j3) < j2) {
                                            ((kotlinx.coroutines.channels.p) objArr2[(i7 << 3) + i9]).g(Unit.f87273a);
                                        }
                                        j6 >>= 8;
                                    }
                                    if (i8 == 8) {
                                        if (i7 != length2) {
                                            i7++;
                                        }
                                    }
                                } else if (i7 != length2) {
                                    i7++;
                                }
                            }
                        }
                        f1Var.f6522d.b();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Unit.f87273a;
            case 12:
                androidx.compose.runtime.f fVar = (androidx.compose.runtime.f) this.b;
                androidx.compose.ui.geometry.c cVarD0 = com.facebook.appevents.c.D0((RectF) obj);
                androidx.compose.ui.geometry.c cVarD1 = com.facebook.appevents.c.D0((RectF) obj2);
                switch (fVar.f6519a) {
                    case 6:
                        zG = cVarD0.g(cVarD1);
                        break;
                    default:
                        zG = cVarD1.a(cVarD0.b());
                        break;
                }
                return Boolean.valueOf(zG);
            case 13:
                return SavedStateHandleSaverKt.mutableStateSaver$lambda$0$0((androidx.compose.runtime.saveable.j) this.b, (androidx.compose.runtime.saveable.l) obj, (androidx.compose.runtime.h1) obj2);
            case 14:
                androidx.navigation3.scene.i iVar2 = (androidx.navigation3.scene.i) this.b;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    iVar2.b.a(i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 15:
                r4 r4Var = (r4) this.b;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r4Var.f35502f.invoke(i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 16:
                androidx.navigation3.scene.b bVar = (androidx.navigation3.scene.b) this.b;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bVar.getContent().invoke(i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 17:
                return FieldBinding.getBuilderSetter$lambda$0((WireField) this.b, (Message.Builder) obj, obj2);
            case 18:
                return FieldBinding.getBuilderSetter$lambda$1((Method) this.b, (Message.Builder) obj, obj2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return FieldBinding.getBuilderSetter$lambda$2((Field) this.b, (Message.Builder) obj, obj2);
            case 20:
                com.swiggy.android.dw.schema.model.v2.l lVar = (com.swiggy.android.dw.schema.model.v2.l) this.b;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    com.swiggy.android.dw.renderer.compose.f.a(lVar.f26066d, null, null, null, i0Var5, 0, 14);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.multisizemxn.item.n.a((in.swiggy.android.accounts.components.data.activeOrder.a) this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.a((in.swiggy.android.accounts.components.data.footer.b) this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 23:
                TextColor textColor = (TextColor) this.b;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    String lowerCase = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var6, in.swiggy.android.composer.d.help_caps).toLowerCase(((androidx.compose.ui.text.intl.a) androidx.compose.ui.text.intl.c.f8546a.p().f8545a.get(0)).f8543a);
                    lowerCase.getClass();
                    if (lowerCase.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(lowerCase.charAt(0));
                        strValueOf.getClass();
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        sb.append((Object) upperCase);
                        sb.append(lowerCase.substring(1));
                        lowerCase = sb.toString();
                    }
                    com.facebook.internal.x.g(lowerCase, TextStyleV2.BODY3_NEUTRAL_MEDIUM, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597488, 0, 8104);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.c((in.swiggy.android.accounts.components.data.header.d) this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 25:
                in.swiggy.android.accounts.components.data.header.t tVar = (in.swiggy.android.accounts.components.data.header.t) this.b;
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar7;
                if (!i0Var7.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    i0Var7.c0();
                } else if (tVar.f29394h) {
                    i0Var7.j0(1325035734);
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var7, 0);
                    int iHashCode = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var7.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var7, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function0);
                    } else {
                        i0Var7.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var7, i2VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var7, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var7, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var7, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var7, qVarD, function5);
                    coil.request.i iVar3 = new coil.request.i((Context) i0Var7.k(AndroidCompositionLocals_androidKt.b));
                    iVar3.f13340c = tVar.f29391e;
                    int iIntValue7 = in.swiggy.android.commonsui.ui.h.green_placeholder;
                    Integer num = com.bumptech.glide.d.f14991h;
                    if (num != null) {
                        iIntValue7 = num.intValue();
                    }
                    iVar3.g(iIntValue7);
                    coil.request.k kVarB = iVar3.b();
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var7, i0Var7);
                    coil.compose.l.a(kVarB, "", n2.o(androidx.compose.foundation.layout.k.o(nVar, 12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 24.0f), null, null, null, null, i0Var7, 48, 1016);
                    com.google.android.gms.dynamite.f.p0(i0Var7).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var7).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var7).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var7).getClass();
                    androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar, 12.0f, 12.0f, 12.0f, 12.0f);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var7, 0);
                    int iHashCode2 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var7, qVarN);
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function0);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, a0VarA, function2);
                    androidx.compose.runtime.j.r(i0Var7, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var7, function4, i0Var7, function1);
                    androidx.compose.runtime.j.r(i0Var7, qVarD2, function5);
                    if (tVar.f29389c == null) {
                        i0Var7.j0(-2099237856);
                    } else {
                        i0Var7.j0(-2099237855);
                        com.facebook.internal.x.g(tVar.f29389c, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var7, 432, 0, 8184);
                        i0Var7 = i0Var7;
                    }
                    i0Var7.s(false);
                    if (tVar.f29390d == null) {
                        i0Var7.j0(-2098742724);
                    } else {
                        i0Var7.j0(-2098742723);
                        String str2 = tVar.f29390d;
                        com.google.android.gms.dynamite.f.p0(i0Var7).getClass();
                        androidx.compose.runtime.i0 i0Var8 = i0Var7;
                        com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var8, 432, 0, 8176);
                        i0Var7 = i0Var8;
                    }
                    i0Var7.s(false);
                    androidx.appcompat.widget.a1.x(i0Var7, true, true, false);
                } else {
                    i0Var7.j0(-1886365755);
                    i0Var7.s(false);
                }
                return Unit.f87273a;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.n((in.swiggy.android.accounts.components.data.header.x) this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.c((in.swiggy.android.accounts.components.data.pastOrder.a) this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 28:
                in.swiggy.android.feature.search.a0 a0Var = (in.swiggy.android.feature.search.a0) this.b;
                Bundle bundle = (Bundle) obj2;
                ((String) obj).getClass();
                bundle.getClass();
                String string = bundle.getString("veg_selection_deeplink");
                if (string != null) {
                    a0Var.invoke(string);
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar2 = (in.swiggy.android.commonapp.search.compose.result.overlays.f) this.b;
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj;
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj2;
                aVar.getClass();
                aVar2.getClass();
                MarketPlace marketPlaceD = aVar.d();
                if (marketPlaceD == null || !marketPlaceD.equals(aVar2.d())) {
                    MarketPlace marketPlaceD2 = aVar2.d();
                    if (marketPlaceD2 == null) {
                        marketPlaceD2 = MarketPlaces.FOOD.getMarketplace();
                    }
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar = fVar2.f31622g;
                    if (eVar != null) {
                        ((in.swiggy.android.compose.search.result.l0) eVar.f29600e).invoke(new in.swiggy.android.compose.search.result.z(marketPlaceD2.getMarketplaceId(), marketPlaceD2.getBusinessLineId()));
                    }
                }
                fVar2.a(false);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g0(Object obj, int i2, int i3) {
        this.f2538a = i3;
        this.b = obj;
    }
}
