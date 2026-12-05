package com.mixpanel.android.sessionreplay.models;

import android.view.View;
import androidx.compose.material.ModalBottomSheetValue;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.DataCenter;
import com.moengage.core.config.d1;
import com.moengage.core.config.g1;
import com.moengage.core.config.k1;
import com.moengage.core.config.l0;
import com.moengage.core.config.o0;
import com.moengage.core.config.u0;
import com.moengage.core.internal.model.initialisation.InitialisationConfigSource;
import com.moengage.core.model.IntegrationPartner;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23648a;

    public /* synthetic */ a(com.swiggy.android.dw.parser.a aVar) {
        this.f23648a = 6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        switch (this.f23648a) {
            case 0:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88614a = true;
                gVar.f88615c = true;
                return Unit.f87273a;
            case 1:
                HttpURLConnection httpURLConnection = (HttpURLConnection) obj;
                httpURLConnection.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                try {
                    String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
                    bufferedReader.close();
                    return new Result(strS);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(bufferedReader, th);
                        throw th2;
                    }
                }
            case 2:
                ((HttpURLConnection) obj).getClass();
                kotlin.k kVar = Result.b;
                return new Result(Unit.f87273a);
            case 3:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 4:
                kotlinx.serialization.json.g gVar3 = (kotlinx.serialization.json.g) obj;
                gVar3.getClass();
                gVar3.f88616d = true;
                return Unit.f87273a;
            case 5:
                kotlinx.serialization.descriptors.a aVar = (kotlinx.serialization.descriptors.a) obj;
                aVar.getClass();
                EmptyList emptyList = EmptyList.f87280a;
                aVar.a("appId", z1.b, emptyList);
                aVar.a("dataCenter", DataCenter.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("cardConfig", com.moengage.core.config.c.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("push", o0.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("log", com.moengage.core.config.s.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("trackingOptOut", g1.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("rtt", u0.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("inApp", com.moengage.core.config.o.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("dataSync", com.moengage.core.config.f.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("integrationPartner", com.facebook.appevents.j.x(IntegrationPartner.Companion.serializer()).getDescriptor(), emptyList);
                aVar.a("storageSecurityConfig", d1.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("networkRequestConfig", com.moengage.core.config.f0.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("userRegistrationConfig", k1.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("environmentConfig", com.moengage.core.config.w.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("source", InitialisationConfigSource.Companion.serializer().getDescriptor(), emptyList);
                aVar.a("projectConfig", l0.Companion.serializer().getDescriptor(), emptyList);
                return Unit.f87273a;
            case 6:
                kotlinx.serialization.json.g gVar4 = (kotlinx.serialization.json.g) obj;
                gVar4.getClass();
                gVar4.f88616d = false;
                return Unit.f87273a;
            case 7:
                View view = (View) obj;
                view.getClass();
                return Boolean.valueOf(view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0);
            case 8:
                View view2 = (View) obj;
                view2.getClass();
                int[] iArr = new int[2];
                view2.getLocationOnScreen(iArr);
                return iArr;
            case 9:
                kotlinx.serialization.json.g gVar5 = (kotlinx.serialization.json.g) obj;
                gVar5.getClass();
                gVar5.f88616d = false;
                gVar5.f88614a = false;
                return Unit.f87273a;
            case 10:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 11:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.z.a(b0Var);
                return Unit.f87273a;
            case 13:
                ((androidx.compose.animation.l) obj).getClass();
                androidx.compose.animation.v vVar = new androidx.compose.animation.v(androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2));
                vVar.f2843d = androidx.compose.animation.f.c(2, false);
                return vVar;
            case 14:
                in.swiggy.address.requestAddress.data.d dVar = (in.swiggy.address.requestAddress.data.d) obj;
                dVar.getClass();
                return dVar.b;
            case 15:
                in.swiggy.address.requestAddress.data.d dVar2 = (in.swiggy.address.requestAddress.data.d) obj;
                dVar2.getClass();
                return dVar2.f28392a;
            case 16:
                in.swiggy.address.searchLocation.ui.p pVar = (in.swiggy.address.searchLocation.ui.p) obj;
                pVar.getClass();
                return pVar.getKey();
            case 17:
                in.swiggy.address.searchLocation.ui.p pVar2 = (in.swiggy.address.searchLocation.ui.p) obj;
                pVar2.getClass();
                return pVar2.getContentType();
            case 18:
                in.swiggy.address.searchLocation.sources.data.e eVar = (in.swiggy.address.searchLocation.sources.data.e) obj;
                eVar.getClass();
                return eVar.f28564c;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.address.searchLocation.sources.data.e eVar2 = (in.swiggy.address.searchLocation.sources.data.e) obj;
                eVar2.getClass();
                return eVar2.b.f28596a;
            case 20:
                ((ModalBottomSheetValue) obj).getClass();
                return Boolean.FALSE;
            case 21:
                ((androidx.compose.animation.l) obj).getClass();
                androidx.compose.animation.v vVar2 = new androidx.compose.animation.v(androidx.compose.animation.c0.q(new a(22)).a(androidx.compose.animation.c0.e(null, 3)), androidx.compose.animation.c0.t(new a(23)).a(androidx.compose.animation.c0.f(null, 3)));
                vVar2.f2843d = androidx.compose.animation.f.c(2, false);
                return vVar2;
            case 22:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 23:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 24:
                ((androidx.compose.animation.l) obj).getClass();
                return new androidx.compose.animation.v(androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3));
            case 25:
                ((androidx.compose.animation.l) obj).getClass();
                return new androidx.compose.animation.v(androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3));
            case 26:
                in.swiggy.address.ui.map.data.c cVar = (in.swiggy.address.ui.map.data.c) obj;
                cVar.getClass();
                return cVar.f28924a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.z.a(b0Var2);
                return Unit.f87273a;
            case 28:
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, "View More Orders");
                return Unit.f87273a;
            default:
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                androidx.compose.ui.semantics.y.d(b0Var4);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(int i2) {
        this.f23648a = i2;
    }
}
