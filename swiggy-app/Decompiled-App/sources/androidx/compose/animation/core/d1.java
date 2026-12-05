package androidx.compose.animation.core;

import androidx.compose.material.DrawerValue;
import androidx.compose.ui.focus.FocusStateImpl;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.widget.rig.compose.factory.RigRestaurantCardExplicitSignalResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2504a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ d1(int i2, Function1 function1) {
        this.f2504a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RigRestaurantCardExplicitSignalResult rigRestaurantCardExplicitSignalResult;
        Object pVar;
        int i2 = this.f2504a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                Long l2 = (Long) obj;
                l2.getClass();
                return function1.invoke(l2);
            case 1:
                androidx.compose.ui.node.b2 b2Var = (androidx.compose.ui.node.b2) obj;
                if (!(b2Var instanceof androidx.compose.foundation.w0)) {
                    defpackage.e.f("Node is not a GestureNode instance");
                    return null;
                }
                Boolean bool = (Boolean) function1.invoke(((androidx.compose.foundation.w0) b2Var).o);
                bool.getClass();
                return bool;
            case 2:
                throw androidx.camera.camera2.internal.l.f(obj);
            case 3:
                return new androidx.compose.material.c1((DrawerValue) obj, function1);
            case 4:
                String str = (String) obj;
                str.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.v(str));
                return Unit.f87273a;
            case 5:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.n(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.r(str2));
                return Unit.f87273a;
            case 7:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.j(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.q(str3));
                return Unit.f87273a;
            case 9:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.i(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 10:
                String str4 = (String) obj;
                str4.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.u(str4));
                return Unit.f87273a;
            case 11:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.m(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 12:
                String str5 = (String) obj;
                str5.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.p(str5));
                return Unit.f87273a;
            case 13:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.h(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 14:
                String str6 = (String) obj;
                str6.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.u(str6));
                return Unit.f87273a;
            case 15:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.m(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 16:
                String str7 = (String) obj;
                str7.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.s(str7));
                return Unit.f87273a;
            case 17:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.k(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 18:
                String str8 = (String) obj;
                str8.getClass();
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.t(str8));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                function1.invoke(new in.swiggy.address.formV2.statemanagers.common.l(((Boolean) obj).booleanValue()));
                return Unit.f87273a;
            case 20:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    rigRestaurantCardExplicitSignalResult = RigRestaurantCardExplicitSignalResult.SUCCESS;
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    rigRestaurantCardExplicitSignalResult = ((in.swiggy.android.tejas.g) fVar).a() instanceof in.swiggy.android.tejas.commons.error.d ? RigRestaurantCardExplicitSignalResult.EXPIRED_LOGIN : RigRestaurantCardExplicitSignalResult.FAILURE;
                }
                function1.invoke(rigRestaurantCardExplicitSignalResult);
                return Unit.f87273a;
            case 21:
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                if (Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a)) {
                    function1.invoke(Boolean.TRUE);
                } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                    function1.invoke(Boolean.FALSE);
                } else if (!(jVar instanceof in.swiggy.android.permission.f)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            case 22:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                c0Var.getClass();
                function1.invoke(Float.valueOf(Float.intBitsToFloat((int) (c0Var.e0(0L) & 4294967295L))));
                return Unit.f87273a;
            case 23:
                in.swiggy.android.search.query.compose.i iVar = (in.swiggy.android.search.query.compose.i) obj;
                iVar.getClass();
                if (iVar instanceof in.swiggy.android.search.query.compose.g) {
                    pVar = new in.swiggy.android.compose.search.core.v(((in.swiggy.android.search.query.compose.g) iVar).f63445a);
                } else if (iVar.equals(in.swiggy.android.search.query.compose.d.f63442a)) {
                    pVar = in.swiggy.android.compose.search.core.h0.f36111a;
                } else if (iVar instanceof in.swiggy.android.search.query.compose.e) {
                    pVar = new in.swiggy.android.compose.search.core.p(((in.swiggy.android.search.query.compose.e) iVar).f63443a);
                } else if (iVar.equals(in.swiggy.android.search.query.compose.c.f63441a)) {
                    pVar = in.swiggy.android.compose.search.core.j.f36114a;
                } else if (iVar.equals(in.swiggy.android.search.query.compose.f.f63444a)) {
                    pVar = in.swiggy.android.compose.search.core.r.f36140a;
                } else {
                    if (!iVar.equals(in.swiggy.android.search.query.compose.h.f63446a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    pVar = in.swiggy.android.compose.search.core.s.f36142a;
                }
                function1.invoke(pVar);
                return Unit.f87273a;
            case 24:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                function1.invoke(Boolean.valueOf(focusStateImpl.isFocused()));
                return Unit.f87273a;
            case 25:
                androidx.compose.ui.layout.c0 c0Var2 = (androidx.compose.ui.layout.c0) obj;
                c0Var2.getClass();
                function1.invoke(new androidx.compose.ui.unit.m(c0Var2.g()));
                return Unit.f87273a;
            case 26:
                String str9 = (String) obj;
                str9.getClass();
                if (str9.length() > 1) {
                    Character chValueOf = str9.length() != 0 ? Character.valueOf(str9.charAt(str9.length() - 1)) : null;
                    if (chValueOf != null && Character.isDigit(chValueOf.charValue())) {
                        function1.invoke(String.valueOf(chValueOf.charValue()));
                    }
                } else if (str9.length() == 1) {
                    if (Character.isDigit(str9.charAt(0))) {
                        function1.invoke(str9);
                    }
                } else if (str9.length() == 0) {
                    function1.invoke("");
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String str10 = (String) obj;
                str10.getClass();
                function1.invoke(new in.swiggy.android.dosplitbill.presentation.mvi.d(str10));
                return Unit.f87273a;
            case 28:
                Contact contact = (Contact) obj;
                contact.getClass();
                function1.invoke(new in.swiggy.android.dosplitbill.presentation.mvi.c(contact));
                return Unit.f87273a;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                function1.invoke(bool2);
                return Unit.f87273a;
        }
    }
}
