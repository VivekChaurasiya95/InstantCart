package in.swiggy.android.widget.grid.dish.first.compose;

import android.content.Context;
import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.q5;
import androidx.compose.runtime.y2;
import com.google.android.exoplayer2.PlaybackException;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionItem;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.w1;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderBadgePosition;
import in.swiggy.android.widget.menu.header.compose.kit.i1;
import in.swiggy.android.widget.menu.header.compose.kit.j1;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import in.swiggy.android.widget.menu.header.compose.kit.n1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71887a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f71888c;

    public /* synthetic */ e0(int i2, Object obj, Object obj2) {
        this.f71887a = i2;
        this.b = obj;
        this.f71888c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71887a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        Object obj3 = this.f71888c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.dish.first.compose.kit.a0 a0Var = (in.swiggy.android.widget.grid.dish.first.compose.kit.a0) obj4;
                in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget.grid.dish.first.compose.kit.z zVar = a0Var.f72122g;
                    in.swiggy.android.dls.imageloading.a aVar = a0Var.f72121f;
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = a0Var.f72119d;
                    androidx.compose.ui.q qVarS = aVar2 instanceof e2 ? n2.s(nVar, ((e2) aVar2).b) : n2.e(nVar, 1.0f);
                    boolean zG = i0Var.g(yVar);
                    Object objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = new u(yVar, 9);
                        i0Var.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zG2 = i0Var.g(yVar);
                    Object objU2 = i0Var.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new u(yVar, 10);
                        i0Var.t0(objU2);
                    }
                    Function0 function1 = (Function0) objU2;
                    boolean zG3 = i0Var.g(yVar);
                    Object objU3 = i0Var.U();
                    if (zG3 || objU3 == w0Var) {
                        objU3 = new u(yVar, 11);
                        i0Var.t0(objU3);
                    }
                    Function0 function2 = (Function0) objU3;
                    boolean zG4 = i0Var.g(yVar);
                    Object objU4 = i0Var.U();
                    if (zG4 || objU4 == w0Var) {
                        objU4 = new u(yVar, 12);
                        i0Var.t0(objU4);
                    }
                    Function0 function3 = (Function0) objU4;
                    boolean zG5 = i0Var.g(yVar);
                    Object objU5 = i0Var.U();
                    if (zG5 || objU5 == w0Var) {
                        objU5 = new u(yVar, 13);
                        i0Var.t0(objU5);
                    }
                    Function0 function4 = (Function0) objU5;
                    boolean zG6 = i0Var.g(yVar);
                    Object objU6 = i0Var.U();
                    if (zG6 || objU6 == w0Var) {
                        objU6 = new u(yVar, 14);
                        i0Var.t0(objU6);
                    }
                    l0.a(zVar, aVar, qVarS, function0, function1, function2, function3, function4, (Function0) objU6, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                l0.d((in.swiggy.android.widget.grid.dish.first.compose.kit.v) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                l0.g((in.swiggy.android.widget.grid.dish.first.compose.kit.y) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                in.swiggy.android.widget.grid.dish.first.compose.kit.d0 d0Var = (in.swiggy.android.widget.grid.dish.first.compose.kit.d0) obj4;
                in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var = d0Var.f72152g;
                    in.swiggy.android.dls.imageloading.a aVar3 = d0Var.f72151f;
                    androidx.compose.ui.q qVarM = in.swiggy.android.widget.compose.kit.e.m(d0Var.f72149d, d0Var.f72150e, i0Var2);
                    boolean zG7 = i0Var2.g(yVar2);
                    Object objU7 = i0Var2.U();
                    if (zG7 || objU7 == w0Var) {
                        objU7 = new u(yVar2, 15);
                        i0Var2.t0(objU7);
                    }
                    Function0 function5 = (Function0) objU7;
                    boolean zG8 = i0Var2.g(yVar2);
                    Object objU8 = i0Var2.U();
                    if (zG8 || objU8 == w0Var) {
                        objU8 = new u(yVar2, 16);
                        i0Var2.t0(objU8);
                    }
                    Function0 function6 = (Function0) objU8;
                    boolean zG9 = i0Var2.g(yVar2);
                    Object objU9 = i0Var2.U();
                    if (zG9 || objU9 == w0Var) {
                        objU9 = new u(yVar2, 17);
                        i0Var2.t0(objU9);
                    }
                    Function0 function7 = (Function0) objU9;
                    boolean zG10 = i0Var2.g(yVar2);
                    Object objU10 = i0Var2.U();
                    if (zG10 || objU10 == w0Var) {
                        objU10 = new u(yVar2, 18);
                        i0Var2.t0(objU10);
                    }
                    Function0 function8 = (Function0) objU10;
                    boolean zG11 = i0Var2.g(yVar2);
                    Object objU11 = i0Var2.U();
                    if (zG11 || objU11 == w0Var) {
                        objU11 = new u(yVar2, 19);
                        i0Var2.t0(objU11);
                    }
                    Function0 function9 = (Function0) objU11;
                    boolean zG12 = i0Var2.g(yVar2);
                    Object objU12 = i0Var2.U();
                    if (zG12 || objU12 == w0Var) {
                        objU12 = new u(yVar2, 20);
                        i0Var2.t0(objU12);
                    }
                    s0.a(c0Var, aVar3, qVarM, function5, function6, function7, function8, function9, (Function0) objU12, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.widget.grid.dish.first.compose.kit.i0 i0Var3 = (in.swiggy.android.widget.grid.dish.first.compose.kit.i0) obj4;
                in.swiggy.android.widget.compose.kit.y yVar3 = (in.swiggy.android.widget.compose.kit.y) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.android.widget.grid.dish.first.compose.kit.h0 h0Var = i0Var3.f72185g;
                    in.swiggy.android.dls.imageloading.a aVar4 = i0Var3.f72184f;
                    boolean zG13 = i0Var4.g(yVar3);
                    Object objU13 = i0Var4.U();
                    if (zG13 || objU13 == w0Var) {
                        objU13 = new u(yVar3, 21);
                        i0Var4.t0(objU13);
                    }
                    Function0 function10 = (Function0) objU13;
                    boolean zG14 = i0Var4.g(yVar3);
                    Object objU14 = i0Var4.U();
                    if (zG14 || objU14 == w0Var) {
                        objU14 = new u(yVar3, 22);
                        i0Var4.t0(objU14);
                    }
                    Function0 function11 = (Function0) objU14;
                    boolean zG15 = i0Var4.g(yVar3);
                    Object objU15 = i0Var4.U();
                    if (zG15 || objU15 == w0Var) {
                        objU15 = new u(yVar3, 23);
                        i0Var4.t0(objU15);
                    }
                    Function0 function12 = (Function0) objU15;
                    boolean zG16 = i0Var4.g(yVar3);
                    Object objU16 = i0Var4.U();
                    if (zG16 || objU16 == w0Var) {
                        objU16 = new u(yVar3, 24);
                        i0Var4.t0(objU16);
                    }
                    Function0 function13 = (Function0) objU16;
                    boolean zG17 = i0Var4.g(yVar3);
                    Object objU17 = i0Var4.U();
                    if (zG17 || objU17 == w0Var) {
                        objU17 = new u(yVar3, 25);
                        i0Var4.t0(objU17);
                    }
                    Function0 function14 = (Function0) objU17;
                    boolean zG18 = i0Var4.g(yVar3);
                    Object objU18 = i0Var4.U();
                    if (zG18 || objU18 == w0Var) {
                        objU18 = new u(yVar3, 26);
                        i0Var4.t0(objU18);
                    }
                    Function0 function15 = (Function0) objU18;
                    boolean zG19 = i0Var4.g(yVar3);
                    Object objU19 = i0Var4.U();
                    if (zG19 || objU19 == w0Var) {
                        objU19 = new u(yVar3, 27);
                        i0Var4.t0(objU19);
                    }
                    Function0 function16 = (Function0) objU19;
                    boolean zG20 = i0Var4.g(yVar3);
                    Object objU20 = i0Var4.U();
                    if (zG20 || objU20 == w0Var) {
                        objU20 = new in.swiggy.android.widget.dish.compose.a(yVar3, 5);
                        i0Var4.t0(objU20);
                    }
                    a1.a(h0Var, aVar4, null, function10, function11, function12, function13, function14, function15, function16, (Function1) objU20, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                a1.f((in.swiggy.android.widget.grid.dish.first.compose.kit.e0) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                a1.g((in.swiggy.android.widget.grid.dish.first.compose.kit.f0) obj4, (kotlinx.coroutines.flow.e0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.h((in.swiggy.android.widget.grid.open.item.v4.compose.kit.p) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.m((in.swiggy.android.widget.grid.open.item.v4.compose.kit.u) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 9:
                PlaybackException playbackException = (PlaybackException) obj;
                String str = (String) obj2;
                playbackException.getClass();
                str.getClass();
                ((in.swiggy.android.widget.grid.open.item.v4.compose.factory.c0) ((f2) obj4).f1067a).f72512l.a((String) obj3, playbackException, str);
                return Unit.f87273a;
            case 10:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                kotlin.jvm.functions.c cVar = ((in.swiggy.android.widget.grid.open.item.v4.compose.factory.j0) obj4).f72536a.f83817c;
                Context applicationContext = ((Context) obj3).getApplicationContext();
                applicationContext.getClass();
                return (com.google.android.exoplayer2.source.j0) cVar.invoke(applicationContext, str2, str3);
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.fragments.b.i((in.swiggy.android.widget.grid.restaurant.collection.item.compose.p) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.loginlimit.h.e((String) obj4, (in.swiggy.android.widget.grid.text.box.v2.compose.kit.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 13:
                GridCategoryCollectionItem gridCategoryCollectionItem = (GridCategoryCollectionItem) obj3;
                String str4 = (String) obj;
                ArrayList arrayList = (ArrayList) obj2;
                str4.getClass();
                in.swiggy.android.listingkit.handlers.c cVar2 = ((in.swiggy.android.widget.instamart.grid.viewModel.section.a) obj4).b;
                if (cVar2 != null) {
                    in.swiggy.android.listingkit.handlers.c.o0(cVar2, "IM_reorder", "store-menu-items-instamart-hc", str4, gridCategoryCollectionItem.getId(), arrayList, 28);
                }
                return Unit.f87273a;
            case 14:
                Context context = (Context) obj3;
                String str5 = (String) obj;
                String str6 = (String) obj2;
                str5.getClass();
                str6.getClass();
                ((in.swiggy.android.widget.instamart.item.component.reels.a) obj4).b = str5;
                context.getClass();
                return in.swiggy.android.widget.instamart.item.component.reels.d.f74031a.a(context, str5, str6);
            case 15:
                PlaybackException playbackException2 = (PlaybackException) obj;
                String str7 = (String) obj2;
                playbackException2.getClass();
                str7.getClass();
                ((w1) obj4).T0().A.a(((MediaItem) obj3).getId(), playbackException2, str7);
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.u((in.swiggy.android.widget.menu.combo.item.compose.kit.m) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.cross.sell.compose.i.a((in.swiggy.android.widget.menu.cross.sell.compose.kit.l) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.u.a((androidx.compose.foundation.lazy.d0) obj4, (androidx.compose.foundation.lazy.d0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.listingkit.e.e((in.swiggy.android.widget.menu.freebie.compose.kit.a) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 20:
                n1 n1Var = (n1) obj4;
                in.swiggy.android.widget.compose.kit.y yVar4 = (in.swiggy.android.widget.compose.kit.y) obj3;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.widget.menu.header.compose.h0.C(n1Var.f75588f, yVar4, null, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.B((MenuHeaderBadgePosition) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.E((j1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.D((in.swiggy.android.widget.menu.header.compose.kit.j0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.C((m1) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, nVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.O((i1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 26:
                in.swiggy.android.widget.rating.item.compose.kit.d dVar = (in.swiggy.android.widget.rating.item.compose.kit.d) obj4;
                y2 y2Var = (y2) obj3;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    q5.b(dVar.f76584j, null, ((androidx.compose.ui.graphics.a0) y2Var.getValue()).f7017a, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, i0Var6, 0, 0, 131066);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.menu.header.s.b((in.swiggy.android.widget.restaurant.address.compose.kit.a) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 28:
                String str8 = (String) obj4;
                TextColor textColor = (TextColor) obj3;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var7.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    com.facebook.internal.x.g(str8, TextStyleV2.BODY2_NEUTRAL_BLACK, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar, "sla_tv"), 1, null, 0, false, null, false, null, null, null, i0Var7, 805330992, 0, 7648);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.restaurant.card.compose.u0) obj4).p((in.swiggy.android.widget.restaurant.card.compose.v0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ e0(Object obj, Object obj2, int i2, int i3) {
        this.f71887a = i3;
        this.b = obj;
        this.f71888c = obj2;
    }
}
