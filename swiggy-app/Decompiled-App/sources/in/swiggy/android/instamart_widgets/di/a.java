package in.swiggy.android.instamart_widgets.di;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.f2;
import androidx.camera.camera2.internal.n0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.f0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.saveable.d;
import androidx.compose.runtime.saveable.f;
import androidx.compose.runtime.saveable.h;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.shape.i;
import com.google.common.collect.ImmutableMap;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.v3;
import defpackage.e;
import defpackage.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.imPdp.views.g;
import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;
import in.swiggy.android.referral.c;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem;
import in.swiggy.android.swiggylynx.plugin.cart.l;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.dls.common_component_kit.model.t;
import java.io.Serializable;
import java.math.BigInteger;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.r;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f54522a;

    public static int A(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        Iterator it = aVar.I().iterator();
        int quantity = 0;
        int quantity2 = 0;
        while (it.hasNext()) {
            quantity2 += ((ComboItemInCart) it.next()).getQuantity();
        }
        for (ComboItemInCart comboItemInCart : aVar.I()) {
            quantity += comboItemInCart.getQuantity() * comboItemInCart.getComboItems().size();
        }
        return (aVar.a0() - quantity2) + quantity;
    }

    public static int B(CartUpdateParams cartUpdateParams) {
        List list = cartUpdateParams.f65116l;
        if (list == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CartItem cartItem = (CartItem) obj;
            cartItem.getClass();
            if (!Intrinsics.e(cartItem.f65052e, in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer num = ((CartItem) it.next()).f65049a;
            iIntValue += num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public static String C(UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        updateLocalCartRequestPayload.getClass();
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        List listC = cartUpdateParams.f65114j;
        if (listC == null) {
            listC = z.c(cartUpdateParams);
        } else {
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC == null) {
                listC = z.c(cartUpdateParams);
            }
        }
        return CollectionsKt.b0(listC, ",", null, null, new c(29), 30);
    }

    public static l D(UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        updateLocalCartRequestPayload.getClass();
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        Iterable iterable = cartUpdateParams.f65114j;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            String str = ((CartUpdateParams) obj).f65106a;
            if (str != null && !StringsKt.T(str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            int iB = B(cartUpdateParams);
            String str2 = cartUpdateParams.f65106a;
            return new l((str2 == null || StringsKt.T(str2) || iB <= 0) ? 0 : 1, iB, 0, 0);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (B((CartUpdateParams) obj2) > 0) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str3 = ((CartUpdateParams) it.next()).f65106a;
            if (str3 != null) {
                arrayList3.add(str3);
            }
        }
        int size = CollectionsKt.I0(arrayList3).size();
        Iterator it2 = arrayList.iterator();
        int iB2 = 0;
        while (it2.hasNext()) {
            iB2 += B((CartUpdateParams) it2.next());
        }
        return new l(size, iB2, 0, 0);
    }

    public static HashMap E(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.recommends.a aVar = (in.swiggy.android.tejas.feature.recommends.a) it.next();
                List listD = aVar.getTypes();
                if (listD != null) {
                    Iterator it2 = listD.iterator();
                    while (it2.hasNext()) {
                        map.put((String) it2.next(), aVar);
                    }
                }
            }
        }
        return map;
    }

    public static final void F(Bundle bundle, String str, Object obj) {
        bundle.getClass();
        str.getClass();
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            bundle.putShort(str, ((Number) obj).shortValue());
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Byte) {
            bundle.putByte(str, ((Number) obj).byteValue());
            return;
        }
        if (obj instanceof byte[]) {
            bundle.putByteArray(str, (byte[]) obj);
            return;
        }
        if (obj instanceof Character) {
            bundle.putChar(str, ((Character) obj).charValue());
            return;
        }
        if (obj instanceof char[]) {
            bundle.putCharArray(str, (char[]) obj);
            return;
        }
        if (obj instanceof CharSequence) {
            bundle.putCharSequence(str, (CharSequence) obj);
            return;
        }
        if (obj instanceof Float) {
            bundle.putFloat(str, ((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Bundle) {
            bundle.putBundle(str, (Bundle) obj);
            return;
        }
        if (obj instanceof Parcelable) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        } else {
            e.f(w.D("Type of property ", str, " is not supported"));
        }
    }

    public static int G(int i2, com.bumptech.glide.util.a aVar) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return aVar.q() + 1;
            case 7:
                return aVar.v() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    public static final in.swiggy.dls.componentkit.checkbox.c H(m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(468356887);
        z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
        i0Var.s(false);
        long jI = wVar.I();
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
        i0Var.s(false);
        long jF = wVar2.f();
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
        i0Var.s(false);
        return new in.swiggy.dls.componentkit.checkbox.c(jI, jF, wVar3.M1());
    }

    public static final d I(m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1967007413);
        Object[] objArr = new Object[0];
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new androidx.activity.compose.b(17);
            i0Var.t0(objU);
        }
        d dVar = (d) k.b(objArr, d.f6676e, (Function0) objU, i0Var, 384);
        dVar.f6678c = (f) i0Var.k(h.f6682a);
        i0Var.s(false);
        return dVar;
    }

    public static final void J(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i2, boolean z, int i3, int i4) {
        View viewC = linearLayoutManager.C(i2);
        if (viewC != null) {
            int width = ((viewC.getWidth() / 2) + viewC.getLeft()) - (recyclerView.getWidth() / 2);
            boolean z2 = false;
            if (i3 <= i2 && i2 <= i4) {
                z2 = true;
            }
            if (z && z2) {
                width += viewC.getWidth();
            }
            recyclerView.w0(width, 0, null, r.d((int) (Math.abs(width) * 3.0f), 500, 1000), false);
        }
    }

    public static final void K(ConstraintLayout constraintLayout, float f2) {
        constraintLayout.getClass();
        constraintLayout.setScaleX(f2);
        constraintLayout.setScaleY(f2);
    }

    public static final void L(View view, in.swiggy.android.tejas.commons.gradient.b bVar) {
        view.getClass();
        int i2 = in.swiggy.android.instamart_widgets_kit.c.instamart_kit_multi_radial_gradient_runnable;
        Object tag = view.getTag(i2);
        Runnable runnable = tag instanceof Runnable ? (Runnable) tag : null;
        if (runnable != null) {
            view.removeCallbacks(runnable);
        }
        view.setTag(i2, null);
        if (bVar == null || bVar.a().isEmpty()) {
            return;
        }
        Runnable gVar = new g(5, view, bVar);
        view.setTag(i2, gVar);
        view.post(gVar);
    }

    public static final void M(View view, float f2, float f3, float f4, float f5, int i2) {
        view.getClass();
        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
        mVar.d(f2);
        mVar.h(f3);
        mVar.j(f4, 0);
        mVar.f(f5);
        i iVar = new i(mVar.a());
        iVar.l(ColorStateList.valueOf(i2));
        view.setBackground(iVar);
    }

    public static final void N(DlsTextView dlsTextView, in.swiggy.android.dls.span.e eVar) {
        dlsTextView.getClass();
        dlsTextView.setVisibility(eVar != null ? 0 : 8);
        if (eVar != null) {
            Context context = dlsTextView.getContext();
            context.getClass();
            dlsTextView.setText(eVar.a(context));
        }
    }

    public static void O(BaseFragment baseFragment, ContextualTriggerView contextualTriggerView, RecyclerView recyclerView, View view, in.swiggy.android.deeplink.c cVar, LiveData liveData, Function1 function1) {
        contextualTriggerView.getClass();
        recyclerView.getClass();
        cVar.getClass();
        liveData.getClass();
        function1.getClass();
        LifecycleOwner viewLifecycleOwner = baseFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new f2(viewLifecycleOwner, baseFragment, cVar, new in.swiggy.android.discovery.services.c(contextualTriggerView), null, null, 96).Y(liveData);
        contextualTriggerView.setupWithRecyclerView(recyclerView);
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(4, view, view, function1));
        }
        if (view != null) {
            function1.invoke(Integer.valueOf(view.getHeight()));
        }
    }

    public static final TextColor P(String str, TextColor textColor) {
        str.getClass();
        textColor.getClass();
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), textColor);
    }

    public static String R(ImmutableMap immutableMap) {
        int size = immutableMap.size();
        com.google.android.play.core.appupdate.b.M(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, FileUtils.ONE_GB));
        sb.append('{');
        Iterator it = immutableMap.entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static final int S(int i2, int i3, String str) {
        while (i3 > i2 && CharsKt.c(str.charAt(i3 - 1))) {
            i3--;
        }
        return i3;
    }

    public static final int T(int i2, int i3, String str) {
        while (i2 < i3 && CharsKt.c(str.charAt(i2))) {
            i2++;
        }
        return i2;
    }

    public static String U(String str, String str2, String str3, String str4) {
        StringBuilder sbV = w.v(StringsKt.K(str, "{id}", false) ? x.t(str, "{id}", str2, false) : str, "&tags=", str3);
        if (!StringsKt.K(str, "{id}", false)) {
            sbV.append("&restaurant_id=");
            sbV.append(str2);
        }
        if (str4 != null) {
            sbV.append("&menu_item_id=");
            sbV.append(str4);
        }
        return sbV.toString();
    }

    public static final void a(final coil3.compose.internal.a aVar, final String str, final q qVar, final Function1 function1, final Function1 function2, final androidx.compose.ui.c cVar, final p pVar, final b0 b0Var, m mVar, final int i2, final int i3) {
        int i4;
        Function1 function3;
        Function1 function4;
        androidx.compose.ui.c cVar2;
        int i5;
        Object obj;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1236588022);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function3 = function1;
            i4 |= i0Var.i(function3) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function3 = function1;
        }
        if ((i2 & 24576) == 0) {
            function4 = function2;
            i4 |= i0Var.i(function4) ? 16384 : 8192;
        } else {
            function4 = function2;
        }
        if ((196608 & i2) == 0) {
            cVar2 = cVar;
            i4 |= i0Var.g(cVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            cVar2 = cVar;
        }
        if ((1572864 & i2) == 0) {
            i4 |= i0Var.g(pVar) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= i0Var.d(1.0f) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= i0Var.g(b0Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= i0Var.e(1) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var.h(true) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if (i0Var.Z(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            coil3.request.f fVar = aVar.f13487a;
            int i6 = coil3.compose.internal.i.b;
            i0Var.j0(-329318062);
            i0Var.j0(-1008942344);
            if (fVar.t.f13804g != null) {
                i0Var.j0(-1008902292);
                i0Var.s(false);
                i0Var.s(false);
                i0Var.s(false);
            } else {
                i0Var.j0(-1008854118);
                boolean zE = Intrinsics.e(pVar, o.f7683f);
                boolean zH = i0Var.h(zE);
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                Object obj2 = objU;
                if (zH || objU == w0Var) {
                    if (zE) {
                        obj = coil3.size.g.f13850a;
                    } else {
                        coil3.compose.m mVar2 = new coil3.compose.m();
                        mVar2.b = coil3.compose.internal.i.f13504a;
                        mVar2.f13508c = new ArrayList();
                        obj = mVar2;
                    }
                    Object obj3 = obj;
                    i0Var.t0(obj3);
                    obj2 = obj3;
                }
                coil3.size.g gVar = (coil3.size.g) obj2;
                boolean zG = i0Var.g(fVar) | i0Var.g(gVar);
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    coil3.request.c cVarA = coil3.request.f.a(fVar);
                    cVarA.f13786m = gVar;
                    objU2 = cVarA.a();
                    i0Var.t0(objU2);
                }
                fVar = (coil3.request.f) objU2;
                a1.x(i0Var, false, false, false);
            }
            coil3.request.f fVar2 = fVar;
            coil3.compose.internal.i.e(fVar2);
            q qVarThen = qVar.then(new coil3.compose.internal.b(fVar2, aVar.f13488c, aVar.b, function3, function4, cVar2, pVar, b0Var, coil3.compose.internal.i.a(i0Var), str));
            int iHashCode = Long.hashCode(i0Var.T);
            q qVarD = j.d(i0Var, qVarThen);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, coil3.compose.internal.h.f13503a, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: coil3.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    in.swiggy.android.instamart_widgets.di.a.a(aVar, str, qVar, function1, function2, cVar, pVar, b0Var, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(int i2, m mVar, q qVar, String str) {
        int i3;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1051110535);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarA = n.a(n2.e(n2.g(qVar, 56.0f), 1.0f), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, ((j0) i0Var.k(k0.f44780a)).f44774d)));
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.g(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarD);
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
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jC1 = wVar2.C1();
            i0Var.j0(1076531830);
            g0 g0Var = (g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(str, null, jC1, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(g0Var.w, i0Var), false, i0Var, i3 & 14, 0, 196602);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.b(str, qVar, i2, 0);
        }
    }

    public static final void c(in.swiggy.android.composer.feature.manageAddress.state.c cVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1934121897);
        int i3 = 2;
        int i4 = (i0Var.g(cVar) ? 4 : 2) | i2;
        byte b = 0;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.window.m mVar2 = new androidx.compose.ui.window.m(4, true, false);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            boolean z = (i4 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.composer.feature.manageAddress.ui.d(cVar, 0);
                i0Var.t0(objU);
            }
            f0.a((Function0) objU, androidx.compose.runtime.internal.g.d(-566951839, new in.swiggy.android.composer.feature.manageAddress.ui.e(cVar, b, b), i0Var), null, androidx.compose.runtime.internal.g.d(414002975, new in.swiggy.android.composer.feature.manageAddress.ui.e(cVar, i5, b), i0Var), androidx.compose.runtime.internal.g.d(-1243003266, new in.swiggy.android.composer.feature.manageAddress.ui.e(cVar, i3, b), i0Var), androidx.compose.runtime.internal.g.d(1394957789, new in.swiggy.android.composer.feature.manageAddress.ui.e(cVar, 3, b), i0Var), fVarB, jN, 0L, mVar2, i0Var, 805530672);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.manageAddress.ui.e(cVar, i2);
        }
    }

    public static final void d(io.ktor.http.n nVar, String str, int i2, int i3, int i4) {
        if (i3 == -1) {
            int iT = T(i2, i4, str);
            int iS = S(iT, i4, str);
            if (iS > iT) {
                nVar.b(str.substring(iT, iS), EmptyList.f87280a);
                return;
            }
            return;
        }
        int iT2 = T(i2, i3, str);
        int iS2 = S(iT2, i3, str);
        if (iS2 > iT2) {
            String strSubstring = str.substring(iT2, iS2);
            int iT3 = T(i3 + 1, i4, str);
            nVar.k(strSubstring, str.substring(iT3, S(iT3, i4, str)));
        }
    }

    public static final void e(View view, boolean z, in.swiggy.android.widget.primaryfilters.internal.e eVar) {
        view.getClass();
        eVar.getClass();
        if (!z) {
            if (view.getScaleX() == 1.0f && view.getScaleY() == 1.0f && view.getRotation() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            if (eVar.U) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setRotation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return;
            }
            eVar.U = true;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            animatorSet.addListener(new in.swiggy.android.imPdp.views.f(3));
            return;
        }
        if (view.getScaleX() == 1.0500001f || view.getScaleY() == 1.0500001f || view.getRotation() == -5.0f) {
            return;
        }
        if (eVar.S && eVar.T) {
            view.setScaleX(1.0500001f);
            view.setScaleY(1.0500001f);
            view.setRotation(-5.0f);
            return;
        }
        eVar.S = true;
        eVar.T = false;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.1f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.1f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, -10.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        animatorSet2.setDuration(300L);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet2.addListener(new in.swiggy.android.apputils.animation.a(view, 6));
        animatorSet2.start();
    }

    public static final in.swiggy.android.commonapp.navigator.e f(Fragment fragment) {
        fragment.getClass();
        return new in.swiggy.android.commonapp.navigator.e(27);
    }

    public static final in.swiggy.android.commonapp.navigator.a g(Fragment fragment) {
        fragment.getClass();
        return new in.swiggy.android.commonapp.navigator.a(28);
    }

    public static ArrayList h(v3 v3Var, boolean z, float f2, float f3, Function1 function1, float f4, float f5, float f6, float f7, float f8) {
        Pair pair;
        v3Var.getClass();
        float f9 = z ? f2 / 2.0f : f3 / 2.0f;
        float fFloatValue = (2.0f * f9) + ((Number) function1.invoke(Float.valueOf(v3Var.b))).floatValue();
        int i2 = ((int) ((z ? (f3 - f7) - f8 : (f2 - f5) - f6) / fFloatValue)) + 1;
        float f10 = f5 + f9;
        float f11 = f7 + f9;
        if (z) {
            f11 += f4;
        } else {
            f10 += f4;
        }
        IntRange intRangeK = r.k(0, i2);
        ArrayList arrayList = new ArrayList();
        Iterator it = intRangeK.iterator();
        while (((kotlin.ranges.j) it).f87490c) {
            int iNextInt = ((kotlin.collections.k0) it).nextInt();
            if (z) {
                pair = new Pair(Float.valueOf(f2 / 2.0f), Float.valueOf(iNextInt == 0 ? f11 : (iNextInt * fFloatValue) + f11));
            } else {
                pair = new Pair(Float.valueOf(iNextInt == 0 ? f10 : (iNextInt * fFloatValue) + f10), Float.valueOf(f3 / 2.0f));
            }
            float fFloatValue2 = ((Number) pair.f87263a).floatValue();
            float fFloatValue3 = ((Number) pair.b).floatValue();
            com.swiggy.android.dw.renderer.commons.a aVar = (!z ? fFloatValue2 <= f2 : fFloatValue3 <= f3) ? null : new com.swiggy.android.dw.renderer.commons.a(fFloatValue2, fFloatValue3, f9);
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static void i(View view) {
        view.cancelPendingInputEvents();
    }

    public static int j(int i2) {
        if (i2 < 3) {
            com.google.android.play.core.appupdate.b.M(i2, "expectedSize");
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) Math.ceil(((double) i2) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static boolean k(com.bumptech.glide.util.a aVar, com.google.android.exoplayer2.extractor.o oVar, int i2, com.google.android.exoplayer2.extractor.m mVar) {
        long jR = aVar.r();
        long j2 = jR >>> 16;
        if (j2 != i2) {
            return false;
        }
        boolean z = (j2 & 1) == 1;
        int i3 = (int) ((jR >> 12) & 15);
        int i4 = (int) ((jR >> 8) & 15);
        int i5 = (int) ((jR >> 4) & 15);
        int i6 = (int) ((jR >> 1) & 7);
        boolean z2 = (jR & 1) == 1;
        if (i5 <= 7) {
            if (i5 != oVar.f17479g - 1) {
                return false;
            }
        } else if (i5 > 10 || oVar.f17479g != 2) {
            return false;
        }
        if (!(i6 == 0 || i6 == oVar.f17481i) || z2) {
            return false;
        }
        try {
            long jW = aVar.w();
            if (!z) {
                jW *= (long) oVar.b;
            }
            mVar.f17312a = jW;
            int iG = G(i3, aVar);
            if (iG == -1 || iG > oVar.b) {
                return false;
            }
            int i7 = oVar.f17477e;
            if (i4 != 0) {
                if (i4 <= 11) {
                    if (i4 != oVar.f17478f) {
                        return false;
                    }
                } else if (i4 != 12) {
                    if (i4 > 14) {
                        return false;
                    }
                    int iV = aVar.v();
                    if (i4 == 14) {
                        iV *= 10;
                    }
                    if (iV != i7) {
                        return false;
                    }
                } else if (aVar.q() * 1000 != i7) {
                    return false;
                }
            }
            int iQ = aVar.q();
            int i8 = aVar.b;
            byte[] bArr = aVar.f15602a;
            int i9 = i8 - 1;
            int i10 = 0;
            for (int i11 = aVar.b; i11 < i9; i11++) {
                i10 = com.google.android.exoplayer2.util.x.o[i10 ^ (bArr[i11] & 255)];
            }
            int i12 = com.google.android.exoplayer2.util.x.f19759a;
            return iQ == i10;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean l(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static Pair m(int i2, ArrayList arrayList) {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (i2 >= arrayList.size()) {
                i2 = 0;
            }
            in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(i2, arrayList);
            if (dVar != null && !t(dVar)) {
                return new Pair(Boolean.TRUE, Integer.valueOf(i2));
            }
            i2 = (i2 + 1) % arrayList.size();
        }
        return new Pair(Boolean.FALSE, Integer.valueOf(i2));
    }

    public static String n(HashMap map) {
        in.swiggy.android.tejas.feature.recommends.a aVar;
        String strC;
        String strC2;
        String strC3;
        String strC4;
        String strC5;
        if (map.get("sublocality") != null) {
            in.swiggy.android.tejas.feature.recommends.a aVar2 = (in.swiggy.android.tejas.feature.recommends.a) map.get("sublocality");
            return (aVar2 == null || (strC5 = aVar2.getShortName()) == null) ? "" : strC5;
        }
        if (map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY) != null) {
            in.swiggy.android.tejas.feature.recommends.a aVar3 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
            return (aVar3 == null || (strC4 = aVar3.getShortName()) == null) ? "" : strC4;
        }
        if (map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY) != null) {
            in.swiggy.android.tejas.feature.recommends.a aVar4 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY);
            return (aVar4 == null || (strC3 = aVar4.getShortName()) == null) ? "" : strC3;
        }
        if (map.get("district") == null) {
            return (map.get("state") == null || (aVar = (in.swiggy.android.tejas.feature.recommends.a) map.get("state")) == null || (strC = aVar.getShortName()) == null) ? "" : strC;
        }
        in.swiggy.android.tejas.feature.recommends.a aVar5 = (in.swiggy.android.tejas.feature.recommends.a) map.get("district");
        return (aVar5 == null || (strC2 = aVar5.getShortName()) == null) ? "" : strC2;
    }

    public static int o(org.bouncycastle.math.ec.h hVar) {
        BigInteger bigInteger = hVar.f89736d;
        return bigInteger == null ? hVar.k() + 1 : bigInteger.bitLength();
    }

    public static final int p(androidx.activity.result.i iVar, int i2) {
        int iQ;
        int iQ2;
        if (iVar.j(iVar.q(i2))) {
            iVar.f(i2);
            iQ = i2;
            while (iQ != -1 && (iVar.o(iQ) || !iVar.j(iQ))) {
                iQ = iVar.q(iQ);
            }
        } else {
            iVar.f(i2);
            if (iVar.i(i2)) {
                if (!iVar.l(i2) || iVar.n(i2)) {
                    iQ2 = iVar.q(i2);
                    iQ = iQ2;
                } else {
                    iQ = i2;
                }
            } else if (iVar.n(i2)) {
                iQ2 = iVar.q(i2);
                iQ = iQ2;
            } else {
                iQ = -1;
            }
        }
        return iQ == -1 ? i2 : iQ;
    }

    public static final int q(androidx.activity.result.i iVar, int i2) {
        int iU;
        int iU2;
        if (iVar.o(iVar.u(i2))) {
            iVar.f(i2);
            iU = i2;
            while (iU != -1 && (!iVar.o(iU) || iVar.j(iU))) {
                iU = iVar.u(iU);
            }
        } else {
            iVar.f(i2);
            if (iVar.n(i2)) {
                if (!iVar.l(i2) || iVar.i(i2)) {
                    iU2 = iVar.u(i2);
                    iU = iU2;
                } else {
                    iU = i2;
                }
            } else if (iVar.i(i2)) {
                iU2 = iVar.u(i2);
                iU = iU2;
            } else {
                iU = -1;
            }
        }
        return iU == -1 ? i2 : iU;
    }

    public static boolean r(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) it.next();
            dVar.getClass();
            t tVar = dVar.f80273d;
            if (tVar != null && tVar.f79684a) {
                Long l2 = tVar.b;
                if ((l2 != null ? l2.longValue() * 1000 : 0L) - System.currentTimeMillis() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean s(n0 n0Var) {
        Boolean bool;
        try {
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_INFO_AVAILABLE;
            bool = (Boolean) ((androidx.camera.camera2.internal.compat.l) n0Var.f1149a).a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException e2) {
            if (androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                b.s("FlashAvailability", String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)));
            } else {
                b.v("FlashAvailability", String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)), e2);
            }
            bool = Boolean.FALSE;
        }
        if (bool == null) {
            b.h0("FlashAvailability", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean t(in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar) {
        t tVar = dVar.f80273d;
        if (tVar == null || !tVar.f79684a) {
            return false;
        }
        Long l2 = tVar.b;
        return (l2 != null ? l2.longValue() * 1000 : 0L) - System.currentTimeMillis() <= 0;
    }

    public static final void u(ImageCard imageCard, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.dls.imageloading.h hVar, String str) {
        imageCard.getClass();
        str.getClass();
        hVar.getClass();
        gVar.getClass();
        if (com.facebook.appevents.j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
            o6.w(imageCard, gVar, hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        }
    }

    public static final void v(EditText editText, boolean z) {
        editText.getClass();
        if (z) {
            Editable text = editText.getText();
            editText.setSelection(text != null ? text.length() : 0);
        }
    }

    public static l w(ICartServiceProvider iCartServiceProvider, String str, boolean z, ICartService iCartService) {
        iCartService.getClass();
        if (!z) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
            cart.getClass();
            int iA = A(cart);
            return new l(0, 0, iA > 0 ? 1 : 0, iA);
        }
        List<MroCartEntry> activeCartEntriesForScope = iCartServiceProvider.getActiveCartEntriesForScope(str);
        int size = activeCartEntriesForScope.size();
        Iterator<T> it = activeCartEntriesForScope.iterator();
        int iA2 = 0;
        while (it.hasNext()) {
            iA2 += A(((MroCartEntry) it.next()).getCart());
        }
        return new l(0, 0, size, iA2);
    }

    public static CollectionFragment x(Bundle bundle) {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("", "collection"));
        CollectionFragment collectionFragment = new CollectionFragment();
        collectionFragment.setArguments(bundle);
        return collectionFragment;
    }

    public static DocumentUploadStatusBottomSheetFragment y(ArrayList arrayList) {
        DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = new DocumentUploadStatusBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("arg_document_statuses", arrayList);
        bundle.putString("arg_screen_name", "store-menu-print-customize-instamart");
        documentUploadStatusBottomSheetFragment.setArguments(bundle);
        return documentUploadStatusBottomSheetFragment;
    }

    public static String z(UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        updateLocalCartRequestPayload.getClass();
        Long lD = updateLocalCartRequestPayload.b.d();
        String strValueOf = lD != null ? String.valueOf(lD.longValue()) : null;
        return strValueOf == null ? "" : strValueOf;
    }
}
