package androidx.compose.foundation.contextmenu;

import android.location.Location;
import android.os.Bundle;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.lazy.layout.m0;
import androidx.compose.foundation.lazy.layout.m1;
import androidx.compose.foundation.lazy.layout.n0;
import androidx.compose.foundation.lazy.layout.o0;
import androidx.compose.foundation.lazy.layout.r;
import androidx.compose.foundation.lazy.layout.s;
import androidx.compose.foundation.lazy.layout.s0;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.i2;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.formV2.AddressFormActivityV2;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.address.ui.editaddressV2.n;
import in.swiggy.android.accounts.components.data.header.p;
import in.swiggy.android.accounts.components.data.header.u;
import in.swiggy.android.atlas.CameraMoveStartedReason;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2989a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2990c;

    public /* synthetic */ f(ThemeType themeType, in.swiggy.android.dls.compose.minorActionButton.a aVar) {
        this.f2989a = 16;
        this.b = themeType;
        this.f2990c = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue;
        int i2 = this.f2989a;
        int i3 = 2;
        int i4 = 1;
        Object obj3 = this.f2990c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                ((g) obj4).a((d) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                b2 b2Var = (b2) obj;
                androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj2;
                return ((z0) obj4).mo3measure3p2s80s(b2Var, b2Var.n(Unit.f87273a, new androidx.compose.runtime.internal.f(new f(i3, (androidx.compose.runtime.internal.f) obj3, new y(b2Var, bVar.f8722a)), true, -431986394)), bVar.f8722a);
            case 2:
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj4;
                y yVar = (y) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    fVar.invoke(yVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 3:
                androidx.compose.foundation.lazy.grid.a aVar = (androidx.compose.foundation.lazy.grid.a) obj4;
                androidx.compose.foundation.layout.g gVar = (androidx.compose.foundation.layout.g) obj3;
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj;
                androidx.compose.ui.unit.b bVar2 = (androidx.compose.ui.unit.b) obj2;
                if (androidx.compose.ui.unit.b.i(bVar2.f8722a) == Integer.MAX_VALUE) {
                    androidx.compose.foundation.internal.a.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int i5 = androidx.compose.ui.unit.b.i(bVar2.f8722a);
                int iS = dVar.S(gVar.e());
                int i6 = aVar.f3787a;
                int i7 = i5 - ((i6 - 1) * iS);
                int i8 = i7 / i6;
                int i9 = i7 % i6;
                ArrayList arrayList = new ArrayList(i6);
                int i10 = 0;
                while (i10 < i6) {
                    arrayList.add(Integer.valueOf((i10 < i9 ? 1 : 0) + i8));
                    i10++;
                }
                int[] iArrD0 = CollectionsKt.D0(arrayList);
                int[] iArr = new int[iArrD0.length];
                gVar.z(dVar, i5, iArrD0, LayoutDirection.Ltr, iArr);
                return new com.airbnb.lottie.network.f(3, iArrD0, iArr);
            case 4:
                n0 n0Var = (n0) obj4;
                m0 m0Var = (m0) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o0 o0Var = (o0) n0Var.b.invoke();
                    int iC = m0Var.f4027c;
                    Object obj5 = m0Var.f4026a;
                    if ((iC >= o0Var.b() || !o0Var.d(iC).equals(obj5)) && (iC = o0Var.c(obj5)) != -1) {
                        m0Var.f4027c = iC;
                    }
                    int i11 = iC;
                    if (i11 != -1) {
                        i0Var2.j0(-1664741271);
                        r.b(o0Var, n0Var.f4034a, i11, m0Var.f4026a, i0Var2, 0);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(-1664505826);
                        i0Var2.s(false);
                    }
                    boolean zI = i0Var2.i(m0Var);
                    Object objU = i0Var2.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new s(m0Var, i4);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.runtime.j.e(obj5, (Function1) objU, i0Var2);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 5:
                return ((s0) obj3).a(new t0((n0) obj4, (b2) obj), ((androidx.compose.ui.unit.b) obj2).f8722a);
            case 6:
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj4;
                m1 m1Var = (m1) obj3;
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    fVar2.invoke(m1Var, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 7:
                androidx.compose.runtime.z0 z0Var = (androidx.compose.runtime.z0) obj4;
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z0Var.getClass();
                    androidx.navigation3.scene.a.f11140a.invoke(obj3, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 8:
                androidx.compose.runtime.internal.l lVar = (androidx.compose.runtime.internal.l) obj4;
                androidx.compose.runtime.composer.gapbuffer.k kVar = (androidx.compose.runtime.composer.gapbuffer.k) obj3;
                int iIntValue5 = ((Integer) obj).intValue();
                if (obj2 instanceof androidx.compose.runtime.k) {
                    lVar.f6583f.b((androidx.compose.runtime.k) obj2);
                } else if (!(obj2 instanceof i2)) {
                    if (obj2 instanceof androidx.compose.runtime.n0) {
                        t.x(kVar, iIntValue5, obj2);
                        lVar.e((androidx.compose.runtime.n0) obj2);
                    } else if (obj2 instanceof y1) {
                        t.x(kVar, iIntValue5, obj2);
                        ((y1) obj2).c();
                    }
                }
                return Unit.f87273a;
            case 9:
                androidx.savedstate.serialization.d dVar2 = (androidx.savedstate.serialization.d) obj3;
                obj2.getClass();
                dVar2.getClass();
                p0.c();
                Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                new androidx.savedstate.serialization.g(bundleG, dVar2).e((androidx.navigation3.runtime.serialization.a) obj4, obj2);
                return bundleG;
            case 10:
                ThemeType themeType = (ThemeType) obj4;
                AddressFormActivityV2 addressFormActivityV2 = (AddressFormActivityV2) obj3;
                m mVar5 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                int i12 = AddressFormActivityV2.G;
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    androidx.compose.runtime.j.a(in.swiggy.android.composer.common.s.f37745a.a(themeType), androidx.compose.runtime.internal.g.d(-537173504, new in.swiggy.address.formV2.b(addressFormActivityV2), i0Var5), i0Var5, 56);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.g((VoiceRecordingState) obj4, (Function1) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.dish.dishviewmodels.s.e((q) obj4, (in.swiggy.address.requestAddress.data.b) obj3, (m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                n.a((Function0) obj4, (Float) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                n.d((androidx.compose.ui.graphics.m0) obj4, (androidx.compose.ui.graphics.m0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.utils.toolargetool.d.c((in.swiggy.address.v5.ui.errorDialog.data.i) obj4, (Function1) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 16:
                ThemeType themeType2 = (ThemeType) obj4;
                in.swiggy.android.dls.compose.minorActionButton.a aVar2 = (in.swiggy.android.dls.compose.minorActionButton.a) obj3;
                m mVar6 = (m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar6;
                if (i0Var6.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    i0Var6.g0(-1243776352, themeType2);
                    b0.f(androidx.compose.ui.n.b, aVar2, i0Var6, 0);
                    i0Var6.s(false);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.address.v5.actionHandler.a aVar3 = (in.swiggy.address.v5.actionHandler.a) obj4;
                h1 h1Var = (h1) obj3;
                CameraMoveStartedReason cameraMoveStartedReason = (CameraMoveStartedReason) obj;
                LatLng latLng = (LatLng) obj2;
                cameraMoveStartedReason.getClass();
                latLng.getClass();
                double d2 = latLng.b;
                double d3 = latLng.f21233a;
                CameraMoveStartedReason cameraMoveStartedReason2 = CameraMoveStartedReason.GESTURE;
                h1Var.setValue(cameraMoveStartedReason == cameraMoveStartedReason2 ? new in.swiggy.koordinates.core.e(d3, d2) : null);
                aVar3.getClass();
                in.swiggy.address.v5.e eVar = aVar3.f28941a;
                eVar.getClass();
                if (cameraMoveStartedReason == cameraMoveStartedReason2) {
                    in.swiggy.koordinates.core.e eVar2 = eVar.N3().s;
                    eVar2.getClass();
                    LatLng latLng2 = new LatLng(eVar2.f85061a, eVar2.b);
                    LatLng latLng3 = new LatLng(d3, d2);
                    float[] fArr = {-1.0f};
                    Location.distanceBetween(latLng2.f21233a, latLng2.b, latLng3.f21233a, latLng3.b, fArr);
                    if (fArr[0] > 2.0f) {
                        Boolean bool = eVar.f28991k;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            Object value = eVar.f28990j.f87960a.getValue();
                            in.swiggy.address.v5.ui.m mVar7 = value instanceof in.swiggy.address.v5.ui.m ? (in.swiggy.address.v5.ui.m) value : null;
                            List list = mVar7 != null ? mVar7.f29074g.f29063g : null;
                            boolean z = list == null || list.isEmpty();
                            eVar.f28991k = Boolean.valueOf(z);
                            zBooleanValue = z;
                        }
                        eVar.N3().r(eVar.A, zBooleanValue, !zBooleanValue);
                    }
                }
                eVar.J3();
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.clustercard.di.a.h((in.swiggy.address.v5.actionHandler.b) obj4, (in.swiggy.address.v5.ui.permissionCard.d) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.address.v5.utils.e.a((LifecycleOwner) obj4, (Function2) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.a((in.swiggy.android.accounts.components.data.header.a) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.t.d((in.swiggy.android.accounts.components.data.header.e) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.f((in.swiggy.android.accounts.components.data.header.j) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.e((in.swiggy.android.accounts.components.data.header.i) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.t.g((in.swiggy.android.accounts.components.data.header.l) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.g((in.swiggy.android.accounts.components.data.header.m) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.i((in.swiggy.android.accounts.components.data.header.k) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.h((q) obj4, (u) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.k((in.swiggy.android.accounts.components.data.header.q) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.j((p) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(int i2, Object obj, Object obj2) {
        this.f2989a = i2;
        this.b = obj;
        this.f2990c = obj2;
    }

    public /* synthetic */ f(Object obj, Object obj2, int i2, int i3) {
        this.f2989a = i3;
        this.b = obj;
        this.f2990c = obj2;
    }
}
